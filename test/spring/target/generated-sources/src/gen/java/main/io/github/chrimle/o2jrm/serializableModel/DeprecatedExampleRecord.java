package io.github.chrimle.o2jrm.serializableModel;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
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
public record DeprecatedExampleRecord(Boolean field1)
    implements Serializable {

  @JsonCreator
  public DeprecatedExampleRecord(final Boolean field1) {
    this.field1 = field1;
  }
}
