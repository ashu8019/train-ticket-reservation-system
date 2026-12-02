# Train Ticket Reservation System

Spring Boot and MySQL train reservation system with train search, seat availability, fare enquiries, ticket booking, and booking history.

## Repository

[View on GitHub](https://github.com/ashu8019/train-ticket-reservation-system)

Clone with:

```sh
git clone https://github.com/ashu8019/train-ticket-reservation-system.git
```

### About:
This project is about the Train-Ticket-Reservation-System which is used to view Train Schedule, search trains, Seat availability, Train timings. We can also enquire about fare of different trains. We can get information about train between two stations. We can book seats online. This provides a safe and secure seat reservation system. 
### Online Train Information and Reservation
<span style="color:blue">**This Website is built for following purpose:-**</span>
- View Trains Schedule
- Search Trains
- Seat Availability
- Train Timings
- Fare Enquiry
- Trains Between Stations
- Booking seats online.
- Login and Logout Security
- Password Changes
- Payment Gateway
- Ticket Booking History

<span style="color:blue">**The Admin have the following access to this website:-**</span>
- Login
- Add Trains
- Update Trains
- Remove  or cancle Trains
- View Trains
- Profile Edit
- Logout

<span style="color:blue">**The Users have the following Access:-**</span>
- Register
- Login
- View Trains
- Check Seat Availability
- Search Trains
- Train Avaiablity and Fare Between Stations
- Books Tickets
- View Booking History
- View Profile
- Update Profile
- Change Password
- Logout

### Technologies used
- Java 17, Spring Boot 3.5, Spring MVC, Spring JDBC, MySQL
- HTML, CSS, Bootstrap

### Project layout

- Java code: `src/main/java/com/trainbook/`
- MVC endpoints: `controller/`
- Data models: `model/`
- Business services: `service/`
- Shared constants and utilities: `constants/` and `util/`
- Configuration: `src/main/resources/application.properties`
- HTML, CSS, and image assets: `src/main/resources/static/`

### Local setup (MySQL + Spring Boot)

1. Install JDK 17 or newer, Maven 3.9 or newer, and MySQL 8 or newer.
2. Create the `reservation` database and the `CUSTOMER`, `ADMIN`, `TRAIN`, and `HISTORY` tables by running the SQL in [Dummy-Database.md](Dummy-Database.md) with a MySQL client.
3. Set connection values in the shell before launching the app. Do not put database credentials in source files or commit them:

   ```sh
   export DB_URL="jdbc:mysql://localhost:3306/reservation?serverTimezone=UTC"
   export DB_USERNAME="your_app_user"
   export DB_PASSWORD="your_secret"
   ```

   `DB_USERNAME` and `DB_PASSWORD` are required; the URL defaults to local MySQL. Use a dedicated database account with only the permissions required by the app. Environment variables `SERVER_PORT` and `DB_URL` can change the defaults.

4. From the project root, build and run:

   ```sh
   mvn clean package
   java -jar target/TrainBook-1.0.0-SNAPSHOT.jar
   ```

5. Open [http://localhost:8083/trainbook/](http://localhost:8083/trainbook/) and use the existing login, booking, search, history, and admin pages. To use a different HTTP port, set `SERVER_PORT` before startup.

## Screenshots

### User login
![User login page](Screenshots/user-login-sidebar.png)

### Login options
![User, registration, and admin login options](Screenshots/login-options.png)

### Running trains
![Running trains list](Screenshots/running-trains.png)

### Add trains
![Admin add trains page](Screenshots/admin-add-trains.png)

