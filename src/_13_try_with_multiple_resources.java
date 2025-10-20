void main() throws Exception{
    try (Resource1 r1 = new Resource1();
         Resource2 r2 = new Resource2();
         Resource3 r3 = new Resource3()) {

    }
    // Closes in REVERSE order: r3.close(), r2.close() then r1.close()
}


class Resource1 implements AutoCloseable {

    @Override
    public void close() throws Exception {
        throw new RuntimeException("RESOURCE-1!!!");
    }
}

class Resource2 implements AutoCloseable {

    @Override
    public void close() throws Exception {
        throw new RuntimeException("RESOURCE-2!!!");
    }
}

class Resource3 implements AutoCloseable {

    @Override
    public void close() throws Exception {
        throw new RuntimeException("RESOURCE-3!!!");
    }
}