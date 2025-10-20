void main() throws Exception {
    try (MyResource r = new MyResource()) {
        r.doWork();
    }
}

class MyResource implements AutoCloseable {
    public void doWork() throws Exception {
        throw new Exception("WORK EXCEPTION!!!");
    }

    @Override
    public void close() throws Exception {
        throw new Exception("CLOSE EXCEPTION!!!");
    }
}


