package Basics

object ValuesVariablesTypes extends App {

  // Values -> These are Immutables
  val x: Int = 21 // val name: Type (can be inferred)
  println(x)

  // Other Types
  val name: String = "Ganesh Sharma"
  val age: Int = 24
  val aBoolean: Boolean = true
  val aChar : Char = 'a'
  val aShort: Short = 1214
  val aLong: Long = 242325454L
  val aFloat: Float = 121.89f
  val aDouble: Double = 233.22


  // Variables -> These are Mutable

  var y = 11 // Compiler can infer Types when omitted
  println(y)

  y = 23
  println(y)

}
