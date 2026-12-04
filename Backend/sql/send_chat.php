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

$sender_id   = isset($_POST['sender_id']) ? intval($_POST['sender_id']) : 0;
$receiver_id = isset($_POST['receiver_id']) ? intval($_POST['receiver_id']) : 0;
$message     = isset($_POST['message']) ? trim($_POST['message']) : '';

if ($sender_id <= 0 || $receiver_id <= 0 || $message === '') {
    echo json_encode(["result" => "ERROR", "message" => "Invalid message data"]);
    exit;
}

$sql = "INSERT INTO chats (sender_id, receiver_id, message, sent_at) VALUES (?, ?, ?, NOW())";
$stmt = $c->prepare($sql);
$stmt->bind_param("iis", $sender_id, $receiver_id, $message);

if ($stmt->execute()) {
    echo json_encode([
        "result" => "SUCCESS",
        "chat_id" => $c->insert_id,
        "message" => "Message sent"
    ]);
} else {
    echo json_encode(["result" => "ERROR", "message" => "Failed to insert chat"]);
}
?>
