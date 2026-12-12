	import java.sql.*;
	import java.util.HashMap;
	import java.util.PriorityQueue;

	public class HospitalDAO {

	    public void showDoctors() {
	        String sql = "SELECT doctor_id, doctor_name, specialization FROM doctors";
	        try (Connection conn = DBConnection.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            System.out.println("\n--- Available Doctors ---");
	            while (rs.next()) {
	                System.out.printf("ID: %d | %s (%s)%n",
	                        rs.getInt("doctor_id"),
	                        rs.getString("doctor_name"),
	                        rs.getString("specialization"));
	            }
	        } catch (SQLException e) {
	            System.out.println("Error fetching doctors: " + e.getMessage());
	        }
	    }

	    public int registerOrGetPatient(String name, int age, String phone) throws SQLException {
	        String checkSql = "SELECT patient_id FROM patients WHERE phone = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
	            checkStmt.setString(1, phone);
	            ResultSet rs = checkStmt.executeQuery();
	            if (rs.next()) {
	                return rs.getInt("patient_id");
	            }
	        }

	        String insertSql = "INSERT INTO patients (full_name, age, phone) VALUES (?, ?, ?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement insertStmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
	            insertStmt.setString(1, name);
	            insertStmt.setInt(2, age);
	            insertStmt.setString(3, phone);
	            insertStmt.executeUpdate();

	            ResultSet keys = insertStmt.getGeneratedKeys();
	            if (keys.next()) {
	                return keys.getInt(1);
	            }
	        }
	        return -1;
	    }

	    public void bookAppointment(String name, int age, String phone, int doctorId, String symptoms, int severity) {
	        try {
	            int patientId = registerOrGetPatient(name, age, phone);
	            String sql = "INSERT INTO appointments (patient_id, doctor_id, symptoms, severity_level) VALUES (?, ?, ?, ?)";
	            try (Connection conn = DBConnection.getConnection();
	                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
	                pstmt.setInt(1, patientId);
	                pstmt.setInt(2, doctorId);
	                pstmt.setString(3, symptoms);
	                pstmt.setInt(4, severity);
	                pstmt.executeUpdate();
	                System.out.println("Patient added to triage queue successfully!");
	            }
	        } catch (SQLException e) {
	            System.out.println("Error booking appointment: " + e.getMessage());
	        }
	    }

	    public PriorityQueue<QueueTicket> loadWaitingQueue(HashMap<String, QueueTicket> phoneLookupMap) {
	        PriorityQueue<QueueTicket> pq = new PriorityQueue<>();
	        phoneLookupMap.clear();

	        String sql = "SELECT a.appointment_id, p.full_name, p.phone, d.doctor_name, a.symptoms, a.severity_level " +
	                     "FROM appointments a " +
	                     "JOIN patients p ON a.patient_id = p.patient_id " +
	                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
	                     "WHERE a.status = 'WAITING'";

	        try (Connection conn = DBConnection.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                QueueTicket ticket = new QueueTicket(
	                        rs.getInt("appointment_id"),
	                        rs.getString("full_name"),
	                        rs.getString("phone"),
	                        rs.getString("doctor_name"),
	                        rs.getString("symptoms"),
	                        rs.getInt("severity_level")
	                );
	                pq.offer(ticket);
	                phoneLookupMap.put(ticket.getPhone(), ticket);
	            }
	        } catch (SQLException e) {
	            System.out.println("Error loading queue: " + e.getMessage());
	        }
	        return pq;
	    }

	    public void markCompleted(int appointmentId) {
	        String sql = "UPDATE appointments SET status = 'COMPLETED' WHERE appointment_id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            pstmt.setInt(1, appointmentId);
	            pstmt.executeUpdate();
	        } catch (SQLException e) {
	            System.out.println("Error updating status: " + e.getMessage());
	        }
	    }
	}


