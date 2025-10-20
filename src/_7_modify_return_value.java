void main() {
    int number = test1();
    StringBuilder str = test2();

    IO.println(number);
    IO.println(str.toString());
}

public int test1() {
    int x = 1;
    try {
        return x; // Value 1 is saved
    } finally {
        x = 2;
    }
}

public StringBuilder test2() {
    StringBuilder sb = new StringBuilder("Hello");
    try {
        return sb;
    } finally {
        sb.append(" World");
    }
}