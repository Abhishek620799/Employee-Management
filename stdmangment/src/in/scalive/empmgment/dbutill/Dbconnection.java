package in.scalive.empmgment.dbutill;

import com.sun.source.tree.BreakTree;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {
    private static Connection conn;
    static{
        try {
            conn = DriverManager.getConnection(
                    "jdbc:oracle:thin:@//localhost:1521/xe",
                    "system",
                    "abhi10"
            );
            System.out.println("connection");
        }catch (SQLException ex){
            System.out.println("error in opening connection"+ex.getMessage());
            System.exit(1);


        }

    }
    public static Connection getConnection(){
        return conn;
    }
    public static void closeConnection(){
        try{
            conn.close();
        }catch (SQLException ex){
            System.out.println("eror in closing connection "+ex);
        }
    }




}
