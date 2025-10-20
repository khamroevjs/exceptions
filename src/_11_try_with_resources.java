void main() {
    try (MyResource r = new MyResource()) { // Exception here
        IO.println("BODY");
    } catch (Exception e) {
        IO.println("CATCH");
    }
}

class MyResource implements AutoCloseable {
    public MyResource() {
        throw new RuntimeException();
    }

    @Override
    public void close() {
        IO.println("CLOSE");
    }
}
