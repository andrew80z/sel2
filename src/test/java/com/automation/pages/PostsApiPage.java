package com.automation.pages;
import com.automation.api.ApiClient;
import com.automation.constants.ApiEndpoints;
import com.automation.config.ApiConfig;
import io.restassured.response.Response;

public class PostsApiPage {
    private final ApiClient apiClient;
    public PostsApiPage(){
        this.apiClient = new ApiClient();
    }

    public Response getAllPosts(){
        String baseUrl = ApiConfig.getApiURL();
        String fullUrl = ApiEndpoints.POSTS_URL.getFullApiUrl(baseUrl);
        return apiClient.get(fullUrl);
    }

    public Response getPostById(int postId){
        String baseUrl = ApiConfig.getApiURL();
         String fullUrl = ApiEndpoints.POSTS_URL.getFullApiUrl(baseUrl)+ '/' + postId;
         return apiClient.get(fullUrl);
    }
}
