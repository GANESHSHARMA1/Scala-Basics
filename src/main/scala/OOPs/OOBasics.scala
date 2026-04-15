package OOPs

object OOBasics extends App {

  val person = new Person
  println(person)

  val person2 = new Person2("Ganesh", 24)
  // println(person2.age) // age cannot be accessed as it's a parameter not a val

  val person3 = new Person3("Ganesh", 24)
  println(person3.age) // 24
  println(person3.x)
  person3.greet("Ramesh")
  person3.greet()


  val author = new Writer("Ganesh", "Sharma", 2001)
  val anotherAuthor = new Writer("Ganesh", "Sharma", 2001)
  val novel = new Novel("Give and Take", 2024, author)

  println(author.fullName) // Ganesh Sharma
  println(novel.authorAge) // 23
  println(novel.isWrittenBy(author)) // true
  println(novel.isWrittenBy(anotherAuthor)) // false


  val counter = new Counter
  println(counter.inc.print) // 1
  println(counter.inc.inc.print) // 2
  println(counter.dec(10).print) // -10
  println(counter.inc(10).print) // 10

}

class Person

class Person2(name: String, age: Int) // Constructor
// class Parameters are NOT FIELDS

// Constructor with val
class Person3(name: String, val age: Int) {
  // Body
  val x: Int = 3

  println(x + 2)

  // method
  def greet(name: String): Unit = println(s"${this.name} says: Hello $name") // Ganesh says: Hello Ramesh
  // this.name represent top level variable

  // method overloading
  def greet(): Unit = println(s"Hello $name") // Hello Ganesh

  // multiple constructors
  def this(name: String) = this(name, 0) // Auxiliary constructor

  def this() = this("Mahesh")
}

/*
* Novel and Writer

Writer : firstName, surName, year
  - method fullName

Novel : name, year of release, author
 - authorAge
 - isWrittenBy(author)
 - copy(new year of release) = new Instance of Novel

* */

class Writer(firstName: String, surName: String, val year: Int) {

  def fullName: String = s"$firstName $surName"
}

class Novel(name: String, yearOfRelease: Int, author: Writer) {

  def authorAge: Int = yearOfRelease - author.year

  def isWrittenBy(author: Writer): Boolean = author == this.author

  def copy(newYear: Int): Novel = new Novel(name, newYear, author)
}


/*
Counter Class
  - receives an int value
  - method current count
  - method to increment/decrement => new Counter
  - overload int/dec to receive an amount
* */

class Counter(val count: Int = 0) {

  def inc = {
    println("Incrementing..")
    new Counter(count + 1)
  }

  def dec = {
    println("Decrementing..")
    new Counter(count - 1)
  }

  def inc(n: Int): Counter = {
    if(n <= 0) this
    else inc.inc(n - 1)
  }

  def dec(n: Int): Counter = {
    if(n <= 0) this
    else dec.dec(n - 1)
  }

  def print: Int = count
}