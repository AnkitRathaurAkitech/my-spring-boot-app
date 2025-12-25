package com.domain.domain.controller

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

//import com.domain.domain.model.CreateUserRequest
//import com.domain.domain.model.UserDocument
//import com.domain.domain.service.UserService
//import org.apache.catalina.User
//import org.springframework.http.HttpStatus
//import org.springframework.http.ResponseEntity
//import org.springframework.web.bind.annotation.DeleteMapping
//import org.springframework.web.bind.annotation.GetMapping
//import org.springframework.web.bind.annotation.PathVariable
//import org.springframework.web.bind.annotation.PostMapping
//import org.springframework.web.bind.annotation.PutMapping
//import org.springframework.web.bind.annotation.RequestBody
//import org.springframework.web.bind.annotation.RequestMapping
//import org.springframework.web.bind.annotation.RestController
//import org.springframework.web.server.ResponseStatusException
//@RestController
//class UserController (private val userService: UserService){
//    @PostMapping("/users")
//    fun createNewUser(@RequestBody request : CreateUserRequest): UserDocument {
//        return userService.createUser(request)
//    }
//    @GetMapping("/users/{id}")
//    fun getUser(@PathVariable id: String): ResponseEntity<UserDocument> {
//        val user = userService.findUser(id)
//        return (if (user != null) {
//            // Success: Return 200 OK with the User object (will be auto-converted to JSON)
//            ResponseEntity.ok(user)
//        } else {
//            // Failure: Return 404 NOT FOUND, which prevents an empty body from confusing Gson
//            ResponseEntity.notFound().build()
//        }) as ResponseEntity<UserDocument>
//    }
//    @GetMapping("/users")
//    fun getAllUsers(): List<UserDocument>{
//        return userService.findAllUser()
//    }
//
//
//    @DeleteMapping("users/{id}")
//    fun deleteById(@PathVariable id: String){
//        userService.deleteUser(id)
//
//
//    }
//    @GetMapping("/test")
//    fun test(): String = "Server is alive!"
//}
// Entity Class
@Document(collection = "products")
data class Product(
    @Id val id: String? = null,
    val name: String,
    val price: Double,
    val quantity: Int,
    val imageUrl: String
)

// Repository Interface
interface ProductRepository : MongoRepository<Product, String>

@RestController
@RequestMapping("/api/products")
class ProductController(private val repository: ProductRepository) {

    @GetMapping
    fun getAllProducts(): List<Product> = repository.findAll()

    @PostMapping
    fun addProduct(@RequestBody product: Product): Product = repository.save(product)
}