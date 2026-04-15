package Basics

import scala.annotation.tailrec

object Recursion extends App {

  // This factorial method will not run for big number as it will through Stack overflow error.
  def factorial(n: Int): Int = {
    if(n <= 1) 1
    else n * factorial(n - 1)
  }

  println(factorial(40))


  // This method will not through Stackoverflow exception as it is a tail recursion method
  // Which will use same Stack Frame and override the same Stack frame for upcoming data
  def anotherFactorialMethod(n: Int): BigInt = {

    @tailrec
    def factHelper(n: Int, accumulator: BigInt): BigInt = {
      if(n <= 1) accumulator
      else factHelper(n - 1, n * accumulator) // TAIL RECURSION = use the recursive call as the last expression
    }

    factHelper(n, 1)
  }

  /**
   * anotherFactorialMethod(10)
   * factHelper(10, 1)
   * factHelper(9, 10 * 1)
   * factHelper(8, 9 * 10 * 1)
   * factHelper(7, 8 * 9 * 10 * 1)
   * factHelper(6, 7 * 8 * 9 * 10 * 1)
   * ........
   * factHelper(2, 3 * 4 * 5 * .... 9 * 10 * 1)
   * factHelper(1, 2 * 3 * 4 * .....9 * 10 * 1)
   * return => 2 * 3 * 4 * .....9 * 10 * 1
   * */

  println(anotherFactorialMethod(500))



  // NOTE: When you need Loops. use Tail recursion

  // Exercise
  // 1. Concatenate a string n times

  @tailrec
  def concateHelper(n: Int, aString: String, result: String): String = {
    if(n <= 0) result
    else concateHelper(n - 1, aString, aString + result)
  }

  println(concateHelper(5, "Ganesh", ""))


  // 2. IsPrime Method using Tail Recursion
  def isPrime(n: Int): Boolean = {

    @tailrec
    def primeHelper(t: Int, isStillPrime: Boolean): Boolean = {
      if (!isStillPrime) false
      else if (t <= 1) true
      else primeHelper(t - 1, n % t != 0 && isStillPrime)
    }

    primeHelper(n / 2, true)
  }

  println(isPrime(344))

  // 3. Fibonacci Method using Tail Recursion
  def fibo(n: Int): Int = {

    @tailrec
    def fiboHelper(i: Int, last: Int, nextToLast: Int): Int = {
      if(i >= n) last
      else fiboHelper(i + 1, last + nextToLast, last)
    }

    if(n <= 2) 1
    else fiboHelper(2, 1, 1)
  }

  println(fibo(8))
}
