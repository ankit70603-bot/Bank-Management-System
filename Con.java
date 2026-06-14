package Bank.management.systm;

import java.sql.*;

import static java.lang.Class.forName;

public class Con {
    Connection connection;
    Statement statement;
    public Con(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
         connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/bankSystem","root","7819");
         statement=connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
