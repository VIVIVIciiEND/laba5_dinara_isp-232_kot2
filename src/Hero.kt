class Hero {
    var name: String ="неизвестный"
    var gender: String = "не указан"
    var role: String= "бродяга"
    var hp: Int = 100
    var mp: Int =50
    var level: Int = 20
    var element: String = "вода"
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




}