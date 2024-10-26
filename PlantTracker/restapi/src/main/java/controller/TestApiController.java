package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;


/**
 * REST controller.
 * 
 * <p>This controller provides endpoints for profile and plant operations.
 */
@RestController
@RequestMapping("/arve")
public class TestApiController {

    
    public TestApiController() {
        
    }

    // @RequestMapping(value = "/hello", method = RequestMethod.GET) 
    @GetMapping("/hello") 
    public String testResponse() {
        return "OK from Siri og Arve";
    }

}
