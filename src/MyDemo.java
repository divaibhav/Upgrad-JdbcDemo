import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MyDemo {
    public static void main(String[] args) {
        //step 1 loading driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            //step 2 establishing the connection
            String url = "jdbc:mysql://localhost:3306/advanced_db";
            String user = "root";
            String password = "root";

            Connection conn  = DriverManager.getConnection(url, user, password);
            //connection created
            // step 3 create statement
            Statement statement = conn.createStatement();
            //step 4 execute query
            String sql = "SELECT * FROM books";
            ResultSet rs = statement.executeQuery(sql);
            //step 5 processing result set
            /*
            Table: books
Columns:
book_id int AI PK
title varchar(200)
author varchar(100)
publication_year int
price decimal(10,2)
isbn varchar(20)
genre varchar(50)
            * */
            List<Book> bookList = new ArrayList<>();
            while(rs.next()){
                int book_id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("publication_year");
                double price = rs.getDouble("price");
                String isbn = rs.getString("isbn");
                String genre = rs.getString("genre");
                Book book = new Book(book_id, title,author, year, price, isbn,genre);
                bookList.add(book);
            }
            for (Book book : bookList) {
                System.out.println(book);
            }
            List<Book> fillteredList = bookList.stream().filter(book -> book.getPrice() >= 20).toList();
            System.out.println("#".repeat(70));
            for (Book book : fillteredList) {
                System.out.println(book);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Error loading class" + e.getMessage());
        } catch (SQLException e) {
            System.out.println("error creating connection " + e.getMessage());
        }
    }
}
