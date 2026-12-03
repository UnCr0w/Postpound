-- phpMyAdmin SQL Dump
-- version 5.2.1deb3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 03, 2026 at 01:28 PM
-- Server version: 8.0.46-0ubuntu0.24.04.5
-- PHP Version: 8.3.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `postpound_db`
--
DELIMITER //
CREATE TRIGGER `trAfterCommentLikeDelete` AFTER DELETE ON `user_comment_like`
 FOR EACH ROW BEGIN
DECLARE likes INT DEFAULT 0;

    SELECT COUNT(ucl.user_id)
    INTO likes
    FROM user_comment_like ucl
    WHERE ucl.comment_id = OLD.comment_id;

    UPDATE user_post_comment
    SET user_post_comment.likes = likes
    WHERE user_post_comment.comment_id = OLD.comment_id;
END //

DELIMITER //
CREATE TRIGGER `trAfterCommentLikeInsert` AFTER INSERT ON `user_comment_like`
 FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(ucl.user_id)
    INTO likes
    FROM user_comment_like ucl
    WHERE ucl.comment_id = NEW.comment_id;

    UPDATE user_post_comment
    SET user_post_comment.likes = likes
    WHERE user_post_comment.comment_id = NEW.comment_id;
END //

DELIMITER //
CREATE TRIGGER `trAfterPostLikeDelete` AFTER DELETE ON `user_post_like`
 FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(upl.user_id)
    INTO likes
    FROM user_post_like upl
    WHERE upl.post_id = OLD.post_id;

    UPDATE posts
    SET posts.likes = likes
    WHERE posts.post_id = OLD.post_id;
END //

DELIMITER //
CREATE TRIGGER `trAfterPostLikeInsert` AFTER INSERT ON `user_post_like`
 FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(upl.user_id)
    INTO likes
    FROM user_post_like upl
    WHERE upl.post_id = NEW.post_id;

    UPDATE posts
    SET posts.likes = likes
    WHERE posts.post_id = NEW.post_id;
END //

DELIMITER //
CREATE TRIGGER `trAfterThreadLikeDelete` AFTER DELETE ON `user_thread_like`
 FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(utl.user_id)
    INTO likes
    FROM user_thread_like utl
    WHERE utl.thread_id = OLD.thread_id;

    UPDATE threads
    SET threads.likes = likes
    WHERE threads.thread_id = OLD.thread_id;
end //

DELIMITER //
CREATE TRIGGER `trAfterThreadLikeInsert` AFTER INSERT ON `user_thread_like`
 FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(utl.user_id)
    INTO likes
    FROM user_thread_like utl
    WHERE utl.thread_id = NEW.thread_id;

    UPDATE threads
    SET threads.likes = likes
    WHERE threads.thread_id = NEW.thread_id;

end //

DELIMITER //
CREATE TRIGGER `trAfterUserFollowDelete` AFTER DELETE ON `user_follow`
 FOR EACH ROW BEGIN
DECLARE likes INT DEFAULT 0;

    DECLARE followers INT DEFAULT 0;
    Declare following int DEFAULT 0; 

    SELECT COUNT(DISTINCT uf.follower_id)
    INTO followers
    FROM user_follow uf
    WHERE uf.followee_id = OLD.followee_id;
    
    SELECT COUNT(DISTINCT uf.followee_id) into following
    FROM `user_follow` uf
    where uf.follower_id = old.follower_id;

    UPDATE users
    SET users.followers = followers
    WHERE users.user_id = OLD.followee_id;
    
    update users
    set users.following = following
    where users.user_id = old.follower_id;
END //

DELIMITER //
CREATE TRIGGER `trAfterUserFollowInsert` AFTER INSERT ON `user_follow`
 FOR EACH ROW BEGIN
    DECLARE followers INT DEFAULT 0;
    Declare following int DEFAULT 0; 

    SELECT COUNT(DISTINCT uf.follower_id)
    INTO followers
    FROM user_follow uf
    WHERE uf.followee_id = NEW.followee_id;
    
        SELECT COUNT(DISTINCT uf.followee_id) into following
    FROM `user_follow` uf
    where uf.follower_id = new.follower_id;

    UPDATE users
    SET users.followers = followers
    WHERE users.user_id = NEW.followee_id;
    
    update users
    set users.following = following
    where users.user_id = new.follower_id;
END //


/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
