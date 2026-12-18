package myFirstSpring.service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import myFirstSpring.model.Student;

@Service
public class StudentService {

    // Temporary in-memory storage
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    // Auto-generated ID
    private final AtomicInteger idgen = new AtomicInteger(1);

    // Create student
    public Student addStudent(Student student) {
        Integer id = idgen.getAndIncrement();
        student.setId(id);
        students.put(id, student);
        return student;
    }

    // Read student by ID
    public Student get(Integer id) {
       return students.get(id);
    }

    // delete student by ID
    public String delete(Integer id){
        if(students.containsKey(id)){
            students.remove(id);
            return "Student with ID " + id + " deleted successfully.";
        } else {
            return "Student with ID " + id + " not found.";
        }
    }

    // Update student by ID
    public Student update(Integer id, Student updatedStudent) {
        if (students.containsKey(id)) {
            updatedStudent.setId(id);
            students.put(id, updatedStudent);
            return updatedStudent;
        } else {
            return null;
        }
    }

    
}
