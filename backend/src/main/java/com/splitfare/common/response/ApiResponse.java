package com.splitfare.common.response;

import java.time.Instant;


/** Example of a successful API response when someone logs in
{
  "success": true,
  "message": "User retrieved successfully",
  "data": {
    "id": 1,
    "username": "bryce"
  },
  "timestamp": "2026-12-09T20:30:00Z"
}
 */

// generic class to resuse same response structure for different types of data
public class ApiResponse<T> {

    private final boolean success;
    private final String message;
    private final T data;
    private final Instant timestamp;

    public ApiResponse(boolean success, String message, T data){
        this.success = success;
        this.message = message;
        this.data = data;
        this.timestamp = Instant.now();
    }

    /* helper method for when calling class without creating an object (static)
        ApiResponse<String> response = ApiResponse.success("User created", "bryce");
    */
    public static <T> ApiResponse<T> success(String message, T data){
        return new ApiResponse<T>(true, message, data);
    }

    public boolean isSuccess(){
        return success;
    }

    public String getMessage(){
        return message;
    }

    public T getData(){
        return data;
    }

    public Instant getTimestamp(){
        return timestamp;
    }
}
