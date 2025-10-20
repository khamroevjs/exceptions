void main() {
    int number = getNumber();
    IO.println(number);
}

int getNumber() {
    try {
        return 1;
    } catch (Exception e) {
        return 2;
    } finally {
        return 3;
    }
}