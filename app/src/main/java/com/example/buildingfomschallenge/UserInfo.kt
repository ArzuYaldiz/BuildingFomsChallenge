package com.example.buildingfomschallenge

import java.io.Serializable

data class UserInfo(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String,
    val occupation: String,
    val password: String
) : Serializable {


}