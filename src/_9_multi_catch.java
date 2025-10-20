import java.sql.SQLException;

void main() {
    try {
        dummy(1);
    } catch (IOException | SQLException e) {
        //ignore
    }

/*
    try {
        dummy(1);
    } catch (Exception | IOException e) { // COMPILE ERROR - IOException is subclass

    }
 */
}

void dummy(int input) throws IOException, SQLException {
    if (input == 1) {
        throw new IOException();
    }
    throw new SQLException();
}