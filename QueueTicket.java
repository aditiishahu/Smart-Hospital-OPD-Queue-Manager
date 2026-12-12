public class QueueTicket implements Comparable<QueueTicket> {
    private int appointmentId;
    private String patientName;
    private String phone;
    private String doctorName;
    private String symptoms;
    private int severityLevel; // 1 = Critical, 2 = Urgent, 3 = Normal OPD

    public QueueTicket(int appointmentId, String patientName, String phone,
                       String doctorName, String symptoms, int severityLevel) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phone = phone;
        this.doctorName = doctorName;
        this.symptoms = symptoms;
        this.severityLevel = severityLevel;
    }

    public int getAppointmentId() { return appointmentId; }
    public String getPatientName() { return patientName; }
    public String getPhone() { return phone; }
    public String getDoctorName() { return doctorName; }
    public String getSymptoms() { return symptoms; }
    public int getSeverityLevel() { return severityLevel; }

    public String getSeverityLabel() {
        if (severityLevel == 1) return "CRITICAL";
        if (severityLevel == 2) return "URGENT";
        return "NORMAL OPD";
    }

    @Override
    public int compareTo(QueueTicket other) {
        if (this.severityLevel != other.severityLevel) {
            return Integer.compare(this.severityLevel, other.severityLevel);
        }
        return Integer.compare(this.appointmentId, other.appointmentId);
    }

    @Override
    public String toString() {
        return String.format("[Ticket #%d | %s] Patient: %s (%s) | Doctor: %s | Symptoms: %s",
                appointmentId, getSeverityLabel(), patientName, phone, doctorName, symptoms);
    }
}
