<?php
	header("Access-Control-Allow-Origin: *");
	$c = new mysqli("localhost", "user", "12345679", "postpound_db");

	if($c->connect_errno) {
		$info = array(
            "result"  => "Error",
            "message" => $e->getMessage()
        );
		die();
	}
    if (isset($_POST['id'])) {
    $id = (int) $_POST['id'];
    $isLiked = (int) $_POST['isLiked'];
    if ($isLiked == 1) {
        $sql = "UPDATE posts SET likes = likes + 1, isLiked = 1 WHERE id = ?";
    } else {
        $sql = "UPDATE posts SET likes = likes - 1, isLiked = 0 WHERE id = ?";
    }
    $stmt = $c->prepare($sql);
    $stmt->bind_param("i", $id);
    $stmt->execute();
    $info = array(
        "result" => "SUCCESS",
        "message" => "likes updated"
    );
    echo json_encode($info);
} else {
    $info = array("result" => "ERROR", "message" => "id is required");
    echo json_encode($info);
}
$stmt->close();
$c>close();
?>
