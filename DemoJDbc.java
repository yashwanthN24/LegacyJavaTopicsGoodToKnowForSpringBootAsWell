import  java.sql.*;

public class DemoJDbc {

    public static void main(String[] args) {

//    port 5432
        /*
        * 1) import package java.sql
        *
        * 2) load and register the driver
        *
        * 3) create connection
        *
        * 4) create statement
        *
        * 5)execute statement
        *
        * 6)Process the results
        *
        * 7)close
        *
        *
        *
        * */

        try {
            Class.forName("org.postgresql.Driver"); // optional


            String url = "jdbc:postgresql://localhost:5432/dbname";
            String uname = "postgres";
            String pass = "yash";

            Connection con = DriverManager.getConnection(url, uname, pass);

            Statement st = con.createStatement();

//            String sql = "Select * From movies";
//            ResultSet rs =  st.executeQuery(sql);
//            System.out.println(rs.next());

//            String insert = "INSERT INTO movies VALUES (? , ? , ? ,?)";
//
//            PreparedStatement pt = con.prepareStatement(insert);
//
//            pt.setInt(1 , 12);
//            pt.setString(4 , "Bahubali");
//            pt.setInt(2 , 2015);
//            pt.setInt(3 , 101);
//
//            boolean r = pt.execute();
//            System.out.println(r);

            String sql2 = "Select * From movies";
            ResultSet rs2 =  st.executeQuery(sql2);

//            rs2.next();
            while(rs2.next()){
                System.out.print(rs2.getInt("MOV_ID") + " ");
                System.out.print(rs2.getInt("MOVIE_YEAR") + " ");
                System.out.print(rs2.getInt("DIR_ID") + " ");
                System.out.println(rs2.getString("MOVIE_NAME") + " ");
            }


        }
        catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Connection established ");







    }
}
