package Basics

object Expressions extends App {

  val x: Int = 2 + 4 // Expression

  println(x)

  println(3 * 4 + 3) // Mathematical Operations
  // + - * / & | ^ << >> >>> (right shift with zero extension)

  println(34 == 23) // relational operations
  // == != > >= < <=

  println(!(23 == 23)) // Logical negation
  // ! && ||

  var aVariable: Int = 22
  aVariable += 12 // Also works with -= /= *=  ........ side effects
  println(aVariable)

  // Instructions (Do) v/s Expression (Value)

  // IF Expression
  var aCondition: Boolean = true
  var aConditionedValue = if(aCondition) 12 else 34 // Expression
  println(aConditionedValue)

  // While Loop
  var i = 0
  while (i < 10) {
    print(i + " ")
    i += 1
  }
  println()

  // NEVER WRITE THIS AGAIN.

  // Everything in Scala is an Expression

  val aWeiredValue: Unit = {aVariable = 3} // Unit === Void
  println(aWeiredValue) // It will print '()' as It's a side effect

  // Side Effects: println, whiles, reassigning


  // Code Block
  val aCodeBlock: String = { // Type is String as the last line is returning String value
    val y = 2
    val z = y + 3 // These Variables / Values are Scoped within this codeBlock

    if(z < 5) "Hello" else "Good Bye" // Last line will decide the Type of codeBlock
  }

    println(aCodeBlock) // It will print 'Good Bye' as codeBlock return the value of last line

  // Assignment

  // 1. What is the difference between "Hello World" and println("Hello World")

  // Answer: "Hello World" is just a text value (a String),
  // while println("Hello World") is a command/Unit method that prints that text on the screen.7


  // 2. What it will return
  val someValue = { // It's Boolean type and return true
    2 < 3
  }

  println(someValue) // print true

  // 3. What's the type of this and what it will return

  val someOtherValue = { // It will return '42' of type Int
    if(someValue) 239 else 344
    42
  }

  println(someOtherValue) // print 42
}
