void main() {
    StringBuilder builder = new StringBuilder();
    try {
//        try {
//            throw new Exception();
//        }
//        catch (Exception e) {
//            builder.append(1);
//            throw e;
//        }
//        finally {
//            builder.append(2);
//            return;
//        }
        return;
    }
    catch (Exception e) {
        builder.append(3);
    }
    finally {
        builder.append(4);
    }
    System.out.println(builder);
}
