/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smms;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.sql.*;
/**
 *
 * @author pc
 */
class StudentController {

    public static boolean addNewStudent(Student student) throws ClassNotFoundException, SQLException {
        String SQL="insert into Student values('"+student.getId()+"','"+student.getName() +"',"+student.getPrfMarks()+","+student.getDbmsMarks()+")";
        Connection connection =DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        int res = stm.executeUpdate(SQL);
        return res>0;
    }

    public static String generateNewStudentId() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst=stm.executeQuery("Select id from Student order by id desc limit 1");
        if(rst.next()){
            String id=rst.getString("id");
            int newIdNo=Integer.parseInt(id.substring(1)); //0005
            return String.format("S%04d", newIdNo+1);
        }else{
               return "S0001";
        }
    }

    public static Student searchStudent(String id) throws ClassNotFoundException, SQLException{
        String SQL="Select * From Student where id='"+id+"'";
        Connection connection = DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery(SQL);
        if(rst.next()){
            String name=rst.getString("name");
            int prfMarks=rst.getInt("prfMarks");
            int dbmsMarks=rst.getInt("dbmsMarks");
            return new Student(id, name, prfMarks, dbmsMarks);
        }
        return null;
    }

    public static boolean updateStudent(Student student) throws ClassNotFoundException, SQLException {
        String SQL="Update Student set name=?, prfMarks=?,dbmsMarks=? where id=?";
        PreparedStatement stm = DBConnection.getInstance().getConnection().prepareStatement(SQL);
        stm.setObject(1, student.getName());
        stm.setObject(2, student.getPrfMarks());
        stm.setObject(3, student.getDbmsMarks());
        stm.setObject(4, student.getId());
        return stm.executeUpdate()>0;
    }

    public static Student[] getAllStudent() throws  ClassNotFoundException, SQLException {
        Student[] studentArray=new Student[0];
        ResultSet rst = DBConnection.getInstance().getConnection().createStatement().executeQuery("select * From Student");
        while(rst.next()){
            Student student=new Student(rst.getString("id"),rst.getString("name"),rst.getInt("prfMarks"),rst.getInt("dbmsMarks"));
            Student[] tempStudentArray=new Student[studentArray.length+1];
            for (int i = 0; i < studentArray.length; i++) {
                tempStudentArray[i]=studentArray[i];
            }
            studentArray=tempStudentArray;
            studentArray[studentArray.length-1]=student;
        }
        return studentArray;
    }

    public static boolean deleteStudent(String id) throws ClassNotFoundException, SQLException{
        String SQL="Delete From Student where id='"+id+"'";
        Connection connection = DBConnection.getInstance().getConnection();
        Statement stm = connection.createStatement();
        //return DBConnection.getInstance().getConnection().createStatement().executeUpdate("Delete From Student where id='"+id+"'")>0;
        return stm.executeUpdate(SQL)>0;
    }
}
