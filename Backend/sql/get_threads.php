<?php
header('Content-Type: application/json; charset=utf-8');

$conn = new mysqli("localhost", "user", "12345679", "postpound_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Database connection failed"]);
    exit;
}
$conn->set_charset("utf8mb4");

$sql = "SELECT
            t.thread_id,
            t.user_id,
            t.parent_thread_id,
            t.content,
            t.created_at,
            u.username,
            u.profile_picture,
            (SELECT COUNT(*) FROM user_thread_like utl WHERE utl.thread_id = t.thread_id) AS like_count,
            (SELECT COUNT(*) FROM threads r WHERE r.parent_thread_id = t.thread_id) AS reply_count
        FROM threads t
        JOIN users u ON t.user_id = u.user_id
        ORDER BY IFNULL(t.parent_thread_id, t.thread_id) DESC,
        t.parent_thread_id IS NOT NULL ASC,
        t.created_at ASC";

$result = $conn->query($sql);

if ($result) {
    $data = [];
    while ($row = $result->fetch_assoc()) {
        $parent_id = null;
        if ($row["parent_thread_id"] !== null) {
            $parent_id = (int)$row["parent_thread_id"];
        }

        $data[] = [
            "thread_id" => (int)$row["thread_id"],
            "user_id" => (int)$row["user_id"],
            "parent_thread_id" => $parent_id,
            "content" => $row["content"],
            "created_at" => $row["created_at"],
            "username" => $row["username"],
            "profile_picture" => $row["profile_picture"],
            "like_count" => (int)$row["like_count"],
            "reply_count" => (int)$row["reply_count"]
        ];
    }
    echo json_encode(["result" => "SUCCESS", "data" => $data]);
} else {
    echo json_encode(["result" => "ERROR", "message" => $conn->error]);
}

$conn->close();
?>

