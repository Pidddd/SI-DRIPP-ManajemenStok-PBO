-- Skema Database PostgreSQL SI-DRIPP Manajemen Stok (PBO)
drop table if exists mutasi_stok;
drop table if exists products;
drop table if exists users;

create table users (
    id_user serial primary key,
    username varchar(50) unique not null,
    password_hash varchar(64) not null,
    nama_lengkap varchar(100) not null
);

create table products (
    id_product serial primary key,
    kode_sku varchar(20) unique not null,
    nama_barang varchar(100) not null,
    harga_beli int not null,
    harga_jual int not null,
    stok_aktual int not null default 0 check (stok_aktual >= 0)
);

create table mutasi_stok (
    id_mutasi serial primary key,
    id_product int not null references products(id_product),
    id_user int not null references users(id_user),
    jenis_aktivitas varchar(20) not null check (jenis_aktivitas in ('STOK_MASUK', 'STOCK_OPNAME')),
    jumlah int not null,
    stok_sebelum int not null,
    stok_sesudah int not null,
    keterangan text,
    status varchar(20) not null default 'AKTIF' check (status in ('AKTIF', 'DIBATALKAN')),
    tanggal_mutasi timestamp default current_timestamp
);

insert into users (username, password_hash, nama_lengkap) values
('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Super Admin SI-DRIPP');

insert into products (kode_sku, nama_barang, harga_beli, harga_jual, stok_aktual) values
('MKP-001', 'Kopi Robusta Dampit 250g', 25000, 35000, 50),
('MKP-002', 'Kopi Arabika Ijen 250g', 40000, 55000, 30),
('MKP-003', 'Susu UHT Plain 1L', 16000, 20000, 45),
('MKP-004', 'Sirup Karamel 750ml', 75000, 95000, 15),
('MKP-005', 'Sirup Vanilla 750ml', 75000, 95000, 12),
('MKP-006', 'Sirup Hazelnut 750ml', 75000, 95000, 10),
('MKP-007', 'Bubuk Matcha Premium 100g', 45000, 60000, 25),
('MKP-008', 'Bubuk Cokelat Dark 500g', 50000, 68000, 20),
('MKP-009', 'Paper Cup 8oz (Isi 50)', 18000, 25000, 100),
('MKP-010', 'Paper Cup 12oz (Isi 50)', 22000, 30000, 80),
('MKP-011', 'Tutup Cup Flat (Isi 50)', 10000, 15000, 100),
('MKP-012', 'Sedotan Kertas Steril (Isi 100)', 12000, 18000, 60),
('MKP-013', 'Gula Cair Fruktosa 5kg', 60000, 78000, 14),
('MKP-014', 'Gula Aren Organik 1L', 35000, 48000, 22),
('MKP-015', 'Teh Hitam Celup Kotak', 15000, 21000, 40),
('MKP-016', 'Krimer Bubuk Non-Dairy 1kg', 32000, 42000, 30),
('MKP-017', 'Filter Kopi V60 (Isi 100)', 38000, 50000, 25),
('MKP-018', 'Bijih Kopi House Blend 1kg', 110000, 145000, 18),
('MKP-019', 'Pembersih Mesin Kopi 500ml', 85000, 110000, 8),
('MKP-020', 'Serbet Barista Microfiber', 8000, 14000, 50);