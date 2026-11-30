package io.github.chrimle.o2jrm.additionalModelTypeAnnotations;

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
 * Example of a Record with two extra annotations
 *
 * @param field1 a boolean field
 */
@io.github.chrimle.o2jrm.test.annotations.TestAnnotationOne
@io.github.chrimle.o2jrm.test.annotations.TestAnnotationTwo
@io.github.chrimle.o2jrm.test.annotations.TestAnnotationThree
@io.github.chrimle.o2jrm.test.annotations.TestExtraAnnotation
@io.github.chrimle.o2jrm.test.annotations.TestExtraAnnotationTwo
public record ExampleRecordWithTwoExtraAnnotations(Boolean field1) {

  @JsonCreator
  public ExampleRecordWithTwoExtraAnnotations(final Boolean field1) {
    this.field1 = field1;
  }
}
