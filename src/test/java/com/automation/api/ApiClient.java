package com.automation.api;

import static io.restassured.RestAssured.*;

import java.util.Map;
import com.automation.config.TimeoutConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.HttpClientConfig;

public class ApiClient {

      public Response get(String url, Map<String, String> headers) {
            RequestSpecification request = given()
                        .contentType(ContentType.JSON)
                        .config(RestAssuredConfig.config()
                                    .httpClient(HttpClientConfig.httpClientConfig()
                                                .setParam("http.connection.timeout",
                                                            TimeoutConfig.getApiConnectionTimeout())
                                                .setParam("http.socket.timeout", TimeoutConfig.getApiTimeout())));
            if (headers != null && !headers.isEmpty()) {
                  request.headers(headers);
            }
            return request
                        .log().all()
                        .when()
                        .get(url)
                        .then()
                        .log().all()
                        .extract().response();
      }

      public Response get(String url) {
            return get(url, null);
      }
}
