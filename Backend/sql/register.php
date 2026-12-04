<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");

    if (isset($_POST['username'])) {
        $username = (string) ($_POST['username'] ?? '');
        $email = (string) ($_POST['email'] ?? '');
        $dob = (string) ($_POST['dob'] ?? '');
        $profile_picture = (string) ($_POST['profile_picture'] ?? '');
        $password = hash("sha256", (string) ($_POST['password'] ?? ''));

        $sql = "SELECT email FROM users WHERE email = ?;";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("s", $email);
        $stmt->execute();
        $result = $stmt->get_result();
        $stmt->close();

        if ($result->num_rows > 0) {
            echo json_encode(array("result" => "ERROR", "message" => "Email has been used, choose another email"));
            $c->close();
            die();
        }

        $sql = "INSERT INTO users (username, email, date_of_birth, profile_picture, password) VALUES (?, ?, ?, ?, ?);";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("sssss", $username, $email, $dob, $profile_picture, $password);
        $stmt->execute();
        $last_id = $c->insert_id;
        $stmt->close();

        echo json_encode(array(
            "result" => "SUCCESS",
            "message" => "account registered",
            "user_id" => $last_id
        ));
    } else {
        echo json_encode(array("result" => "ERROR", "message" => "Register Failed: missing username"));
    }

    $c->close();
} catch (Throwable $e) {
    echo json_encode(array("result" => "ERROR", "message" => $e->getMessage()));
}
?>
