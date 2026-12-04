<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

if (isset($_POST["user_id"])) {
    $user_id = $_POST["user_id"];

    $c->set_charset("UTF8");
    $sql = "SELECT chats.*, sender.username AS sender_name, receiver.username AS receiver_name, sender.profile_picture AS sender_avatar, receiver.profile_picture AS receiver_avatar
            FROM chats
            INNER JOIN users AS sender ON chats.sender_id = sender.user_id
            INNER JOIN users AS receiver ON chats.receiver_id = receiver.user_id
            WHERE chats.sender_id = ? OR chats.receiver_id = ?
            ORDER BY chats.sent_at DESC;";

    $stmt = $c->prepare($sql);
    $stmt->bind_param("ii", $user_id, $user_id);

} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
    $c->close();
    die();
}

$stmt->execute();
$result = $stmt->get_result();

$array = array();
if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        if (isset($row["id"])) {
            $row["id"] = (int) $row["id"];
        }
        $row["sender_id"] = (int) $row["sender_id"];
        $row["receiver_id"] = (int) $row["receiver_id"];
        $array[] = $row;
    }
    echo json_encode(array("result" => "SUCCESS", "data" => $array));
} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
}

$stmt->close();
$c->close();
?>
