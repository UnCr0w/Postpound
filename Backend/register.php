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

if (isset($_POST['username'])) {
    $username = (string) $_POST['username'] ?? '';
    $email = (string) $_POST['email'] ?? '';
    $dob = (string) $_POST['dob'] ??'';
    $profile_picture = (string) $_POST['profile_picture'] ??'';
    $password = (string) hash("sha256", $_POST['password'] ?? '');

    $sql = "SELECT * from users where users.email = ?;";
    $stmt = $c-> prepare($sql);
    $stmt->bind_param ("s", $email);
    $stmt->execute();
    $result = $stmt->get_result();

    if($result->num_rows > 0){
        $info = array("result" => "ERROR", "message" => "Email has been used, choose another email");
        echo json_encode($info);
        die();
    }

    $sql = "INSERT INTO users (username, email, date_of_birth, profile_picture, password) values (?, ?, ?, ?, ?);";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("sssss", $username, $email, $dob, $profile_picture, $password);
    $stmt->execute();
    $last_id = $c->insert_id;
    $info = array(
        "result" => "SUCCESS",
        "message" => "account registered",
        "user_id" => $last_id
    );
    echo json_encode($info);
} else {
    $info = array("result" => "ERROR", "message" => "Register Failed");
    echo json_encode($info);
}

$stmt->close();
$conn->close();
?>
