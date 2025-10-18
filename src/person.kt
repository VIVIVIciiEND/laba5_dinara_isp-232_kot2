fun main(){
//    val naruto: Hero = Hero()
//    naruto.name="наруто узумаки"
//    naruto.gender="муж"
//    naruto.role="хокаге"
//    naruto.hp= 200
//    naruto.mp= 150
//    println("${naruto.name}\n ${naruto.gender}\n${naruto.role}\n${naruto.hp}\n${naruto.mp}")
//    val lufi = Hero()
//    lufi.name="монке д луфи"
//    lufi.gender="муж"
//    lufi.role="пират"
//    lufi.hp= 200
//    lufi.mp= 150
//    println("${lufi.name}\n ${naruto.gender}\n${naruto.role}\n${naruto.hp}\n${naruto.mp}")
//    val satoru =Hero()
//    satoru.name="годжо статору"
//    satoru.gender="муж"
//    satoru.role="маг проклятий"
//    satoru.hp= 160
//    satoru.mp= 300
//    println("${satoru.name}\n ${satoru.gender}\n${satoru.role}\n${satoru.hp}\n${satoru.mp}")
//    val hero= Hero()
//    println("введите имя героя")
//    hero.name = readln()
//    println("введите пол героя")
//    hero.gender = readln()
//    println("введите класс героя")
//    hero.role = readln()
//    println("введите роль")
//    hero.hp = readln().toInt()
//    println("введите здоворье героя")
//    hero.mp = readln().toInt()
//    println("введите ману героя")
//    hero.level = readln().toInt()
//    println("введите уровень")
//    hero.element = readln()
//    println("стихия")
//    hero.sayStats()
//    hero.showState()
//    hero.meditate()
//    hero.takeDamage()
//    repeat(10){
//        hero.castSpell()
//    }
//    hero.greet(name=hero.name)
//    hero.greet(name="наруто")
//    hero.takeDamage(amount = 30)
//    hero.takeDamage(amount = 20)
//    println("${hero.name}\n ${hero.gender}\n${hero.role}\n${hero.hp}\n${hero.mp}\n${hero.level}\n${hero.element}")
    val naruto = Hero()
    naruto.name="наруто"
    naruto.role = "шиноби"
    naruto.element="ветер"
    naruto.mp=100

    val kakashi = Hero()
    kakashi.name = "какаши"
    kakashi.role = "шиноби"
    kakashi.element = "молния"
    kakashi.mp = 100

    val orochimaru = Enemy()
    orochimaru.name = "Орочимару"
    orochimaru.element="ветер"
    naruto.showState()

    naruto.castSpellOn(enemy = orochimaru,"расенган" , 30)
    naruto.duel(opponent = kakashi)

//    println("Наруто увидел вырага ${orochimaru.name} его здоровье - ${orochimaru.hp}")
//    naruto.attack(orochimaru,25)

}