-- phpMyAdmin SQL Dump
-- version 6.0.0-dev+20260830.becc5b9382
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 07, 2026 at 01:41 AM
-- Server version: 8.4.3
-- PHP Version: 8.4.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `perpustakaan_xii1`
--

-- --------------------------------------------------------

--
-- Table structure for table `anggota`
--
CREATE TABLE `anggota` (
  `nis` varchar(20) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `kelas` varchar(50) DEFAULT NULL,
  `no_hp` varchar(20) DEFAULT NULL,
  `alamat` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `anggota`
--

INSERT INTO `anggota` (`nis`, `nama`, `kelas`, `no_hp`, `alamat`) VALUES
('24001', '', 'XIi PPLG 2', '085259184166', 'JL PERJUANGAN RT 03 RW 04 KARANGNANAS'),
('24002', 'MIchael Kaiser', 'XII PPLG 2', '0882005061171', 'Jerman'),
('24003', 'Alexandraa', 'XII DKV 1', '085456789100', 'Teluk rt 03 rw 4'),
('25005', 'Mikha Nor', 'XI DKV 3', '08657890122', 'Purworejo, Jawa Tengah'),
('26006', 'Firman adis', 'XI PPLG 2', '067878905611', 'Tanjung');

-- --------------------------------------------------------

--
-- Table structure for table `buku`
--
CREATE TABLE `buku` (
  `kode_buku` varchar(20) NOT NULL,
  `judul` varchar(150) NOT NULL,
  `penulis` varchar(100) DEFAULT NULL,
  `penerbit` varchar(100) DEFAULT NULL,
  `tahun` int DEFAULT NULL,
  `stok` int DEFAULT '0',
  `rak` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `buku`
--

INSERT INTO `buku` (`kode_buku`, `judul`, `penulis`, `penerbit`, `tahun`, `stok`, `rak`) VALUES
('BK-001', 'Personal MBA', 'Josh Kaufman', 'PT LIDU', 2027, 9, '000'),
('F-001', 'Bumi Manusia', 'Pramoedya Ananta Toer', 'Lentera Dipantara', 2005, 7, '800'),
('REF-001', 'Kamus Besar Bahasa Indonesia', 'Tim Penyusun Bahasa', 'Balai Pustaka', 2020, 5, '400'),
('SC-005', 'Science Books', 'Mark wobert', 'Gramedia', 2009, 5, '700'),
('SC-I003', 'cosmos', 'Carl sagan', 'Gramedia', 2017, 3, '500'),
('SE-002', 'Seni Tari jepang', 'Minamoto', 'Gramedia', 2015, 5, '700'),
('SI-003', 'COSMOs', 'CARLS SAGAN', 'Gramedia', 2017, 54, '300'),
('TI-001', 'Pemrograman Web Berbasis Objek', 'Eko Hariyanto', 'Informatika', 2023, 13, '600'),
('TI-002', 'SENI BERBICARA', 'Anton', 'Gramedia', 2009, 26, '000'),
('UM-001', 'Matematika SMK Kelas XII', 'Sri Lestari', 'Erlangga', 2022, 25, '500');

-- --------------------------------------------------------

--
-- Table structure for table `peminjaman`
--
CREATE TABLE `peminjaman` (
  `id_transaksi` varchar(20) NOT NULL,
  `nis` varchar(20) NOT NULL,
  `kode_buku` varchar(20) NOT NULL,
  `tgl_pinjam` date NOT NULL,
  `tgl_kembali` date NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'Dipinjam'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `peminjaman`
--

INSERT INTO `peminjaman` (`id_transaksi`, `nis`, `kode_buku`, `tgl_pinjam`, `tgl_kembali`, `status`) VALUES
('TR001', '24003', 'TI-001', '2026-11-11', '2026-11-15', 'Dikembalikan'),
('TR002', '24003', 'TI-001', '2026-11-11', '2026-11-13', 'Dikembalikan'),
('TR003', '24001', 'BK-001', '2026-11-11', '2026-11-17', 'Dikembalikan'),
('TR004', '24001', 'BK-001', '2026-11-11', '2026-11-17', 'Dikembalikan'),
('TR005', '24002', 'BK-001', '2026-11-11', '2026-11-18', 'Dikembalikan'),
('TR006', '24003', 'BK-001', '2026-11-11', '2026-11-19', 'Dikembalikan'),
('TR007', '26006', 'TI-002', '2026-11-24', '2026-11-26', 'Dikembalikan');

--
-- Triggers `peminjaman`
--
DELIMITER $$
CREATE TRIGGER `kurang_stok_buku` AFTER INSERT ON `peminjaman` FOR EACH ROW UPDATE buku 
SET stok = stok - 1 
WHERE kode_buku = NEW.kode_buku
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `pengembalian`
--
CREATE TABLE `pengembalian` (
  `id_pengembalian` int NOT NULL,
  `id_transaksi` varchar(20) NOT NULL,
  `keterangan` text,
  `status_pengembalian` varchar(50) NOT NULL DEFAULT 'Dikembalikan (Baik)'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pengembalian`
--

INSERT INTO `pengembalian` (`id_pengembalian`, `id_transaksi`, `keterangan`, `status_pengembalian`) VALUES
(1, 'TR001', '', 'Dikembalikan (Baik)'),
(2, 'TR002', 'Dikenai denda membayar seharga buku', 'Hilang'),
(3, 'TR003', '', 'Dikembalikan (Baik)'),
(7, 'TR003', '', 'Dikembalikan (Baik)'),
(10, 'TR007', '-', 'Dikembalikan (Baik)');

--
-- Triggers `pengembalian`
--
DELIMITER $$
CREATE TRIGGER `tmb_stok_kembali` AFTER INSERT ON `pengembalian` FOR EACH ROW UPDATE buku 
SET stok = stok + 1 
WHERE kode_buku = (SELECT kode_buku FROM peminjaman WHERE id_transaksi = NEW.id_transaksi)
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `user`
--
CREATE TABLE `user` (
  `id_user` int NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`id_user`, `username`, `password`) VALUES
(1, 'admin', 'admin123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `anggota`
--
ALTER TABLE `anggota`
  ADD PRIMARY KEY (`nis`);

--
-- Indexes for table `buku`
--
ALTER TABLE `buku`
  ADD PRIMARY KEY (`kode_buku`);

--
-- Indexes for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD PRIMARY KEY (`id_transaksi`),
  ADD KEY `nis` (`nis`),
  ADD KEY `kode_buku` (`kode_buku`);

--
-- Indexes for table `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD PRIMARY KEY (`id_pengembalian`),
  ADD KEY `id_transaksi` (`id_transaksi`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `pengembalian`
--
ALTER TABLE `pengembalian`
  MODIFY `id_pengembalian` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id_user` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `peminjaman`
--
ALTER TABLE `peminjaman`
  ADD CONSTRAINT `peminjaman_ibfk_1` FOREIGN KEY (`nis`) REFERENCES `anggota` (`nis`) ON DELETE RESTRICT ON UPDATE CASCADE,
  ADD CONSTRAINT `peminjaman_ibfk_2` FOREIGN KEY (`kode_buku`) REFERENCES `buku` (`kode_buku`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `pengembalian`
--
ALTER TABLE `pengembalian`
  ADD CONSTRAINT `pengembalian_ibfk_1` FOREIGN KEY (`id_transaksi`) REFERENCES `peminjaman` (`id_transaksi`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
