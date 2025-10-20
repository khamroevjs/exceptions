void main() {
    try {
        throw new IOException();
    } catch (IOException e) {

        throw new RuntimeException();
    }
}