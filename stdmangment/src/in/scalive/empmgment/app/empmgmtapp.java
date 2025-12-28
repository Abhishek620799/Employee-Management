package in.scalive.empmgment.app;

import in.scalive.emmp.dao.empdao;
import in.scalive.empmgment.dbutill.Dbconnection;
import in.scalive.empmgment.pojo.employpojo;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class empmgmtapp {

 static Scanner kb=new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("welcome to empmgmtapp");
        int choice;
        do {
            System.out.println("selct an operation");
            System.out.println("1.add emp\n2.serch emp\n3.view all\n4.delete emp byId\n5.delete by name\n6.update emp\n7.quit");

            choice=kb.nextInt();
            switch (choice){
                case 1->addemp();
                case 2->serchemp();
                case 3->viewemp();

                case 4->deleteempbyId();
                case 5->deleteempbyemp();
                case  6->updateemp();
                case 7->
                        {
                            System.out.println("thank you use my app");
                            Dbconnection.closeConnection();
                        }

                default -> System.out.println("wrong option try again");
            }

        }while (choice !=7);

    }
    public static void addemp(){
        System.out.println("enter emp no :");
        int eno = kb.nextInt();
        System.out.println("enter ename");
        String ename=kb.next();
        System.out.println("Enter sal : ");
        double sal = kb.nextDouble();

        System.out.println("enter deptno");
        int deptno = kb.nextInt();
        employpojo emp = new employpojo();
        emp.setDeptno(deptno);
        emp.setEmpno(eno);
        emp.setEmpsal(sal);
        emp.setEmpname(ename);
        try {
            boolean res = empdao.addemp(emp);
            if(res){
                System.out.println("record are added");
            }
            else{
                System.out.println("record are not added");
            }

        } catch (SQLException e) {
            System.out.println("error in adding rec: "+e.getMessage());
        }


    }
    public static void serchemp(){
        System.out.println("enter emp whose record is to be serechedd: ");
        int eno= kb.nextInt();
        try {
            employpojo emp=empdao.SerchEmpId(eno);
            System.out.println(emp);
        }
        catch (SQLException e){
            System.out.println(e.getMessage()+" eror in serching");
        }

    }
    public static void viewemp(){
        try {
         List<employpojo> emplist=empdao.getAllemployees();
         if(emplist.isEmpty()){
             System.out.println("no records to display");
         }else{
             for(employpojo emp : emplist){
                 System.out.println(emp);
             }
         }
        }catch (SQLException ex){
            System.out.println("error in serching rec: "+ex.getMessage());
        }
    }
    public static void deleteempbyId(){
        System.out.println("enter emp no :");
        int eno = kb.nextInt();
        try{
          boolean res=  empdao.deleletEmp(eno);

            if(res){
                System.out.println("record are deleted");
            }
            else{
                System.out.println("record are not deleted");
            }


        }catch (SQLException ex){
            System.out.println(ex.getMessage());
        }

    }
    public static void deleteempbyemp(){



        System.out.println("enter ename to be updated");
        String ename=kb.next();


        try{
            boolean res=  empdao.deleteEmpp(ename);

            if(res){
                System.out.println("record are deleted");
            }
            else{
                System.out.println("record are not deleted");
            }


        }catch (SQLException ex){
            System.out.println(ex.getMessage());
        }

    }
    public static void updateemp(){
        System.out.println("enter emp no to be updated  :");
        int eno = kb.nextInt();
        System.out.println("enter empname to be deleted:");
        String ename = kb.next();




        System.out.println("Enter sal to be salery to be updated : ");
        double sal = kb.nextDouble();

        System.out.println("enter deptno to be deptno to be updated");
        int deptno = kb.nextInt();
        employpojo emp = new employpojo();

        emp.setEmpname(ename);
        emp.setEmpsal(sal);
        emp.setDeptno(deptno);

        try{
            boolean res=  empdao.updateEmp(eno,emp);

            if(res){
                System.out.println("record  to be updated ");
            }
            else{
                System.out.println("record are  not to be updated");
            }


        }catch (SQLException ex){
            System.out.println("error in adding rec"+ex.getMessage());
        }

    }





}
