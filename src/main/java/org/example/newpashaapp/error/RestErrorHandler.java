package org.example.newpashaapp.error;

import org.example.newpashaapp.error.LocalApiExceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestErrorHandler {

    @ExceptionHandler(GroupNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleGroupNFException(GroupNotFoundException context) {
        ErrorResponseDTO groupNotFound = new ErrorResponseDTO("Group not found",
                "Group number: " + context.getMessage() + " is not exist");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(groupNotFound);
    }

    @ExceptionHandler(NullFieldDataException.class)
    public ResponseEntity<ErrorResponseDTO> handleNullFieldDataException(NullFieldDataException context) {
       ErrorResponseDTO nullDataException = new ErrorResponseDTO("Object field is null", context.getMessage());
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(nullDataException);
    }

    @ExceptionHandler(NullArgsException.class)
    public ResponseEntity<ErrorResponseDTO> handleNullArgsException(NullArgsException context) {
        ErrorResponseDTO nullArgsException = new ErrorResponseDTO("Null args is not supported for endpoint: ", context.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(nullArgsException);
    }

    @ExceptionHandler(InvalidArgsException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidArgsException(InvalidArgsException exception) {
        ErrorResponseDTO invalidArgsException = new ErrorResponseDTO("Invalid args",exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(invalidArgsException);
    }

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleStudentNotFoundException(StudentNotFoundException context) {
      ErrorResponseDTO studentNotFoundException = new ErrorResponseDTO("Student not found", "Student: " +
      context.getMessage() + " is not exist");
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(studentNotFoundException);
    }

      @ExceptionHandler(GroupAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDTO> handleGroupAlreadyExistsException(GroupAlreadyExistsException context) {
      ErrorResponseDTO studentNotFoundException = new ErrorResponseDTO("Same named group is not supported","Group: "
      + context.getMessage() + " is already exists");
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(studentNotFoundException);
    }
    @ExceptionHandler(StudentAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDTO> handleStudentAlreadyExistsException(StudentAlreadyExistsException context) {
        ErrorResponseDTO studentNotFoundException = new ErrorResponseDTO("Same named student is not supported", "Student: "
                + context.getMessage() + " is already exists");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(studentNotFoundException);
    }

}
