-- phpMyAdmin SQL Dump
-- version 5.2.1deb3
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 04, 2026 at 02:50 AM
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
CREATE DATABASE IF NOT EXISTS `postpound_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `postpound_db`;

-- --------------------------------------------------------

--
-- Table structure for table `chats`
--

DROP TABLE IF EXISTS `chats`;
CREATE TABLE `chats` (
  `chat_id` int NOT NULL,
  `sender_id` int NOT NULL,
  `receiver_id` int NOT NULL,
  `message` text COLLATE utf8mb4_general_ci NOT NULL,
  `sent_at` datetime DEFAULT CURRENT_TIMESTAMP,
  `edited_at` datetime DEFAULT NULL,
  `read_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `chats`
--

INSERT INTO `chats` (`chat_id`, `sender_id`, `receiver_id`, `message`, `sent_at`, `edited_at`, `read_at`) VALUES
(1, 1, 2, 'Hey Jane! How are you?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(2, 2, 1, 'Hey John! I am doing great. How about you?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(3, 1, 2, 'Doing well! Love your latest post.', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(4, 2, 1, 'Thank you so much! 😊', '2026-11-27 09:00:07', NULL, '2026-12-03 13:15:55'),
(5, 1, 3, 'Hey Alex, are you working on a new project?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(6, 3, 1, 'Yes! Building something exciting.', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(7, 1, 3, 'That sounds awesome!', '2026-11-27 09:00:07', NULL, NULL),
(8, 2, 4, 'Hi Sarah! How was your trip?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(9, 4, 2, 'It was amazing! I have so many photos.', '2026-11-27 09:00:07', NULL, NULL),
(10, 3, 5, 'Hey Mike! Ready for the weekend?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(11, 5, 3, 'Absolutely! Planning a mountain trip.', '2026-11-27 09:00:07', NULL, NULL),
(12, 6, 7, 'Hey David! How is your fitness journey?', '2026-11-27 09:00:07', NULL, '2026-11-27 09:00:07'),
(13, 7, 6, 'Going great! Staying consistent 💪', '2026-11-27 09:00:07', NULL, NULL),
(14, 1, 3, 'Test', '2026-12-03 13:15:49', NULL, NULL),
(15, 1, 2, 'Hello', '2026-12-03 13:16:00', NULL, NULL),
(16, 1, 4, 'Hello', '2026-12-03 14:10:43', NULL, NULL),
(17, 29, 11, 'Test', '2026-12-03 14:30:18', NULL, '2026-12-03 15:22:16'),
(18, 29, 30, 'Well hello there', '2026-12-03 14:47:16', NULL, NULL),
(19, 31, 29, 'Helloooooo', '2026-12-03 14:50:34', NULL, '2026-12-03 14:56:30'),
(20, 31, 11, 'See if the ping works', '2026-12-03 14:50:46', NULL, '2026-12-03 16:42:24'),
(21, 11, 29, 'Test 2.0', '2026-12-03 15:22:23', NULL, NULL),
(22, 32, 11, 'Hii', '2026-12-03 17:55:14', NULL, NULL),
(23, 32, 11, 'Im ignored', '2026-12-04 02:39:52', NULL, NULL),
(24, 33, 28, 'Hii', '2026-12-04 02:46:27', NULL, NULL),
(25, 33, 28, 'Hiiiii', '2026-12-04 02:47:24', NULL, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `hashtags`
--

DROP TABLE IF EXISTS `hashtags`;
CREATE TABLE `hashtags` (
  `hashtag_id` int NOT NULL,
  `hashtag` varchar(50) COLLATE utf8mb4_general_ci NOT NULL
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

DROP TABLE IF EXISTS `images`;
CREATE TABLE `images` (
  `image_id` int NOT NULL,
  `post_id` int DEFAULT NULL,
  `name` text COLLATE utf8mb4_general_ci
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

DROP TABLE IF EXISTS `posts`;
CREATE TABLE `posts` (
  `post_id` int NOT NULL,
  `user_id` int NOT NULL,
  `caption` text COLLATE utf8mb4_general_ci,
  `location` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `image_url` text COLLATE utf8mb4_general_ci,
  `likes` int DEFAULT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `posts`
--

INSERT INTO `posts` (`post_id`, `user_id`, `caption`, `location`, `image_url`, `likes`, `created_at`, `updated_at`) VALUES
(1, 1, 'Beautiful sunset at the beach 🌅', 'Bali, Indonesia', 'https://picsum.photos/id/1015/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(2, 2, 'Coffee and chill ☕', 'Jakarta, Indonesia', 'https://picsum.photos/id/1060/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(3, 3, 'Working on a new project today! 💻', 'Bandung, Indonesia', 'https://picsum.photos/id/0/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(4, 4, 'Travel makes life beautiful ✈️', 'Kyoto, Japan', 'https://picsum.photos/id/1018/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(5, 5, 'Mountain adventures are the best 🏔️', 'Mount Bromo, Indonesia', 'https://picsum.photos/id/1016/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(6, 6, 'A little creativity every day 🎨', 'Yogyakarta, Indonesia', 'https://picsum.photos/id/1025/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(7, 7, 'Never skip leg day! 💪', 'Surabaya, Indonesia', 'https://picsum.photos/id/1059/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(8, 8, 'Homemade pizza for dinner 🍕', 'Rome, Italy', 'https://picsum.photos/id/292/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(9, 9, 'Late night music session 🎧', 'London, United Kingdom', 'https://picsum.photos/id/145/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(10, 10, 'Enjoying the beauty of nature 🌿', 'Ubud, Bali, Indonesia', 'https://picsum.photos/id/1043/800/600', 4, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(11, 1, 'Weekend road trip with friends 🚗', 'Malang, Indonesia', 'https://picsum.photos/id/1071/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(12, 2, 'Reading books and drinking tea 📚', 'Seoul, South Korea', 'https://picsum.photos/id/24/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(13, 4, 'City lights at night 🌃', 'Tokyo, Japan', 'https://picsum.photos/id/1031/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(14, 6, 'Fresh flowers make everything better 🌸', 'Amsterdam, Netherlands', 'https://picsum.photos/id/152/800/600', 2, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(15, 3, 'Keep moving forward! 🚀', NULL, 'https://picsum.photos/id/180/800/600', 3, '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(16, 1, 'Testing new post!', 'Surabaya, Indonesia', 'https://picsum.photos/id/1025/800/600', 1, '2026-12-02 06:48:09', '2026-12-02 06:48:09'),
(17, 27, 'Gracious Creature around the world!', '', 'http://picsum.photos/id/1024/800/600', 0, '2026-12-02 07:28:09', '2026-12-02 07:28:09'),
(18, 27, 'Beautiful Skies', '', 'https://picsum.photos/id/1022/800/600', 0, '2026-12-02 08:07:22', '2026-12-02 08:07:22'),
(19, 27, 'Putting Dog Up for adoption!', 'Paris, France', 'https://picsum.photos/id/237/800/600', 0, '2026-12-02 08:10:52', '2026-12-02 08:10:52'),
(20, 27, 'Aye Nice View', '', 'https://picsum.photos/id/29/800/600', 2, '2026-12-02 08:44:26', '2026-12-02 08:44:26'),
(21, 28, 'Me When :)', 'Colombia', 'https://picsum.photos/id/1005/800/600', 2, '2026-12-02 08:55:40', '2026-12-02 08:55:40'),
(22, 31, 'Test miss', '', 'https://i.pinimg.com/736x/37/68/00/37680066a94f2cc28f5b1c15bebeca63.jpg', 0, '2026-12-03 14:52:59', '2026-12-03 14:52:59'),
(25, 33, 'Have a drink', 'London', 'https://picsum.photos/id/1060/800/600', 1, '2026-12-04 02:46:54', '2026-12-04 02:46:54');

-- --------------------------------------------------------

--
-- Table structure for table `post_hashtag`
--

DROP TABLE IF EXISTS `post_hashtag`;
CREATE TABLE `post_hashtag` (
  `post_id` int NOT NULL,
  `hashtag_id` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `post_hashtag`
--

INSERT INTO `post_hashtag` (`post_id`, `hashtag_id`) VALUES
(1, 1),
(4, 1),
(11, 1),
(1, 2),
(10, 2),
(13, 2),
(2, 3),
(12, 3),
(3, 4),
(15, 4),
(4, 5),
(5, 5),
(11, 5),
(6, 6),
(14, 6),
(7, 7),
(8, 8),
(9, 9),
(1, 10),
(5, 10),
(10, 10),
(14, 10);

-- --------------------------------------------------------

--
-- Table structure for table `threads`
--

DROP TABLE IF EXISTS `threads`;
CREATE TABLE `threads` (
  `thread_id` int NOT NULL,
  `user_id` int NOT NULL,
  `parent_thread_id` int DEFAULT NULL,
  `content` text COLLATE utf8mb4_unicode_ci NOT NULL,
  `likes` int NOT NULL DEFAULT '0',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `threads`
--

INSERT INTO `threads` (`thread_id`, `user_id`, `parent_thread_id`, `content`, `likes`, `created_at`, `updated_at`) VALUES
(1, 1, NULL, 'Yo Anyone Wanna Have a dinner near my house?', 0, '2026-12-03 12:38:46', '2026-12-03 13:32:32'),
(2, 2, 1, 'Yesss, i could bring my kids when and where is the party?', 0, '2026-12-03 12:38:46', '2026-12-03 13:32:38'),
(3, 3, NULL, 'OMG, The newest Show Pixel Monsters Is SO PEAK!', 0, '2026-12-03 12:38:46', '2026-12-03 13:32:42'),
(4, 4, NULL, 'Pixel Monsters is kinda mid.....', 0, '2026-12-03 12:38:46', '2026-12-03 13:32:44'),
(5, 27, NULL, 'The situation in Finland is very crazy', 0, '2026-12-03 15:01:56', '2026-12-03 15:01:56'),
(6, 28, 4, 'Sarah lee more like Sarah Lyinggg XD', 0, '2026-12-03 16:14:22', '2026-12-03 16:14:22'),
(7, 28, 3, 'Facts Kingg', 0, '2026-12-03 16:14:46', '2026-12-03 16:14:46'),
(8, 32, NULL, 'Apa kabar?', 0, '2026-12-03 17:55:02', '2026-12-03 17:55:02'),
(9, 33, NULL, 'Helloo', 0, '2026-12-04 02:47:14', '2026-12-04 02:47:14');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `user_id` int NOT NULL,
  `username` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `email` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `date_of_birth` date DEFAULT NULL,
  `password` text COLLATE utf8mb4_general_ci,
  `bio` text COLLATE utf8mb4_general_ci,
  `followers` int NOT NULL DEFAULT '0',
  `following` int NOT NULL DEFAULT '0',
  `profile_picture` text COLLATE utf8mb4_general_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `username`, `email`, `date_of_birth`, `password`, `bio`, `followers`, `following`, `profile_picture`, `created_at`, `updated_at`) VALUES
(1, 'john_doe', 'john@example.com', '1995-04-12', '8d969eef6ecad3c29a3a629280e686cf0c3f5d5a86aff3ca12020c923adc6c92', 'Photographer and traveler 📸', 7, 3, 'https://i.pravatar.cc/300?img=11', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(2, 'jane_smith', 'jane@example.com', '1998-08-23', 'b3b4d0e5e7bfbfa63b26f064da9113904613b4ac71bb3ec74d25bcbdc8ae652a', 'Coffee lover ☕', 4, 2, 'https://i.pravatar.cc/300?img=12', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(3, 'alex_dev', 'alex@example.com', '1996-02-15', 'd55deb0fe15b2a2ca808018a499331b6c0d5cc93e3e5f456738f9accb54ecd04', 'Full-stack developer 💻', 4, 2, 'https://i.pravatar.cc/300?img=13', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(4, 'sarah_lee', 'sarah@example.com', '1997-11-05', '3a50cb6405891ad6808f7b102a6c33679ad02c0cb8eb6382235db77f806de4dc', 'Exploring the world 🌎', 2, 2, 'https://i.pravatar.cc/300?img=14', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(5, 'mike_travel', 'mike@example.com', '1994-06-19', '41479461288e815bbd930a0c59e0c29142fc5250e202a031f21e2ad2b3a52c81', 'Adventure seeker 🏔️', 3, 2, 'https://i.pravatar.cc/300?img=15', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(6, 'emma_art', 'emma@example.com', '1999-03-27', '38090d74af3d243091af7fc8b533c3bb9d821637caaff66ce938913f8c5f4d79', 'Digital artist 🎨', 2, 2, 'https://i.pravatar.cc/300?img=16', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(7, 'david_fit', 'david@example.com', '1993-09-14', '90ef5f968bb91c69eef628107466439fe348b7c9f5c2ea0c7a083d90d95200de', 'Fitness enthusiast 💪', 1, 2, 'https://i.pravatar.cc/300?img=17', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(8, 'lisa_food', 'lisa@example.com', '2000-01-08', 'e3c11959f40a72e23fbfed83d864d5d2587e4e2ab9041257fe86ac5daa313dfd', 'Food is my love language 🍕', 0, 2, 'https://i.pravatar.cc/300?img=18', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(9, 'ryan_music', 'ryan@example.com', '1995-12-21', 'b99885d56f818616ccdf5090a2bd843cb4cbd60132bb37bfbe72912ccfd81acb', 'Music producer 🎵', 0, 2, 'https://i.pravatar.cc/300?img=19', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(10, 'olivia_nature', 'olivia@example.com', '1998-07-30', 'fd1ec6bd5ed445c70f66fd76a1ca67b81fade50e55114cdb9da7a77d041e6d6e', 'Nature enthusiast 🌿', 0, 3, 'https://i.pravatar.cc/300?img=20', '2026-11-27 09:00:07', '2026-11-27 09:00:07'),
(11, 'may', 'may@gmail.com', '2005-05-05', 'ee4d988c65de860fabbfbcd27f73d50bbebe3fba37fe419284f4811389c30bdc', NULL, 0, 1, 'https', '2026-12-02 02:08:01', '2026-12-02 02:08:01'),
(27, 'finn', 'ady@gmail.com', '2013-05-06', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', NULL, 0, 0, 'lol', '2026-12-02 03:18:46', '2026-12-02 03:18:46'),
(28, 'Jun', 'TriMegistus@gmail.com', '2009-08-07', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', NULL, 1, 0, 'https://picsum.photos/id/91/200/200', '2026-12-02 08:52:19', '2026-12-02 08:52:19'),
(29, 'test', 'test@test', '2026-12-01', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', NULL, 0, 0, 'http', '2026-12-02 13:12:53', '2026-12-02 13:12:53'),
(30, 'lim', 'lim@gmail.com', '2023-12-03', '1e0afa83c8f066fd3f94ed5a3de611a5e2a00cffa764f92de70f4f8d9ef270e6', NULL, 0, 0, 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSdWXwH8SpaLvDUMeFigkKZbGfsSS7R_-AMbgC-tmOkVQ&s=10\n', '2026-12-03 12:44:35', '2026-12-03 12:44:35'),
(31, 'second', 'second@test', '2018-12-05', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', NULL, 0, 0, 'https://pin.it/3qE79ibqA', '2026-12-03 14:50:08', '2026-12-03 14:50:08'),
(32, 'rud', 'rud@gmail.com', '1986-12-04', 'ca2c7a664f9deccdc40ff848c2902a318e95a394debc4835bc0020121dbe7fa4', NULL, 0, 0, '', '2026-12-03 17:53:30', '2026-12-03 17:53:30'),
(33, 'cal', 'cal@gmail.com', '2011-12-04', 'f28c5d59eb1307e88ffc2943867931a33eaa9dbd2e246e40e60c1c12139bd960', NULL, 0, 1, 'https://i.pravatar.cc/300?img=12', '2026-12-04 02:46:07', '2026-12-04 02:46:07');

-- --------------------------------------------------------

--
-- Table structure for table `user_comment_like`
--

DROP TABLE IF EXISTS `user_comment_like`;
CREATE TABLE `user_comment_like` (
  `user_id` int NOT NULL,
  `comment_id` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_comment_like`
--

INSERT INTO `user_comment_like` (`user_id`, `comment_id`) VALUES
(1, 1),
(3, 1),
(4, 1),
(1, 2),
(2, 2),
(1, 3),
(5, 3),
(2, 4),
(3, 4),
(1, 5),
(4, 5),
(1, 6),
(2, 6),
(2, 7),
(3, 7),
(1, 8),
(5, 8),
(1, 9),
(2, 9),
(1, 10),
(3, 10),
(2, 11),
(4, 11),
(1, 12),
(5, 12),
(2, 13),
(6, 13),
(1, 14),
(3, 14),
(2, 15),
(4, 15);

-- --------------------------------------------------------

--
-- Table structure for table `user_follow`
--

DROP TABLE IF EXISTS `user_follow`;
CREATE TABLE `user_follow` (
  `user_follow_id` int NOT NULL,
  `follower_id` int DEFAULT '0',
  `followee_id` int DEFAULT '0'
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
(22, 10, 6),
(28, 11, 1),
(31, 33, 28);

-- --------------------------------------------------------

--
-- Table structure for table `user_post_comment`
--

DROP TABLE IF EXISTS `user_post_comment`;
CREATE TABLE `user_post_comment` (
  `comment_id` int NOT NULL,
  `user_id` int NOT NULL,
  `post_id` int NOT NULL,
  `content` text COLLATE utf8mb4_general_ci NOT NULL,
  `likes` int NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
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

DROP TABLE IF EXISTS `user_post_like`;
CREATE TABLE `user_post_like` (
  `user_id` int NOT NULL,
  `post_id` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user_post_like`
--

INSERT INTO `user_post_like` (`user_id`, `post_id`) VALUES
(2, 1),
(3, 1),
(4, 1),
(5, 1),
(1, 2),
(3, 2),
(8, 2),
(1, 3),
(2, 3),
(5, 3),
(1, 4),
(2, 4),
(5, 4),
(10, 4),
(1, 5),
(4, 5),
(7, 5),
(2, 6),
(4, 6),
(10, 6),
(1, 7),
(3, 7),
(5, 7),
(1, 8),
(2, 8),
(6, 8),
(9, 8),
(2, 9),
(3, 9),
(7, 9),
(1, 10),
(4, 10),
(5, 10),
(6, 10),
(2, 11),
(3, 11),
(4, 11),
(1, 12),
(8, 12),
(2, 13),
(5, 13),
(3, 14),
(6, 14),
(1, 15),
(2, 15),
(4, 15),
(11, 16),
(11, 20),
(27, 20),
(11, 21),
(33, 21),
(33, 25);

-- --------------------------------------------------------

--
-- Table structure for table `user_thread_like`
--

DROP TABLE IF EXISTS `user_thread_like`;
CREATE TABLE `user_thread_like` (
  `user_id` int NOT NULL,
  `thread_id` int NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `chats`
--
ALTER TABLE `chats`
  ADD PRIMARY KEY (`chat_id`),
  ADD KEY `sender_id` (`sender_id`),
  ADD KEY `receiver_id` (`receiver_id`);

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
  ADD PRIMARY KEY (`post_id`),
  ADD KEY `fk_posts_users` (`user_id`);

--
-- Indexes for table `post_hashtag`
--
ALTER TABLE `post_hashtag`
  ADD PRIMARY KEY (`post_id`,`hashtag_id`),
  ADD KEY `hashtag_id` (`hashtag_id`);

--
-- Indexes for table `threads`
--
ALTER TABLE `threads`
  ADD PRIMARY KEY (`thread_id`),
  ADD KEY `idx_threads_user` (`user_id`),
  ADD KEY `idx_threads_parent` (`parent_thread_id`);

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
-- Indexes for table `user_thread_like`
--
ALTER TABLE `user_thread_like`
  ADD PRIMARY KEY (`user_id`,`thread_id`),
  ADD KEY `fk_thread_like_thread` (`thread_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `chats`
--
ALTER TABLE `chats`
  MODIFY `chat_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `images`
--
ALTER TABLE `images`
  MODIFY `image_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `posts`
--
ALTER TABLE `posts`
  MODIFY `post_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `threads`
--
ALTER TABLE `threads`
  MODIFY `thread_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=34;

--
-- AUTO_INCREMENT for table `user_follow`
--
ALTER TABLE `user_follow`
  MODIFY `user_follow_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=32;

--
-- AUTO_INCREMENT for table `user_post_comment`
--
ALTER TABLE `user_post_comment`
  MODIFY `comment_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `chats`
--
ALTER TABLE `chats`
  ADD CONSTRAINT `chats_ibfk_1` FOREIGN KEY (`sender_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `chats_ibfk_2` FOREIGN KEY (`receiver_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE;

--
-- Constraints for table `images`
--
ALTER TABLE `images`
  ADD CONSTRAINT `images_ibfk_1` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `posts`
--
ALTER TABLE `posts`
  ADD CONSTRAINT `fk_posts_users` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `post_hashtag`
--
ALTER TABLE `post_hashtag`
  ADD CONSTRAINT `post_hashtag_ibfk_1` FOREIGN KEY (`post_id`) REFERENCES `posts` (`post_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `post_hashtag_ibfk_2` FOREIGN KEY (`hashtag_id`) REFERENCES `hashtags` (`hashtag_id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `threads`
--
ALTER TABLE `threads`
  ADD CONSTRAINT `fk_threads_parent` FOREIGN KEY (`parent_thread_id`) REFERENCES `threads` (`thread_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_threads_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE;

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

--
-- Constraints for table `user_thread_like`
--
ALTER TABLE `user_thread_like`
  ADD CONSTRAINT `fk_thread_like_thread` FOREIGN KEY (`thread_id`) REFERENCES `threads` (`thread_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_thread_like_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
