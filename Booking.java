
import java.sql.Date;

public class Booking {
    private int id;
    private int userId;
    private int trainId;
    private Date bookingDate;
    private Date journeyDate;
    private int numSeats;
    private double totalFare;
    private String status;
    private String paymentStatus;
    private String pnrNumber;
    private String trainName;
    private String trainNumber;
    private String sourceStation;
    private String destinationStation;

    public Booking() {}

    public Booking(int id, int userId, int trainId, Date bookingDate, Date journeyDate,
                   int numSeats, double totalFare, String status, String paymentStatus, String pnrNumber) {
        this.id = id;
        this.userId = userId;
        this.trainId = trainId;
        this.bookingDate = bookingDate;
        this.journeyDate = journeyDate;
        this.numSeats = numSeats;
        this.totalFare = totalFare;
        this.status = status;
        this.paymentStatus = paymentStatus;
        this.pnrNumber = pnrNumber;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getTrainId() { return trainId; }
    public void setTrainId(int trainId) { this.trainId = trainId; }
    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }
    public Date getJourneyDate() { return journeyDate; }
    public void setJourneyDate(Date journeyDate) { this.journeyDate = journeyDate; }
    public int getNumSeats() { return numSeats; }
    public void setNumSeats(int numSeats) { this.numSeats = numSeats; }
    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getPnrNumber() { return pnrNumber; }
    public void setPnrNumber(String pnrNumber) { this.pnrNumber = pnrNumber; }
    public String getTrainName() { return trainName; }
    public void setTrainName(String trainName) { this.trainName = trainName; }
    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }
    public String getSourceStation() { return sourceStation; }
    public void setSourceStation(String sourceStation) { this.sourceStation = sourceStation; }
    public String getDestinationStation() { return destinationStation; }
    public void setDestinationStation(String destinationStation) { this.destinationStation = destinationStation; }
}