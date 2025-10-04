Email Sender
An Email Sender Application built with React + Tailwind CSS for the frontend and Spring Boot for the backend.
This tool allows you to compose and send emails from a custom UI, showing progress and feedback.

🎯 Features
Compose email with To, Subject, and Body fields
Rich text editor (TinyMCE) to format email body
Feedback in UI for sending status (loading, success, error)
Dark / Light theme support
Clean, mobile‑friendly UI with Tailwind CSS
Backend (Spring Boot) to handle sending emails via SMTP or mail API
🧰 Tech Stack
Layer	Technology / Library
Frontend	React, Tailwind CSS, TinyMCE
Backend	Spring Boot (Java)
Communication	HTTP / REST API
Email Sending	SMTP or email service (configured in backend)
Notifications	react-hot-toast
🚀 Getting Started
Prerequisites
Node.js and npm / yarn installed
Java (JDK 11+ or as required by your Spring Boot project)
SMTP credentials or email service (e.g., SendGrid, Gmail SMTP) configured for backend
Frontend Setup
Navigate to the frontend folder (if in separate folder, e.g. emailsenderfrontend)
cd emailsenderfrontend
Install dependencies
npm install
Start the development server
npm start
Backend Setup
Go to the backend project folder (e.g. EmailSenderApp)

cd EmailSenderApp
Ensure your application.properties (or application.yml) is configured with SMTP / mail service details:

spring.mail.host = smtp.example.com
spring.mail.port = 587
spring.mail.username = your_username
spring.mail.password = your_password
spring.mail.properties.mail.smtp.auth = true
spring.mail.properties.mail.smtp.starttls.enable = true
Build and run the Spring Boot app

./mvnw spring-boot:run
or

mvn clean package
java -jar target/your-backend.jar
📦 Usage
Open the frontend app in browser (usually at http://localhost:3000)
Fill in the To, Subject, and compose your message using the rich editor
Click Send Email
View the status toast notifications for success or failure
Check your email inbox/spam to confirm delivery
🛠️ Customization & Enhancements
Adjust the height of the TinyMCE editor via the height (or min_height, max_height, or autoresize) config
Style the card, buttons, inputs via Tailwind classes
Add more mail templates or rich features (attachments, inline images)
Add authentication for sending (user login)
Add email history / logs in backend + UI
🎨 UI Snapshot
image
🧩 Folder Structure (Suggested)
.
├── EmailSenderApp/           # Backend (Spring Boot)
│   ├── src/
│   ├── pom.xml
│   └── ...
├── emailsenderfrontend/      # Frontend
│   ├── src/
│   ├── package.json
│   └── ...
└── README.md
❤️ Acknowledgements
TinyMCE for the rich text editing
Tailwind CSS for rapid UI styling
Spring Boot for robust backend"# Email-Sender" 
