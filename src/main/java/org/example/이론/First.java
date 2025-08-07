package org.example.이론;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class First {
    public static void main(String[] args) {
        // 1. DB 접속 정보
        // >> JDBC 프로토콜
        //      - jdbc:사용하는DBMS://서버주소:포트번호(MySQL기본3306)/DB명
        // jdbc:mysql://localhost:3306/k3_iot_jdbc
        final String URL = "jdbc:mysql://localhost:3306/k3_iot_jdbc";
        String user = "root";
        String password = "root"; // 본인 비밀번호로 변경

        Connection conn = null;
        Statement stmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try{
            // 1. 드라이버 로딩
            // : JDBC 드라이버 클래스를 메모리에 로딩
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. DB 연결
            // : 실제 MySQL DB에 접속 시도 (성공 시 Connection 객체를 반환)
            conn = DriverManager.getConnection(URL, user,password);
            System.out.println("시스템 접속 성공");

            // === DB 데이터 CRUD === //

            // 1) DB 데이터 삽입(INSERT)
//            String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
//            pstmt = conn.prepareStatement(sql);
//
//            pstmt.setString(1, "조승범");
//            pstmt.setString(2,"qwe123@example.com");
//
//            int result = pstmt.executeUpdate();
//            System.out.println(result + "명 회원이 추가됨");

            // 2) DB 데이터 조회(READ - 전체 조회)
//            String sql = "SELECT * FROM members";
//            stmt = conn.createStatement();
//            rs = stmt.executeQuery(sql);
//
//            while (rs.next()) {
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                String email = rs.getString("email");
//                System.out.println("id: " + id + "/ name: " + name + "/ email: " + email);

//            }
            // 3) DB 데이터 조회(READ - 단건 조회)
//            String sql = "SELECT * FROM members WHERE id";
//            pstmt = conn.prepareStatement(sql);
//            pstmt.setInt(1, 1);
//
//            rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                String email = rs.getString("email");
//                System.out.println(id + " | " + name + " | " + email);
//            } else {
//                System.out.println("해당 ID의 회원이 없습니다.");
//            }

            // 4) DB 데이터 수정 (UPDATE)
//            String sql = "UPDATE members SET email = ? where id = ?";
//            pstmt = conn.prepareStatement(sql);
//            pstmt.setString(1, "newEmail.example.com");
//            pstmt.setInt(2, 1);
//
//            int updatedResult = pstmt.executeUpdate();
//            System.out.println(updatedResult + "명 수정됨");

            // 5) DB 데이터 삭제 (DELETE)
            String sql = "DELETE FROM members WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, 1);
            int deletedResult = pstmt.executeUpdate();
            System.out.println(deletedResult + "명 삭제됨");

        } catch (Exception e) {
            System.out.println("DB 와의 커넥션 중 예외 발생");
            e.printStackTrace(); // - 예외 발생 시 예외 메시지 + 호툴 스택 정보 출력 (예외 발생지 툴력)
        } finally {
            // 자원 해제 (자바 7버전 이상 - 자동 자원 해제) >> 생략 가능
            try {
                if (conn != null && stmt != null && rs != null) {
                    //
                    rs.close();
                    conn.close();
                    System.out.println("DB 연결 종료");
                }


            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
