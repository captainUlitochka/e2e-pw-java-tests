package enums;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PACKAGE)
public enum UserLogins {

    USER_ADMIN("usr_admin");

    private final String name;
}
