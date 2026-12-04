<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");
try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(["result" => "ERROR", "message" => $e->getMessage()]);
    die();
}
$c->set_charset("UTF8");

$user_id       = isset($_POST['user_id']) ? intval($_POST['user_id']) : 0;
$other_user_id = isset($_POST['other_user_id']) ? intval($_POST['other_user_id']) : 0;

if ($user_id <= 0 || $other_user_id <= 0) {
    echo json_encode(["result" => "ERROR", "message" => "Invalid user IDs"]);
    exit;
}

$updateSql = "UPDATE chats
              SET read_at = NOW()
              WHERE sender_id = ? AND receiver_id = ? AND read_at IS NULL";
$updateStmt = $c->prepare($updateSql);
$updateStmt->bind_param("ii", $other_user_id, $user_id);
$updateStmt->execute();

$sql = "SELECT
            c.chat_id,
            c.sender_id,
            c.receiver_id,
            c.message,
            c.sent_at,
            c.edited_at,
            c.read_at,
            user1.username AS sender_name,
            user2.username AS receiver_name
        FROM chats c
        JOIN users user1 ON c.sender_id = user1.user_id
        JOIN users user2 ON c.receiver_id = user2.user_id
        WHERE (c.sender_id = ? AND c.receiver_id = ?)
           OR (c.sender_id = ? AND c.receiver_id = ?)
        ORDER BY c.chat_id ASC";

$stmt = $c->prepare($sql);
$stmt->bind_param("iiii", $user_id, $other_user_id, $other_user_id, $user_id);
$stmt->execute();
$result = $stmt->get_result();

$data = [];
while ($row = $result->fetch_assoc()) {
    $data[] = $row;
}

echo json_encode(["result" => "SUCCESS", "data" => $data]);
?>
