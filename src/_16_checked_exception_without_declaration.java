void main() {
    sneakyThrow(new IOException());
}

<T extends Throwable> void sneakyThrow(Throwable t) throws T {
    throw (T) t;
}
