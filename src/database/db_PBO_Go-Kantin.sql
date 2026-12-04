-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Server version:               8.0.30 - MySQL Community Server - GPL
-- Server OS:                    Win64
-- HeidiSQL Version:             12.1.0.6537
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Dumping database structure for db_pbo_tugasakhir
CREATE DATABASE IF NOT EXISTS `db_pbo_tugasakhir` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `db_pbo_tugasakhir`;

-- Dumping structure for table db_pbo_tugasakhir.kategori_penjual
CREATE TABLE IF NOT EXISTS `kategori_penjual` (
  `id_kategori_penjual` bigint NOT NULL AUTO_INCREMENT,
  `nama_kategori` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_kategori_penjual`),
  UNIQUE KEY `nama_kategori` (`nama_kategori`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.kategori_produk
CREATE TABLE IF NOT EXISTS `kategori_produk` (
  `id_kategori_produk` bigint NOT NULL AUTO_INCREMENT,
  `nama_kategori` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status_aktif` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`id_kategori_produk`),
  UNIQUE KEY `nama_kategori` (`nama_kategori`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.permissions
CREATE TABLE IF NOT EXISTS `permissions` (
  `id_permission` bigint NOT NULL AUTO_INCREMENT,
  `nama_permission` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id_permission`),
  UNIQUE KEY `nama_permission` (`nama_permission`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.produk
CREATE TABLE IF NOT EXISTS `produk` (
  `id_produk` bigint NOT NULL AUTO_INCREMENT,
  `id_profil_penjual` bigint NOT NULL,
  `id_kategori_produk` bigint NOT NULL,
  `nama_produk` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` text COLLATE utf8mb4_unicode_ci,
  `gambar` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status_produk` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'aktif',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_produk`),
  KEY `idx_produk_penjual` (`id_profil_penjual`),
  KEY `idx_produk_kategori` (`id_kategori_produk`),
  KEY `idx_produk_status` (`status_produk`),
  CONSTRAINT `fk_produk_kategori` FOREIGN KEY (`id_kategori_produk`) REFERENCES `kategori_produk` (`id_kategori_produk`) ON DELETE RESTRICT,
  CONSTRAINT `fk_produk_penjual` FOREIGN KEY (`id_profil_penjual`) REFERENCES `profil_penjual` (`id_profil_penjual`) ON DELETE RESTRICT,
  CONSTRAINT `produk_chk_1` CHECK ((`status_produk` in (_utf8mb4'aktif',_utf8mb4'nonaktif',_utf8mb4'habis')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.profil_penjual
CREATE TABLE IF NOT EXISTS `profil_penjual` (
  `id_profil_penjual` bigint NOT NULL AUTO_INCREMENT,
  `id_user` bigint NOT NULL,
  `nama_usaha` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `id_kategori_penjual` bigint DEFAULT NULL,
  `no_hp` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `alamat` text COLLATE utf8mb4_unicode_ci,
  `disetujui_oleh` bigint DEFAULT NULL,
  `tgl_konfirmasi` timestamp NULL DEFAULT NULL,
  `catatan_penolakan` varchar(500) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_profil_penjual`),
  UNIQUE KEY `id_user` (`id_user`),
  KEY `fk_profil_penjual_kategori` (`id_kategori_penjual`),
  KEY `fk_profil_penjual_penyetuju` (`disetujui_oleh`),
  CONSTRAINT `fk_profil_penjual_kategori` FOREIGN KEY (`id_kategori_penjual`) REFERENCES `kategori_penjual` (`id_kategori_penjual`) ON DELETE SET NULL,
  CONSTRAINT `fk_profil_penjual_penyetuju` FOREIGN KEY (`disetujui_oleh`) REFERENCES `users` (`id_user`) ON DELETE SET NULL,
  CONSTRAINT `fk_profil_penjual_user` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.roles
CREATE TABLE IF NOT EXISTS `roles` (
  `id_role` bigint NOT NULL AUTO_INCREMENT,
  `nama_role` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `deskripsi` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_role`),
  UNIQUE KEY `nama_role` (`nama_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.role_permissions
CREATE TABLE IF NOT EXISTS `role_permissions` (
  `id_role` bigint NOT NULL,
  `id_permission` bigint NOT NULL,
  PRIMARY KEY (`id_role`,`id_permission`),
  KEY `fk_role_permissions_permission` (`id_permission`),
  CONSTRAINT `fk_role_permissions_permission` FOREIGN KEY (`id_permission`) REFERENCES `permissions` (`id_permission`) ON DELETE CASCADE,
  CONSTRAINT `fk_role_permissions_role` FOREIGN KEY (`id_role`) REFERENCES `roles` (`id_role`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.users
CREATE TABLE IF NOT EXISTS `users` (
  `id_user` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `password_hash` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `status_akun` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'aktif',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_user`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `email` (`email`),
  CONSTRAINT `users_chk_1` CHECK ((`status_akun` in (_utf8mb4'aktif',_utf8mb4'pending',_utf8mb4'ditolak',_utf8mb4'nonaktif')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.user_roles
CREATE TABLE IF NOT EXISTS `user_roles` (
  `id_user` bigint NOT NULL,
  `id_role` bigint NOT NULL,
  PRIMARY KEY (`id_user`,`id_role`),
  KEY `fk_user_roles_role` (`id_role`),
  CONSTRAINT `fk_user_roles_role` FOREIGN KEY (`id_role`) REFERENCES `roles` (`id_role`) ON DELETE RESTRICT,
  CONSTRAINT `fk_user_roles_user` FOREIGN KEY (`id_user`) REFERENCES `users` (`id_user`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Data exporting was unselected.

-- Dumping structure for table db_pbo_tugasakhir.varian_produk
CREATE TABLE IF NOT EXISTS `varian_produk` (
  `id_varian_produk` bigint NOT NULL AUTO_INCREMENT,
  `id_produk` bigint NOT NULL,
  `nama_varian` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `harga_satuan` decimal(12,2) NOT NULL,
  `stok` int NOT NULL DEFAULT '0',
  `batas_stok_minimum` int NOT NULL DEFAULT '0',
  `status_aktif` tinyint(1) NOT NULL DEFAULT '1',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_varian_produk`),
  UNIQUE KEY `uq_varian_produk` (`id_produk`,`nama_varian`),
  CONSTRAINT `fk_varian_produk_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`) ON DELETE RESTRICT,
  CONSTRAINT `varian_produk_chk_1` CHECK ((`harga_satuan` >= 0)),
  CONSTRAINT `varian_produk_chk_2` CHECK ((`stok` >= 0)),
  CONSTRAINT `varian_produk_chk_3` CHECK ((`batas_stok_minimum` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS mutasi_stok (
    id_mutasi BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    id_varian_produk BIGINT NOT NULL,
    jenis_mutasi VARCHAR(30) NOT NULL,
    jumlah INT NOT NULL,
    stok_sebelum INT NOT NULL,
    stok_sesudah INT NOT NULL,
    petugas VARCHAR(100) NOT NULL,
    keterangan TEXT,
    waktu_mutasi TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_mutasi_varian (id_varian_produk),
    CONSTRAINT fk_mutasi_stok_varian
        FOREIGN KEY (id_varian_produk)
        REFERENCES varian_produk(id_varian_produk)
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS keranjang (
    id_keranjang BIGINT NOT NULL AUTO_INCREMENT,
    id_user BIGINT NOT NULL UNIQUE,

    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    PRIMARY KEY (id_keranjang),

    CONSTRAINT fk_keranjang_user
        FOREIGN KEY (id_user)
        REFERENCES users(id_user)
        ON DELETE CASCADE

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE TABLE IF NOT EXISTS detail_keranjang (
    id_detail_keranjang BIGINT NOT NULL AUTO_INCREMENT,
    id_keranjang BIGINT NOT NULL,
    id_varian_produk BIGINT NOT NULL,

    jumlah INT NOT NULL,

    PRIMARY KEY (id_detail_keranjang),

    CONSTRAINT chk_detail_keranjang_jumlah
        CHECK (jumlah > 0),

    CONSTRAINT uq_keranjang_varian
        UNIQUE (id_keranjang, id_varian_produk),

    CONSTRAINT fk_detail_keranjang_keranjang
        FOREIGN KEY (id_keranjang)
        REFERENCES keranjang(id_keranjang)
        ON DELETE CASCADE,

    CONSTRAINT fk_detail_keranjang_varian
        FOREIGN KEY (id_varian_produk)
        REFERENCES varian_produk(id_varian_produk)
        ON DELETE RESTRICT

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE TABLE IF NOT EXISTS transaksi (
    id_transaksi BIGINT NOT NULL AUTO_INCREMENT,

    kode_transaksi VARCHAR(40) NOT NULL UNIQUE,

    id_pembeli BIGINT NOT NULL,
    id_profil_penjual BIGINT NOT NULL,

    tgl_transaksi DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    total_produk INT NOT NULL DEFAULT 0,
    subtotal DECIMAL(12,2) NOT NULL DEFAULT 0,
    biaya_layanan DECIMAL(12,2) NOT NULL DEFAULT 0,
    total_harga DECIMAL(12,2) NOT NULL DEFAULT 0,

    status_transaksi VARCHAR(30) NOT NULL DEFAULT 'menunggu_pembayaran',

    catatan_pembeli VARCHAR(500),

    slot_mulai DATETIME(6),
    slot_selesai DATETIME(6),
    waktu_selesai DATETIME(6),

    PRIMARY KEY (id_transaksi),

    CONSTRAINT chk_transaksi_total_produk
        CHECK (total_produk >= 0),

    CONSTRAINT chk_transaksi_subtotal
        CHECK (subtotal >= 0),

    CONSTRAINT chk_transaksi_biaya_layanan
        CHECK (biaya_layanan >= 0),

    CONSTRAINT chk_transaksi_total_harga
        CHECK (total_harga >= 0),

    CONSTRAINT chk_transaksi_status
        CHECK (status_transaksi IN (
            'menunggu_pembayaran',
            'dibayar',
            'diproses',
            'siap_diambil',
            'selesai',
            'dibatalkan'
        )),

    CONSTRAINT fk_transaksi_pembeli
        FOREIGN KEY (id_pembeli)
        REFERENCES users(id_user)
        ON DELETE RESTRICT,

    CONSTRAINT fk_transaksi_penjual
        FOREIGN KEY (id_profil_penjual)
        REFERENCES profil_penjual(id_profil_penjual)
        ON DELETE RESTRICT

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE INDEX idx_transaksi_pembeli_tanggal
ON transaksi(id_pembeli, tgl_transaksi);

CREATE INDEX idx_transaksi_penjual_status
ON transaksi(id_profil_penjual, status_transaksi);

CREATE INDEX idx_transaksi_status
ON transaksi(status_transaksi);

CREATE TABLE IF NOT EXISTS detail_transaksi (
    id_detail_transaksi BIGINT NOT NULL AUTO_INCREMENT,

    id_transaksi BIGINT NOT NULL,
    id_varian_produk BIGINT NOT NULL,

    nama_produk_snapshot VARCHAR(150) NOT NULL,
    nama_varian_snapshot VARCHAR(100) NOT NULL,

    jumlah INT NOT NULL,

    harga_satuan DECIMAL(12,2) NOT NULL,
    sub_total DECIMAL(12,2) NOT NULL,

    PRIMARY KEY (id_detail_transaksi),

    CONSTRAINT chk_detail_transaksi_jumlah
        CHECK (jumlah > 0),

    CONSTRAINT chk_detail_transaksi_harga
        CHECK (harga_satuan >= 0),

    CONSTRAINT chk_detail_transaksi_subtotal
        CHECK (sub_total >= 0),

    CONSTRAINT fk_detail_transaksi_transaksi
        FOREIGN KEY (id_transaksi)
        REFERENCES transaksi(id_transaksi)
        ON DELETE RESTRICT,

    CONSTRAINT fk_detail_transaksi_varian
        FOREIGN KEY (id_varian_produk)
        REFERENCES varian_produk(id_varian_produk)
        ON DELETE RESTRICT

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE INDEX idx_detail_transaksi_transaksi
ON detail_transaksi(id_transaksi);

CREATE TABLE IF NOT EXISTS metode_pembayaran (
    id_metode_pembayaran BIGINT NOT NULL AUTO_INCREMENT,

    kode_metode VARCHAR(50) NOT NULL UNIQUE,
    nama_metode VARCHAR(100) NOT NULL,

    tipe_metode VARCHAR(30) NOT NULL DEFAULT 'payment_gateway',

    status_aktif BOOLEAN NOT NULL DEFAULT TRUE,

    PRIMARY KEY (id_metode_pembayaran),

    CONSTRAINT chk_metode_pembayaran_tipe
        CHECK (tipe_metode IN (
            'payment_gateway',
            'tunai'
        ))

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE TABLE IF NOT EXISTS pembayaran (
    id_pembayaran BIGINT NOT NULL AUTO_INCREMENT,

    id_transaksi BIGINT NOT NULL,
    id_metode_pembayaran BIGINT NOT NULL,

    provider VARCHAR(50) NOT NULL,

    referensi_provider VARCHAR(150),
    nomor_pesanan_provider VARCHAR(150),
    snap_token VARCHAR(255),

    jumlah_bayar DECIMAL(12,2) NOT NULL,

    status_pembayaran VARCHAR(30) NOT NULL DEFAULT 'pending',

    waktu_bayar DATETIME(6),
    waktu_kedaluwarsa DATETIME(6),

    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    PRIMARY KEY (id_pembayaran),

    CONSTRAINT uq_pembayaran_provider_ref
        UNIQUE (provider, referensi_provider),

    CONSTRAINT chk_pembayaran_jumlah
        CHECK (jumlah_bayar >= 0),

    CONSTRAINT chk_pembayaran_status
        CHECK (status_pembayaran IN (
            'pending',
            'dibayar',
            'gagal',
            'kedaluwarsa',
            'dibatalkan',
            'dikembalikan'
        )),

    CONSTRAINT fk_pembayaran_transaksi
        FOREIGN KEY (id_transaksi)
        REFERENCES transaksi(id_transaksi)
        ON DELETE RESTRICT,

    CONSTRAINT fk_pembayaran_metode
        FOREIGN KEY (id_metode_pembayaran)
        REFERENCES metode_pembayaran(id_metode_pembayaran)
        ON DELETE RESTRICT

) ENGINE=InnoDB DEFAULT CHARSET=UTF8MB4;

CREATE INDEX idx_pembayaran_transaksi
ON pembayaran(id_transaksi);

CREATE INDEX idx_pembayaran_status
ON pembayaran(status_pembayaran);

CREATE TABLE IF NOT EXISTS mutasi_stok (
    id_mutasi BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    id_varian_produk BIGINT NOT NULL,
    jenis_mutasi VARCHAR(30) NOT NULL,
    jumlah INT NOT NULL,
    stok_sebelum INT NOT NULL,
    stok_sesudah INT NOT NULL,
    petugas VARCHAR(100) NOT NULL,
    keterangan TEXT,
    waktu_mutasi TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_mutasi_varian (id_varian_produk),
    CONSTRAINT fk_mutasi_stok_varian
        FOREIGN KEY (id_varian_produk)
        REFERENCES varian_produk(id_varian_produk)
        ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- isi data dummy --
SET @id_pembeli_1 = (SELECT id_user FROM users ORDER BY id_user ASC LIMIT 1);
SET @id_pembeli_2 = COALESCE((SELECT id_user FROM users ORDER BY id_user ASC LIMIT 1 OFFSET 1), @id_pembeli_1);
SET @id_penjual_1 = (SELECT id_profil_penjual FROM profil_penjual ORDER BY id_profil_penjual ASC LIMIT 1);
SET @id_varian_1  = (SELECT id_varian_produk FROM varian_produk ORDER BY id_varian_produk ASC LIMIT 1);
SET @id_varian_2  = COALESCE((SELECT id_varian_produk FROM varian_produk ORDER BY id_varian_produk ASC LIMIT 1 OFFSET 1), @id_varian_1);

-- 1. Dummy Metode Pembayaran
INSERT IGNORE INTO metode_pembayaran (kode_metode, nama_metode, tipe_metode, status_aktif)
VALUES
    ('QRIS', 'QRIS (Midtrans)', 'payment_gateway', TRUE),
    ('TUNAI', 'Bayar Tunai di Stand', 'tunai', TRUE),;

SET @id_metode_qris  = (SELECT id_metode_pembayaran FROM metode_pembayaran WHERE kode_metode = 'QRIS');
SET @id_metode_tunai = (SELECT id_metode_pembayaran FROM metode_pembayaran WHERE kode_metode = 'TUNAI');

-- 2. Dummy Keranjang & Detail Keranjang
INSERT IGNORE INTO keranjang (id_user)
VALUES (@id_pembeli_1);

SET @id_keranjang_1 = (SELECT id_keranjang FROM keranjang WHERE id_user = @id_pembeli_1 LIMIT 1);

INSERT IGNORE INTO detail_keranjang (id_keranjang, id_varian_produk, jumlah)
VALUES
    (@id_keranjang_1, @id_varian_1, 2),
    (@id_keranjang_1, @id_varian_2, 1);

-- 3. Dummy Transaksi 1 (Status: selesai - Pembayaran QRIS)
INSERT IGNORE INTO transaksi (
    kode_transaksi, id_pembeli, id_profil_penjual, tgl_transaksi,
    total_produk, subtotal, biaya_layanan, total_harga,
    status_transaksi, catatan_pembeli, slot_mulai, slot_selesai, waktu_selesai
) VALUES (
    'TRX-20261201-0001', @id_pembeli_1, @id_penjual_1, '2026-12-01 11:15:00.000000',
    3, 25000.00, 1000.00, 26000.00,
    'selesai', 'Sambal dipisah, es batu sedang',
    '2026-12-01 12:00:00.000000', '2026-12-01 13:00:00.000000', '2026-12-01 12:20:00.000000'
);

SET @id_trx_1 = (SELECT id_transaksi FROM transaksi WHERE kode_transaksi = 'TRX-20261201-0001');

INSERT INTO detail_transaksi (
    id_transaksi, id_varian_produk, nama_produk_snapshot, nama_varian_snapshot,
    jumlah, harga_satuan, sub_total
) VALUES
    (@id_trx_1, @id_varian_1, 'Nasi Ayam Geprek', 'Level 2', 2, 10000.00, 20000.00),
    (@id_trx_1, @id_varian_2, 'Es Teh', 'Jumbo', 1, 5000.00, 5000.00);

INSERT IGNORE INTO pembayaran (
    id_transaksi, id_metode_pembayaran, provider, referensi_provider,
    nomor_pesanan_provider, snap_token, jumlah_bayar, status_pembayaran,
    waktu_bayar, waktu_kedaluwarsa
) VALUES (
    @id_trx_1, @id_metode_qris, 'midtrans', 'MID-REF-20261201-001',
    'ORD-20261201-0001', 'snap-token-dummy-001', 26000.00, 'dibayar',
    '2026-12-01 11:16:30.000000', '2026-12-01 11:30:00.000000'
);

-- 4. Dummy Transaksi 2 (Status: diproses - Pembayaran Tunai)
INSERT IGNORE INTO transaksi (
    kode_transaksi, id_pembeli, id_profil_penjual, tgl_transaksi,
    total_produk, subtotal, biaya_layanan, total_harga,
    status_transaksi, catatan_pembeli, slot_mulai, slot_selesai, waktu_selesai
) VALUES (
    'TRX-20261202-0002', @id_pembeli_2, @id_penjual_1, '2026-12-02 09:30:00.000000',
    2, 24000.00, 0.00, 24000.00,
    'diproses', 'Diambil jam istirahat pertama',
    '2026-12-02 10:00:00.000000', '2026-12-02 11:00:00.000000', NULL
);

SET @id_trx_2 = (SELECT id_transaksi FROM transaksi WHERE kode_transaksi = 'TRX-20261202-0002');

INSERT INTO detail_transaksi (
    id_transaksi, id_varian_produk, nama_produk_snapshot, nama_varian_snapshot,
    jumlah, harga_satuan, sub_total
) VALUES
    (@id_trx_2, @id_varian_1, 'Nasi Goreng Spesial', 'Sedang', 2, 12000.00, 24000.00);

INSERT IGNORE INTO pembayaran (
    id_transaksi, id_metode_pembayaran, provider, referensi_provider,
    nomor_pesanan_provider, snap_token, jumlah_bayar, status_pembayaran,
    waktu_bayar, waktu_kedaluwarsa
) VALUES (
    @id_trx_2, @id_metode_tunai, 'tunai_kantin', 'CASH-20261202-002',
    'ORD-20261202-0002', NULL, 24000.00, 'dibayar',
    '2026-12-02 09:31:00.000000', NULL
);

-- 5. Dummy Transaksi 3 (Status: menunggu_pembayaran - QRIS Pending)
INSERT IGNORE INTO transaksi (
    kode_transaksi, id_pembeli, id_profil_penjual, tgl_transaksi,
    total_produk, subtotal, biaya_layanan, total_harga,
    status_transaksi, catatan_pembeli, slot_mulai, slot_selesai, waktu_selesai
) VALUES (
    'TRX-20261202-0003', @id_pembeli_1, @id_penjual_1, '2026-12-02 11:45:00.000000',
    1, 15000.00, 1000.00, 16000.00,
    'menunggu_pembayaran', NULL,
    '2026-12-02 12:00:00.000000', '2026-12-02 13:00:00.000000', NULL
);

SET @id_trx_3 = (SELECT id_transaksi FROM transaksi WHERE kode_transaksi = 'TRX-20261202-0003');

INSERT INTO detail_transaksi (
    id_transaksi, id_varian_produk, nama_produk_snapshot, nama_varian_snapshot,
    jumlah, harga_satuan, sub_total
) VALUES
    (@id_trx_3, @id_varian_2, 'Mie Ayam Bakso', 'Komplit', 1, 15000.00, 15000.00);

INSERT IGNORE INTO pembayaran (
    id_transaksi, id_metode_pembayaran, provider, referensi_provider,
    nomor_pesanan_provider, snap_token, jumlah_bayar, status_pembayaran,
    waktu_bayar, waktu_kedaluwarsa
) VALUES (
    @id_trx_3, @id_metode_qris, 'midtrans', 'MID-REF-20261202-003',
    'ORD-20261202-0003', 'snap-token-dummy-003', 16000.00, 'pending',
    NULL, '2026-12-02 12:00:00.000000'
);

-- Data exporting was unselected.

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
