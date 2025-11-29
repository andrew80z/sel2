package com.automation.tests;

import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;
import org.apache.poi.hpsf.Array;
import org.testng.Assert;
import com.automation.api.ApiModels;
import com.automation.pages.PostsApiPage;


public class PostsApiTest {
PostsApiPage postsApiPage = new PostsApiPage();
    @Test
    public void getAllPosts() {
        
        String expectedString = "voluptas";
        Response response = postsApiPage.getAllPosts();
        ApiModels.Posts[] posts = response.as(ApiModels.Posts[].class);
        for (ApiModels.Posts post : posts){
            System.out.println("Post title: " + post.title);
        }
        long count = Arrays.stream(posts)
        .filter(post -> post.title.contains(expectedString))
        .count();
        System.out.println(String.format("Count of %s in text is: %d", expectedString, count));
        System.out.println("Response Status Code: " + response.getStatusCode());
        Assert.assertTrue(count > 1, "Number of occurence mismatch");
    }

    @Test 
    public void getPostById(){
        int testPostId = 4;
        String testString = "doloremque";
        Response response = postsApiPage.getPostById(testPostId);
        ApiModels.Posts post = response.as(ApiModels.Posts.class);
        System.out.println("Post title: " + post.title);
        System.out.println("Post ID: " + post.id);
         System.out.println("Post Body: " + post.body);

        boolean isTestWordPresent = post.body.contains(testString);
        Assert.assertTrue(isTestWordPresent);
    }

}
