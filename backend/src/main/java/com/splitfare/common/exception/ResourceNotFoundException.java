package com.splitfare.common.exception;


/*
    - A user searches for a nonexistent friend.
    - Someone tries to view an expense that doesn't exist.
    - Someone accesses a group that has been deleted. 
*/
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super(message);
    }
}
