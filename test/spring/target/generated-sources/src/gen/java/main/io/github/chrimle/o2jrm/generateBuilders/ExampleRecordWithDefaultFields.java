package io.github.chrimle.o2jrm.generateBuilders;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import org.springframework.lang.Nullable;

/**
 * Example of a Record with default fields
 *
 * @param field1 a String field with a default value
 */
public record ExampleRecordWithDefaultFields(String field1) {

  @JsonCreator
  public ExampleRecordWithDefaultFields(final String field1) {
    this.field1 = Objects.requireNonNullElse(field1, "someDefaultValue");
  }

  /** Builder class for {@link ExampleRecordWithDefaultFields }. */
  public static class Builder {

    private String field1;

    /**
     * Sets the value of {@link ExampleRecordWithDefaultFields#field1 }.
     *
     * <p><b>NOTE:</b> Pass-by-reference is used!
     *
     * @param field1 a String field with a default value.
     * @return this {@link Builder}-instance for method-chaining.
     */
    public Builder field1(final String field1) {
      this.field1 = field1;
      return this;
    }

    /**
     * Builds a {@link ExampleRecordWithDefaultFields }-instance with the values provided in preceding
     * builder methods.
     *
     * <p><b>NOTE:</b> Pass-by-reference is used!
     *
     * @return a new {@link ExampleRecordWithDefaultFields }-instance.
     */
    public ExampleRecordWithDefaultFields build() {
      return new ExampleRecordWithDefaultFields(
          field1);
    }
  }

  /** Creates a new {@link Builder}-instance. */
  public static ExampleRecordWithDefaultFields.Builder builder() {
    return new ExampleRecordWithDefaultFields.Builder();
  }
}
