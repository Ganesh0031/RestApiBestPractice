package com.example.LearningRestApis.Service;

import com.example.LearningRestApis.DTO.AddStudentDto;
import com.example.LearningRestApis.DTO.StudentDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService {
    List<StudentDto> getAllStudent();
    StudentDto getStudentById(Long Id);
    StudentDto createNewStudent(AddStudentDto addStudentDto);
    void deleteStudentById(Long id);
    StudentDto updateStudent(Long id,AddStudentDto addStudentDto);
    StudentDto updatePatialStudent(Long id, Map<String, Object> updates);

}
