void main() {
    Test test = new Test();
}

class Test {
    static {
        if (true) {
            throw new RuntimeException("STATIC"); // ExceptionInInitializerError
        }
    }

    {
        if (true) {
            throw new RuntimeException("INSTANCE"); // Propagates as-is in constructor
        }
    }
}