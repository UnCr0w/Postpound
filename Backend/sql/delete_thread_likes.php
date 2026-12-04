<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

if (isset($_POST['user_id']) && isset($_POST['thread_id'])) {
    $user_id = (int) $_POST['user_id'];
    $thread_id = (int) $_POST['thread_id'];

    $sql = "DELETE FROM user_thread_like WHERE user_id = ? AND thread_id = ?;";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("ii", $user_id, $thread_id);
    $stmt->execute();

    if ($stmt->affected_rows > 0) {
        $update = $c->prepare("UPDATE threads SET likes = GREATEST(likes - 1, 0) WHERE thread_id = ?;");
        $update->bind_param("i", $thread_id);
        $update->execute();
        $update->close();
    }

    $stmt->close();
    $info = array(
        "result" => "SUCCESS",
        "message" => "likes updated"
    );
    echo json_encode($info);
} else {
    $info = array("result" => "ERROR", "message" => "id is required");
    echo json_encode($info);
}
$c->close();
?>
