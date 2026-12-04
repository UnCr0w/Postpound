<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("localhost", "user", "12345679", "postpound_db");
    $c->set_charset("utf8mb4");

    $user_id = isset($_POST['user_id']) ? intval($_POST['user_id']) : 0;
    $query   = isset($_POST['query']) ? trim($_POST['query']) : '';

    if ($query === '') {
        echo json_encode(["result" => "SUCCESS", "data" => []]);
        exit;
    }

    $searchTerm = "%" . $query . "%";
    $sql = "SELECT * FROM users WHERE username LIKE ? AND user_id != ? LIMIT 20";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("si", $searchTerm, $user_id);
    $stmt->execute();
    $result = $stmt->get_result();

    $data = [];
    while ($row = $result->fetch_assoc()) {
        $avatar = $row['avatar']
            ?? $row['profile_picture']
            ?? $row['profile_pic']
            ?? $row['photo']
            ?? null;

        $data[] = [
            "user_id"  => intval($row['user_id']),
            "username" => $row['username'],
            "avatar"   => $avatar
        ];
    }

    echo json_encode(["result" => "SUCCESS", "data" => $data]);
} catch (Throwable $e) {
    echo json_encode(["result" => "ERROR", "message" => $e->getMessage()]);
}
?>
