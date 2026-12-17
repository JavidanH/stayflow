package az.stayflow.lab;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AppTest {

    @Test
    void environmentWorks() {
        assertThat(Runtime.version().feature()).isEqualTo(21);
    }
}
