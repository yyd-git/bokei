package com.example.bokei.api

import com.example.bokei.model.Episode
import com.example.bokei.model.Podcast
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @POST("users/register")
    fun register(@Body user: Map<String, String>): Call<Map<String, String>>

    @POST("users/login")
    fun login(@Body credentials: Map<String, String>): Call<Map<String, String>>

    /** 获取所有播客 */
    @GET("/api/podcasts")
    fun getAllPodcasts(): Call<List<Podcast>>

    /** 获取播客详情（含所有 Episode） */
    @GET("/api/podcasts/{id}")
    fun getPodcastById(@Path("id") id: String): Call<Podcast>

    /** 获取指定播客下的所有节目 */
    @GET("/api/podcasts/{podcastId}/episodes")
    fun getEpisodesByPodcastId(@Path("podcastId") podcastId: String): Call<List<Episode>>

    /** 获取单个节目详情 */
    @GET("/api/podcasts/{podcastId}/episodes/{episodeId}")
    fun getEpisodeById(
        @Path("podcastId") podcastId: String,
        @Path("episodeId") episodeId: String
    ): Call<Episode>

    /** 创建新的播客 */
    @POST("podcasts") // 注意：RetrofitClient 中 BASE_URL 已包含 /api/
    fun createPodcast(@Body podcast: Podcast): Call<Podcast>

    /** 根据 userId 获取该用户创建的播客 */
    @GET("podcasts/user/{userId}")
    fun getPodcastsByUserId(@Path("userId") userId: String): Call<List<Podcast>>

    /** 向指定播客添加一个新的 Episode */
    @POST("podcasts/{podcastId}/episodes")
    fun addEpisode(
        @Path("podcastId") podcastId: String,
        @Body episode: Episode
    ): Call<Episode>

    /** 删除指定播客的 Episode */
    @DELETE("podcasts/{podcastId}/episodes/{episodeId}")
    fun deleteEpisode(
        @Path("podcastId") podcastId: String,
        @Path("episodeId") episodeId: String
    ): Call<Void>
}
