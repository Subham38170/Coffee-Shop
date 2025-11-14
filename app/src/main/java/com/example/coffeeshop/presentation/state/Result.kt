package com.example.coffeeshop.presentation.state

sealed class Result<T>(val message: T,val error: T) {

    data class Success<T>(val data: T): Result<T>(data,null)
    data class Error<T>(val error: String) : Result<T>("",error)

}