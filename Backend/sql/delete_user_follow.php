<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    // Adjust database name if needed
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

if (isset($_POST['follower_id']) && isset($_POST['followee_id'])) {
    $follower_id = (int) $_POST['follower_id'];
    $followee_id = (int) $_POST['followee_id'];

    $sql = "DELETE FROM user_follow where follower_id = ? and followee_id = ?;";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("ii", $follower_id, $followee_id);
    $stmt->execute();
    $info = array(
        "result" => "SUCCESS",
        "message" => "likes updated"
    );
    echo json_encode($info);
} else {
    $info = array("result" => "ERROR", "message" => "id is required");
    echo json_encode($info);
}

$stmt->close();
$c->close();

?>
