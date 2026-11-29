/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package data;

/**
 *
 * @author ICBT
 */
public interface DBUtils {
    public Student[] getStudents();
    public Student getStudent(String id);
    public boolean addStudent(Student st);
    public boolean updateStudent(Student st);
    public boolean deleteStudent(String id);
}
