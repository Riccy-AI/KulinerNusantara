# Kuliner Nusantara - Katalog Makanan Tradisional Indonesia 🇮🇩

**Kuliner Nusantara** adalah aplikasi Android katalog sederhana yang menampilkan berbagai macam makanan khas dari berbagai daerah di Indonesia. Aplikasi ini dibangun sebagai submission untuk kursus **"Belajar Membuat Aplikasi Android untuk Pemula"** di Dicoding Indonesia.

## 🌟 Fitur Utama
* **Daftar Kuliner**: Menampilkan daftar makanan nusantara menggunakan `RecyclerView` yang efisien.
* **Detail Makanan**: Menampilkan informasi lengkap (Foto, Nama, Deskripsi Singkat, dan Detail Sejarah/Cara Pembuatan) ketika salah satu item diklik.
* **Halaman Profil (About)**: Informasi diri pengembang sesuai dengan identitas di profil Dicoding.
* **Menu Bar**: Navigasi mudah untuk mengakses halaman profil pengembang.

## 🛠️ Komponen Android & Tech Stack
* **Language**: [Kotlin](https://kotlinlang.org/)
* **Layout**: XML (ConstraintLayout, LinearLayout)
* **UI Components**:
    * `RecyclerView` (untuk daftar list)
    * `CardView` (untuk mempercantik tampilan item)
    * `ActionBar` (dengan Options Menu)
* **Resource Handling**:
    * `Strings.xml` & `Arrays.xml` (untuk penyimpanan data teks secara eksternal)
    * `TypedArray` (untuk mengelola resource gambar dari XML)
* **Intent**:
    * Explicit Intent untuk berpindah ke halaman detail dengan membawa objek (Parcelable).
    * Explicit Intent untuk berpindah ke halaman About.

## 📸 Cara Menjalankan
1. Pastikan Anda memiliki **Android Studio** versi terbaru.
2. Clone repository ini ke komputer Anda.
3. Tunggu proses **Gradle Sync** hingga selesai.
4. Jalankan aplikasi menggunakan Emulator atau Perangkat Android asli.

## 🏗️ Struktur Project
```text
app/src/main/java/com/example/kulinernusantara/
├── Kuliner.kt              # Data Class (Parcelable)
├── ListKulinerAdapter.kt   # Adapter untuk RecyclerView
├── MainActivity.kt         # Halaman Utama (Daftar List)
├── DetailActivity.kt       # Halaman Detail Makanan
└── AboutActivity.kt        # Halaman Profil Pengembang