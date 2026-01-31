import java.sql.*;

public class JDBC {
    Connection con;
    Statement st;
    ResultSet rs;
    PreparedStatement pst;

    String username="root";
    String password="MKmathesh@132";
    String url="jdbc:mysql://localhost:3306/MKSHOP";
    String selectregister="select * from register";
    String selectitem="select * from Item";
    JDBC()throws Exception
    {
        con=DriverManager.getConnection(url,username,password);
        st=con.createStatement();
    }
    public void display()throws Exception
    {
        st=con.createStatement();
        rs=st.executeQuery(selectregister);
        while(rs.next())
        {
            System.out.println(rs.getInt(1));
            System.out.println(rs.getString(2));
        }
    }
    public void InsertItem(String itemname,int quantity,int price)throws Exception
    {
        pst=con.prepareStatement("insert into Items(item_name,item_quantity,item_price) values(?,?,?)");
        pst.setString(1,itemname);
        pst.setInt(2,quantity);
        pst.setInt(3,price);
        pst.executeUpdate();

    }
    public static void main(String[] args)throws Exception
    {
        JDBC jdbc =new JDBC();
        jdbc.display();
            jdbc.InsertItem("bread",100,200);

    }
}
