package Contact;

import java.time.LocalDateTime;
import java.util.List;

public class Organization extends Contact {


    private String address;

    public Organization(String name, String address, String number) {
        super(name, number);
        this.address = address;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    List<String> getEditableFields() {
        return List.of("name", "address", "number");
    }

    @Override
    void setField(String field, String value) {
        switch (field) {
            case "name":
                setName(value);
                break;
            case "address":
                this.address = value;
                break;
            case "number":
                setNumber(value);
                break;
            default:
                System.out.println("Unknown field: " + field);
        }
        setLastEdit(LocalDateTime.now());
    }

    @Override
    String getFieldValue(String field) {
        switch (field) {
            case "name":
                return getName();
            case "address":
                return address;
            case "number":
                return getNumber();
            default:
                return "";
        }
    }

    @Override
    public String toString() {
        return "Organization name: " + getName() + "\n" +
                "Address: " + address + "\n" +
                "Number: " + getNumber() + "\n" +
                "Time created: " + getCreated() + "\n" +
                "Time last edit: " + getLastEdit();
    }

}
