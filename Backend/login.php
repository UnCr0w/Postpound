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

if (isset($_POST["email"]) && isset($_POST["password"]) ) {
    $email = $_POST["email"];
    $password = $_POST["password"];

    $c->set_charset("UTF8");
    $sql = "SELECT * from users where users.email = ? and users.password = SHA2(?, 256)";

    $stmt = $c->prepare($sql);
    $stmt->bind_param("ss", $email, $password);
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
?>