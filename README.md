# Koin Baju Demo

Game LAB offline buatan sendiri untuk menjelaskan **cara kerja koin game** — BUKAN mod game komersial.

## Cara kerja yang ditunjukkan

Di game offline, koin itu cuma **ANGKA yang disimpan di HP** (di demo ini: `SharedPreferences`).
Tombol **"TAMBAH KOIN (demo) +1000"** mengubah angka itu — dari 100 jadi 1100 — lalu baju
mahal langsung bisa dibeli tanpa misi. Itulah yang dimaksud "tambah koin" di game offline.

Game komersial yang bagus menyimpan koin di **server**, jadi tidak bisa diubah dari HP saja.
Demo ini menunjukkan cara kerja versi offline-nya.

## Fitur

- Saldo koin tampil besar, tersimpan lokal (bonus awal 100 koin)
- Karakter sederhana dengan slot baju yang bisa diganti
- Toko 6 baju: Kaos Polos (gratis), Kaos Keren (100), Jaket Hoodie (250), Kemeja Rapi (500), Gaun Pesta (1000), Kostum Superhero (2000)
- Beli → langsung dipakai; koin tidak cukup → pesan jelas
- Tombol Misi: +100 koin (cara normal dapat koin)
- Tombol TAMBAH KOIN (demo): +1000 koin
- Tombol Reset Demo

## Teknis

- Package `com.muse.koinbaju`, v0.1.0/code 1, minSdk 26, target/compileSdk 36
- Kotlin, tanpa library tambahan, tanpa internet, tanpa iklan, tanpa root
- Toolchain: AGP 8.9.1, Gradle 8.11.1, Kotlin 2.0.21, JDK 17
- Gratis, untuk belajar / riset pribadi saja
