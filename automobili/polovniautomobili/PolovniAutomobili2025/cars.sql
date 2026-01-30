-- phpMyAdmin SQL Dump
-- version 5.0.2
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 23, 2023 at 04:38 PM
-- Server version: 10.4.13-MariaDB
-- PHP Version: 7.4.8

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `cars`
--
CREATE DATABASE IF NOT EXISTS `cars` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `cars`;

-- --------------------------------------------------------

--
-- Table structure for table `automobil`
--

CREATE TABLE `automobil` (
  `automobil_id` int(11) NOT NULL,
  `model` varchar(50) NOT NULL,
  `godina_proizvodnje` int(11) NOT NULL,
  `kilometraza` int(11) NOT NULL,
  `opis` varchar(255) NOT NULL,
  `cena` int(11) NOT NULL,
  `slika` varchar(100) NOT NULL,
  `proizvodjac_id` int(11) NOT NULL,
  `tip_id` int(11) NOT NULL,
  `izdvojen` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `automobil`
--

INSERT INTO `automobil` (`automobil_id`, `model`, `godina_proizvodnje`, `kilometraza`, `opis`, `cena`, `slika`, `proizvodjac_id`, `tip_id`, `izdvojen`) VALUES
(1, '147 JDT', 2005, 180000, 'Najbolji auto', 3000, 'slike/slika_1.jpg', 1, 2, 1),
(2, ' A3 S LINE MATIK F1 CH ', 2013, 223000, 'Uvoz iz Svajcarske, kupljen od vlasnika, 2 kljuca, uredna servisna knjiga, kraj 2012 god model za 2013, volan S sa F1 saltanjem. S pragovi, vesanje...', 9990, 'slike/slika_2.jpg', 2, 2, 1),
(3, 'E 200 D', 2020, 100000, '149U POLAR WHITE, 301A FABRIC - BLACK/ANTHRACITE', 47000, 'slike/slika_3.png', 3, 1, 1),
(4, 'Fiat 500 AUT0MATlC', 2009, 200000, 'Mali gradski auto', 9000, 'slike/slika_4.jpg', 4, 2, 0),
(5, 'Giulia QV 2.9T 510', 2022, 10000, 'Metalik boja Branici u boji auta Servo volan Multifunkcionalni volan Tempomat\r\nDaljinsko zaključavanje Putni računar Tonirana stakla Električni podizači Električni retrovizori', 79990, 'slike/slika_5.jpg', 1, 1, 0),
(7, 'Bravo 1.4 T-jet DYNAMIC CH', 2010, 189000, 'Auto je u odlicnom stanju , jako lep i sacuvan auto , pravi porodicni !\r\nMotor 1.4 turbo 88 kw EURO 4\r\nMenjac 6 brzina manuelni jako precizan , kvacilo meko\r\nTrap maksimalno stegnut , nista ne lupa\r\nManuelna klima\r\nAlu felne sa zimskim gumama', 3999, 'slike/slika_6.jpg', 4, 2, 0);

-- --------------------------------------------------------

--
-- Table structure for table `korisnik`
--

CREATE TABLE `korisnik` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `korisnik`
--

INSERT INTO `korisnik` (`id`, `username`, `password`) VALUES
(1, 'branko.arsic', '253d8c66fdc53df4c66804e14767db3b58daef25');

-- --------------------------------------------------------

--
-- Table structure for table `proizvodjac`
--

CREATE TABLE `proizvodjac` (
  `id` int(11) NOT NULL,
  `proizvodjac` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `proizvodjac`
--

INSERT INTO `proizvodjac` (`id`, `proizvodjac`) VALUES
(1, 'Alfa Romeo'),
(2, 'Audi'),
(3, 'Mercedes'),
(4, 'Fiat');

-- --------------------------------------------------------

--
-- Table structure for table `tip`
--

CREATE TABLE `tip` (
  `id` int(11) NOT NULL,
  `karoserija` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `tip`
--

INSERT INTO `tip` (`id`, `karoserija`) VALUES
(1, 'Limuzina'),
(2, 'Hečbek'),
(3, 'Karavan'),
(4, 'SUV');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `automobil`
--
ALTER TABLE `automobil`
  ADD PRIMARY KEY (`automobil_id`),
  ADD KEY `proizvodjac_id` (`proizvodjac_id`),
  ADD KEY `tip_id` (`tip_id`);

--
-- Indexes for table `korisnik`
--
ALTER TABLE `korisnik`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `proizvodjac`
--
ALTER TABLE `proizvodjac`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `tip`
--
ALTER TABLE `tip`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `automobil`
--
ALTER TABLE `automobil`
  MODIFY `automobil_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `korisnik`
--
ALTER TABLE `korisnik`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `proizvodjac`
--
ALTER TABLE `proizvodjac`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tip`
--
ALTER TABLE `tip`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `automobil`
--
ALTER TABLE `automobil`
  ADD CONSTRAINT `automobil_ibfk_1` FOREIGN KEY (`proizvodjac_id`) REFERENCES `proizvodjac` (`id`),
  ADD CONSTRAINT `automobil_ibfk_2` FOREIGN KEY (`tip_id`) REFERENCES `tip` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
