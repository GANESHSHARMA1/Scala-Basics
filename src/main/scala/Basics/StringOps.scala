package Basics

object StringOps extends App {

  val str: String = "Hello! I'm Ganesh"

  println(str) // Hello! I'm Ganesh
  println(str.charAt(5)) // !
  println(str.substring(4, 9)) // o! I'
  println(str.split(" ").toList) // List(Hello!, I'm, Ganesh)
  println(str.replace("!", ",")) // Hello, I'm Ganesh
  println(str.toLowerCase()) // hello! i'm ganesh
  println(str.reverse) // hsenaG m'I !olleH
  println(str.take(3)) // Hel

  val aString: String = "2"
  val aNum: Int = aString.toInt
  println(aNum) // 45

  // Prepend and append
  println('a' +: aString :+ 'z') // a2z

  // String Interpolation

  // S - Interpolation
  val name: String = "Ganesh"
  val age: Int = 34
  val greeting: String = s"Hello! my name is $name and I'm $age years old"
  val anotherGreeting: String = s"Hello! my name is $name and I will be ${age + 1} yrs old"

  println(greeting)
  println(anotherGreeting)

  // F - Interpolation
  val speed: Float = 2.3f
  val myth: String = f"$name can eat $speed%2.2f burgers per minute" 
  println(myth) // Ganesh can eat 2.30 burgers per minute

  // raw Interpolation
  println(raw" This \n will not add new line") // This \n will not add new line
  // It will ignore escape characters inside in the String
}
