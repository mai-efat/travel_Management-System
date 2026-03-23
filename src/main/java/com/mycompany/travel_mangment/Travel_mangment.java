package com.mycompany.travel_mangment;

import java.sql.*;
import java.time.LocalDate;

public class Travel_mangment {

    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/travel_system";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "shortmind96$";

    static class TravelService {
        private final String url, user, pass;

        TravelService(String url, String user, String pass) {
            this.url = url;
            this.user = user;
            this.pass = pass;
        }

        private Connection getConn() throws SQLException {
            return DriverManager.getConnection(url, user, pass);
        }

        public int createUser(String name, String email) throws SQLException {
            String sql = "INSERT INTO Users(name, email) VALUES (?, ?)";
            try (Connection c = getConn();
                 PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, name);
                ps.setString(2, email);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    return rs.getInt(1);
                }
            }
        }

        public void searchFlights(String from, String to, LocalDate date) throws SQLException {
            String sql = "SELECT * FROM Flights WHERE from_city=? AND to_city=? AND flight_date=?";
            try (Connection c = getConn();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, from);
                ps.setString(2, to);
                ps.setDate(3, Date.valueOf(date));
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Flight ID: " + rs.getInt("flight_id")
                                + " Price: " + rs.getDouble("price"));
                    }
                }
            }
        }

        public int bookFlight(int userId, int flightId) throws SQLException {
            String sql = "INSERT INTO Bookings(user_id, flight_id, booking_date, status) VALUES (?, ?, CURDATE(), 'Booked')";
            try (Connection c = getConn();
                 PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setInt(2, flightId);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    return rs.getInt(1);
                }
            }
        }

        public void searchHotelsAndRooms(String city) throws SQLException {
            String sql = """
                SELECT h.hotel_name, r.room_id, r.room_type, r.price_per_night
                FROM Hotels h JOIN Rooms r ON h.hotel_id = r.hotel_id
                WHERE h.city=?
                """;
            try (Connection c = getConn();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, city);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Hotel: " + rs.getString("hotel_name")
                                + " RoomID: " + rs.getInt("room_id")
                                + " Room: " + rs.getString("room_type")
                                + " Price: " + rs.getDouble("price_per_night"));
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        TravelService svc = new TravelService(DB_URL, DB_USER, DB_PASS);

        try {
            int usermona   = svc.createUser("mona", "mona@gmail.com");
            int userfady = svc.createUser("fady", "fady@gmail.com");

            System.out.println("Created mona user_id=" + usermona);
            System.out.println("Created fady user_id=" + userfady);

            System.out.println("\n--- Flights Cairo -> Dubai on 2026-02-10 ---");
            svc.searchFlights("Cairo", "Dubai", LocalDate.of(2026, 2, 10));

            System.out.println("\n--- Book flight flight_id=1 for Ali ---");
            int bookingFlight = svc.bookFlight(usermona, 3);
            System.out.println("Flight booking_id=" + bookingFlight);

            System.out.println("\n--- Hotels & Rooms in London ---");
            svc.searchHotelsAndRooms("London");

            System.out.println("Done");
        } catch (SQLException e) {
            System.out.println(" DB Error: " + e.getMessage());
        }
    }
}
