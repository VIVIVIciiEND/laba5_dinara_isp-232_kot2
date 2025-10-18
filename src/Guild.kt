fun main(){
    val quest = Quest()
    print("введите название квеста")
    val title = readln()
    print("введите время выполнения( в часах)")
    val duration = readln().toInt()
    print("введите нагараду ( в монетах)")
    val reward = readln().toInt()
    print("введите уровнь сложности")
    val difficulty = readln()

    quest.title = titlee
    quest.duration = duration
    quest.reward = reward
    quest.difficuly = difficulty

    println("название квеста ${quest.title}  время выполнения ${quest.duration} награда ${quest.reward} золотых уровень сложности ${quest.difficuly}")

    quest.printInfo()
    quest.init("охота на тролл", 3, 500, "средний")
    quest.init("охота на тролл", 500, 3, "средний")

    quest.init(
        title = "охота на тролля",
        reward = 500,
        duration = 3,
        difficulty = "средний"
    )
}