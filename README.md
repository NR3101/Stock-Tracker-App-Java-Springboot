# Stock Tracker

A Spring Boot application for tracking stock prices using the Alpha Vantage API.

## Features

- Fetch real-time stock quotes from Alpha Vantage API
- Cache stock data to reduce API calls
- H2 database for data persistence
- RESTful API endpoints
- H2 Console for database management

## Technologies Used

- Java 25
- Spring Boot 4.0.0
- Spring Data JPA
- Spring WebFlux (WebClient)
- H2 Database
- Lombok
- Maven

## Prerequisites

- Java 25 or higher
- Maven 3.6+
- Alpha Vantage API Key (Get free key from [Alpha Vantage](https://www.alphavantage.co/support/#api-key))

## Setup

1. Clone the repository:
   ```bash
   git clone <your-repository-url>
   cd stock-tracker
   ```

2. Configure your API key:
   - Open `src/main/resources/application.properties`
   - Replace `YOUR_API_KEY_HERE` with your actual Alpha Vantage API key:
     ```properties
     alpha-vantage.apikey=YOUR_ACTUAL_API_KEY
     ```

3. Build the project:
   ```bash
   mvn clean install
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR file:
   ```bash
   java -jar target/stock-tracker-0.0.1-SNAPSHOT.jar
   ```

## Configuration

The application can be configured through `application.properties`:

- **API Configuration**: Alpha Vantage base URL and API key
- **Database**: H2 file-based database (stored in `./data/stock-tracker`)
- **Cache**: Simple in-memory caching enabled
- **H2 Console**: Available at `http://localhost:8080/h2-console`

## API Endpoints

- `GET /api/stocks/{symbol}` - Get stock information for a specific symbol
- (Add your other endpoints here)

## H2 Database Console

Access the H2 console at: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:file:./data/stock-tracker`
- **Username**: `sa`
- **Password**: (leave empty)

## Development

### Project Structure

```
src/
├── main/
│   ├── java/com/neeraj/stocktracker/
│   │   ├── client/          # External API clients
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── service/         # Business logic
│   │   └── StockTrackerApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

## License

This project is open source and available under the [MIT License](LICENSE).

## Author

Neeraj

## Acknowledgments

- [Alpha Vantage](https://www.alphavantage.co/) for providing the stock market API
- Spring Boot team for the excellent framework

