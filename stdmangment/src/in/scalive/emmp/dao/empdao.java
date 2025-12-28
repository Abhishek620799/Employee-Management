package in.scalive.emmp.dao;

import in.scalive.empmgment.dbutill.Dbconnection;
import in.scalive.empmgment.pojo.employpojo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class empdao {
    public  static boolean addemp(employpojo e)throws SQLException {
        Connection conn= Dbconnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("Insert into empp values(?,?,?,?)");
        ps.setInt(1,e.getEmpno());
        ps.setString(2,e.getEmpname());
        ps.setDouble(3,e.getEmpno());
        ps.setInt(4,e.getDeptno());
        int count = ps.executeUpdate();
        if(count==1){
            return true;
        }
        else{
            return false;
        }



    }
    public static employpojo SerchEmpId(int empId)throws SQLException{
        Connection conn= Dbconnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("Select * from empp where empno=? ");
        ps.setInt(1,empId);
        ResultSet rs =ps.executeQuery();
        if(rs.next()){
            employpojo e = new employpojo();
            e.setEmpno(rs.getInt(1));
            e.setEmpname(rs.getString(2));
            e.setEmpsal(rs.getDouble(3));
            e.setDeptno(rs.getInt(4));
            return e;
        }
        return null;


    }
    public static List<employpojo> getAllemployees()throws  SQLException{
        Connection conn= Dbconnection.getConnection();
        Statement st = conn.createStatement();
        List<employpojo>emplist = new ArrayList<>();
        ResultSet rs = st.executeQuery("select*from empp");
        while (rs.next()){
            employpojo e = new employpojo();
            e.setEmpno(rs.getInt(1));
            e.setEmpname(rs.getString(2));
            e.setEmpsal(rs.getDouble(3));
            e.setDeptno(rs.getInt(4));
            emplist.add(e);

        }
        return emplist;


    }
    public static boolean deleletEmp(int id)throws SQLException{
        Connection conn =Dbconnection.getConnection();
        PreparedStatement ps= conn.prepareStatement("Delete from empp where empno=?");
        ps.setInt(1,id);
        int rowaffected =ps.executeUpdate();
        return rowaffected>0;
    }
    public static boolean deleteEmpp(String name)throws SQLException{
        Connection conn =Dbconnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("Delete From empp where ename=?");
        ps.setString(1,name);
        int rowEffected =ps.executeUpdate();
        return rowEffected>0;
    }
    public static boolean updateEmp(int id,employpojo e)throws  SQLException{
        Connection conn =Dbconnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("update emp set ename=?,sal=?,depno=? where empno=?");
        ps.setString(1,e.getEmpname());
        ps.setDouble(2,e.getEmpsal());
        ps.setInt(3,e.getDeptno());
        ps.setInt(4,id);
        int rowEffected =ps.executeUpdate();
        return rowEffected>0;


    }







}
