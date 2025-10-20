void main() {
    int number = getNumber();
    IO.println(number);
}

int getNumber() {
    try {
        return 1;
    } finally {
        return 2;
    }
}
