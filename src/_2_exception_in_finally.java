void main() {
    try {
        throw new IOException();
    } finally {
        throw new RuntimeException();
    }
}