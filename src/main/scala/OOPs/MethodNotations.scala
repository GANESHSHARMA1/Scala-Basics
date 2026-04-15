package OOPs

import scala.language.postfixOps

object MethodNotations extends App {

  class Person(val name: String, favouriteMovie: String, val age: Int) {

    def like(movie: String): Boolean = movie == favouriteMovie
    def HangOutWith(person: Person): String = s"${this.name} is hanging out with ${person.name}"
    def +(person: Person): String = s"${this.name} and ${person.name} are friends"
    def unary_! : String = s"$name, what the heck!" // prefix notation (unary operator)
    def isAlive: Boolean = true // postfix notation (no parameters)
    def apply(): String = s"Hi, my name is $name and I like $favouriteMovie" // apply method
    def +(title: String): String = s"${this.name} ($title)" // method overloading
    def +(person: Person): Double = (this.age + person.age) / 2.0 // method overloading
  }

  private val harry = new Person("Harry", "Inception", 23)
  println(harry.like("Inception")) // true
  println(harry like "Inception") // true (infix notation)
  // Infix notation only works with methods that have a single parameter
  // Infix notation = operator notation (syntactic sugar)

  private val porter = new Person("Porter", "Fight Club", 25)
  println(harry.HangOutWith(porter)) // Harry is hanging out with Porter
  println(harry HangOutWith porter) // Harry is hanging out with Porter (infix notation)

  // Operators in Scala
  println(harry + porter) // Harry and Porter are friends
  println(harry.+(porter)) // Harry and Porter are friends (prefix notation)

  println(1 + 2) //3
  println(1.+(2)) //3 (prefix notation)

  // ALL Operators in Scala are methods

  // prefix notation
  val x = -1 // equivalent to 1.unary_-
  val y = 1.unary_- // equivalent to -1
  // unary operators are special in Scala, they have to be defined with the prefix "unary_"
  // unary_ prefix only works with +, -, ~, !

  println(!harry) // Harry, what the heck!
  println(harry.unary_!) // Harry, what the heck!

  // Postfix notation
  // It only works with methods that have no parameters
  println(harry.isAlive)
  println(harry isAlive) // Postfix notation

  // apply method
  println(harry.apply()) // Hi, my name is Harry and I like Inception
  println(harry()) // Hi, my name is Harry and I like Inception (apply method can be called with parentheses)

  // Note: If you want to use postfix notation, you need to import scala.language.postfixOps

  // Exercises:
  // 1. Overload the + operator to concatenate the names of two Person objects
  // harry + "Porter" => "Harry Porter"
  println(harry + "Porter") // Harry (Porter)

  // 2. Add an age field to the Person class and overload the + operator to return the average age of two Person objects
  // harry + porter => 24 (if harry is 23 and porter is 25)
  println(harry + porter) // Harry and Porter are friends and their average age is 24

  // 3. Add a unary + operator to the Person class that increments the age of the person by 1
  // +harry => harry with age incremented by 1

  // 4. apply method that takes an age and returns a new Person with the same name and favourite movie but with the given age
  // harry(24) => new Person with name "Harry", favourite movie "Inception" and age 24

  // 5. Add a method called "learns" that takes a string parameter representing a programming language and returns a string indicating that the person is learning that language
  // harry learns "Scala" => "Harry is learning Scala"

}
