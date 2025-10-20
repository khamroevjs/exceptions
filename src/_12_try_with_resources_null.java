void main() {
    MyResource r = null;
    try (r) {
        IO.println("BODY");
    }
}

class MyResource implements AutoCloseable {
    @Override
    public void close() {
        IO.println("CLOSE");
    }
}