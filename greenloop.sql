-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 12, 2026 at 06:47 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `greenloop`
--

-- --------------------------------------------------------

--
-- Table structure for table `assign_agents`
--

CREATE TABLE `assign_agents` (
  `delev_id` int(45) NOT NULL,
  `d_id` int(45) NOT NULL,
  `order_id` int(45) NOT NULL,
  `delivery_status` varchar(25) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `assign_agents`
--

INSERT INTO `assign_agents` (`delev_id`, `d_id`, `order_id`, `delivery_status`) VALUES
(8, 8, 4, 'Dispatched');

-- --------------------------------------------------------

--
-- Table structure for table `clients`
--

CREATE TABLE `clients` (
  `c_id` int(11) NOT NULL,
  `c_business_name` varchar(100) NOT NULL,
  `c_contact_name` varchar(100) NOT NULL,
  `c_email` varchar(255) NOT NULL,
  `c_phone` varchar(15) NOT NULL,
  `c_address` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `clients`
--

INSERT INTO `clients` (`c_id`, `c_business_name`, `c_contact_name`, `c_email`, `c_phone`, `c_address`) VALUES
(7, 'vikiiLimiteds', 'vickiz', 'shajishankar666@gmail.com', '0679845321', 'jaffna,srilankan.');

-- --------------------------------------------------------

--
-- Table structure for table `delivery_agents`
--

CREATE TABLE `delivery_agents` (
  `d_id` int(11) NOT NULL,
  `d_name` varchar(100) NOT NULL,
  `d_email` varchar(100) NOT NULL,
  `d_phone` varchar(20) NOT NULL,
  `d_vehicle_details` varchar(255) NOT NULL,
  `d_status` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `delivery_agents`
--

INSERT INTO `delivery_agents` (`d_id`, `d_name`, `d_email`, `d_phone`, `d_vehicle_details`, `d_status`) VALUES
(8, 'vijay', 'shajishankar6@gmail.com', '0091234569', '111', 'On Delivery'),
(9, 'Thrisha', 'thrishaVijay23@gmail.com', '0912335643', '333', 'On Delivery');

-- --------------------------------------------------------

--
-- Table structure for table `inventory_logs`
--

CREATE TABLE `inventory_logs` (
  `log_id` int(15) NOT NULL,
  `product_id` int(15) NOT NULL,
  `quantity` int(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `inventory_logs`
--

INSERT INTO `inventory_logs` (`log_id`, `product_id`, `quantity`) VALUES
(1, 10, 5),
(2, 10, 6),
(3, 13, 19),
(4, 12, 1),
(5, 10, 8);

-- --------------------------------------------------------

--
-- Table structure for table `order_card`
--

CREATE TABLE `order_card` (
  `order_id` int(15) NOT NULL,
  `client_id` int(15) NOT NULL,
  `product_id` int(15) NOT NULL,
  `quantity` int(15) NOT NULL,
  `total_price` float NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `order_card`
--

INSERT INTO `order_card` (`order_id`, `client_id`, `product_id`, `quantity`, `total_price`) VALUES
(4, 7, 12, 4, 162002);

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `product_id` int(11) NOT NULL,
  `name` varchar(78) NOT NULL,
  `type` varchar(15) NOT NULL,
  `price` float NOT NULL,
  `quantity_on_hand` int(5) NOT NULL,
  `eco_rating` varchar(158) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`product_id`, `name`, `type`, `price`, `quantity_on_hand`, `eco_rating`) VALUES
(11, 'Mechanical Keyboard', 'Box', 17500.8, 0, '⭐⭐⭐⭐'),
(12, 'AMD Ryzen 5 5600X Processor', 'Wrap', 40500.5, 5, '⭐⭐⭐⭐⭐'),
(13, 'MSI GeForce GTX 1650 4GB', 'Box', 40000.5, 0, '⭐⭐⭐'),
(14, 'Kingston NV2 500GB M.2 NVMe PCIe 4.0 SSD', 'Wrap', 15000.5, 40, '⭐⭐'),
(15, 'Corsair CX550 550W 80 Plus Bronze Power Supply', 'Box', 12500.5, 50, '⭐⭐⭐⭐');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `assign_agents`
--
ALTER TABLE `assign_agents`
  ADD PRIMARY KEY (`delev_id`);

--
-- Indexes for table `clients`
--
ALTER TABLE `clients`
  ADD PRIMARY KEY (`c_id`);

--
-- Indexes for table `delivery_agents`
--
ALTER TABLE `delivery_agents`
  ADD PRIMARY KEY (`d_id`);

--
-- Indexes for table `inventory_logs`
--
ALTER TABLE `inventory_logs`
  ADD PRIMARY KEY (`log_id`);

--
-- Indexes for table `order_card`
--
ALTER TABLE `order_card`
  ADD PRIMARY KEY (`order_id`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`product_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `assign_agents`
--
ALTER TABLE `assign_agents`
  MODIFY `delev_id` int(45) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `clients`
--
ALTER TABLE `clients`
  MODIFY `c_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `delivery_agents`
--
ALTER TABLE `delivery_agents`
  MODIFY `d_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `inventory_logs`
--
ALTER TABLE `inventory_logs`
  MODIFY `log_id` int(15) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `order_card`
--
ALTER TABLE `order_card`
  MODIFY `order_id` int(15) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `product_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
