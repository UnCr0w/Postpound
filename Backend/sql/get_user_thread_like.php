<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

if (isset($_POST['user_id'])) {
    $user_id = (int) $_POST['user_id'];

    $sql = "SELECT thread_id FROM user_thread_like WHERE user_id = ?;";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $user_id);
    $stmt->execute();
    $result = $stmt->get_result();

    $data = array();
    while ($row = $result->fetch_assoc()) {
        $data[] = (int) $row['thread_id'];
    }

    $stmt->close();
    $info = array(
        "result" => "SUCCESS",
        "data" => $data
    );
    echo json_encode($info);
} else {
    $info = array("result" => "ERROR", "message" => "user_id is required");
    echo json_encode($info);
}
$c->close();
?>
