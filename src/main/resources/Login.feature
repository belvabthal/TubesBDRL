Feature: Autentikasi Pengguna
    
    Scenario: Login berhasil
        Given pengguna ada di halaman login
        When pengguna memasukkan email "admin@kampus.com"
        Then sistem mengarahkan ke halaman dashboard

Scenario: Login gagal
    Given pengguna ada di halaman login
    When pengguna memasukkan email "salah@kampus.com"
    Then sistem menampilkan pesan error