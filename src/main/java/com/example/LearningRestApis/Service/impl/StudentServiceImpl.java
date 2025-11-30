package com.example.LearningRestApis.Service.impl;

import com.example.LearningRestApis.DTO.AddStudentDto;
import com.example.LearningRestApis.DTO.StudentDto;
import com.example.LearningRestApis.Entity.Student;
import com.example.LearningRestApis.Repository.StudentRepository;
import com.example.LearningRestApis.Service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private  final ModelMapper modelMapper;
    StudentServiceImpl(StudentRepository repository,ModelMapper modelMapper){
        this.repository=repository;
        this.modelMapper=modelMapper;
    }

    @Override
    public List<StudentDto> getAllStudent() {
        List<Student> students=repository.findAll();
        List<StudentDto>studentDtoList=students.
                stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student
                .getEmail())).toList();
        return studentDtoList;
    }

    @Override
    public StudentDto getStudentById(Long Id) {
       Student student=repository.findById(Id).orElseThrow(()-> new IllegalArgumentException("Student Not found with this id"));
       return  modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentDto addStudentDto) {
        Student newStudent=modelMapper.map(addStudentDto,Student.class);
        Student student =repository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!repository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists");

        }
        repository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentDto addStudentDto) {
        Student student=repository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("This student does not exits in database"));
        modelMapper.map(addStudentDto,Student.class);
        student.setName(addStudentDto.getName());
        student.setEmail(addStudentDto.getEmail());
        return modelMapper.map(student,StudentDto.class);

    }

    @Override
    public StudentDto updatePatialStudent(Long id, Map<String, Object> updates) {
        Student student=repository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student not found with Id: "+id));
        Student finalStudent = student;
        updates.forEach((field, value)->{
            switch (field){
                case "name":
                    finalStudent.setName((String) value);
                    break;
                case "email":
                    finalStudent.setEmail((String)value);
                    break;
                default:
                    throw new IllegalArgumentException("field is not supperted");
            }
        });
       student=repository.save(student);
       return modelMapper.map(student,StudentDto.class);

    }

}
