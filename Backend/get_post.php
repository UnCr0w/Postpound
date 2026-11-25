<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    // Adjust database name if needed
    $c = new mysqli("localhost", "root", "", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

$c->set_charset("UTF8");
$sql = "SELECT * FROM posts";
$stmt = $c->prepare($sql);
$stmt->execute();
$result = $stmt->get_result();

$array = array();
if ($result->num_rows > 0) {
   while ($row = $result->fetch_assoc()) {
    //Because MYSQL reads every column of database as string we need to change em to int or bool
        $row["id"] = (int)$row["id"];
        $row["likes"] = (int)$row["likes"];
        $row["isLiked"] = (bool)$row["isLiked"];
        $array[] = $row;
    }
    echo json_encode(array("result" => "SUCCESS", "data" => $array));
} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
}
?>