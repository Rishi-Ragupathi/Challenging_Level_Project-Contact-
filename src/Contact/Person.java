package Contact;

import java.time.LocalDateTime;
import java.util.List;

public class Person extends Contact {

    private String surname;
    private String birthDate;
    private String gender;

    public Person(String name, String surname, String birthDate, String gender, String number) {
        super(name, number);
        this.surname = surname;
        if (birthDate == null) {
            this.birthDate = "[no data]";
        } else {
            this.birthDate = birthDate;
        }
        if (!gender.equals("M") && !gender.equals("F")) {
            this.gender = "[no data]";
        } else {
            this.gender = gender;
        }
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    List<String> getEditableFields() {
        return List.of("name", "surname", "birth", "gender", "number");
    }

    @Override
    void setField(String field, String value) {
        switch (field) {
            case "name":
                setName(value);
                break;
            case "surname":
                this.surname = value;
                break;
            case "birth":
                if (value == null || value.isBlank()) {
                    this.birthDate = "[no data]";
                } else {
                    this.birthDate = value;
                }
                break;
            case "gender":
                if (!value.equals("M") && !value.equals("F")) {
                    this.gender = "[no data]";
                } else {
                    this.gender = value;
                }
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
            case "surname":
                return surname;
            case "birth":
                return birthDate;
            case "gender":
                return gender;
            case "number":
                return getNumber();
            default:
                return "";
        }
    }
    @Override
    public String toString() {
        return "Name: " + getName() + " " + surname + "\n" +
                "Number: " + getNumber() + "\n" +
                "Birth date: " + birthDate + "\n" +
                "Gender: " + gender + "\n" +
                "Time created: " + getCreated() + "\n" +
                "Time last edit: " + getLastEdit();
    }

}
