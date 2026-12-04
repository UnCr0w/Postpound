<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

$c->set_charset("UTF8");

$user_id = (int)$_POST["user_id"];
$caption = trim($_POST["caption"]);
$location = trim($_POST["location"]);
$image_url = trim($_POST["image_url"]);
$location  = trim($_POST['location']);

if ($user_id <= 0 || ($caption === "" && $image_url === "")) {
    echo json_encode(array("result" => "ERROR", "message" => "Missing user_id, caption, or image_url"));
    die();
}

$sql = "INSERT INTO posts (user_id, caption, location, image_url, likes) VALUES (?, ?, ?, ?, 0)";
$stmt = $c->prepare($sql);
$stmt->bind_param("isss", $user_id, $caption, $location, $image_url);

if ($stmt->execute()) {
    echo json_encode(array(
        "result" => "SUCCESS",
        "post_id" => $c->insert_id,
        "message" => "Post created"
    ));
} else {
    echo json_encode(array("result" => "ERROR", "message" => $stmt->error));
}
?>
