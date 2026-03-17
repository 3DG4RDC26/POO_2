package interfaz

interface Calculadora {
    fun add(num1: Int, num2: Int): Int

    fun max(num1: Int, num2: Int): Int

    fun mix(num1: Int, num2: Int): Int
}

class MiCalx: Calculadora {
    override fun add(num1: Int, num2: Int): Int {
        return num1 + num2
    }

    override fun max(num1: Int, num2: Int): Int {
        if(num1 > num2) return num1
        else return num2
    }

    override fun mix(num1: Int, num2: Int): Int {
        if (num1 < num2) return num1
        else return num2
    }
}

fun main(args: Array<String>) {
    val calc = MiCalx()
    println(calc.add(2, 3))
    println(calc.max(6, 3))
    println(calc.mix(1, 3))
}