package controller;

import entity.College;
import repository.CollegeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeRepository collegeRepository;

    @GetMapping
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    @GetMapping("/{id}")
    public College getCollegeById(@PathVariable int id) {
        return collegeRepository.findById(id).orElse(null);
    }

    @PostMapping
    public College createCollege(@RequestBody College college) {
        return collegeRepository.save(college);
    }

    @PutMapping("/{id}")
    public College updateCollege(@PathVariable int id, @RequestBody College college) {
        college.setId(id);
        return collegeRepository.save(college);
    }

    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable int id) {
        collegeRepository.deleteById(id);
        return "College with ID " + id + " deleted successfully";
    }
}
