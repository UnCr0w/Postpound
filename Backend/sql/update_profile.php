<?php
header("Content-Type: application/json; charset=utf-8");

try {
    $conn = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(["result" => "ERROR", "message" => $e->getMessage()]);
    die();
}
$conn->set_charset("utf8mb4");

$user_id = $_POST["user_id"] ?? "";
$username = trim($_POST["username"] ?? "");
$email = trim($_POST["email"] ?? "");
$profile_picture = trim($_POST["profile_picture"] ?? "");
$password = trim($_POST["password"] ?? "");

if ($user_id === "" || $username === "" || $email === "") {
    echo json_encode(["result" => "ERROR", "message" => "User ID, username, and email are required"]);
    exit;
}

$uid = (int)$user_id;

if ($password !== "") {
    $hashedPassword = hash("sha256", $password);
    $stmt = $conn->prepare("UPDATE users SET username = ?, email = ?, profile_picture = ?, password = ? WHERE user_id = ?");
    $stmt->bind_param("ssssi", $username, $email, $profile_picture, $hashedPassword, $uid);
} else {
    $stmt = $conn->prepare("UPDATE users SET username = ?, email = ?, profile_picture = ? WHERE user_id = ?");
    $stmt->bind_param("sssi", $username, $email, $profile_picture, $uid);
}

if ($stmt->execute()) {
    echo json_encode(["result" => "SUCCESS", "message" => "Profile updated"]);
} else {
    echo json_encode(["result" => "ERROR", "message" => "Database update failed"]);
}

$stmt->close();
$conn->close();
?>
