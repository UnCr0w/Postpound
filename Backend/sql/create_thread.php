<?php
header('Content-Type: application/json; charset=utf-8');

$conn = new mysqli("localhost", "user", "12345679", "postpound_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Database connection failed"]);
    exit;
}
$conn->set_charset("utf8mb4");

$user_id = 0;
if (isset($_POST['user_id'])) {
    $user_id = (int)$_POST['user_id'];
}

$content = '';
if (isset($_POST['content'])) {
    $content = trim($_POST['content']);
}

$parent_thread_id = null;
if (isset($_POST['parent_thread_id']) && $_POST['parent_thread_id'] !== '') {
    $parent_thread_id = (int)$_POST['parent_thread_id'];
}

if ($user_id <= 0 || $content === '') {
    echo json_encode(["result" => "ERROR", "message" => "Missing user_id or content"]);
    exit;
}

$stmt = $conn->prepare("INSERT INTO threads (user_id, parent_thread_id, content) VALUES (?, ?, ?)");
$stmt->bind_param("iis", $user_id, $parent_thread_id, $content);

if ($stmt->execute()) {
    echo json_encode([
        "result" => "SUCCESS",
        "message" => "Thread created",
        "thread_id" => $stmt->insert_id
    ]);
} else {
    echo json_encode(["result" => "ERROR", "message" => $stmt->error]);
}

$stmt->close();
$conn->close();
?>
