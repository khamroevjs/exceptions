void main() {
    try {
        throw new RuntimeException();
    } finally {
        return;
    }
}
