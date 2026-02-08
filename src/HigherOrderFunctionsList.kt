class Cookie(
    val name: String,
    val softBaked: Boolean,
    val hasFilling: Boolean,
    val price: Double
)
val cookies = listOf(
    Cookie(
        name = "Печенье с шоколадом",
        softBaked = false,
        hasFilling = false,
        price = 1.69
    ),
    Cookie(
        name = "Нуга ореховая",
        softBaked = true,
        hasFilling = false,
        price = 1.49
    ),
    Cookie(
        name = "Ванильный крем",
        softBaked = false,
        hasFilling = true,
        price = 1.59
    ),
    Cookie(
        name = "Шоколадно-арахисовое масло",
        softBaked = false,
        hasFilling = true,
        price = 1.49
    ),
    Cookie(
        name = "Сникерс",
        softBaked = true,
        hasFilling = false,
        price = 1.39
    ),
    Cookie(
        name = "Черничный пирог",
        softBaked = true,
        hasFilling = true,
        price = 1.79
    ),
    Cookie(
        name = "Сахар и посыпка",
        softBaked = false,
        hasFilling = false,
        price = 1.39
    )
)

fun main() {
    val alphabeticeMenu = cookies.sortedBy { it.name }
    println("Меню в алфавитном порядке:")
    alphabeticeMenu.forEach {
        println(it.name)
    }

//    val totalPrice = cookies.fold(0.0) { total, cookie ->
//        total + cookie.price
//    }
//    println("Total price: $${totalPrice}")
//
//    val groupedMenu = cookies.groupBy { it.softBaked }
//    val softBakedMenu = groupedMenu[true] ?: emptyList()
//    val crunchyMenu = groupedMenu[false] ?: emptyList()
//    println("Soft cookies:")
//    softBakedMenu.forEach {
//        println("${it.name} - $${it.price}")
//    }
//    println("Crunchy cookies:")
//    crunchyMenu.forEach {
//        println("${it.name} - $${it.price}")
//    }

//    val softBakedMenu = cookies.filter {
//        it.softBaked
//    }
//    println("Мягкое печенье:")
//    softBakedMenu.forEach {
//        println("${it.name} - $${it.price}")
//    }

//    val fullMenu = cookies.map { "${it.name} - $${it.price}"}
//    println("Полное меню")
//    fullMenu.forEach {
//        println(it)
//    }
//    cookies.forEach {
//        println("Пункт меню: ${it.name}")
//    }
}