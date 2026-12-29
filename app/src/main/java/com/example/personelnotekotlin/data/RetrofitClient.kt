package com.example.personelnotekotlin.data

import com.example.personelnotekotlin.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val originalRequest = chain.request()
            val newRequest = originalRequest.newBuilder()
                .header("ngrok-skip-browser-warning", "true")

            if (OturumYoneticisi.tokenGetir() != ""){
                newRequest.header("Authorization","Bearer ${OturumYoneticisi.tokenGetir()}")
            }

            chain.proceed(newRequest.build())
        }
        .build()

    val apiService: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.API_BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val notApiService: INotApi = apiService.create(INotApi::class.java)
    val kategoriApiService: IKategoriApi = apiService.create(IKategoriApi::class.java)
    val authApiService: IAuthApi = apiService.create(IAuthApi::class.java)
    val kullaniciApiService: IKullaniciApi = apiService.create(IKullaniciApi::class.java)

}
