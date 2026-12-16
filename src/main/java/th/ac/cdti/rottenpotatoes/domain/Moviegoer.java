package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/** A person who browses the catalog. Immutable. */
public record Moviegoer(String name, String email) {

  /**
   * Validates and normalises the fields before the record is created.
   *
   * @throws NullPointerException if name or email is null
   * @throws IllegalArgumentException if name is blank or email has no @ sign
   */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (email.isBlank() || !email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
    name = name.strip();
    email = email.strip();
  }
}
