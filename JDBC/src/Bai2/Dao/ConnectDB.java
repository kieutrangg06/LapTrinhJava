package Bai2.Dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDB{
	public static Connection conn;
    public ResultSet rs;
    public Statement stmt;

    public void setConnect(){
        try {
            if (conn==null||conn.isClosed()){
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db","root","");
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    public Connection getConnection() {
        return conn;
    }
    
    public ResultSet getData(String sql){
        try {
            setConnect();
            stmt=conn.createStatement();
            rs=stmt.executeQuery(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return rs;
    }

    public int act(String sql){
        int record=0;
        try {
            setConnect();
            stmt=conn.createStatement();
            record=stmt.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return record;
    }
}
