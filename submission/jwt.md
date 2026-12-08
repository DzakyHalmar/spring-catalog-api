# JWT Authentication – Week 12

## Question 1: Mengapa JWT lebih baik daripada session-based authentication?

JWT memiliki kelebihan dibandingkan session-based authentication karena bersifat stateless. Pada session-based authentication, server harus menyimpan informasi session pengguna untuk mengetahui status login. Sementara itu, JWT menyimpan informasi identitas dan masa berlaku dalam token yang ditandatangani oleh server.

Dengan JWT, client cukup mengirimkan token melalui header `Authorization: Bearer` pada setiap request yang membutuhkan autentikasi. Server kemudian memvalidasi token tanpa harus mencari data session. Pendekatan ini membuat autentikasi lebih mudah digunakan pada REST API dan mendukung aplikasi yang memiliki banyak client, seperti web dan mobile.

## Question 2: Mengapa secret key harus disimpan di environment variable, bukan di application.properties?

Secret key digunakan untuk membuat dan memvalidasi tanda tangan JWT. Jika secret key ditulis langsung di `application.properties`, nilai tersebut berisiko ikut terunggah ke repository GitHub dan diketahui orang lain.

Dengan menyimpan secret key di environment variable, nilai rahasia dapat dipisahkan dari source code. File `application.properties` cukup menyimpan referensi konfigurasi seperti `app.jwt.secret=${JWT_SECRET}`. Dengan demikian, secret dapat dikelola secara lebih aman dan tidak perlu dimasukkan ke dalam repository.

## Question 3: Mengapa JwtAuthenticationFilter harus berjalan sebelum UsernamePasswordAuthenticationFilter?

JwtAuthenticationFilter harus berjalan sebelum UsernamePasswordAuthenticationFilter agar token JWT dapat diperiksa lebih awal dalam alur Spring Security.

Filter JWT bertugas membaca header `Authorization`, mengambil Bearer Token, memvalidasi token, dan menyimpan identitas pengguna ke dalam `SecurityContext` jika token valid. Dengan urutan tersebut, Spring Security sudah dapat mengetahui status autentikasi pengguna ketika memproses aturan keamanan endpoint.

## Question 4: Mengapa endpoint `/api/auth/**` harus public, sedangkan `/api/products/**` harus authenticated?

Endpoint `/api/auth/**` harus public karena pengguna perlu melakukan login terlebih dahulu untuk mendapatkan JWT. Jika endpoint login juga diwajibkan menggunakan token, pengguna baru tidak akan bisa mendapatkan token untuk memulai proses autentikasi.

Sementara itu, endpoint `/api/products/**` harus authenticated karena berisi operasi pengelolaan data produk, seperti GET, POST, PUT, dan DELETE. Dengan mewajibkan autentikasi, hanya pengguna yang memiliki token JWT valid yang dapat mengakses endpoint tersebut.

## Question 5: Mengapa token yang sudah dikirim dari browser masih valid setelah logout di frontend?

Token JWT masih dapat digunakan setelah logout di frontend karena sistem menggunakan konsep stateless authentication. Ketika pengguna logout, frontend hanya menghapus token dari `localStorage` dan mengarahkan browser kembali ke halaman login.

Penghapusan tersebut tidak menghapus atau mencabut token yang sebelumnya sudah dibuat oleh backend. Selama token masih memiliki signature yang valid dan belum melewati waktu kedaluwarsa (expiration), backend tetap dapat menerimanya.

Oleh karena itu, logout pada praktik ini hanya menghapus token dari browser, bukan mencabut token di server. Token pada praktik ini memiliki masa berlaku 24 jam sesuai konfigurasi `JwtUtils`.
