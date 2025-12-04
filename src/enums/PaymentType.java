package enums;

public enum PaymentType {
    CASH,
    CARD,
    BANK_TRANSFER,
    OTHER;

    public static PaymentType fromString(String type) {
        try {
            return PaymentType.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return OTHER;
        }
    }
}
