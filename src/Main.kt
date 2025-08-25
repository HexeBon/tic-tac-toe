package tictactoe

fun fieldStatus(field: MutableList<MutableList<Char>>) {
    // вывод поля на экран
    println("---------")
    println("| ${field[0][0]} ${field[0][1]} ${field[0][2]} |")
    println("| ${field[1][0]} ${field[1][1]} ${field[1][2]} |")
    println("| ${field[2][0]} ${field[2][1]} ${field[2][2]} |")
    println("---------")
}
fun checkGameStatus(field: MutableList<MutableList<Char>>): String {
    // считаем количество Х и О
    var xCount = field.flatten().count { it == 'X' }
    var oCount = field.flatten().count { it == 'O' }

    // проверяем, не слишком ли много Х или О
    if (kotlin.math.abs(xCount - oCount) > 1) return ("Невозможно")

    val lines = mutableListOf<MutableList<Char>>() // создаем новый список со всеми вариантами
    lines.addAll(field) // добавляем все строки
    for (col in 0..2) lines.add(mutableListOf(field[0][col], field[1][col], field[2][col])) // добавляем все столбцы
    lines.add(mutableListOf(field[0][0], field[1][1], field[2][2])) // добавляем одну диагональ
    lines.add(mutableListOf(field[0][2], field[1][1], field[2][0])) // добавляем вторую диагональ

    val xWins = lines.any { it.all { c -> c == 'X' } }
    val oWins = lines.any { it.all { c -> c == 'O' } }

    if (xWins && oWins) return ("Невозможно")
    if (xWins) return ("X победил")
    if (oWins) return ("O победил")
    return if (field.flatten().none { it == ' ' }) "Draw" else "Игра не окончена"
}

fun makeMove(field: MutableList<MutableList<Char>>, player: Char) {
    // проверяем, возможен ли ход и делаем ход
    while (true) {
        var input = readln().split(" ")

        val row = input[0].toIntOrNull()
        val col = input[1].toIntOrNull()

        if (row == null || col == null) {
            println("Ты можешь выбрать только цифры!")
            continue
        }

        if (row !in 1..3 || col !in 1..3) {
            println("Координаты должны быть от 1 до 3!")
            continue
        }

        if (field[row -1][col -1] != ' ') {
            println("Эта ячейка занята! Выбери другую!")
            continue
        }

        field[row -1][col -1] = player
        break
    }


}

fun main() {
    val inputField = MutableList(9) { ' ' }
    val field = inputField.chunked(3).map { it.toMutableList()}.toMutableList()
    var player = 'X'

    fieldStatus(field)

    while (checkGameStatus(field) == "Игра не окончена") {
        makeMove(field, player)
        fieldStatus(field)
        player = if (player == 'X') 'O' else 'X'
    }

    println(checkGameStatus(field))
}
