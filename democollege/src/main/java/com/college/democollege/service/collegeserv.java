package com.college.democollege.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.college.democollege.model.College;
import com.college.democollege.repository.collegerepo;
import jakarta.transaction.Transactional;

@Service
public class collegeserv {
    private final collegerepo Collegerepo;
    private final ModelMapper modelmapper;
    
    public collegeserv(collegerepo c, ModelMapper m){
        this.Collegerepo = c;
        this.modelmapper = m;
    }

    public List<College> allcollege(){
        return Collegerepo.findAll();
    }

    @Transactional
    public College addCollege(College coll) {
        return Collegerepo.save(coll);
    }

    public College updateCollege(int id, College coll) {
         College exc = Collegerepo.findById(id)
            .orElseThrow(() -> new RuntimeException("College not found with ID: " + id));
        coll.setId(id);
        modelmapper.map(coll, exc);
        return Collegerepo.save(exc);
    }

    @Transactional
    public void deleteCollege(int id) {
        if(!Collegerepo.existsById(id)){
            throw new RuntimeException("College Not Found!!!");
        }
        Collegerepo.deleteById(id);
    }

    public College getCollegeById(int id) {
        return Collegerepo.findById(id)
            .orElseThrow(() -> new RuntimeException("College Not Found try another id..."));
    }
}
