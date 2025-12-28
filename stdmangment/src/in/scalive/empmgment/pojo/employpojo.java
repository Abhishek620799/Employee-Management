package in.scalive.empmgment.pojo;

public class employpojo {
    private int empno;
    private  String empname;
    private double empsal;
    private int deptno;

    public int getEmpno() {
        return empno;
    }

    public void setEmpno(int empno) {
        this.empno = empno;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public double getEmpsal() {
        return empsal;
    }

    public void setEmpsal(double empsal) {
        this.empsal = empsal;
    }

    public int getDeptno() {
        return deptno;
    }

    public void setDeptno(int deptno) {
        this.deptno = deptno;
    }

    @Override
    public String toString() {
        return "employpojo{" +
                "empno=" + empno +
                ", empname='" + empname + '\'' +
                ", empsal=" + empsal +
                ", deptno=" + deptno +
                '}';
    }
}
