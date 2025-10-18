import kotlin.system.exitProcess

class Hero {
    var name: String ="неизвестный"
    var gender: String = "не указан"
    var role: String= "бродяга"
    var hp: Int = 100
    var mp: Int =50
    var level: Int = 20
    var element: String = "вода"
    fun sayHello(){
        println("я - $name , мой путь только начинается")
    }
    fun sayStats(){
        println("привет")
    }
    fun meditate(){
        println("$name медитиирует")
        mp+=20
        println("мана восстановалена текущая мана $mp")
    }
    fun showState(){
        println("имя $name | класс $role | хп $hp | мр $mp | левел $level | стихия $element")
    }
    fun takeDamage(){
        println("$name получает урон")
        hp -=10
        println("осталось здороья : $hp")
    }
    fun castSpell(){
        println("герой применяет магию $mp")
        mp-=10
        println("осталось маны $mp")
    }
    fun heal(){
        if (mp>10)
        {
            hp+=10
            println("здоровье $hp маны $mp")
        }
        else
        {
            println("недостаточно маны $mp")
        }

    }
    fun greet(name: String){
        println("привет $name")
    }
    fun takeDamage(amount : Int){
        println("$name получает $amount урона")
        hp -= amount
        if (hp <0) hp =0
        println("сталось здоворья $hp")
    }
    fun die(){
        if(hp==0){
            println("герой умер")
        }
    }
    fun attack(enemy: Enemy, damage:Int){
        println("$name атакует врага ${enemy.name}")
        enemy.takeDamage(damage)
    }
    fun castSpellOn ( enemy: Enemy , spellName: String , damage: Int ){
        println("$name использует заклинание $spellName против ${enemy.name}")
        if(element== enemy.element){
            println("стихии совпадают ! урон снижен")
            val reducedDamage = damage/2
            enemy.takeDamage(amount = reducedDamage)
        }else {
            enemy.takeDamage(amount = damage)
        }
        mp-=10
        if(mp<0)mp=0
        println("Осталось маны $mp")
    }
    fun duel(opponent: Hero){
        println("дуэль между $name и ${opponent.name} начинается")
        println("$name атакует первым")
        opponent.takeDamage(15)
        println("${opponent.name} отвечает")
        this.takeDamage(15)
        println("дуэль завершена")
        println("состояние героев")
        this.showState()
        opponent.showState()
    }




}