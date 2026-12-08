package mate.academy

class HelloWorldAnonymousClasses {

    interface HelloWorldGreeting {
        fun greet(): String
        fun greetSomeone(someone: String): String
    }

    fun sayHello(names: List<String>): List<String> {
        val englishGreeting = object : HelloWorldGreeting {
            val greeting = "Hello"
            override fun greet(): String {
                return "$greeting world"
            }

            override fun greetSomeone(someone: String): String {
                return "$greeting $someone"
            }
        }

        val frenchGreeting = object : HelloWorldGreeting {
            val greeting = "Salut"
            override fun greet(): String {
                return "$greeting tout le monde"
            }

            override fun greetSomeone(someone: String): String {
                return "$greeting $someone"
            }
        }

        val spanishGreeting = object : HelloWorldGreeting {
            val greeting = "Hola,"
            override fun greet(): String {
                return "$greeting mundo"
            }

            override fun greetSomeone(someone: String): String {
                return "$greeting $someone"
            }
        }
        val helloGreeting: List<HelloWorldGreeting> = listOf(
            englishGreeting, frenchGreeting, spanishGreeting)

        return helloGreeting.map { it.greet() } +
                names.flatMap { name -> helloGreeting.map { it.greetSomeone(name) } }
    }
}
