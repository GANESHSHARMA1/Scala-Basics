package Basics

import scala.annotation.tailrec

object Functions extends App {

  def aFunction(a: String, b: Int): String =
    a + " " + b

  println(aFunction("Ganesh", 23))

  def aParameterlessFunction: Int = 23
  println(aParameterlessFunction)

  def aRepeatedFunction(a: Int, b: String): String = {
    if(a == 1) b
    else b + aRepeatedFunction(a - 1, b)
  }

  println(aRepeatedFunction(5, "Ganesh"))

  // WHEN YOU NEED LOOPS, USE RECURSION.

  // If we don't want to do computation and
  // just want to console or print or display something on Screen -> Side Effect
  def aFunctionWithSideEffect(aString: String): Unit = println(aString)
  aFunctionWithSideEffect("Ganesh Sharma")

  // Auxiliary Function
  def aBigFunction(n: Int): Int = {
    def aSmallFunction(a: Int, b : Int): Int = a + b

    aSmallFunction(n, n -1)
  }

  println(aBigFunction(23))

  // A Greeting Function
  def aGreetingFunction(name: String, age: Int): String =
    s"Hi! My name is $name and I'm $age years old."

  println(aGreetingFunction("Ganesh", 24))

  // A Factorial Function
  def aFactorialFunction(n: Int): Int = {
    if(n <= 0) 1
    else n * aFactorialFunction(n - 1)
  }

  println(aFactorialFunction(5))

  // A Fibonacci Function
  def aFibonacciFunction(n: Int): Int = {
    if(n <= 1) 1
    else aFibonacciFunction(n - 1) + aFibonacciFunction(n - 2)
  }

  println(aFibonacciFunction(7))

  // Check if a number is prime or not
  def isPrime(n: Int): Boolean = {
    @tailrec
    def isPrimeUntil(t: Int): Boolean = {
      if(t <= 1) true
      else n % t != 0 && isPrimeUntil(t - 1)
    }

    isPrimeUntil(n / 2)
  }

  println(isPrime(7))
}
