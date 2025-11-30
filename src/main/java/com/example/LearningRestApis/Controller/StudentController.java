package com.example.LearningRestApis.Controller;

import com.example.LearningRestApis.DTO.AddStudentDto;
import com.example.LearningRestApis.DTO.StudentDto;
import com.example.LearningRestApis.Entity.Student;
import com.example.LearningRestApis.Repository.StudentRepository;
import com.example.LearningRestApis.Service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private  final StudentService service;
    StudentController(StudentService studentRepository){
        this.service=studentRepository;
    }
    @GetMapping
    public List<StudentDto> getStudent(){
       return service.getAllStudent();
    }
    @GetMapping("/studentById/{id}")
    public StudentDto studentById(@PathVariable Long id){
        return  service.
                getStudentById(id);
    }
    @PostMapping
    public ResponseEntity<StudentDto>createNewStudent(@RequestBody AddStudentDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createNewStudent(addStudentRequestDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAtStudent(@PathVariable Long id){
        service.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<StudentDto>updateStudent(@PathVariable Long id,
                                                   @RequestBody AddStudentDto addStudentDto){
        return ResponseEntity.ok(service.updateStudent(id,addStudentDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto>updatePartialStudent(@PathVariable Long id,
                                                          @RequestBody Map<String , Object> updates){
        return ResponseEntity.ok(service.updatePatialStudent(id,updates));
    }



}
