package th.ac.cdti.rottenpotatoes.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MoviegoerTest {
    @Test void stripsSpacesAroundNameAndEmail() {
        Moviegoer goer = new Moviegoer("  Alice  ", "  alice@example.com  ");
        assertThat(goer.name()).isEqualTo("Alice");
        assertThat(goer.email()).isEqualTo("alice@example.com");
    }

    @Test void rejectsBlankName() {
        assertThatThrownBy(() -> new Moviegoer("   ", "alice@example.com"))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test void rejectsEmailWithoutAtSign() {
        assertThatThrownBy(() -> new Moviegoer("Alice", "alice.example.com"))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("@");
    }
}