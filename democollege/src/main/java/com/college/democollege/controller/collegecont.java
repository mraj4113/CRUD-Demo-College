package com.college.democollege.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.democollege.model.College;
import com.college.democollege.service.collegeserv;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/colleges")
public class collegecont {
    private final collegeserv Collegeserv;
    public collegecont(collegeserv c){
        this.Collegeserv = c;
    }
    @GetMapping
    public ResponseEntity<List<College>> getMethodName() {
            List<College> coll = Collegeserv.allcollege();
            return ResponseEntity.ok(coll);
    }
    @GetMapping("/{id}")
    public ResponseEntity<College> getCollByid(@PathVariable int id) {
        College c = Collegeserv.getCollegeById(id);
        return ResponseEntity.ok(c);
    }
    @PostMapping
    public ResponseEntity<College> addCollege(@RequestBody College coll) {
        College c = Collegeserv.addCollege(coll);
        return ResponseEntity.status(HttpStatus.CREATED).body(c);
    }
    @PutMapping("/{id}")
    public ResponseEntity<College> updateColl(@PathVariable int id, @RequestBody College coll) {
        College c = Collegeserv.updateCollege( id,coll);
        return ResponseEntity.ok(c);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColl(@PathVariable int id) {
        Collegeserv.deleteCollege(id);
        return ResponseEntity.noContent().build();
    }
    
}
