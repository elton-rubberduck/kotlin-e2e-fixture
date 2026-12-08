package demo

import javax.sql.DataSource
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(private val dataSource: DataSource) {

    @GetMapping("/users")
    fun find(@RequestParam name: String): String {
        if (name.isBlank()) {
            return ""
        }
        return lookup(name)
    }

    fun lookup(userName: String): String {
        dataSource.connection.use { connection ->
            connection.prepareStatement("SELECT email FROM users WHERE name = ?").use { statement ->
                statement.setString(1, userName)
                val rs = statement.executeQuery()
                return if (rs.next()) rs.getString(1) else ""
            }
        }
    }
}
