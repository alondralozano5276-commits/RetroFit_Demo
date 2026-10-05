package udg.cuvalles.app.retrofit

import com.google.gson.GsonBuilder
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("coffee/hot")
    suspend fun getPosts(): List<DataPost>

    companion object {
        private const val BASE_URL = "https://api.sampleapis.com/"

        private val gson = GsonBuilder()
            .setLenient()
            .create()

        val instance: ApiService by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
                .create(ApiService::class.java)
        }
    }
}