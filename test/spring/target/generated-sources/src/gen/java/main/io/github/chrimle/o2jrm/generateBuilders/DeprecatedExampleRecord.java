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
 * Example of a deprecated Record
 *
 * @deprecated
 * @param field1 a boolean field
 */
@Deprecated
public record DeprecatedExampleRecord(Boolean field1) {

  @JsonCreator
  public DeprecatedExampleRecord(final Boolean field1) {
    this.field1 = field1;
  }

  /** Builder class for {@link DeprecatedExampleRecord }. */
  public static class Builder {

    private Boolean field1;

    /**
     * Sets the value of {@link DeprecatedExampleRecord#field1 }.
     *
     * <p><b>NOTE:</b> Pass-by-reference is used!
     *
     * @param field1 a boolean field.
     * @return this {@link Builder}-instance for method-chaining.
     */
    public Builder field1(final Boolean field1) {
      this.field1 = field1;
      return this;
    }

    /**
     * Builds a {@link DeprecatedExampleRecord }-instance with the values provided in preceding
     * builder methods.
     *
     * <p><b>NOTE:</b> Pass-by-reference is used!
     *
     * @return a new {@link DeprecatedExampleRecord }-instance.
     */
    public DeprecatedExampleRecord build() {
      return new DeprecatedExampleRecord(
          field1);
    }
  }

  /** Creates a new {@link Builder}-instance. */
  public static DeprecatedExampleRecord.Builder builder() {
    return new DeprecatedExampleRecord.Builder();
  }
}
