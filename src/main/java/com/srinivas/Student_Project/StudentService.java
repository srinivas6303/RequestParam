package com.srinivas.Student_Project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public String addAllStudents(List<Student> students){
        for(Student student:students){
            studentRepo.save(student);
        }
        return "All students are added!";
    }

    public List<Student> getStudents(String name,String sortBy,int page,int size){
        Sort sort=Sort.by(sortBy);
        Pageable pageable=PageRequest.of(page,size,sort);
        Page<Student> studentPage=studentRepo.findByName(name,pageable);

        return  studentPage.getContent();
    }
}
