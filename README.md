# Tugas Pemrograman Mobile - Pertemuan 7

Aplikasi Android sederhana dengan 3 halaman (Activity) dan navigasi menggunakan Intent.

## Fitur

- **Login** — Halaman login J&T Cargo dengan input email & password, tombol Login
- **Home** — Halaman utama menampilkan email user, tombol navigasi ke Profile dan Logout
- **Profile** — Halaman profile menampilkan email, tombol kembali ke Home

## Navigasi

```
LoginActivity ──(Login)──> HomeActivity ──(Lihat Profile)──> ProfileActivity
  ^                            ^                                   │
  │                            │                                   │
  └──(Logout/finish)───────────┘          └──(Kembali/finish)───────┘
```

## Tech Stack

- Kotlin
- AndroidX / ConstraintLayout
- Material Components
- Gradle (Kotlin DSL)
