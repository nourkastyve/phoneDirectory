public record Contact(String name, String phoneNumber) {
    @Override
    public String toString() {
        return name + " " + phoneNumber;
    }
}
