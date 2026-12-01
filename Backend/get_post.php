<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "root", "", "postpound_db");
} catch (Exception $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
    die();
}

$c->set_charset("UTF8");

// 1. Grab the keyword sent from Android
$query = isset($_POST['query']) ? trim($_POST['query']) : '';
$like = "%" . $query . "%";

// 2. Filter posts matching the keyword (change 'caption' if your column is named differently)
$sql = "SELECT * FROM posts WHERE caption LIKE ? ORDER BY id DESC";
$stmt = $c->prepare($sql);
$stmt->bind_param("s", $like);
$stmt->execute();
$result = $stmt->get_result();

$array = array();
if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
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