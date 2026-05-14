package com.jdbcarch.in;
import java.sql.*;
public class Student {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con=DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "root"
            );

            System.out.println("Connection established");

            Statement st=con.createStatement();


            String sql="INSERT INTO student VALUES(2,'Riya')";

            st.executeUpdate(sql);
            System.out.println("Data inserted");

            //Execute Select Query
            ResultSet rs=st.executeQuery("SELECT * FROM student");
            while(rs.next()){
                int id=rs.getInt(1);

                String name=rs.getString(2);

                System.out.println("ID: "+id+" Name: "+name);

            }
            con.close();

        }
        catch (Exception e){
            System.out.println(e);
        }
    }
}

//What is Cursor?
//
//Cursor is:
//
//Invisible pointer inside ResultSet
//
//that points to current row.

//Initially cursor is NOT on first row.
//
//It starts:
//
//BEFORE first row


//MOST IMPORTANT NEW CONCEPT
//ResultSet
//What is ResultSet?
//
//When database sends rows back:
//
//1 Kinjal
//2 Rahul
//3 Riya
//
//Java stores them inside:
//
//ResultSet object






//executeQuery()
//
//Earlier:
//
//executeUpdate()
//
//used for:
//
//INSERT
//UPDATE
//DELETE
//
//because they modify data.



//But SELECT returns data.
//
//So we use:
//
//executeQuery()
//
//which RETURNS:
//
//ResultSet