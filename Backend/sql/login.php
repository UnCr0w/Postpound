<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");
try { $c = new mysqli("localhost", "user", "12345679", "postpound_db"); } catch (Exception $e) { echo json_encode(["result" => "ERROR", "message" => $e->getMessage()]); die(); }
$c->set_charset("UTF8");
$email = $_POST["email"] ?? "";
$password = hash("sha256", $_POST["password"] ?? "");
$stmt = $c->prepare("SELECT * FROM users WHERE email = ? AND password = ?");
$stmt->bind_param("ss", $email, $password);
$stmt->execute();
$result = $stmt->get_result();
if ($result->num_rows > 0) {
    $row = $result->fetch_assoc();
    if (isset($row["user_id"])) $row["user_id"] = (int)$row["user_id"];
    if (isset($row["followers"])) $row["followers"] = (int)$row["followers"];
    if (isset($row["following"])) $row["following"] = (int)$row["following"];
    $row["bio"] = $row["bio"] ?? "";
    $row["profile_picture"] = $row["profile_picture"] ?? "";
    echo json_encode(["result" => "SUCCESS", "data" => $row]);
} else {
    echo json_encode(["result" => "ERROR", "message" => "Invalid email or password"]);
}
$stmt->close(); $c->close(); ?>
