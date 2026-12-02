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

if (isset($_POST['user_id'])) {
    $user_id = (int) $_POST['user_id'];
    $post_id = (int) $_POST['post_id'];
    //$isLiked = (int) $_POST['isLiked'];
    if ($isLiked == 1) {
        $sql = "UPDATE posts SET likes = likes + 1, isLiked = 1 WHERE id = ?";
    } else {
        $sql = "UPDATE posts SET likes = likes - 1, isLiked = 0 WHERE id = ?";
    }
    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $id);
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
?>