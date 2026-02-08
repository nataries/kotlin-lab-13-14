# Лабораторная работа №13-14. Коллекции, обобщения и функциональный стиль в Kotlin
## Описание
Данная лабораторная работа посвящена изучению продвинутых возможностей языка Kotlin,
которые активно используются при разработке Android-приложений.

В рамках работы рассматриваются:
- обобщённые типы (Generics);
- коллекции Kotlin;
- функции высшего порядка;
- extension-функции;

Все примеры ориентированы на практическое применение и подготовку к разработке
мобильных приложений.
## Как запустить проект
1. Клонируйте репозиторий:
```bash
git clone <URL_репозитория>
```
## Обобщённые классы (Generics)
Когда у свойства может быть разный тип данных, но логика класса остаётся
одинаковой, в Kotlin используется generic-тип.

При объявлении класса предоставляется общий тип данных, поэтому его
необходимо определить как часть сигнатуры класса. После названия класса ставится
левая угловая скобка (<), за которой следует placeholder-имя для типа данных, и после
следует правая угловая скобка (>).

**Generics позволяют:**
+ описать класс один раз;
+ подставлять нужный тип данных при создании объекта;
+  избежать дублирования кода;
+  повысить читаемость и безопасность типов.

Пример кода с использованием дженерика:
```kotlin
data class Question<T>(
    val questionText: String,
    val answer: T,
    val difficulty: Difficulty
)
```
Тип *T* указывается в угловых скобках при создании объекта: `Question<String>(...)`

Чаще всего generic-типы называют:
+ T—type;
+ E—element;
+ K,V—key/value(для коллекций);

## Enum class
Enum class применяется, когда:
+ существует ограниченный набор возможных значений;
+ использование любых других значений недопустимо;
+ требуется строгий контроль на уровне компилятора.

**Синтаксис enum-класса**
```kotlin
enum class enumName {
    Case1, Case2, Case3
}
```
Пример кода с перечислением:
```kotlin
enum class Difficulty {
    EASY, 
    MEDIUM, 
    HARD
}
```
## Data class
**Data class** — это класс, предназначенный для хранения данных.

При таком объявлении класса компилятор Kotlin автоматически генерирует следующие примеры:
`equals(), hashCode(), toString(), componentN(), copy()`

## Singleton
**Singleton** — это класс, у которого может существовать только один экземпляр.

Особенности:
+ экземпляр создаётся автоматически;
+ нельзя создать объект через конструктор;
+ доступ осуществляется напрямую по имени.

Создание и доступ к singleton-объекту:
```kotlin
object StudentProgress {
    var total: Int = 10
    var answered: Int = 3
}

fun main() {
    println("${StudentProgress.answered}")
}
```
## Companion object (объект-компаньон)
Если объект внутри класса помечен **companion,** его свойства доступны напрямую
через имя класса.

```kotlin
companion object StudentProgress {
    var total: Int = 10
    var answered: Int = 3
}
```
## Extension-свойства и функции
Extensions позволяют:
+ добавлять новые свойства и функции к уже существующим типам;
+ использовать их через точечную нотацию (.), как будто они были частью класса;
+ не изменять исходный код класса.

### Extension-свойство в коде:

```kotlin
val Quiz.StudentProgress.progressText: String
    get() = "${answered} of ${total} answered"
```
### Extension-функции

Extension-функции объявляются аналогично — с указанием типа и точки перед
именем функции.

Код extension-функции:
```kotlin
fun Quiz.StudentProgress.printProgressBar() {
    repeat(times=Quiz.answered) { print("▓")}
    repeat(times=Quiz.total - Quiz.answered) { print("▓")}
    println()
    println(Quiz.progressText)
}
```

## Scope-functions
Scope-функции позволяют работать со свойствами и методами объекта, не
повторяя имя переменной, если это избыточно. Это особенно часто используется в
Android-разработке и Jetpack Compose.

**Scope-функции** — это функции высшего порядка, которые:
+ принимают лямбда-выражение;
+ временно меняют контекст (scope) внутри этого блока;
+ позволяют обращаться к объекту через it или this.

Пример кода: let()-функция
```kotlin
fun printQuiz() {
        question1.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()

        question2.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()

        question3.let {
            println(it.questionText)
            println(it.answer)
            println(it.difficulty)
        }
        println()
}
```
## Массивы в Kotlin
**Массив (Array)** — это простейший способ хранить несколько значений одного
типа данных.
+ массив состоит из элементов (items);
+ элементы упорядочены;
+ доступ к элементам осуществляется по индексу.

## Lists (Списки)
List — это упорядоченная коллекция с изменяемым размером. Чаще всего она
реализована поверх массива, который автоматически увеличивается при
необходимости.

### Функция listOf()
Функция listOf() создаёт список только для чтения.

### Добавление элементов (MutableList)

Используется для изменения списка
```kotlin
val solarSystem = mutableListOf("Mercury", "Venus")
solarSystem.add("Pluto")
```
## Sets (Множества)
Set — это коллекция без фиксированного порядка, которая не допускает
дубликатов.

```kotlin
val solarSystem = mutableSetOf("Mercury", "Venus")
```
## Map collection (Коллекция Map)
Для создания Map используются функции:
+ mapOf() —неизменяемая карта
+ mutableMapOf() — изменяемая карта
**Map**—это коллекция, состоящая из ключей и значений.
### Создание MutableMap (изменяемая карта)
```kotlin
val solarSystem = mutableMapOf("Mercury" to 0,
    "Venus" to 0)
``` 
## Higher-order functions (Функции высокого порядка)
**Функции высокого порядка (high order function)**- это функции, которые либо
принимают функцию в качестве параметра, либо возвращают функцию, либо и то, и
другое.

Пример кода:
```kotlin
fun selectAction(key: Int): (Int, Int) -> Int{
    return when(key){
        1 -> ::sum
        2 -> ::subtract
        3 -> ::multiply
        else -> ::empty
    }
}
fun empty (a: Int, b: Int): Int{
    return 0
}
fun sum(a: Int, b: Int): Int{
    return a + b
}

fun subtract(a:Int, b: Int): Int{
    return a - b
}
fun multiply(a: Int, b: Int): Int{
    return a * b
}
```
## Higher-order functions с коллекциями
###  forEach() и строковые шаблоны с лямбдами
Функция **forEach()** выполняет переданную в неё функцию для каждого элемента
коллекции.
```kotlin
cookies.forEach { 
    println("Пункт меню: ${it.name}")
}
```
### map()
Функция **map()** позволяет трансформировать элементы коллекции в новую
коллекцию того же размера.
```kotlin
val fullMenu = cookies.map { "${it.name} - $${it.price}"}
    println("Полное меню")
    fullMenu.forEach {
        println(it) 
   }
```
###  filter()
Функция **filter()** создаёт подмножество коллекции, оставляя только элементы,
которые соответствуют условию.
```kotlin
val softBakedMenu = cookies.filter {
       it.softBaked
    }
   println("Мягкое печенье:")
    softBakedMenu.forEach {
       println("${it.name} - $${it.price}")
   }
```
### groupBy() для коллекций
Функция groupBy() позволяет превратить список в Map, где:
+ ключ—результат функции, переданной в groupBy
+ значение —список элементов, для которых функция вернула этот ключ

```kotlin
    val groupedMenu = cookies.groupBy { it.softBaked }
    val softBakedMenu = groupedMenu[true] ?: emptyList()
    val crunchyMenu = groupedMenu[false] ?: emptyList()
    println("Soft cookies:")
    softBakedMenu.forEach {
        println("${it.name} - $${it.price}")
    }
    println("Crunchy cookies:")
    crunchyMenu.forEach {
        println("${it.name} - $${it.price}")
    }
```
###  fold()
Функция **fold()** аккумулирует значения коллекции в одно значение. Полезно для
суммирования, подсчёта общего количества и т.п.
```kotlin
val totalPrice = cookies.fold(0.0) { total, cookie ->
    total + cookie.price
}
println("Total price: $${totalPrice}")
```
###  sortedBy()
Функция **sortedBy()** сортирует коллекцию по значению свойства, указанного в
лямбде.
```kotlin
val alphabeticeMenu = cookies.sortedBy { it.name }
    println("Меню в алфавитном порядке:")
    alphabeticeMenu.forEach {
        println(it.name) }
```
## Автор
Заставная Наталия Владимировна
## Лицензия
Проект создан в учебных целях.