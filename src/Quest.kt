class Quest {
    var title: String = "безымянное задание"
    var duration: Int = 1
    var reward: Int = 100
    var difficuly: String = "легкий"

    fun init(title: String, duration: Int, reward: Int, difficulty: String) {
        this.title = title
        this.duration = duration
        this.reward = reward
        this.difficuly = difficuly
    }


    fun printInfo() {
        println("Название квеста ${this.title} врямя выполнения ${this.duration} награда ${this.reward} золотых Уровнь сложности ${this.difficuly}")
    }

    val quest = mutableListOf<Quest>()

}