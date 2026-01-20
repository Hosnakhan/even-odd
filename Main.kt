//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    print("enter an Integer:")
    val number = readLine()!!.toInt()
    if (number % 2 == 0) {
        print("even")
    } else {
        print("odd")
    }
}