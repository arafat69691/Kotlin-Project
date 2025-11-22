fun main() {
    val n = readLine()!!.toInt()
    repeat(n) {
        val line = readLine()!!
        println(compress(line))
    }
}

fun compress(s: String): String {
    val result = StringBuilder()
    var i = 0

    while (i < s.length) {
        val c = s[i]
        if (c == '0' || c == ' ') {
            // count consecutive identical chars
            var count = 1
            while (i + count < s.length && s[i + count] == c) {
                count++
            }

            
            if (count >= 3) {
                val symbol = if (c == '0') '#' else '$'
                var remaining = count
                while (remaining > 0) {
                    val chunk = minOf(remaining, 255)
                    result.append(symbol)
                    result.append(chunk.toChar()) // use ASCII char
                    remaining -= chunk
                }
            } else {

                repeat(count) { result.append(c) }
            }

            i += count
        } else {
            result.append(c)
            i++
        }
    }

    return result.toString()
}
