package th.ac.cdti.rottenpotatoes.domain;

/** The five movie ratings, each with the label shown to people. */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  public String label() {
    return label;
  }

  /**
   * Finds the rating with the given label.
   *
   * @param label the label, for example PG-13
   * @return the rating with that label
   * @throws IllegalArgumentException if no rating has the label
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
