package com.starshines.botwcompendium.domain.util

sealed interface Response<out T> {
    data class Success<T>(val data: T) : Response<T>
    data class Error(val message: String, val throwable: Throwable? = null) : Response<Nothing>
    data object Loading : Response<Nothing>
}
