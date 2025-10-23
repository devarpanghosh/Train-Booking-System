Train Ticket Booking System - Swing GUI Version
A complete Java Swing GUI application for train ticket booking with JDBC connectivity.
Features
Beautiful Swing GUI
•	Gradient backgrounds and modern UI design
•	Color-coded buttons for different actions
•	Responsive tables with data visualization
•	Modal dialogs for interactions
•	Intuitive navigation between screens
Admin Features
•	Modern admin dashboard
•	Add trains with form validation
•	Update train details (name, timings, seats, fare)
•	Cancel trains with confirmation
•	View all trains in table format
•	View all bookings with filtering
•	Change admin password
•	Visual feedback for all actions
User Features
•	User-friendly registration form
•	Secure login system
•	Interactive dashboard
•	Browse trains in table view
•	Search trains by number/name
•	Check seat availability
•	Find trains between stations
•	Book tickets with payment simulation
•	View booking history
•	Cancel bookings with refund
•	View and update profile
•	Change password securely
Complete File List
Main Application Files
1. TrainBookingGUI.java          - Main entry point with splash screen
2. AdminDashboard.java            - Admin dashboard
3. UserDashboard.java             - User dashboard
4. DatabaseConfig.java            - Database configuration (same as console)
Model Classes (Reuse from console version)
5. User.java
6. Train.java
7. Booking.java
Service Classes
8. AdminService.java              - Admin operations (reuse from console)
9. UserService.java               - User operations (reuse from console)
10. TrainService.java             - Train operations (reuse from console)
11. AdminServiceGUI.java          - GUI-specific admin operations
12. UserServiceGUI.java           - GUI-specific user operations
GUI Frame Classes
13. AddTrainFrame.java            - Add new train form
14. UpdateTrainFrame.java         - Update train details
15. RemoveTrainFrame.java         - Cancel trains
16. ViewTrainsFrame.java          - Display all trains
17. ViewAllBookingsFrame.java     - Display all bookings (admin)
18. UserRegistrationFrame.java    - User registration form
19. SearchTrainsFrame.java        - Search trains
20. CheckSeatsFrame.java          - Check seat availability
21. BetweenStationsFrame.java     - Trains between stations
22. BookTicketFrame.java          - Book ticket with payment
23. BookingHistoryFrame.java      - User booking history
24. UserProfileFrame.java         - View user profile
25. UpdateProfileFrame.java       - Update user profile


Setup Instructions
Prerequisites
•	Java JDK 8 or higher
•	MySQL Server
•	MySQL JDBC Driver (mysql-connector-j-8.x.x.jar)
•	VS Code with Java Extension Pack





Step-by-Step Setup
1. Project Structure
TrainBookingGUI/src/
├── TrainBookingGUI.java
├── AdminDashboard.java
├── UserDashboard.java
├── DatabaseConfig.java
├── User.java
├── Train.java
├── Booking.java
├── AdminService.java
├── UserService.java
├── TrainService.java
├── AdminServiceGUI.java
├── UserServiceGUI.java
├── AddTrainFrame.java
├── UpdateTrainFrame.java
├── RemoveTrainFrame.java
├── ViewTrainsFrame.java
├── ViewAllBookingsFrame.java
├── UserRegistrationFrame.java
├── SearchTrainsFrame.java
├── CheckSeatsFrame.java
├── BetweenStationsFrame.java
├── BookTicketFrame.java
├── BookingHistoryFrame.java
├── UserProfileFrame.java
├── UpdateProfileFrame.java
└── mysql-connector-j-9.4.0.jar
2. Update DatabaseConfig.java
private static final String PASSWORD = "your_mysql_password";
3. Compile All Files
Windows:
javac -cp ".;mysql-connector-j-9.4.0.jar" *.java
Linux/Mac:
javac -cp ".:mysql-connector-j-9.4.0.jar" *.java
4. Run the GUI Application
Windows:
java -cp ".;mysql-connector-j-9.4.0.jar" TrainBookingGUI
Linux/Mac:
java -cp ".:mysql-connector-j-9.4.0.jar" TrainBookingGUI
5. Create Run Scripts
run_gui.bat (Windows):
@echo off
echo Compiling...
javac -cp ".;mysql-connector-j-9.4.0.jar" *.java
if %ERRORLEVEL% EQU 0 (
    echo Running GUI Application...
    java -cp ".;mysql-connector-j-9.4.0.jar" TrainBookingGUI
) else (
    echo Compilation failed!
    pause
)
run_gui.sh (Linux/Mac):
#!/bin/bash
echo "Compiling..."
javac -cp ".:mysql-connector-j-9.4.0.jar" *.java
if [ $? -eq 0 ]; then
    echo "Running GUI Application..."
    java -cp ".:mysql-connector-j-9.4.0.jar" TrainBookingGUI
else
    echo "Compilation failed!"
fi
Using the Application
First Time Launch
1.	Application starts → Database auto-creates
2.	Main screen appears with 4 options:
–	Admin Login
–	User Login
–	Register New User
–	View Train Schedule (Public)
–	Exit
Admin Workflow
1.	Click “Admin Login”
2.	Enter credentials:
–	Username: admin
–	Password: admin123
3.	Admin Dashboard opens with buttons:
–	Add Train
–	Update Train
–	Remove Train
–	View All Trains
–	View Bookings
–	Change Password
–	Profile
–	Logout
Adding a Train
1.	Click “Add Train”
2.	Fill form:
–	Train Number (e.g., T001)
–	Train Name (e.g., Rajdhani Express)
–	Source Station
–	Destination Station
–	Departure Time (HH:MM:SS)
–	Arrival Time (HH:MM:SS)
–	Total Seats (spinner)
–	Fare Per Seat (spinner)
3.	Click “Add Train”
4.	Success message appears
User Workflow
Registration
1.	Click “Register New User”
2.	Fill registration form:
–	Name
–	Email
–	Password
–	Confirm Password
–	Phone
–	Address
3.	Click “Register”
4.	Success → Can now login
Login
1.	Click “User Login”
2.	Enter email and password
3.	User Dashboard opens
Booking a Ticket
1.	From dashboard, click “Book Ticket”
2.	Select train from dropdown
3.	Train details appear automatically
4.	Enter journey date (YYYY-MM-DD)
5.	Select number of seats (spinner)
6.	Total fare updates automatically
7.	Click “Proceed to Payment”
8.	Payment Dialog opens:
–	Select payment method (Card/UPI/Net Banking)
–	Enter payment details
–	Click “Pay Now”
9.	Payment processes → Booking confirmed!
10.	PNR displayed
Viewing Booking History
1.	Click “Booking History”
2.	Table shows all bookings
3.	Select booking and click “Cancel” if needed
4.	Confirmation dialog appears
5.	Cancellation → Refund message shown
GUI Features
Color Scheme
•	Admin Dashboard: Green gradient (#4CAF50 to #1B5E20)
•	User Dashboard: Blue gradient (#2196F3 to #0D4791)
•	Main Screen: Blue gradient with white panels
•	Buttons: Color-coded by function
–	Green: Primary actions (Add, Book, Login)
–	Blue: Secondary actions (View, Search)
–	Orange: Update actions
–	Red: Delete/Cancel actions
–	Purple: Profile/Settings
UI Components
•	JTable: Data display with sorting
•	JSpinner: Number inputs (seats, fare)
•	JComboBox: Dropdown selections
•	JDialog: Modal windows
•	JTextArea: Multi-line text (address, details)
•	JRadioButton: Payment method selection
•	Gradient Panels: Custom painted backgrounds
User Experience
•	Hover effects on buttons
•	Color changes on mouse over
•	Confirmation dialogs for critical actions
•	Success/Error messages with icons
•	Auto-refresh after operations
•	Responsive layouts with GridBagLayout
•	Scrollable tables and forms
🔧 VS Code Configuration
launch.json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "java",
            "name": "Launch Train Booking GUI",
            "request": "launch",
            "mainClass": "TrainBookingGUI",
            "classPaths": [
                "${workspaceFolder}",
                "${workspaceFolder}/mysql-connector-j-9.4.0.jar"
            ]
        }
    ]
}
settings.json
{
    "java.project.sourcePaths": ["."],
    "java.project.referencedLibraries": [
        "mysql-connector-j-*.jar"
    ]
}
Database Schema
Same as console version - automatically created on first run.
Troubleshooting
Issue: Frames not appearing
Solution: Ensure setVisible(true) is called last in constructors
Issue: Look and Feel errors
Solution: Wrap in try-catch or remove UIManager.setLookAndFeel()
Issue: Table not updating
Solution: Call model.fireTableDataChanged() or recreate model
Issue: Buttons not responding
Solution: Check ActionListener is properly added
Issue: Layout issues
Solution: Use pack() before setVisible(true) or set proper constraints
Advanced Features
Custom Components
Create custom components for reusability:
public class StyledButton extends JButton {
    public StyledButton(String text, Color color) {
        super(text);
        setBackground(color);
        setForeground(Color.WHITE);
        // ... styling
    }
}
Add Icons
Download icons and add to buttons:
ImageIcon icon = new ImageIcon("icons/train.png");
button.setIcon(icon);
Keyboard Shortcuts
Add mnemonics:
button.setMnemonic(KeyEvent.VK_B); // Alt+B
Custom Dialogs
Create reusable dialog classes for common operations.
Performance Tips
1.	Use DefaultTableModel for dynamic data
2.	Call setAutoResizeMode() for tables
3.	Use SwingWorker for long operations
4.	Implement pagination for large datasets
5.	Cache frequently accessed data
Security Notes
Current Implementation:
•	Passwords in plain text
•	No input sanitization
•	No session management
For Production:
•	Hash passwords (BCrypt)
•	Validate all inputs
•	Implement proper session handling
•	Add CAPTCHA for login
•	Use HTTPS for deployment
Next Steps
1.	Add printing functionality for tickets
2.	Implement email notifications
3.	Add reports with charts (JFreeChart)
4.	Create seat maps with visual selection
5.	Add admin analytics dashboard
6.	Implement user ratings for trains
7.	Add real-time seat updates
Learning Resources
•	Oracle Swing Tutorial
•	Java GUI Programming
•	JDBC Best Practices
•	MVC Pattern in Java
