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

    $sql = "SELECT followee_id from user_follow where follower_id = ?";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $user_id);
    $stmt->execute();
    $result = $stmt->get_result();

    $array = [];
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            //Because MYSQL reads every column of database as string we need to change em to int or bool
            $array[] =  (int) $row["followee_id"];
        }
        echo json_encode(array("result" => "SUCCESS", "data" => $array));
    } else {
        echo json_encode(array("result" => "ERROR", "message" => "No data found"));
    }
} else {
    $info = array("result" => "ERROR", "message" => "id is required");
    echo json_encode($info);
}

$stmt->close();
$c->close();
?>
