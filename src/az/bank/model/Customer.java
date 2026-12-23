package az.bank.model;

public class Customer {
    private final int id;
    private String fullName;
    private final String finCode;
    private String phone;

    public Customer(int id, String fullName, String finCode, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.finCode = finCode;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getFinCode() {
        return finCode;
    }

    public String getPhone() {
        return phone;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Customer other = (Customer) obj;
        return finCode.equalsIgnoreCase(other.finCode);
    }

    @Override
    public int hashCode() {
        return finCode.toUpperCase().hashCode();
    }

    @Override
    public String toString() {
        return "Müştəri{id=" + id + ", ad='" + fullName + "', FİN=" + finCode
                + ", telefon=" + phone + "}";
    }
}
