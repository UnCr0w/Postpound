<?php
header('Content-Type: application/json; charset=utf-8');

$conn = new mysqli("localhost", "user", "12345679", "postpound_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Database connection failed"]);
    exit;
}
$conn->set_charset("utf8mb4");

$thread_id = 0;
if (isset($_POST['id'])) {
    $thread_id = (int)$_POST['id'];
}

$is_liked = '';
if (isset($_POST['isLiked'])) {
    $is_liked = $_POST['isLiked'];
}

if ($thread_id <= 0 || ($is_liked !== '1' && $is_liked !== '0')) {
    echo json_encode(["result" => "ERROR", "message" => "Invalid parameters"]);
    exit;
}

if ($is_liked === '1') {
    $stmt = $conn->prepare("UPDATE threads SET likes = likes + 1 WHERE thread_id = ?");
} else {
    $stmt = $conn->prepare("UPDATE threads SET likes = GREATEST(likes - 1, 0) WHERE thread_id = ?");
}

$stmt->bind_param("i", $thread_id);

if ($stmt->execute()) {
    echo json_encode(["result" => "SUCCESS", "message" => "Like updated"]);
} else {
    echo json_encode(["result" => "ERROR", "message" => $stmt->error]);
}

$stmt->close();
$conn->close();
?>
