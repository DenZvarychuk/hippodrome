# Hippodrome

A horse race simulation project to practice ***testing*** with `JUnit6` + `Mockito` and ***logging*** with `Log4j2`.

## Testing

The project includes comprehensive unit tests using **JUnit 5** and **Mockito** framework to ensure code quality and
reliability.

### Testing Coverage

- **Horse class tests**: Validation of constructor parameters, movement behavior, and distance calculation
- **Hippodrome class tests**: Testing race initialization, horse collection management, and winner determination
- **Main class tests**: Verification of application running time
- **Mocking**: Mockito is used to mock Horse objects and verify interactions in Hippodrome tests
- **Parameterized tests**: Multiple test scenarios with different input values
- **Exception testing**: Verification of proper exception handling for invalid inputs

## Logging Configuration

**Note:** Log files will be divided (rolled) into separate files based on the `Log4j2` configuration settings. This is
intentionally configured to demonstrate the file rolling feature. A new log file is created every minute, and files
older than 10 minutes are automatically deleted

## Running the Application

Execute the `Main` class to start the horse race simulation. The application will:

- Create a race with 7 horses
- Run the simulation with real-time console output
- Generate log files in the `logs` directory
- Display the winner at the end

## Log Files

Log files are stored in the `logs` directory with the pattern `hippodrome.YYYY-MM-DD-HH-mm.log`.

