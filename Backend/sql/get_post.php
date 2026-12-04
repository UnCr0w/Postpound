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

if (isset($_POST["account_id"])) {
    $account_id = $_POST["account_id"];

    $c->set_charset("UTF8");
    $sql = "SELECT * from posts p 
        order by 
	        case 
                when p.user_id in (
		            select uf.followee_id
		            from user_follow uf 
		            where uf.follower_id = ?
                ) then 0 
                else 1 
                end, 
            p.updated_at desc;";

    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $account_id);

} else if (isset($_POST["user_id"])) {
    $user_id = $_POST["user_id"];
    $c->set_charset("UTF8");
    $sql = "SELECT * from posts p 
        where p.user_id = ?
        order by p.updated_at desc;";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $user_id);
} else if (isset($_POST["caption"])){
    $caption = "%" . $_POST["caption"] . "%";
    $c->set_charset("UTF8");
    $sql = "SELECT * from posts p 
        where p.caption like ?";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("s", $caption);
} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
}

$stmt->execute();
$result = $stmt->get_result();

$array = array();
if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        //Because MYSQL reads every column of database as string we need to change em to int or bool
        $row["post_id"] = (int) $row["post_id"];
        $row["user_id"] = (int) $row["user_id"];
        $row["likes"] = (int) $row["likes"];
        //$row["isLiked"] = (bool) $row["isLiked"];
        $array[] = $row;
    }
    echo json_encode(array("result" => "SUCCESS", "data" => $array));
} 
else if (isset($_POST["caption"])){
    $array = array();
    echo json_encode(array("result" => "SUCCESS", "data" => $array));
} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
}

$stmt->close();
$c->close();
?>
