package com.domain.domain.service

//import com.domain.domain.model.CreateUserRequest
//import com.domain.domain.model.UserDocument
//import com.domain.domain.repository.UserRepository
//import org.springframework.stereotype.Service
//import java.util.Optional
//import kotlin.jvm.optionals.getOrNull
//
//@Service
//class UserService(private val userRepository: UserRepository) {
////    private val users = mutableListOf(User(1L,"arina",34))
////    private var nextId =2L
//
//    fun createUser(request : CreateUserRequest): UserDocument{
//        val documentToSave = UserDocument(
//            name = request.name,
//            age = request.age
//        )
//        val saveDocument = userRepository.save(documentToSave)
//        return saveDocument
//
//    }
//
//    fun findUser(id: String): Optional<UserDocument> {
//        return userRepository.findById(id)
//
//    }
//    fun findAllUser(): List<UserDocument>{
//        return userRepository.findAll()
//
//    }
//    fun deleteUser(id: String) {
//        return userRepository.deleteById(id)
//    }
//
//
////    fun findUser(id : Long): User{
////        val name : String = if(id==10L) "john" else "Unknown"
////        return User(10,name,45)
////    }
////    fun getAllUser(): List<User>{
////
////        return listOf(
////            User(10,"john",40),
////            User(11,"sui" , 54),
////            User(12,"hood",34)
////        )
////    }
//}