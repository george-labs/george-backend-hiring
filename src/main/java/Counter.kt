class Counter {
    fun count(text: String) : Int {
        return text.split(" ").count { it.matches(regex) }
    }

    companion object {
        private val regex = "[a-z,A-Z]+".toRegex()
    }
}
