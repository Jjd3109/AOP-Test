package com.example.aoptest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/v1/aop")
    @PerfLog(pageName = "PageNameTest", actionName = "ActionNameTest", crudType = "SELECT")
    public ResponseEntity<String> aopController() {
        return ResponseEntity.ok("success");
    }

    @GetMapping("/v2/aop")
    @PerfLog(pageName = "PageNameTest2", actionName = "ActionNameTest2", crudType = "SELECT")
    public ResponseEntity<String> aopTest() {
        return ResponseEntity.ok("success2");
    }
}
