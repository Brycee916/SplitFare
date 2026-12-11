package com.splitfare.common.response;

import java.time.Instant;
import java.util.Map;


/**Example of API error response
{
  "timestamp": "2026-12-09T20:30:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Expense not found",
  "path": "/api/expenses/999"
}
 */
public class ErrorResponse {

    private final Instant timestamp;
    private final int status;
    private final String error;
    private final String message;
    private final String path;
    //for when user submits invalid form, it'll give details like "email is required"
    private final Map<String,String> validationErrors;

    public ErrorResponse(int status, String error, String message, String path, Map<String,String> validationErrors){
        this.timestamp = Instant.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.validationErrors = validationErrors;
    }

    public Instant getTimestamp(){
        return timestamp;
    }

    public int getStatus(){
        return status;
    }

    public String getError(){
        return error;
    }

    public String getMessage(){
        return message;
    }

    public String getPath(){
        return path;
    }

    public Map<String,String> getValidationErrors(){
        return validationErrors;
    }
}
