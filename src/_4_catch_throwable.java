void main () {
    try {
        throw new StackOverflowError();
    } catch (Throwable t) {
        IO.println("CAUGHT StackOverflowError");
    }
}
