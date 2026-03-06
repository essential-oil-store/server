package service.order.create;

import java.util.regex.Pattern;

import exception.ValidationException;

public class CreateOrderCommand {
    private static final int SHIPPING_ADDRESS_MIN_LENGTH = 5;
    private static final int SHIPPING_ADDRESS_MAX_LENGTH = 1000;
    private static final int SHIPPING_PHONE_MAX_LENGTH = 50;
    private static final int SHIPPING_NAME_MIN_LENGTH = 2;
    private static final int SHIPPING_NAME_MAX_LENGTH = 255;
    private static final int NOTES_MAX_LENGTH = 2000;
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[+]?[-() 0-9]{9,50}$");

    private String shippingAddress;
    private String shippingPhone;
    private String shippingName;
    private String notes;

    public CreateOrderCommand(String shippingAddress, String shippingPhone, String shippingName, String notes) throws ValidationException {
        if (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            throw new ValidationException("Shipping address is required");
        }
        if (shippingAddress.trim().length() < SHIPPING_ADDRESS_MIN_LENGTH) {
            throw new ValidationException("Shipping address is too short");
        }
        if (shippingAddress.trim().length() > SHIPPING_ADDRESS_MAX_LENGTH) {
            throw new ValidationException("Shipping address cannot exceed " + SHIPPING_ADDRESS_MAX_LENGTH + " characters");
        }

        if (shippingPhone == null || shippingPhone.trim().isEmpty()) {
            throw new ValidationException("Shipping phone is required");
        }
        if (shippingPhone.trim().length() > SHIPPING_PHONE_MAX_LENGTH) {
            throw new ValidationException("Shipping phone cannot exceed " + SHIPPING_PHONE_MAX_LENGTH + " characters");
        }
        if (!PHONE_PATTERN.matcher(shippingPhone.trim()).matches()) {
            throw new ValidationException("Shipping phone format is invalid");
        }

        if (shippingName == null || shippingName.trim().isEmpty()) {
            throw new ValidationException("Shipping name is required");
        }
        if (shippingName.trim().length() < SHIPPING_NAME_MIN_LENGTH) {
            throw new ValidationException("Shipping name is too short");
        }
        if (shippingName.trim().length() > SHIPPING_NAME_MAX_LENGTH) {
            throw new ValidationException("Shipping name cannot exceed " + SHIPPING_NAME_MAX_LENGTH + " characters");
        }

        String normalizedNotes = notes != null ? notes.trim() : "";
        if (normalizedNotes.length() > NOTES_MAX_LENGTH) {
            throw new ValidationException("Notes cannot exceed " + NOTES_MAX_LENGTH + " characters");
        }

        this.shippingAddress = shippingAddress.trim();
        this.shippingPhone = shippingPhone.trim();
        this.shippingName = shippingName.trim();
        this.notes = normalizedNotes;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getShippingPhone() {
        return shippingPhone;
    }

    public String getShippingName() {
        return shippingName;
    }

    public String getNotes() {
        return notes;
    }
}
