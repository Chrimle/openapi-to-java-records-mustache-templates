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
 * Example of a Record with an extra annotation
 *
 * @param field1 a boolean field with an extra field annotation
 * @param field2 a boolean field with two extra field annotations
 */
@io.github.chrimle.o2jrm.test.annotations.TestExtraAnnotation
public record ExampleRecordWithOneExtraAnnotation(
    @io.github.chrimle.o2jrm.test.annotations.TestFieldExtraAnnotationOne
    Boolean field1,
    @io.github.chrimle.o2jrm.test.annotations.TestFieldExtraAnnotationOne
@io.github.chrimle.o2jrm.test.annotations.TestFieldExtraAnnotationTwo
    Boolean field2)
    implements Serializable {

  @JsonCreator
  public ExampleRecordWithOneExtraAnnotation(
      final Boolean field1,
      final Boolean field2) {
    this.field1 = field1;
    this.field2 = field2;
  }
}
