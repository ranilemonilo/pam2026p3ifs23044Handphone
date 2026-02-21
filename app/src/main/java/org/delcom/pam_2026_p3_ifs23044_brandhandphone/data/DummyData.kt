package org.delcom.pam_2026_p3_ifs23044_brandhandphone.data

import org.delcom.pam_2026_p3_ifs23044_brandhandphone.R

object DummyData {
    fun getPhonesData(): List<PhoneData> {
        return listOf(
            PhoneData(
                nama = "Huawei",
                gambar = R.drawable.huawei,
                deskripsi = "Huawei adalah brand smartphone asal China yang dikenal dengan kamera Leica berkualitas tinggi dan ekosistem HarmonyOS.",
                spesifikasi = "Prosesor Kirin, Kamera Leica, HarmonyOS, Baterai besar, Layar OLED.",
                harga = "Mulai dari Rp 3.000.000"
            ),
            PhoneData(
                nama = "iPhone 15",
                gambar = R.drawable.iphone15,
                deskripsi = "iPhone 15 adalah smartphone flagship Apple dengan chip A16 Bionic, Dynamic Island, dan kamera 48MP.",
                spesifikasi = "Chip A16 Bionic, Kamera 48MP, Dynamic Island, USB-C, iOS 17.",
                harga = "Mulai dari Rp 14.000.000"
            ),
            PhoneData(
                nama = "Nothing",
                gambar = R.drawable.nothing,
                deskripsi = "Nothing Phone hadir dengan desain transparan unik dan antarmuka Nothing OS yang bersih dan minimalis.",
                spesifikasi = "Snapdragon 8 Gen 2, Glyph Interface, Nothing OS, Layar AMOLED 120Hz.",
                harga = "Mulai dari Rp 8.000.000"
            ),
            PhoneData(
                nama = "OPPO",
                gambar = R.drawable.oppo,
                deskripsi = "OPPO adalah brand asal China yang terkenal dengan teknologi pengisian daya cepat SUPERVOOC dan kamera selfie berkualitas.",
                spesifikasi = "MediaTek Dimensity / Snapdragon, SUPERVOOC Charging, ColorOS, Kamera 50MP.",
                harga = "Mulai dari Rp 2.500.000"
            ),
            PhoneData(
                nama = "Pixel 8",
                gambar = R.drawable.pixel8,
                deskripsi = "Google Pixel 8 menggunakan chip Tensor G3 buatan Google sendiri dan unggul dalam fitur AI serta fotografi komputasional.",
                spesifikasi = "Google Tensor G3, Android 14, Magic Eraser, Kamera 50MP, 7 tahun update.",
                harga = "Mulai dari Rp 11.000.000"
            ),
            PhoneData(
                nama = "Realme",
                gambar = R.drawable.realme,
                deskripsi = "Realme menawarkan smartphone dengan spesifikasi tinggi di harga yang terjangkau, cocok untuk anak muda.",
                spesifikasi = "Snapdragon / Dimensity, Layar 120Hz, Baterai 5000mAh, Kamera 108MP.",
                harga = "Mulai dari Rp 1.500.000"
            ),
            PhoneData(
                nama = "ROG Phone",
                gambar = R.drawable.rog,
                deskripsi = "ASUS ROG Phone adalah smartphone gaming dengan prosesor tertinggi, pendingin aktif, dan layar refresh rate tinggi.",
                spesifikasi = "Snapdragon 8 Gen 3, Layar 165Hz, AirTrigger, ROG UI, Baterai 6000mAh.",
                harga = "Mulai dari Rp 12.000.000"
            ),
            PhoneData(
                nama = "Samsung S24",
                gambar = R.drawable.s24,
                deskripsi = "Samsung Galaxy S24 hadir dengan fitur Galaxy AI, prosesor Snapdragon 8 Gen 3 dan kamera 200MP yang luar biasa.",
                spesifikasi = "Snapdragon 8 Gen 3, Galaxy AI, Kamera 200MP, One UI 6.1, Layar Dynamic AMOLED.",
                harga = "Mulai dari Rp 13.000.000"
            ),
            PhoneData(
                nama = "Vivo",
                gambar = R.drawable.vivo,
                deskripsi = "Vivo dikenal dengan inovasi kamera selfie pop-up dan teknologi pengisian daya Flash Charge yang sangat cepat.",
                spesifikasi = "MediaTek Dimensity, Flash Charge 120W, Kamera 50MP, FunTouch OS.",
                harga = "Mulai dari Rp 2.000.000"
            ),
            PhoneData(
                nama = "Xiaomi 14",
                gambar = R.drawable.xiaomi14,
                deskripsi = "Xiaomi 14 adalah flagship Xiaomi dengan kamera Leica, prosesor Snapdragon 8 Gen 3 dan desain premium.",
                spesifikasi = "Snapdragon 8 Gen 3, Kamera Leica 50MP, MIUI 15, Layar AMOLED 120Hz, 90W HyperCharge.",
                harga = "Mulai dari Rp 12.000.000"
            ),
        )
    }
}