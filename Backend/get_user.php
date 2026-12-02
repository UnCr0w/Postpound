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

$account_id = (int) $_POST["user_id"] ?? -1;
$username = $_POST["username"] ?? "";

if ($account_id != -1) {
    $c->set_charset("UTF8");
    $sql = "SELECT * from users where users.user_id = ?;";

    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $user_id);
    $stmt->execute();
    $result = $stmt->get_result();

    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            //Because MYSQL reads every column of database as string we need to change em to int or bool
            $row["user_id"] = (int) $row["user_id"];
            $row["followers"] = (int) $row["followers"];
            $row["following"] = (int) $row["following"];
            $array[] = $row;
        }
        echo json_encode(array("result" => "SUCCESS", "data" => $array));
    } else {
        echo json_encode(array("result" => "ERROR", "message" => "No data found"));
    }
} else if ($account_id == -1) {
    $c->set_charset("UTF8");
    $sql = "SELECT * from users;";

    $stmt = $c->prepare($sql);
    $stmt->execute();
    $result = $stmt->get_result();

    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            //Because MYSQL reads every column of database as string we need to change em to int or bool
            $row["user_id"] = (int) $row["user_id"];
            $row["followers"] = (int) $row["followers"];
            $row["following"] = (int) $row["following"];
            $array[] = $row;
        }
        echo json_encode(array("result" => "SUCCESS", "data" => $array));
    } else {
        echo json_encode(array("result" => "ERROR", "message" => "No data found"));
    }
} else if ($username != '') {
    $username = "%" . $username ."%";
    $c->set_charset("UTF8");
    $sql = "SELECT * from users where users.username like ?;";

    $stmt = $c->prepare($sql);
    $stmt->bind_param("s", $username);
    $stmt->execute();
    $result = $stmt->get_result();

    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            //Because MYSQL reads every column of database as string we need to change em to int or bool
            $row["user_id"] = (int) $row["user_id"];
            $row["followers"] = (int) $row["followers"];
            $row["following"] = (int) $row["following"];
            $array[] = $row;
        }
        echo json_encode(array("result" => "SUCCESS", "data" => $array));
    } else {
        echo json_encode(array("result" => "ERROR", "message" => "No data found"));
    }
} else {
    echo json_encode(array("result" => "ERROR", "message" => "No data found"));
}

$stmt->close();
$c->close();

?>