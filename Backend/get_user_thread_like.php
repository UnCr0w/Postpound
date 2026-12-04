<?php
header('Content-Type: application/json; charset=utf-8');
$conn = new mysqli("localhost", "user", "12345679", "postpound_db");
$conn->set_charset("utf8mb4");

$user_id = isset($_POST['user_id']) ? (int)$_POST['user_id'] : 0;
$stmt = $conn->prepare("SELECT thread_id FROM thread_likes WHERE user_id = ?");
$stmt->bind_param("i", $user_id);
$stmt->execute();
$result = $stmt->get_result();

$liked = [];
while ($row = $result->fetch_assoc()) {
    $liked[] = (int)$row['thread_id'];
}

echo json_encode(["result" => "SUCCESS", "data" => $liked]);
$stmt->close();
$conn->close();
?>