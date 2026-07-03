//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("escolha um numero")
    var numero = readLine()!!.toInt()

    if (numero % 2 == 0) {
        println("o numero $numero, é par")
    }
    else {
        println("o numero $numero, é impar")
    }


}