-- phpMyAdmin SQL Dump
-- version 4.9.7
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Jan 06, 2022 at 07:38 AM
-- Server version: 5.7.23-23
-- PHP Version: 7.3.32

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `singabon_productmanagement`
--

-- --------------------------------------------------------

--
-- Table structure for table `areaMaster`
--

CREATE TABLE `areaMaster` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `isActive` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `areaMaster`
--

INSERT INTO `areaMaster` (`id`, `name`, `isActive`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Coimbatore', 1, 'MANUAL', NULL, '2021-11-15 00:00:00', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `brandMaster`
--

CREATE TABLE `brandMaster` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `isActive` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `brandMaster`
--

INSERT INTO `brandMaster` (`id`, `name`, `isActive`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'SingasealGP', 1, 'MANUAL', NULL, '2021-11-15 00:00:00', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `client`
--

CREATE TABLE `client` (
  `id` int(11) NOT NULL,
  `name` varchar(256) COLLATE utf8_unicode_ci NOT NULL,
  `address` varchar(1024) COLLATE utf8_unicode_ci NOT NULL,
  `areaId` int(11) DEFAULT NULL,
  `customerId` varchar(20) COLLATE utf8_unicode_ci NOT NULL,
  `creditLimit` double NOT NULL,
  `remarks` varchar(1024) COLLATE utf8_unicode_ci NOT NULL,
  `paymentBalance` double NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `client`
--

INSERT INTO `client` (`id`, `name`, `address`, `areaId`, `customerId`, `creditLimit`, `remarks`, `paymentBalance`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Shanti Gears', 'Coimbatore', 1, 'C001', 10000, 'test', 1000, NULL, NULL, '2021-11-27 14:24:55', '2022-01-05 07:41:43'),
(2, 'KMCH', 'Coimbatore', 1, 'C002', 500, 'test', 0, NULL, NULL, '2021-12-01 07:52:27', '2021-12-01 07:52:27'),
(3, 'PSG', 'Coimbatore', 1, 'C003', 2000, 'test', 0, NULL, NULL, '2021-12-01 07:53:40', '2022-01-05 06:09:02'),
(4, 'GH', 'Coimbatore', 1, 'C004', 1500, 'test', 0, NULL, NULL, '2021-12-01 07:57:07', '2021-12-01 07:57:07'),
(5, 'test', 'test', 1, '123', 1000, '5rr', 0, NULL, NULL, '2022-01-05 06:04:10', '2022-01-05 07:36:50'),
(6, 'test', 'testhh124', 1, '123', 1000, '5', 0, NULL, NULL, '2022-01-05 06:04:16', '2022-01-05 07:39:11'),
(7, 'test', 'test', 1, '123', 1000, '5', 0, NULL, NULL, '2022-01-05 06:04:16', '2022-01-05 06:04:16');

-- --------------------------------------------------------

--
-- Table structure for table `colorMaster`
--

CREATE TABLE `colorMaster` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `isActive` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `colorMaster`
--

INSERT INTO `colorMaster` (`id`, `name`, `isActive`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Blue', 1, 'MANUAL', NULL, '2021-11-15 00:00:00', NULL),
(2, 'Orange', 1, 'MANUAL', NULL, '2021-11-15 00:00:00', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `employee`
--

CREATE TABLE `employee` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `address` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `areaId` int(11) DEFAULT NULL,
  `employeeId` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `idProof` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `bankDetails` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `employee`
--

INSERT INTO `employee` (`id`, `name`, `address`, `areaId`, `employeeId`, `idProof`, `bankDetails`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'John Smith', 'CBE', 1, 'E001', 'PAN', 'ICICI', NULL, NULL, '2021-11-23 13:47:47', '2021-11-23 13:47:47'),
(8, 'Naveen', 'gandhipuram,  cbe', 1, 'E002', 'Pan', 'BOI', NULL, NULL, '2021-11-29 06:43:17', '2021-11-29 06:43:17'),
(9, 'Ajith', 'sulur, cbe', 1, 'E003', 'Aadhar', 'CUB', NULL, NULL, '2021-11-29 06:44:07', '2021-11-29 06:44:07'),
(10, 'Deva', 'Singanalur', 1, 'E004', 'Licences', 'Union Bank Of India', NULL, NULL, '2021-11-29 06:47:07', '2021-11-29 06:47:07'),
(11, 'Pavithra', 'cbe', 1, 'E004', 'Pan', 'Andhra bank', NULL, NULL, '2021-11-29 06:48:01', '2021-11-29 06:48:01'),
(12, 'Sujitha', 'cbe', 1, 'E005', 'Aadhar', 'KVB', NULL, NULL, '2021-11-29 06:48:38', '2021-11-29 06:48:38'),
(13, 'test', '133', 1, '123', 'qwe', 'qee', NULL, NULL, '2022-01-06 04:59:19', '2022-01-06 04:59:19'),
(14, 't2', 't3', 1, '5', '5', '5', NULL, NULL, '2022-01-06 04:59:35', '2022-01-06 04:59:35'),
(15, 't4', 't4', 1, 't5', 't5', 't5', NULL, NULL, '2022-01-06 04:59:52', '2022-01-06 04:59:52'),
(16, 't6', 't6', 1, 't6', 't6', 't6', NULL, NULL, '2022-01-06 05:00:08', '2022-01-06 05:00:08');

-- --------------------------------------------------------

--
-- Table structure for table `inventoryHistory`
--

CREATE TABLE `inventoryHistory` (
  `id` int(11) NOT NULL,
  `productId` int(11) DEFAULT NULL,
  `incomingStock` int(11) NOT NULL,
  `incomingStockDate` datetime NOT NULL,
  `outgoingStock` int(11) NOT NULL,
  `warehouseId` int(11) DEFAULT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `inventoryHistory`
--

INSERT INTO `inventoryHistory` (`id`, `productId`, `incomingStock`, `incomingStockDate`, `outgoingStock`, `warehouseId`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 1, 200, '2021-10-11 07:35:57', 0, NULL, NULL, NULL, '2021-11-27 07:35:57', '2021-11-27 07:35:57'),
(2, 1, 100, '2023-03-11 07:41:05', 0, NULL, NULL, NULL, '2021-11-27 07:41:05', '2021-11-27 07:41:05'),
(3, 1, 150, '2023-03-11 07:46:18', 0, NULL, NULL, NULL, '2021-11-27 07:46:18', '2021-11-27 07:46:18'),
(4, 1, 100, '2022-06-01 02:40:11', 75, NULL, NULL, NULL, '2022-01-06 02:40:11', '2022-01-06 02:40:11'),
(5, 1, 25, '2022-06-01 02:48:40', 5, NULL, NULL, NULL, '2022-01-06 02:48:40', '2022-01-06 02:48:40'),
(6, 1, 60, '2022-06-01 02:52:08', 20, NULL, NULL, NULL, '2022-01-06 02:52:08', '2022-01-06 02:52:08'),
(9, 3, 120, '2022-06-01 03:04:05', 0, 1, NULL, NULL, '2022-01-06 03:04:05', '2022-01-06 03:04:05'),
(10, 8, 75, '2022-06-01 03:04:46', 0, 1, NULL, NULL, '2022-01-06 03:04:46', '2022-01-06 03:04:46'),
(11, 3, 0, '2022-06-01 03:05:42', 120, 1, NULL, NULL, '2022-01-06 03:05:42', '2022-01-06 03:05:42'),
(12, 1, 20, '2022-06-01 07:27:46', 10, 1, NULL, NULL, '2022-01-06 07:27:46', '2022-01-06 07:27:46');

-- --------------------------------------------------------

--
-- Table structure for table `orderHistory`
--

CREATE TABLE `orderHistory` (
  `id` int(11) NOT NULL,
  `productId` int(11) DEFAULT NULL,
  `quantity` int(11) NOT NULL,
  `warehouseId` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `orderHistory`
--

INSERT INTO `orderHistory` (`id`, `productId`, `quantity`, `warehouseId`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(3, 1, 100, 1, 'Admin', NULL, '2022-01-06 03:02:20', '2022-01-06 03:02:20'),
(4, 1, 50, 0, NULL, NULL, '2022-01-06 06:11:07', '2022-01-06 06:11:07'),
(5, 1, 50, 0, NULL, NULL, '2022-01-06 07:11:45', '2022-01-06 07:11:45'),
(6, 1, 50, 0, NULL, NULL, '2022-01-06 07:16:43', '2022-01-06 07:16:43'),
(7, 1, 69, 1, 'Admin', NULL, '2022-01-06 07:29:10', '2022-01-06 07:29:10');

-- --------------------------------------------------------

--
-- Table structure for table `paymentHistory`
--

CREATE TABLE `paymentHistory` (
  `id` int(11) NOT NULL,
  `clientId` int(11) DEFAULT NULL,
  `amountPaid` double NOT NULL,
  `paymentMode` varchar(20) COLLATE utf8_unicode_ci NOT NULL,
  `referenceNumber` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `paymentCollectedBy` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `paymentHistory`
--

INSERT INTO `paymentHistory` (`id`, `clientId`, `amountPaid`, `paymentMode`, `referenceNumber`, `paymentCollectedBy`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 1, 500, 'Cash', '123', 0, NULL, NULL, '2021-11-27 14:48:56', '2021-11-27 14:48:56');

-- --------------------------------------------------------

--
-- Table structure for table `product`
--

CREATE TABLE `product` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `details` varchar(256) COLLATE utf8_unicode_ci NOT NULL,
  `productId` varchar(20) COLLATE utf8_unicode_ci NOT NULL,
  `colorId` int(11) DEFAULT NULL,
  `brandId` int(11) DEFAULT NULL,
  `remarks` varchar(256) COLLATE utf8_unicode_ci DEFAULT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `product`
--

INSERT INTO `product` (`id`, `name`, `details`, `productId`, `colorId`, `brandId`, `remarks`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Singaseal acrylic p01', 'acrylic', 'p01', 2, 1, 'test', NULL, NULL, '2021-11-26 06:16:34', '2021-11-26 06:56:53'),
(2, 'Singa Seal GP', 'Acetic Silicone', 'P02', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:56:22', '2021-11-29 07:03:28'),
(3, 'Singa Seal GP+', 'Silicone sealant', 'P03', 1, 1, 'Low modulus cost effective', NULL, NULL, '2021-11-29 06:56:24', '2021-11-29 07:03:58'),
(4, 'Singaseal 555', 'Cyanoacrylate adhesive', 'P04', 1, 1, 'cures without use of heat or clamping', NULL, NULL, '2021-11-29 06:56:27', '2021-11-29 07:03:13'),
(5, 'Singaseal 322', 'Acetic Silicone Sealant', 'P05', 1, 1, 'High performance.', NULL, NULL, '2021-11-29 06:56:28', '2021-11-29 07:05:52'),
(6, 'Singaseal PS', 'Pain table acrylic sealant', 'P06', 1, 1, 'Flexible and paintable', NULL, NULL, '2021-11-29 06:56:29', '2021-11-29 07:07:43'),
(7, 'Singaseal WS', 'Oxime silicone sealant', 'P07', 1, 1, 'Excellent weatherability', NULL, NULL, '2021-11-29 06:56:29', '2021-11-29 07:09:17'),
(8, 'Singaseal 737', 'Neutral Silicone Sealant', 'P08', 1, 1, 'unaffected by extreme temperature', NULL, NULL, '2021-11-29 06:56:51', '2021-11-29 07:11:33'),
(9, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus...', NULL, NULL, '2021-11-29 06:56:52', '2022-01-06 05:38:03'),
(10, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:56:53', '2021-11-29 06:56:53'),
(11, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:57:04', '2021-11-29 06:57:04'),
(12, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:57:04', '2021-11-29 06:57:04'),
(13, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:57:05', '2021-11-29 06:57:05'),
(14, 'Singapore Seal GP', 'Singaseal GP is widely used in building & construction industries for joints bonding and sealing application', 'Acetic Silicone', 1, 1, 'High performance, Low/ medium modulus.', NULL, NULL, '2021-11-29 06:57:05', '2021-11-29 06:57:05'),
(15, 'test', 'test', 't1', 1, 1, 'te', NULL, NULL, '2022-01-06 05:36:56', '2022-01-06 05:36:56');

-- --------------------------------------------------------

--
-- Table structure for table `productPrice`
--

CREATE TABLE `productPrice` (
  `id` int(11) NOT NULL,
  `productId` int(11) DEFAULT NULL,
  `warehouseId` int(11) DEFAULT NULL,
  `range` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `productPrice` double NOT NULL,
  `discount` double NOT NULL,
  `standardPrice` double NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `productPrice`
--

INSERT INTO `productPrice` (`id`, `productId`, `warehouseId`, `range`, `productPrice`, `discount`, `standardPrice`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 1, 1, '100', 225.5, 6.5, 210.8425, NULL, NULL, '2021-11-27 09:35:20', '2022-01-06 07:28:39'),
(2, 8, 1, '200', 220, 0, 220, NULL, NULL, '2021-11-30 05:31:40', '2021-11-30 05:31:57'),
(3, 2, 1, '50', 300, 20, 240, NULL, NULL, '2021-11-30 06:07:22', '2021-11-30 06:07:22'),
(4, 3, 1, '100', 300, 0, 300, NULL, NULL, '2021-11-30 06:07:57', '2021-11-30 06:07:57'),
(5, 4, 1, '50', 150, 10, 135, NULL, NULL, '2021-11-30 06:09:40', '2021-11-30 06:09:40'),
(6, 5, 1, '100', 260, 0, 260, NULL, NULL, '2021-11-30 06:10:02', '2021-11-30 06:10:02'),
(7, 6, 1, '50', 300, 20, 240, NULL, NULL, '2021-11-30 06:10:24', '2021-11-30 06:10:24'),
(8, 7, 1, '50', 320, 10, 288, NULL, NULL, '2021-11-30 06:10:45', '2021-11-30 06:10:45');

-- --------------------------------------------------------

--
-- Table structure for table `productStock`
--

CREATE TABLE `productStock` (
  `id` int(11) NOT NULL,
  `productId` int(11) DEFAULT NULL,
  `stockId` int(11) DEFAULT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `stock`
--

CREATE TABLE `stock` (
  `id` int(11) NOT NULL,
  `productId` int(11) DEFAULT NULL,
  `warehouseId` int(11) DEFAULT NULL,
  `remainingStockQuantity` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `stock`
--

INSERT INTO `stock` (`id`, `productId`, `warehouseId`, `remainingStockQuantity`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(7, 1, 1, 276, NULL, NULL, '2021-11-27 07:41:05', '2022-01-06 07:29:11'),
(8, 2, 1, 250, NULL, NULL, '2021-11-29 11:32:19', '2021-11-29 11:32:19'),
(9, 3, 1, 50, NULL, NULL, '2021-11-29 11:33:38', '2022-01-06 03:05:41'),
(10, 14, 1, 100, NULL, NULL, '2021-11-30 05:24:44', '2021-11-30 05:24:44'),
(11, 8, 1, 125, NULL, NULL, '2021-11-30 05:25:54', '2022-01-06 03:04:44'),
(12, 4, 1, 700, NULL, NULL, '2021-11-30 06:04:03', '2021-11-30 06:05:03'),
(13, 5, 1, 260, NULL, NULL, '2021-11-30 06:04:35', '2021-11-30 06:04:35'),
(14, 6, 1, 350, NULL, NULL, '2021-11-30 06:05:26', '2021-11-30 06:05:26'),
(15, 7, 1, 320, NULL, NULL, '2021-11-30 06:05:51', '2021-11-30 06:05:51');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `name` varchar(50) COLLATE utf8_unicode_ci NOT NULL,
  `userName` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `password` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `role` varchar(20) COLLATE utf8_unicode_ci NOT NULL,
  `location` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `areaid` int(11) DEFAULT NULL,
  `warehouseId` int(11) DEFAULT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `userName`, `password`, `role`, `location`, `areaid`, `warehouseId`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Admin', 'admin', 'admin', 'Admin', 'Coimbatore', 1, 1, NULL, NULL, '2021-11-14 06:55:34', '2021-11-14 06:55:34'),
(2, 'Sales', 'sales', 'sales', 'Sales', 'Erode', NULL, NULL, NULL, NULL, '2021-11-14 06:10:07', '2021-11-14 06:10:07'),
(3, 'Singabond', 'singabond', 'singabond', 'Admin', 'Coimbatore', NULL, NULL, NULL, NULL, '2021-11-14 06:10:07', '2021-11-14 06:10:07');

-- --------------------------------------------------------

--
-- Table structure for table `warehouseMaster`
--

CREATE TABLE `warehouseMaster` (
  `id` int(11) NOT NULL,
  `name` varchar(100) COLLATE utf8_unicode_ci NOT NULL,
  `isActive` int(11) NOT NULL,
  `createdBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `updatedBy` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Dumping data for table `warehouseMaster`
--

INSERT INTO `warehouseMaster` (`id`, `name`, `isActive`, `createdBy`, `updatedBy`, `created_at`, `updated_at`) VALUES
(1, 'Sulur Warehouse', 1, 'MANUAL', NULL, '2021-11-15 00:00:00', NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `areaMaster`
--
ALTER TABLE `areaMaster`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `brandMaster`
--
ALTER TABLE `brandMaster`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `client`
--
ALTER TABLE `client`
  ADD PRIMARY KEY (`id`),
  ADD KEY `areaid` (`areaId`);

--
-- Indexes for table `colorMaster`
--
ALTER TABLE `colorMaster`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `employee`
--
ALTER TABLE `employee`
  ADD PRIMARY KEY (`id`),
  ADD KEY `areaid` (`areaId`);

--
-- Indexes for table `inventoryHistory`
--
ALTER TABLE `inventoryHistory`
  ADD PRIMARY KEY (`id`),
  ADD KEY `productId` (`productId`),
  ADD KEY `warehouseId` (`warehouseId`);

--
-- Indexes for table `orderHistory`
--
ALTER TABLE `orderHistory`
  ADD PRIMARY KEY (`id`),
  ADD KEY `productId` (`productId`);

--
-- Indexes for table `paymentHistory`
--
ALTER TABLE `paymentHistory`
  ADD PRIMARY KEY (`id`),
  ADD KEY `clientId` (`clientId`);

--
-- Indexes for table `product`
--
ALTER TABLE `product`
  ADD PRIMARY KEY (`id`),
  ADD KEY `colorId` (`colorId`),
  ADD KEY `brandId` (`brandId`);

--
-- Indexes for table `productPrice`
--
ALTER TABLE `productPrice`
  ADD PRIMARY KEY (`id`),
  ADD KEY `productId` (`productId`),
  ADD KEY `warehouseId` (`warehouseId`);

--
-- Indexes for table `productStock`
--
ALTER TABLE `productStock`
  ADD PRIMARY KEY (`id`),
  ADD KEY `productId` (`productId`),
  ADD KEY `stockId` (`stockId`);

--
-- Indexes for table `stock`
--
ALTER TABLE `stock`
  ADD PRIMARY KEY (`id`),
  ADD KEY `productId` (`productId`),
  ADD KEY `warehouseId` (`warehouseId`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD KEY `areaid` (`areaid`),
  ADD KEY `warehouseId` (`warehouseId`);

--
-- Indexes for table `warehouseMaster`
--
ALTER TABLE `warehouseMaster`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `areaMaster`
--
ALTER TABLE `areaMaster`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `brandMaster`
--
ALTER TABLE `brandMaster`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `client`
--
ALTER TABLE `client`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `colorMaster`
--
ALTER TABLE `colorMaster`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `employee`
--
ALTER TABLE `employee`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;

--
-- AUTO_INCREMENT for table `inventoryHistory`
--
ALTER TABLE `inventoryHistory`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `orderHistory`
--
ALTER TABLE `orderHistory`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `paymentHistory`
--
ALTER TABLE `paymentHistory`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `product`
--
ALTER TABLE `product`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `productPrice`
--
ALTER TABLE `productPrice`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `productStock`
--
ALTER TABLE `productStock`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock`
--
ALTER TABLE `stock`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `warehouseMaster`
--
ALTER TABLE `warehouseMaster`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `client`
--
ALTER TABLE `client`
  ADD CONSTRAINT `client_ibfk_1` FOREIGN KEY (`areaId`) REFERENCES `areaMaster` (`id`);

--
-- Constraints for table `employee`
--
ALTER TABLE `employee`
  ADD CONSTRAINT `employee_ibfk_1` FOREIGN KEY (`areaId`) REFERENCES `areaMaster` (`id`);

--
-- Constraints for table `inventoryHistory`
--
ALTER TABLE `inventoryHistory`
  ADD CONSTRAINT `inventoryHistory_ibfk_1` FOREIGN KEY (`productId`) REFERENCES `product` (`id`),
  ADD CONSTRAINT `inventoryHistory_ibfk_2` FOREIGN KEY (`warehouseId`) REFERENCES `warehouseMaster` (`id`);

--
-- Constraints for table `orderHistory`
--
ALTER TABLE `orderHistory`
  ADD CONSTRAINT `orderHistory_ibfk_1` FOREIGN KEY (`productId`) REFERENCES `product` (`id`);

--
-- Constraints for table `paymentHistory`
--
ALTER TABLE `paymentHistory`
  ADD CONSTRAINT `paymentHistory_ibfk_1` FOREIGN KEY (`clientId`) REFERENCES `client` (`id`);

--
-- Constraints for table `product`
--
ALTER TABLE `product`
  ADD CONSTRAINT `product_ibfk_1` FOREIGN KEY (`colorId`) REFERENCES `colorMaster` (`id`),
  ADD CONSTRAINT `product_ibfk_2` FOREIGN KEY (`brandId`) REFERENCES `brandMaster` (`id`);

--
-- Constraints for table `productPrice`
--
ALTER TABLE `productPrice`
  ADD CONSTRAINT `productPrice_ibfk_1` FOREIGN KEY (`productId`) REFERENCES `product` (`id`),
  ADD CONSTRAINT `productPrice_ibfk_2` FOREIGN KEY (`warehouseId`) REFERENCES `warehouseMaster` (`id`);

--
-- Constraints for table `productStock`
--
ALTER TABLE `productStock`
  ADD CONSTRAINT `productStock_ibfk_1` FOREIGN KEY (`productId`) REFERENCES `product` (`id`),
  ADD CONSTRAINT `productStock_ibfk_2` FOREIGN KEY (`stockId`) REFERENCES `stock` (`id`);

--
-- Constraints for table `stock`
--
ALTER TABLE `stock`
  ADD CONSTRAINT `stock_ibfk_1` FOREIGN KEY (`productId`) REFERENCES `product` (`id`),
  ADD CONSTRAINT `stock_ibfk_2` FOREIGN KEY (`warehouseId`) REFERENCES `warehouseMaster` (`id`);

--
-- Constraints for table `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `users_ibfk_1` FOREIGN KEY (`areaid`) REFERENCES `areaMaster` (`id`),
  ADD CONSTRAINT `users_ibfk_2` FOREIGN KEY (`warehouseId`) REFERENCES `warehouseMaster` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
