// Parent class (can be inherited because of `open`)
//In parent class
//You must write open before the function
//(because by default Kotlin does not allow overriding)
open class Dadaabu {
    open fun eat(){
      println("i eat Mangoes as a fruits");
    }
}
// Child class (inherits Dadaabu class)
//In child class
//You must write override
//(because you are changing the behaviour)
open class Abu : Dadaabu(){
    override fun eat(){
        println("i am here to learn overriding function in in heritence");
    }
}
class Mn: Abu(){
    override fun eat(){
        println("i eat waterMelon")
    }
}
fun main() {
    var munir=Mn();
    munir.eat();
}