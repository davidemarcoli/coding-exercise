object Bob {
    fun hey(input: String): String {
        return when {
            input.isBlank() -> {
                "Fine. Be that way!"
            }
            input == input.uppercase() && input.any { it.isLetter() } -> {
                if (input.endsWith("?")) "Calm down, I know what I'm doing!" else "Whoa, chill out!"
            }
            input.trim().endsWith("?") -> {
                "Sure."
            }
            else -> {
                "Whatever."
            }
        }
    }
}
