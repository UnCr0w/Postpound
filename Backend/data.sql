-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 27, 2026 at 03:03 AM
-- Server version: 10.4.32-MariaDB-log
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `postpund_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `chats`
--

CREATE TABLE `chats` (
  `chat_id` int(11) NOT NULL,
  `conversation_id` int(11) NOT NULL,
  `sender_id` int(11) NOT NULL,
  `message` text NOT NULL,
  `sent_at` datetime DEFAULT current_timestamp(),
  `edited_at` datetime DEFAULT NULL,
  `read_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `chats`
--

INSERT INTO `chats` (`chat_id`, `conversation_id`, `sender_id`, `message`, `sent_at`, `edited_at`, `read_at`) VALUES
(1, 1, 1, 'Hey Jane! How are you?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(2, 1, 2, 'Hey John! I am doing great. How about you?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(3, 1, 1, 'Doing well! Love your latest post.', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(4, 1, 2, 'Thank you so much! 😊', '2026-11-27 09:00:07', NULL, NULL),
(5, 2, 1, 'Hey Alex, are you working on a new project?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(6, 2, 3, 'Yes! Building something exciting.', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(7, 2, 1, 'That sounds awesome!', '2026-11-27 09:00:07', NULL, NULL),
(8, 3, 2, 'Hi Sarah! How was your trip?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(9, 3, 4, 'It was amazing! I have so many photos.', '2026-11-27 09:00:07', NULL, NULL),
(10, 4, 3, 'Hey Mike! Ready for the weekend?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(11, 4, 5, 'Absolutely! Planning a mountain trip.', '2026-11-27 09:00:07', NULL, NULL),
(12, 5, 6, 'Hey David! How is your fitness journey?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(13, 5, 7, 'Going great! Staying consistent 💪', '2026-11-27 09:00:07', NULL, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `conversations`
--

CREATE TABLE `conversations` (
  `conversation_id` int(11) NOT NULL,
  `user1_id` int(11) NOT NULL,
  `user2_id` int(11) NOT NULL,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `conversations`
--

INSERT INTO `conversations` (`conversation_id`, `user1_id`, `user2_id`, `created_at`) VALUES
(1, 1, 2, '2026-11-27 09:00:07'),
(2, 1, 3, '2026-11-27 09:00:07'),
(3, 2, 4, '2026-11-27 09:00:07'),
(4, 3, 5, '2026-11-27 09:00:07'),
(5, 6, 7, '2026-11-27 09:00:07');

-- --------------------------------------------------------

--
-- Table structure for table `hashtags`
--

CREATE TABLE `hashtags` (
  `hashtag_id` int(11) NOT NULL,
  `hashtag` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `hashtags`
--

INSERT INTO `hashtags` (`hashtag_id`, `hashtag`) VALUES
(1, 'travel'),
(2, 'photography'),
(3, 'coffee'),
(4, 'coding'),
(5, 'adventure'),
(6, 'art'),
(7, 'fitness'),
(8, 'food'),
(9, 'music'),
(10, 'nature');

-- --------------------------------------------------------

--
-- Table structure for table `images`
--

CREATE TABLE `images` (
  `image_id` int(11) NOT NULL,
  `post_id` int(11) DEFAULT NULL,
  `name` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `images`
--

INSERT INTO `images` (`image_id`, `post_id`, `name`) VALUES
(1, 1, 'sunset.jpg'),
(2, 2, 'coffee.jpg'),
(3, 3, 'workspace.jpg'),
(4, 4, 'travel.jpg'),
(5, 5, 'mountain.jpg'),
(6, 6, 'art.jpg'),
(7, 7, 'fitness.jpg'),
(8, 8, 'pizza.jpg'),
(9, 9, 'music.jpg'),
(10, 10, 'nature.jpg'),
(11, 11, 'roadtrip.jpg'),
(12, 12, 'books.jpg'),
(13, 13, 'city.jpg'),
(14, 14, 'flowers.jpg'),
(15, 15, 'motivation.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `posts`
--

CREATE TABLE `posts` (
  `post_id` int(11) NOT NULL,
  `caption` text DEFAULT NULL,
  `image_url` text DEFAULT NULL,
  `likes` int(11) DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT current_timestamp(),
  `updated_at` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `posts`
--

INSERT INTO `posts` (`post_id`, `caption`, `image_url`, `likes`, `created_at`, `updated_at`) VALUES
(1, 'Beautiful sunset at the beach 🌅', 'https://picsum.photos/id/1015/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(2, 'Coffee and chill ☕', 'https://picsum.photos/id/1060/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(3, 'Working on a new project today! 💻', 'https://picsum.photos/id/0/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(4, 'Travel makes life beautiful ✈️', 'https://picsum.photos/id/1018/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(5, 'Mountain adventures are the best 🏔️', 'https://picsum.photos/id/1016/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(6, 'A little creativity every day 🎨', 'https://picsum.photos/id/1025/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(7, 'Never skip leg day! 💪', 'https://picsum.photos/id/1059/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(8, 'Homemade pizza for dinner 🍕', 'https://picsum.photos/id/292/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(9, 'Late night music session 🎧', 'https://picsum.photos/id/145/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(10, 'Enjoying the beauty of nature 🌿', 'https://picsum.photos/id/1043/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(11, 'Weekend road trip with friends 🚗', 'https://picsum.photos/id/1071/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(12, 'Reading books and drinking tea 📚', 'https://picsum.photos/id/24/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(13, 'City lights at night 🌃', 'https://picsum.photos/id/1031/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(14, 'Fresh flowers make everything better 🌸', 'https://picsum.photos/id/152/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(15, 'Keep moving forward! 🚀', 'https://picsum.photos/id/180/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07');

-- --------------------------------------------------------

--
-- Table structure for table `post_hashtag`
--

CREATE TABLE `post_hashtag` (
  `post_id` int(11) NOT NULL,
  `hashtag_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `post_hashtag`
--

INSERT INTO `post_hashtag` (`post_id`, `hashtag_id`) VALUES
(1, 1),
(1, 2),
(1, 10),
(2, 3),
(3, 4),
(4, 1),
(4, 5),
(5, 5),
(5, 10),
(6, 6),
(7, 7),
(8, 8),
(9, 9),
(10, 2),
(10, 10),
(11, 1),
(11, 5),
(12, 3),
(13, 2),
(14, 6),
(14, 10),
(15, 4);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `username` varchar(100) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password_hash` text DEFAULT NULL,
  `bio` text DEFAULT NULL,
  `followers` int(11) NOT NULL,
  `profile_picture` text DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT current_timestamp(),
  `updated_at` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `username`, `email`, `password_hash`, `bio`, `followers`, `profile_picture`, `created_at`, `updated_at`) VALUES
(1, 'john_doe', 'john@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Photographer and traveler 📸', 6, 'https://i.pravatar.cc/300?img=11', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(2, 'jane_smith', 'jane@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Coffee lover ☕', 4, 'https://i.pravatar.cc/300?img=12', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(3, 'alex_dev', 'alex@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Full-stack developer 💻', 4, 'https://i.pravatar.cc/300?img=13', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(4, 'sarah_lee', 'sarah@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Exploring the world 🌎', 2, 'https://i.pravatar.cc/300?img=14', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(5, 'mike_travel', 'mike@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Adventure seeker 🏔️', 3, 'https://i.pravatar.cc/300?img=15', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(6, 'emma_art', 'emma@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Digital artist 🎨', 2, 'https://i.pravatar.cc/300?img=16', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(7, 'david_fit', 'david@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Fitness enthusiast 💪', 1, 'https://i.pravatar.cc/300?img=17', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(8, 'lisa_food', 'lisa@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Food is my love language 🍕', 0, 'https://i.pravatar.cc/300?img=18', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(9, 'ryan_music', 'ryan@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Music producer 🎵', 0, 'https://i.pravatar.cc/300?img=19', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(10, 'olivia_nature', 'olivia@example.com', '$2y$10$abcdefghijklmnopqrstuuABCDEFGHIJKLMNOPQRSTUVWXYZ012', 'Nature enthusiast 🌿', 0, 'https://i.pravatar.cc/300?img=20', '2026-11-27 09:00:07', '2026-11-27 09:00:07');

-- --------------------------------------------------------

--
-- Table structure for table `user_comment_like`
--

CREATE TABLE `user_comment_like` (
  `user_id` int(11) NOT NULL,
  `comment_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_comment_like`
--

INSERT INTO `user_comment_like` (`user_id`, `comment_id`) VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 5),
(1, 6),
(1, 8),
(1, 9),
(1, 10),
(1, 12),
(1, 14),
(2, 2),
(2, 4),
(2, 6),
(2, 7),
(2, 9),
(2, 11),
(2, 13),
(2, 15),
(3, 1),
(3, 4),
(3, 7),
(3, 10),
(3, 14),
(4, 1),
(4, 5),
(4, 11),
(4, 15),
(5, 3),
(5, 8),
(5, 12),
(6, 13);

--
-- Triggers `user_comment_like`
--
DELIMITER $$
CREATE TRIGGER `trAfterCommentLikeDelete` AFTER DELETE ON `user_comment_like` FOR EACH ROW BEGIN
DECLARE likes INT DEFAULT 0;

    SELECT COUNT(ucl.user_id)
    INTO likes
    FROM user_comment_like ucl
    WHERE ucl.comment_id = OLD.comment_id;

    UPDATE user_post_comment
    SET user_post_comment.likes = likes
    WHERE user_post_comment.comment_id = OLD.comment_id;
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `trAfterCommentLikeInsert` AFTER INSERT ON `user_comment_like` FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(ucl.user_id)
    INTO likes
    FROM user_comment_like ucl
    WHERE ucl.comment_id = NEW.comment_id;

    UPDATE user_post_comment
    SET user_post_comment.likes = likes
    WHERE user_post_comment.comment_id = NEW.comment_id;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `user_follow`
--

CREATE TABLE `user_follow` (
  `user_follow_id` int(11) NOT NULL,
  `follower_id` int(11) DEFAULT 0,
  `followee_id` int(11) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_follow`
--

INSERT INTO `user_follow` (`user_follow_id`, `follower_id`, `followee_id`) VALUES
(1, 1, 2),
(2, 1, 3),
(3, 1, 4),
(4, 2, 1),
(5, 2, 3),
(6, 3, 1),
(7, 3, 5),
(8, 4, 1),
(9, 4, 2),
(10, 5, 1),
(11, 5, 4),
(12, 6, 1),
(13, 6, 2),
(14, 7, 3),
(15, 7, 5),
(16, 8, 2),
(17, 8, 6),
(18, 9, 3),
(19, 9, 7),
(20, 10, 1),
(21, 10, 5),
(22, 10, 6);

--
-- Triggers `user_follow`
--
DELIMITER $$
CREATE TRIGGER `trAfterUserFollowDelete` AFTER DELETE ON `user_follow` FOR EACH ROW BEGIN
DECLARE likes INT DEFAULT 0;

    DECLARE followers INT DEFAULT 0;

    SELECT COUNT(uf.follower_id)
    INTO followers
    FROM user_follow uf
    WHERE uf.followee_id = OLD.followee_id;

    UPDATE users
    SET users.followers = followers
    WHERE users.user_id = OLD.followee_id;
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `trAfterUserFollowInsert` AFTER INSERT ON `user_follow` FOR EACH ROW BEGIN
    DECLARE followers INT DEFAULT 0;

    SELECT COUNT(uf.follower_id)
    INTO followers
    FROM user_follow uf
    WHERE uf.followee_id = NEW.followee_id;

    UPDATE users
    SET users.followers = followers
    WHERE users.user_id = NEW.followee_id;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `user_post`
--

CREATE TABLE `user_post` (
  `user_id` int(11) NOT NULL,
  `post_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_post`
--

INSERT INTO `user_post` (`user_id`, `post_id`) VALUES
(1, 1),
(1, 11),
(2, 2),
(2, 12),
(3, 3),
(3, 15),
(4, 4),
(4, 13),
(5, 5),
(5, 11),
(6, 6),
(6, 14),
(7, 7),
(8, 8),
(9, 9),
(10, 10);

-- --------------------------------------------------------

--
-- Table structure for table `user_post_comment`
--

CREATE TABLE `user_post_comment` (
  `comment_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `post_id` int(11) NOT NULL,
  `content` text NOT NULL,
  `likes` int(11) NOT NULL,
  `created_at` datetime NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_post_comment`
--

INSERT INTO `user_post_comment` (`comment_id`, `user_id`, `post_id`, `content`, `likes`, `created_at`, `updated_at`) VALUES
(1, 2, 1, 'Amazing view! 😍', 3, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(2, 3, 1, 'I want to visit this place!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(3, 4, 1, 'Beautiful colors 🌅', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(4, 1, 2, 'Best way to start the day ☕', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(5, 3, 2, 'Coffee is life!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(6, 5, 3, 'Keep up the great work!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(7, 1, 4, 'Where was this taken?', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(8, 2, 4, 'Looks incredible!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(9, 4, 5, 'I love mountain hiking!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(10, 6, 6, 'Your creativity is inspiring!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(11, 1, 7, 'Great progress!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(12, 3, 8, 'That pizza looks delicious!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(13, 8, 9, 'Love this vibe 🎵', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(14, 2, 10, 'Nature is amazing!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07'),
(15, 5, 11, 'Road trips are the best!', 2, '2026-11-27 09:00:07', '2026-11-27 02:00:07');

-- --------------------------------------------------------

--
-- Table structure for table `user_post_like`
--

CREATE TABLE `user_post_like` (
  `user_id` int(11) NOT NULL,
  `post_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_post_like`
--

INSERT INTO `user_post_like` (`user_id`, `post_id`) VALUES
(1, 2),
(1, 3),
(1, 4),
(1, 5),
(1, 7),
(1, 8),
(1, 10),
(1, 12),
(1, 15),
(2, 1),
(2, 3),
(2, 4),
(2, 6),
(2, 8),
(2, 9),
(2, 11),
(2, 13),
(2, 15),
(3, 1),
(3, 2),
(3, 7),
(3, 9),
(3, 11),
(3, 14),
(4, 1),
(4, 5),
(4, 6),
(4, 10),
(4, 11),
(4, 15),
(5, 1),
(5, 3),
(5, 4),
(5, 7),
(5, 10),
(5, 13),
(6, 8),
(6, 10),
(6, 14),
(7, 5),
(7, 9),
(8, 2),
(8, 12),
(9, 8),
(10, 4),
(10, 6);

--
-- Triggers `user_post_like`
--
DELIMITER $$
CREATE TRIGGER `trAfterPostLikeDelete` AFTER DELETE ON `user_post_like` FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(upl.user_id)
    INTO likes
    FROM user_post_like upl
    WHERE upl.post_id = OLD.post_id;

    UPDATE posts
    SET posts.likes = likes
    WHERE posts.post_id = OLD.post_id;
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `trAfterPostLikeInsert` AFTER INSERT ON `user_post_like` FOR EACH ROW BEGIN
    DECLARE likes INT DEFAULT 0;

    SELECT COUNT(upl.user_id)
    INTO likes
    FROM user_post_like upl
    WHERE upl.post_id = NEW.post_id;

    UPDATE posts
    SET posts.likes = likes
    WHERE posts.post_id = NEW.post_id;
END
$$
DELIMITER ;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `chats`
--
ALTER TABLE `chats`
  ADD PRIMARY KEY (`chat_id`),
  ADD KEY `conversation_id` (`conversation_id`),
  ADD KEY `sender_id` (`sender_id`);

--
-- Indexes for table `conversations`
--
ALTER TABLE `conversations`
  ADD PRIMARY KEY (`conversation_id`),
  ADD KEY `user1_id` (`user1_id`),
  ADD KEY `user2_id` (`user2_id`);

--
-- Indexes for table `hashtags`
--
ALTER TABLE `hashtags`
  ADD PRIMARY KEY (`hashtag_id`);

--
-- Indexes for table `images`
--
ALTER TABLE `images`
  ADD PRIMARY KEY (`image_id`),
  ADD KEY `post_id` (`post_id`);

--
-- Indexes for table `posts`
--
ALTER TABLE `posts`
  ADD PRIMARY KEY (`post_id`);

--
-- Indexes for table `post_hashtag`
--
ALTER TABLE `post_hashtag`
  ADD PRIMARY KEY (`post_id`,`hashtag_id`),
  ADD KEY `hashtag_id` (`hashtag_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `user_comment_like`
--
ALTER TABLE `user_comment_like`
  ADD PRIMARY KEY (`user_id`,`comment_id`),
  ADD KEY `comment_id` (`comment_id`);

--
-- Indexes for table `user_follow`
--
ALTER TABLE `user_follow`
  ADD PRIMARY KEY (`user_follow_id`),
  ADD KEY `follower` (`follower_id`),
  ADD KEY `followee` (`followee_id`);

--
-- Indexes for table `user_post`
--
ALTER TABLE `user_post`
  ADD PRIMARY KEY (`user_id`,`post_id`),
  ADD KEY `post_id` (`post_id`);

--
-- Indexes for table `user_post_comment`
--
ALTER TABLE `user_post_comment`
  ADD PRIMARY KEY (`comment_id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `post_id` (`post_id`);

--
-- Indexes for table `user_post_like`
--
ALTER TABLE `user_post_like`
  ADD PRIMARY KEY (`user_id`,`post_id`),
  ADD KEY `post_id` (`post_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `chats`
--
ALTER TABLE `chats`
  MODIFY `chat_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;

--
-- AUTO_INCREMENT for table `conversations`
--
ALTER TABLE `conversations`
  MODIFY `conversation_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `images`
--
ALTER TABLE `images`
  MODIFY `image_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `posts`
--
ALTER TABLE `posts`
  MODIFY `post_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `user_follow`
--
ALTER TABLE `user_follow`
  MODIFY `user_follow_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT for table `user_post_comment`
--
ALTER TABLE `user_post_comment`
  MODIFY `comment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `chats`
--
ALTER TABLE `chats`
  ADD CONSTRAINT `chats_ibfk_1` FOREIGN KEY (`conversation_id`) REFERENCES `conversations` (`conversation_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `chats_ibfk_2` FOREIGN KEY (`sender_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE;

--
-- Constraints for table `conversations`
--
ALTER TABLE `conversations`
  ADD CONSTRAINT `conversations_ibfk_1` FOREIGN KEY (`user1_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `conversations_ibfk_2` FOREIGN KEY (`user2_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `images`
--
ALTER TABLE `images`
  ADD CONSTRAINT `images_ibfk_1` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `post_hashtag`
--
ALTER TABLE `post_hashtag`
  ADD CONSTRAINT `post_hashtag_ibfk_1` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `post_hashtag_ibfk_2` FOREIGN KEY (`hashtag_id`) REFERENCES `hashtags` (`hashtag_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_comment_like`
--
ALTER TABLE `user_comment_like`
  ADD CONSTRAINT `user_comment_like_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `user_comment_like_ibfk_2` FOREIGN KEY (`comment_id`) REFERENCES `user_post_comment` (`comment_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_follow`
--
ALTER TABLE `user_follow`
  ADD CONSTRAINT `user_follow_ibfk_1` FOREIGN KEY (`follower_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `user_follow_ibfk_2` FOREIGN KEY (`followee_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_post`
--
ALTER TABLE `user_post`
  ADD CONSTRAINT `user_post_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `user_post_ibfk_2` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_post_comment`
--
ALTER TABLE `user_post_comment`
  ADD CONSTRAINT `user_post_comment_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `user_post_comment_ibfk_2` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `user_post_like`
--
ALTER TABLE `user_post_like`
  ADD CONSTRAINT `user_post_like_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `user_post_like_ibfk_2` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
