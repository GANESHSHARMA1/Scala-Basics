package Basics

/**
 * Call By Name v/s Call By Value
 * */
object CBNvsCBV extends App {

  def callByName(x: Long): Unit = {
    println(s"by value: ${x}")
    println(s"by value: ${x}")
  }

  def callByValue(x: => Long): Unit = {
    println(s"by name: ${x}")
    println(s"by name: ${x}")
  }

  callByName(System.nanoTime())

  /**
   * by value: 665467254800
   * by value: 665467254800
   * */

  callByValue(System.nanoTime())

  /**
   * by name: 665523221500
   * by name: 665523949100
   * */

  // ----

  def infinite(): Int = 1 + infinite()
  def printFirst(x: Int, y: => Int): Unit = println(x)

//  printFirst(infinite(), 34) --> x will stuck in infinite loop
  // Exception in thread "main" java.lang.StackOverflowError
  //	at Basics.CBNvsCBV$.infinite(CBNvsCBV.scala:34)


  printFirst(34, infinite()) // Output: 34
  // As val y is not used so it will not be evaluated as it's callByName function and it will not stuck in infinite loop.
}
