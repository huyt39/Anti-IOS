import kotlin.math.abs

//class phan so
class PhanSo(var tu: Int = 1, var mau: Int = 1){
    //phuong thuc nhap phan so tu ban phim, tu va mau khong duoc = 0
    //nhap tu so
    fun nhap(){
        do {
            print("nhap tu so: ")
            tu = readln().toInt()
            if(tu == 0){
                println("nhap lai tu so: ")
            }
        } while (tu == 0)
        //nhap mau so
        do {
            print("nhap mau so: ")
            mau = readln().toInt()
            if(mau == 0){
                println("nhap lai mau so: ")
            }
        } while (mau == 0)
    }

    //phuong thuc in phan so ra man hinh
    fun inPhanSo(){
        println("$tu/$mau")
    }

    //phuong thuc toi gian phan so
    fun toiGian(){
        val ucln = gcd(abs(tu), abs(mau))
        tu /= ucln
        mau /= ucln
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    //tim uoc chung lon nhat
    private fun gcd(a: Int, b: Int): Int{
        return if (b == 0) a else gcd(b, a % b)
    }

    //phuong thuc so sanh voi 1 phan so khac
    fun soSanh(phanSoKhac: PhanSo): Int{
        val lhs = tu * phanSoKhac.mau
        val rhs = phanSoKhac.tu * mau
        return when {
            lhs < rhs -> -1
            lhs == rhs -> 0
            else -> 1
        }
    }

    //phuong thuc tinh tong voi 1 phan so
    fun Sum(phanSoKhac: PhanSo): PhanSo{
        val tu = tu * phanSoKhac.mau + phanSoKhac.tu * mau
        val mau = mau * phanSoKhac.mau
        val ketQua = PhanSo(tu, mau)
        ketQua.toiGian()
        return ketQua
    }
}

fun main() {
    print("so luong phan so: ")
    val n = readln().toInt()
    val arr = Array(n) { PhanSo() }

    //nhap mang phan so
    for (i in 0 until n){
        println("phan so thu ${i + 1}:")
        arr[i].nhap()
    }

    //in mang phan so
    println("\nmang phan so:")
    arr.forEach { it.inPhanSo() }

    //toi gian cac phan tu cua mang va in
    println("\nmang phan so toi gian:")
    arr.forEach {
        it.toiGian()
        it.inPhanSo()
    }

    //tong phan so va in
    var sum = PhanSo(0, 1)
    arr.forEach { sum = sum.Sum(it) }
    println("\ntong phan so: ${sum.tu}/${sum.mau}")

    //tim phan so lon nhat
    var max = arr[0]
    for (i in 1 until n) {
        if (arr[i].soSanh(max) == 1) {
            max = arr[i]
        }
    }
    println("\nphan so lon nhat: ${max.tu}/${max.mau}")

    //sap xep mang theo thu tu giam dan
    arr.sortWith { a, b -> b.soSanh(a) }
    println("\nmang phan so giam dan:")
    arr.forEach { it.inPhanSo() }
}
