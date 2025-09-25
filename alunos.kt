class Aluno(val nome: String, private val nota1: Double, private val nota2: Double) {


    fun calcularMedia(): Double {
        return (nota1 + nota2) / 2
    }

    fun mostrarResultado() {
        val media = calcularMedia()
        println("Aluno: $nome")
        println("Média: %.2f".format(media))
        if (media >= 7.0) {
            println("Status: Aprovado.")
        } else {
            println("Status: Reprovado.")
        }
        println()
    }
}

fun main() {

    val aluno1 = Aluno("Ana", 8.0, 7.5)
    val aluno2 = Aluno("Bruno", 6.0, 5.5)
    val aluno3 = Aluno("Carla", 9.0, 8.0)

    aluno1.mostrarResultado()
    aluno2.mostrarResultado()
    aluno3.mostrarResultado()
}
