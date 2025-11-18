Feature: Proses Checkout Barang Elektronik

    Scenario: Checkout sukses dengan satu item
        Given pengguna berada di halaman "Keranjang Belanja"
        When pengguna memilih barang "iPhone 15 Pro"
        When pengguna menekan tombol "Bayar Sekarang"
        Then sistem memverifikasi stok tersedia
        Then sistem mengarahkan ke halaman "Pembayaran"

    Scenario: Validasi kode voucher diskon
        Given pengguna memiliki total belanja "Rp 15.000.000"
        When pengguna memasukkan kode voucher "HEMAT50"
        Then sistem memotong total harga menjadi "Rp 7.500.000"
        Then sistem menampilkan pesan "Voucher Berhasil Dipakai"

    Scenario: Gagal checkout karena saldo tidak cukup
        Given pengguna memilih metode pembayaran "Dompet Digital"
        Given saldo pengguna saat ini "Rp 50.000"
        When pengguna mencoba membayar tagihan "Rp 100.000"
        Then sistem menolak transaksi
        Then sistem menampilkan pesan error "Saldo Tidak Mencukupi"

    Scenario: Skenario dengan nama yang sangat panjang dan kompleks untuk menguji generator nama method
        Given pengguna melakukan tindakan yang kompleks
        Then sistem harus menangani nama fungsi ini dengan benar tanpa error