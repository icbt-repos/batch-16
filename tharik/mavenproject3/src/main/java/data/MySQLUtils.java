/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

/**
 *
 * @author ICBT
 */
public class MySQLUtils implements DBUtils {

    @Override
    public Student[] getStudents() {
        // Logic to read mySQL
        Student[] students = new Student[3];
        students[0] = new Student();
        students[0].setId("ST01");
        students[0].setName("Lewis");
        
        students[1] = new Student();
        students[1].setId("ST02");
        students[1].setName("Max");
        
        students[2] = new Student();
        students[2].setId("ST03");
        students[2].setName("Charles");
        
        return students;
    }

    @Override
    public Student getStudent(String id) {
        // Logic to read mySQL
        Student st = new Student();
        st.setName("Lewis");
        st.setId(id);
        return st;
    }

    @Override
    public boolean addStudent(Student st) {
        return true;
    }

    @Override
    public boolean updateStudent(Student st) {
         return true;
    }

    @Override
    public boolean deleteStudent(String id) {
         return true;
    }
    
}
