package com.example.thuyhang_ktlythuyet

data class DonHang (
    val maDon_2215: String,
    var tenKhachHang_2215: String,
    var soLuong_2215: Int,
    val tenVietTat_2215: String,
    val nhomPhamLoai_2215: String
)
fun String.chuaHoTen_2215(): String{
    return this.trim()
}
fun String.vietTatTen_2215(): String{
    return this.trim()
        .split(Regex("\\s+"))
        .filter { it.isEmpty() }
        .joinToString({ " " } {it.first().uppercaseChar().toString()})
}
object QuyTacDon_2215{
    fun toMaDon_2215(soThuTu: Int) : String{
        return "D$soThuTu"
    }
    fun phanLoai_2215(soLuong: Int): String{
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lơn"
            else -> "Không hợp lệ"
        }
    }
}

