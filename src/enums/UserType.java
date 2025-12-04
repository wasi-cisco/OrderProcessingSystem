package enums;

import java.util.Arrays;

public enum UserType {
    REGULAR(1),
    PREMIUM(2),
    ADMIN(3);

    private final int code;

    UserType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static UserType fromCode(int code) {
        return Arrays.stream(values())
            .filter(type -> type.code == code)
            .findFirst()
            .orElse(REGULAR);
    }
}
