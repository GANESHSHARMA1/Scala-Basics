package Basics

object DefaultArgs extends App {

  // Passing Default Args
  def rcFact(n: Int, acc: Int = 1): Int = {
    if(n <= 1) acc
    else rcFact(n - 1, n * acc)
  }

  println(rcFact(10)) // Print '3628800' as acc has default args which can be overridden

  def printPicture(format: String = "jpg", width: Int = 800, height: Int = 800) =
    println("Saving Picture")

  // println(printPicture(800)) --> It will return "Type Mismatch Error" as compiler will confused to pass this
  // value to it's particular arg. So, compiler will assign it to first arg

  printPicture(width = 800) // Passing Naming Args; In naming argument we can pass args in different order
}
