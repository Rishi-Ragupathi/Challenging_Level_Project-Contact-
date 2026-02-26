package Contact;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public abstract class Contact implements Serializable {

    private String name;
    private String number;
    private final LocalDateTime created;
    private LocalDateTime lastEdit;

    public Contact(String name, String number) {
        this.name = name;
        this.number = number;
        this.created = LocalDateTime.now();
        this.lastEdit = created;
    }

    abstract List<String> getEditableFields();

    abstract void setField(String field, String value);

    abstract String getFieldValue(String field);

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public LocalDateTime getLastEdit() {
        return lastEdit;
    }

    public void setLastEdit(LocalDateTime lastEdit) {
        this.lastEdit = lastEdit;
    }


}
