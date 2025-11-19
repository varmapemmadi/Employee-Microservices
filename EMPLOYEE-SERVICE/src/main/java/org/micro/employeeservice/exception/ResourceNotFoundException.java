package org.micro.employeeservice.exception;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    long fieldId;

    public ResourceNotFoundException(String fieldName, String resourceName, String field) {
           super(String.format(" %s not found with %s: %s",  resourceName,field,fieldName));
        this.fieldName = fieldName;
        this.resourceName = resourceName;
        this.field = field;
    }

    public ResourceNotFoundException(String resourceName, String field, long fieldId) {
        super(String.format(" %s not found with %s: %d",  resourceName,field,fieldId));

        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }
}
