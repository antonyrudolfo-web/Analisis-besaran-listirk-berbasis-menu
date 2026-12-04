# Analisis-besaran-listirk-berbasis-menu
Nama: Antony Rudolfo Dhiwi Tiro
Nim: 2609076046

Studi kasus
Seorang memiliki dua buah resistor, yaitu R1 sebesar 100 Ω dan R2 sebesar 50 Ω. Kedua resistor tersebut akan dihubungkan ke sumber tegangan 6 V dan dinyalakan selama 5 jam. Mahasiswa tersebut ingin mengetahui hambatan total, arus, daya, dan energi listrik yang dihasilkan jika resistor dirangkai secara seri maupun paralel, lalu membandingkan keduanya menggunakan program menu analisis besaran listrik.

Pada rangkaian seri, hambatan total diperoleh dengan menjumlahkan kedua resistor, yaitu 100 Ω + 50 Ω = 150 Ω. Arus yang mengalir dihitung dengan Hukum Ohm, yaitu I = 6 V / 150 Ω = 0,04 A. Daya yang dihasilkan adalah P = 6 V × 0,04 A = 0,24 W.

Pada rangkaian paralel, hambatan total dihitung dengan 1/Rtotal = 1/100 + 1/50 = 0,03, sehingga Rtotal ≈ 33,33 Ω. Arus yang mengalir menjadi I = 6 V / 33,33 Ω ≈ 0,18 A, dan dayanya P = 6 V × 0,18 A = 1,08 W. Jika rangkaian paralel dinyalakan selama 5 jam, energi yang digunakan adalah W = 1,08 W × 5 jam = 5,4 Wh atau 0,0054 kWh.

Berdasarkan hasil tersebut, dapat disimpulkan bahwa pada tegangan yang sama, rangkaian paralel memiliki hambatan total yang lebih kecil dibandingkan rangkaian seri. Akibatnya, arus dan daya pada rangkaian paralel lebih besar. Hasil perhitungan ini juga dapat digunakan untuk menguji kebenaran program, yaitu dengan memasukkan nilai yang sama ke dalam program dan membandingkan keluarannya dengan perhitungan manual.

Latar Belakang
Dalam bidang Teknik Elektro, pemahaman tentang besaran listrik merupakan dasar yang harus dikuasai. Besaran seperti tegangan, arus, hambatan, daya, dan energi saling berkaitan dan digunakan hampir di setiap perancangan maupun analisis rangkaian, mulai dari rangkaian sederhana di laboratorium sampai instalasi listrik di rumah dan industri.

Selama ini, perhitungan besaran listrik umumnya dilakukan secara manual dengan kalkulator. Cara ini cukup memakan waktu, terutama bila perhitungan dilakukan berulang kali atau melibatkan banyak resistor pada rangkaian seri dan paralel. Selain itu, perhitungan manual rentan terhadap kesalahan, misalnya salah memasukkan angka, salah memakai rumus, atau lupa bahwa hambatan paralel harus dihitung dengan kebalikannya. Kesalahan kecil di awal dapat menghasilkan kesimpulan yang keliru pada akhir perhitungan.

Perkembangan teknologi komputer memungkinkan proses tersebut dilakukan lebih cepat dan teliti melalui pemrograman. Java dipilih sebagai bahasa pemrograman karena sintaksnya terstruktur dan mudah dipahami, bersifat object-oriented, serta banyak digunakan dalam pembelajaran dasar algoritma dan pemrograman. Dengan Java, rumus-rumus kelistrikan dapat disusun menjadi program yang menerima masukan dari pengguna, memprosesnya, dan menampilkan hasil dengan jelas.

Oleh karena itu, dibuatlah program menu analisis besaran listrik berbasis Java yang mencakup Hukum Ohm (V = I × R), daya listrik (P = V × I), hambatan total rangkaian seri dan paralel, serta energi listrik (W = P × t). Dengan tampilan berbasis menu, pengguna dapat memilih perhitungan yang dibutuhkan tanpa harus mengingat semua rumus. Program ini juga menjadi sarana penerapan konsep dasar pemrograman seperti percabangan, perulangan, dan penggunaan fungsi (method), sekaligus membantu mahasiswa Teknik Elektro mempraktikkan keterkaitan antara teori kelistrikan dan pemrograman.

Algoritma
1. Mulai
2. Tampilkan menu (1 Hukum Ohm, 2 Daya, 3 Resistor Seri, 4 Resistor Paralel, 5 Energi, 0 Keluar)
3. Input pilihan
4. Jika pilihan 1, input dua nilai (V, I, atau R), hitung yang ketiga dengan V = I × R
5. Jika pilihan 2, input V dan I, hitung P = V × I
6. Jika pilihan 3, input nilai resistor, hitung Rtotal = R1 + R2 + ... + Rn
7. Jika pilihan 4, input nilai resistor, hitung 1/Rtotal = 1/R1 + 1/R2 + ... + 1/Rn
8. Jika pilihan 5, input P dan t, hitung W = P × t
9. Tampilkan hasil
10. Ulangi dari langkah 2 sampai pilihan 0
11. Selesai

<img width="363" height="1454" alt="image" src="https://github.com/user-attachments/assets/7e909b24-aa6e-4040-9dde-85f399be866b" />

