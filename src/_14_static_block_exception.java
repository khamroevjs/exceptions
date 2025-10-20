void main() {
    Test test = new Test();
    IO.println(test);
}

class Test {
    static {
        if (true) {
            throw new RuntimeException(); // Wraps in ExceptionInInitializerError
        }
    }
}