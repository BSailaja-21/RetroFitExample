package com.example.retrofitexample

import retrofit2.http.GET

interface RepoApi {

    @GET("/users/venkatchalapathi/repos")
    suspend fun getRepos() : List<Model>
}