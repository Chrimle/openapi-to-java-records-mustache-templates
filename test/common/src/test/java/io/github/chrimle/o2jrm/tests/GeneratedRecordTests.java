/*
 * Copyright © 2024-2027 Chrimle.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.chrimle.o2jrm.tests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import io.github.chrimle.o2jrm.test.annotations.*;
import io.github.chrimle.o2jrm.test.interfaces.TestInterfaceOne;
import io.github.chrimle.o2jrm.test.interfaces.TestInterfaceTwo;
import io.github.chrimle.o2jrm.test.meta.configs.ConfigOption;
import io.github.chrimle.o2jrm.test.meta.configs.Library;
import io.github.chrimle.o2jrm.test.meta.filters.AssumptionFilter;
import io.github.chrimle.o2jrm.test.meta.filters.Condition;
import io.github.chrimle.o2jrm.test.meta.filters.GeneratedRecordProvider;
import io.github.chrimle.o2jrm.test.meta.models.GeneratedField;
import io.github.chrimle.o2jrm.test.meta.models.GeneratedSource;
import io.github.chrimle.o2jrm.test.utils.AssertionUtils;
import io.github.chrimle.o2jrm.test.utils.CustomAssertions;
import io.github.chrimle.o2jrm.test.utils.GeneratedRecordTestUtils;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.GeneratorConfigurationTests.ConfigOptionsTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.GeneratorConfigurationTests.ConfigOptionsTests.AdditionalModelTypeAnnotationsTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.GeneratorConfigurationTests.ConfigOptionsTests.GenerateBuildersTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.GeneratorConfigurationTests.ConfigOptionsTests.SerializableModelTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.DeprecatedTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.PropertiesTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.PropertiesTests.PropertyTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.PropertiesTests.PropertyTests.DefaultTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.PropertiesTests.PropertyTests.XFieldExtraAnnotationTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.TypeTests;
import io.github.chrimle.o2jrm.tests.GeneratedRecordTests.OpenAPITests.SchemaTests.XClassExtraAnnotationTests;
import java.io.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.DisabledIf;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;

/**
 * Tests for <b>all</b> generated {@code record} classes. Tests are grouped by the <i>method of
 * configuring</i> the resulting {@code record}.
 *
 * <p>
 *
 * <h2>Table of Contents</h2>
 *
 * <i>All tests are categorized and grouped accordingly, using {@link Nested} classes. This is the
 * complete list of tested <i>properties</i> and <i>configurations</i>.<br>
 *
 * <p><b>OpenAPI Specification</b>
 *
 * <p>{@link OpenAPITests}
 *
 * <ul>
 *   <li>{@link SchemaTests `components.schemas.{schema}`}
 *   <li>{@link TypeTests `components.schemas.{schema}.type`}
 *   <li>{@link DeprecatedTests `components.schemas.{schema}.deprecated`}
 *   <li>{@link XClassExtraAnnotationTests `components.schemas.{schema}.x-class-extra-annotation`}
 *   <li>{@link PropertiesTests `components.schemas.{schema}.properties`}
 *   <li>{@link PropertyTests `components.schemas.{schema}.properties.{property}`}
 *   <li>{@link DefaultTests `components.schemas.{schema}.properties.{property}.default`}
 *   <li>{@link XFieldExtraAnnotationTests
 *       `components.schemas.{schema}.properties.{property}.x-field-extra-annotation`}
 * </ul>
 *
 * <p><b>`openapi-generator` Configurations</b>
 *
 * <p>{@link GeneratorConfigurationTests}
 *
 * <ul>
 *   <li>{@link ConfigOptionsTests configOptions}
 *   <li>{@link AdditionalModelTypeAnnotationsTests additionalModelTypeAnnotations}
 *   <li>{@link SerializableModelTests serializableModel}
 *   <li>{@link GenerateBuildersTests generateBuilders}
 * </ul>
 */
@DisplayName("Testing Generated `record` classes")
public abstract class GeneratedRecordTests {

  @Nested
  @DisplayName("Testing OpenAPI Schemas & Properties")
  class OpenAPITests {

    @Nested
    @DisplayName("Testing `components.schemas.{schema}`")
    class SchemaTests {

      @Nested
      @DisplayName("Testing `components.schemas.{schema}.type`")
      class TypeTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @DisplayName("OpenAPI `{schema}.type: object` -> Generates a `record` class")
        void whenIsObjectThenGeneratedClassIsRecordClass(final GeneratedSource generatedSource) {
          CustomAssertions.assertClassIsRecordClass(generatedSource.getClassUnderTest());
        }
      }

      @Nested
      @DisplayName("Testing `components.schemas.{schema}.deprecated`")
      class DeprecatedTests {

        @Nested
        @DisplayName("Testing `components.schemas.{schema}.deprecated: false`")
        class DeprecatedFalseTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isDeprecated = Condition.FALSE)
          @DisplayName("Generated `record` is NOT annotated with `@Deprecated`")
          void whenRecordIsNotDeprecatedThenGeneratedRecordClassIsNotAnnotatedDeprecated(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), Deprecated.class);
          }
        }

        @Nested
        @DisplayName("Testing `components.schemas.{schema}.deprecated: true`")
        class DeprecatedTrueTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isDeprecated = Condition.TRUE)
          @DisplayName("Generated `record` is annotated with `@Deprecated`")
          void whenRecordIsDeprecatedThenGeneratedRecordClassIsAnnotatedDeprecated(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassIsAnnotatedWith(
                generatedSource.getClassUnderTest(), Deprecated.class);
          }
        }
      }

      @Nested
      @DisplayName("Testing `components.schemas.{schema}.x-implements`")
      class XImplementsTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(hasXImplements = Condition.FALSE)
        @DisplayName("Generated `record` class does NOT `implements` any interfaces")
        void whenRecordHasNoXImplementsThenGeneratedRecordClassDoesNotImplementInterfaces(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassDoesNotImplementInterface(
              generatedSource.getClassUnderTest(), TestInterfaceOne.class);
          CustomAssertions.assertClassDoesNotImplementInterface(
              generatedSource.getClassUnderTest(), TestInterfaceTwo.class);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(hasXImplements = Condition.TRUE)
        @DisplayName("Generated `record` class DOES `implements` expected interfaces")
        void whenRecordHasXImplementsThenGeneratedRecordClassImplementInterfaces(
            final GeneratedSource generatedSource) {
          for (final var expectedInterface : generatedSource.getXImplementsInterfaces()) {
            CustomAssertions.assertClassImplementsInterface(
                generatedSource.getClassUnderTest(), expectedInterface);
          }
        }
      }

      @Nested
      @DisplayName("Testing `components.schemas.{schema}.x-class-extra-annotation`")
      class XClassExtraAnnotationTests {

        @Nested
        @DisplayName("Testing `components.schemas.{schema}.x-class-extra-annotation: <null>`")
        class XClassExtraAnnotationUnsetTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(hasExtraAnnotations = Condition.FALSE)
          @DisplayName("Generated `record` has no extra annotations")
          void whenExtraClassAnnotationsIsNotSetThenGeneratedRecordHasNoExtraAnnotations(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), TestExtraAnnotation.class);
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), TestExtraAnnotationTwo.class);
          }
        }

        @Nested
        @DisplayName("Testing `components.schemas.{schema}.x-class-extra-annotation: <not-null>`")
        class XClassExtraAnnotationSetTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(hasExtraAnnotations = Condition.TRUE)
          @DisplayName("Generated `record` has extra annotations")
          void whenExtraClassAnnotationsIsNotSetThenGeneratedRecordHasNoExtraAnnotations(
              final GeneratedSource generatedSource) {
            for (final Class<? extends Annotation> annotation :
                generatedSource.getExtraAnnotations()) {
              CustomAssertions.assertClassIsAnnotatedWith(
                  generatedSource.getClassUnderTest(), annotation);
            }
          }
        }
      }

      @Nested
      @DisplayName("Testing `components.schemas.{schema}.properties`")
      class PropertiesTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @DisplayName("Generates a constructor with properties as method arguments")
        void whenObjectHasPropertiesThenGeneratedConstructorHasMethodArguments(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassHasConstructor(
              generatedSource.getClassUnderTest(), generatedSource.fieldClasses());
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
        @DisplayName("[okhttp-gson] Generated constructor is NOT annotated `@JsonCreator`")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void whenNotJacksonThenGeneratedConstructorIsNotAnnotatedJsonCreator(
            final GeneratedSource generatedSource) {
          final Constructor<?> constructor =
              CustomAssertions.assertClassHasConstructor(
                  generatedSource.getClassUnderTest(), generatedSource.fieldClasses());
          CustomAssertions.assertConstructorIsNotAnnotatedWith(constructor, JsonCreator.class);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT})
        @DisplayName("[webclient] Generated constructor IS annotated `@JsonCreator`")
        void whenJacksonThenGeneratedConstructorIsAnnotatedJsonCreator(
            final GeneratedSource generatedSource) {
          final Constructor<?> constructor =
              CustomAssertions.assertClassHasConstructor(
                  generatedSource.getClassUnderTest(), generatedSource.fieldClasses());
          CustomAssertions.assertConstructorIsAnnotatedWith(constructor, JsonCreator.class);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(
            isOneOfLibraries = {Library.OKHTTP_GSON},
            disabledConfigOptions = ConfigOption.SERIALIZABLE_MODEL)
        @DisplayName(
            "[okhttp-gson] Generated `record` has same number of fields as OpenAPI properties")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void whenObjectHasPropertiesThenGeneratedRecordHasSameNumberOfFields_okhttp_gson(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassHasNumberOfFields(
              generatedSource.getClassUnderTest(), generatedSource.generatedFields().length + 2);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(
            isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT},
            disabledConfigOptions = ConfigOption.SERIALIZABLE_MODEL)
        @DisplayName(
            "[webclient] Generated `record` has same number of fields as OpenAPI properties")
        void whenObjectHasPropertiesThenGeneratedRecordHasSameNumberOfFields_webclient(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassHasNumberOfFields(
              generatedSource.getClassUnderTest(), generatedSource.generatedFields().length);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @DisplayName("Generated `record` has fields with same name and type as OpenAPI properties")
        void whenObjectHasPropertiesThenGeneratedRecordHasFieldsWithSameNameAndType(
            final GeneratedSource generatedSource) {
          for (final GeneratedField<?> generatedField : generatedSource.generatedFields()) {
            CustomAssertions.assertClassHasField(
                generatedSource.getClassUnderTest(), generatedField.name(), generatedField.type());
          }
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @DisplayName("Instantiating the `record` will set fields to provided values")
        void whenObjectHasPropertiesThenFieldIsSetToProvidedValueWhenInstantiatingRecord(
            final GeneratedSource generatedSource) {
          GeneratedRecordTestUtils.assertInstantiatingRecordWithValuesSetsFieldsToProvidedValue(
              generatedSource);
        }

        @Nested
        @DisplayName("Testing `components.schemas.{schema}.properties.{property}`")
        class PropertyTests {

          @Nested
          @DisplayName("Testing `{schema}.properties.{property}.default`")
          class DefaultTests {
            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @DisplayName(
                "Instantiating the `record` with `null` will set fields to `null` or `default`")
            void whenPropertyHasDefaultSetThenFieldIsSetToDefaultValueWhenInstantiatingWithNull(
                final GeneratedSource generatedSource) {
              GeneratedRecordTestUtils
                  .assertInstantiatingRecordWithNullSetsFieldsToNullOrDefaultValue(generatedSource);
            }
          }

          @Nested
          @DisplayName("Testing `{schema}.properties.{property}.x-field-extra-annotation`")
          class XFieldExtraAnnotationTests {

            @Nested
            @DisplayName(
                "Testing `{schema}.properties.{property}.x-field-extra-annotation: <null>`")
            class XFieldExtraAnnotationUnsetTests {

              @ParameterizedTest
              @ArgumentsSource(GeneratedRecordProvider.class)
              @DisplayName("Generated `field` is NOT annotated with extra field annotations`")
              void whenXFieldExtraAnnotationIsUnsetThenFieldIsNotAnnotatedWithExtraFieldAnnotation(
                  final GeneratedSource generatedSource) {
                for (final GeneratedField<?> generatedField : generatedSource.generatedFields()) {
                  final Field field =
                      CustomAssertions.assertClassHasField(
                          generatedSource.getClassUnderTest(),
                          generatedField.name(),
                          generatedField.type());
                  if (generatedField.extraFieldAnnotations().isEmpty()) {
                    CustomAssertions.assertFieldIsNotAnnotatedWith(
                        field, TestFieldExtraAnnotationOne.class);
                    CustomAssertions.assertFieldIsNotAnnotatedWith(
                        field, TestFieldExtraAnnotationTwo.class);
                  }
                }
              }
            }

            @Nested
            @DisplayName(
                "Testing `{schema}.properties.{property}.x-field-extra-annotation: @TestFieldExtraAnnotationOne, @TestFieldExtraAnnotationTwo`")
            class XFieldExtraAnnotationSetTests {

              @ParameterizedTest
              @ArgumentsSource(GeneratedRecordProvider.class)
              @DisplayName("Generated `field` is annotated with extra field annotations`")
              void whenXFieldExtraAnnotationIsSetThenFieldIsAnnotatedWithExtraFieldAnnotation(
                  final GeneratedSource generatedSource) {
                for (final GeneratedField<?> generatedField : generatedSource.generatedFields()) {
                  final Field field =
                      CustomAssertions.assertClassHasField(
                          generatedSource.getClassUnderTest(),
                          generatedField.name(),
                          generatedField.type());
                  if (!generatedField.extraFieldAnnotations().isEmpty()) {
                    for (final Class<? extends Annotation> expectedAnnotation :
                        generatedField.extraFieldAnnotations()) {
                      CustomAssertions.assertFieldIsAnnotatedWith(field, expectedAnnotation);
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  @Nested
  @DisplayName("Testing `openapi-generator` Configurations & ConfigOptions")
  class GeneratorConfigurationTests {

    @Nested
    @DisplayName("Testing `<library>`")
    class LibraryTests {

      @Nested
      @DisplayName("Testing `<library>okhttp-gson</library>` (default)")
      class OkHttpGsonTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
        @DisplayName("Generated `record` HAS `openapiFields`-field")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void whenLibraryIsOkHttpGsonThenGeneratedRecordHasOpenApiFieldsField(
            final GeneratedSource generatedSource) throws IllegalAccessException {
          final Field openapiFields =
              CustomAssertions.assertClassHasField(
                  generatedSource.getClassUnderTest(), "openapiFields", HashSet.class);
          final HashSet<String> actualValue = (HashSet<String>) openapiFields.get(null);
          Assertions.assertEquals(generatedSource.generatedFields().length, actualValue.size());
          Assertions.assertEquals(
              Arrays.stream(generatedSource.generatedFields())
                  .map(GeneratedField::name)
                  .collect(Collectors.toSet()),
              actualValue);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
        @DisplayName("Generated `record` HAS `openapiRequiredFields`-field")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void whenLibraryIsOkHttpGsonThenGeneratedRecordHasOpenApiRequiredFieldsField(
            final GeneratedSource generatedSource) throws IllegalAccessException {
          final Field openapiRequiredFields =
              CustomAssertions.assertClassHasField(
                  generatedSource.getClassUnderTest(), "openapiRequiredFields", HashSet.class);
          final HashSet<String> actualValue = (HashSet<String>) openapiRequiredFields.get(null);
          final Set<String> expectedValue =
              Arrays.stream(generatedSource.generatedFields())
                  .filter(GeneratedField::isRequired)
                  .map(GeneratedField::name)
                  .collect(Collectors.toSet());
          Assertions.assertEquals(expectedValue, actualValue);
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
        @DisplayName("Generated `record` HAS `validateJsonElement`-method")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void whenLibraryIsOkHttpGsonThenGeneratedRecordHasValidateJsonElementMethod(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassHasMethod(
              generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
        }

        @Nested
        @DisplayName("Testing the `validateJsonElement`-method")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        class ValidateJsonElementMethodTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.TRUE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` is `null` and `record` has required fields Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void whenJsonElementIsNullAndRecordHasRequiredFieldsThenIllegalArgumentExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, IllegalArgumentException.class, (Object) null);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.TRUE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` is empty JSON and `record` has required fields Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void
              whenJsonElementIsEmptyJsonAndRecordHasRequiredFieldsThenIllegalArgumentExceptionIsThrown(
                  final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            final JsonElement jsonObject = JsonParser.parseString("{}");
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, IllegalArgumentException.class, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.FALSE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` is `null` and `record` has no required fields Then `validateJsonElement`-method throws `NullPointerException`")
          void whenJsonElementIsNullAndRecordHasNoRequiredFieldsThenNullPointerExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, NullPointerException.class, (Object) null);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.FALSE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` is empty JSON and `record` has no required fields Then `validateJsonElement`-method throws nothing")
          void whenJsonElementIsEmptyJsonAndRecordHasNoRequiredFieldsThenNothingIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            final JsonElement jsonObject = JsonParser.parseString("{}");
            CustomAssertions.assertStaticMethodCanBeInvoked(validateJsonElementMethod, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` has unexpected key Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void whenJsonElementHasUnexpectedKeyThenIllegalArgumentExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            final JsonElement jsonObject = JsonParser.parseString("{'unexpectedKey': 42}");
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, IllegalArgumentException.class, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.TRUE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` does NOT have expected key Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void whenJsonElementDoesNotHaveExpectedKeyThenIllegalArgumentExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            String jsonString = "{";
            boolean hasSkippedRequiredKey = false;
            for (int i = 0; i < generatedSource.generatedFields().length - 1; i++) {
              final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
              if (generatedField.isRequired() && !hasSkippedRequiredKey) {
                hasSkippedRequiredKey = true;
                continue;
              }
              jsonString += "'" + generatedField.name() + "': 42,";
            }
            jsonString = jsonString.substring(0, jsonString.length() - 1);
            jsonString += "}";
            final JsonElement jsonObject = JsonParser.parseString(jsonString);
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, IllegalArgumentException.class, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              hasRequiredGeneratedFields = Condition.TRUE,
              isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When required `jsonElement` value is `null` Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void whenRequiredJsonElementValueIsNullThenIllegalArgumentExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            String jsonString = "{";
            for (int i = 0; i < generatedSource.generatedFields().length; i++) {
              final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
              jsonString += "'" + generatedField.name() + "': null";
              if (i + 1 < generatedSource.generatedFields().length) {
                jsonString += ",";
              }
            }
            jsonString += "}";
            final JsonElement jsonObject = JsonParser.parseString(jsonString);
            CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                validateJsonElementMethod, IllegalArgumentException.class, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When optional `jsonElement` values are `null` Then `validateJsonElement`-method throws nothing")
          void whenOptionalJsonElementValuesAreNullThenNothingIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            for (int j = 0; j < generatedSource.generatedFields().length; j++) {
              String jsonString = "{";
              boolean hasInvalidKey = false;
              boolean isRequired = false;
              boolean isEnum = false;
              boolean isCustomClass = false;
              for (int i = 0; i < generatedSource.generatedFields().length; i++) {
                final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
                if (i == j) {
                  jsonString += "'" + generatedField.name() + "': null";
                  hasInvalidKey = true;
                  isRequired = generatedField.isRequired();
                  isEnum = generatedField.type().isEnum();
                  isCustomClass = generatedField.isCustomClass();
                } else {
                  jsonString += generatedField.getKeyAndValueAsJson();
                }
                if (i + 1 < generatedSource.generatedFields().length) {
                  jsonString += ",";
                }
              }
              jsonString += "}";
              final JsonElement jsonObject = JsonParser.parseString(jsonString);
              if (hasInvalidKey && isRequired) {
                final Class<? extends Exception> expectedException =
                    isEnum
                        ? UnsupportedOperationException.class
                        : isCustomClass
                            ? IllegalStateException.class
                            : IllegalArgumentException.class;
                CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                    validateJsonElementMethod, expectedException, jsonObject);
              } else {
                CustomAssertions.assertStaticMethodCanBeInvoked(
                    validateJsonElementMethod, jsonObject);
              }
            }
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When optional `jsonElement` values is not present Then `validateJsonElement`-method throws nothing")
          void whenOptionalJsonElementValuesIsNotPresentThenNothingIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            for (int j = 0; j < generatedSource.generatedFields().length; j++) {
              String jsonString = "{";
              boolean skipNextSeparator = false;
              for (int i = 0; i < generatedSource.generatedFields().length; i++) {
                final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
                if (i == j && !generatedField.isRequired()) {
                  if (i == 0) skipNextSeparator = true;
                } else {
                  if (i != 0 && !skipNextSeparator) {
                    jsonString += ",";
                  }
                  jsonString += generatedField.getKeyAndValueAsJson();
                  skipNextSeparator = false;
                }
              }
              jsonString += "}";
              final JsonElement jsonObject = JsonParser.parseString(jsonString);
              CustomAssertions.assertStaticMethodCanBeInvoked(
                  validateJsonElementMethod, jsonObject);
            }
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When `jsonElement` value is valid Then `validateJsonElement`-method throws nothing")
          void whenJsonElementIsValidThenNothingIsThrown(final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            String jsonString = "{";
            for (int i = 0; i < generatedSource.generatedFields().length; i++) {
              final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
              jsonString += generatedField.getKeyAndValueAsJson();
              if (i + 1 < generatedSource.generatedFields().length) {
                jsonString += ",";
              }
            }
            jsonString += "}";
            final JsonElement jsonObject = JsonParser.parseString(jsonString);
            CustomAssertions.assertStaticMethodCanBeInvoked(validateJsonElementMethod, jsonObject);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When required `jsonElement` value is unexpected type Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void whenRequiredJsonElementValueIsUnexpectedTypeThenIllegalArgumentExceptionIsThrown(
              final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            for (int j = 0; j < generatedSource.generatedFields().length; j++) {
              String jsonString = "{";
              boolean hasInvalidKey = false;
              boolean isSkippedFieldOfTypeEnum = false;
              for (int i = 0; i < generatedSource.generatedFields().length; i++) {
                final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
                if (i == j
                    && generatedField.type() != Integer.class
                    && generatedField.type() != Long.class
                    && generatedField.type() != BigDecimal.class
                    && generatedField.type() != Boolean.class
                    && generatedField.type() != UUID.class) {
                  jsonString +=
                      "'" + generatedField.name() + "': {'madeUpField': 'thisIsUnexpected'}";
                  hasInvalidKey = true;
                  isSkippedFieldOfTypeEnum = generatedField.type().isEnum();
                } else {
                  jsonString += generatedField.getKeyAndValueAsJson();
                }
                if (i + 1 < generatedSource.generatedFields().length) {
                  jsonString += ",";
                }
              }
              jsonString += "}";
              final JsonElement jsonObject = JsonParser.parseString(jsonString);
              if (hasInvalidKey) {
                Class<? extends Exception> expectedException;
                if (isSkippedFieldOfTypeEnum) {
                  expectedException = UnsupportedOperationException.class;
                } else {
                  expectedException = IllegalArgumentException.class;
                }
                CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                    validateJsonElementMethod, expectedException, jsonObject);
              } else {
                CustomAssertions.assertStaticMethodCanBeInvoked(
                    validateJsonElementMethod, jsonObject);
              }
            }
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisplayName(
              "When required `jsonElement` value is unexpectedly not JSON primitive Then `validateJsonElement`-method throws `IllegalArgumentException`")
          void
              whenRequiredJsonElementValueIsUnexpectedlyNotJsonPrimitiveThenIllegalArgumentExceptionIsThrown(
                  final GeneratedSource generatedSource) {
            final Method validateJsonElementMethod =
                CustomAssertions.assertClassHasMethod(
                    generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
            for (int j = 0; j < generatedSource.generatedFields().length; j++) {
              String jsonString = "{";
              boolean hasInvalidKey = false;
              boolean hasReplacedFieldOwnValidateJsonElement = false;
              for (int i = 0; i < generatedSource.generatedFields().length; i++) {
                final GeneratedField<?> generatedField = generatedSource.generatedFields()[i];
                if (i == j && generatedField.isJsonPrimitive()) {
                  jsonString += "'" + generatedField.name() + "': []";
                  hasInvalidKey = true;
                  hasReplacedFieldOwnValidateJsonElement =
                      generatedField.isCustomClass() || generatedField.type().isEnum();
                } else {
                  jsonString += generatedField.getKeyAndValueAsJson();
                }
                if (i + 1 < generatedSource.generatedFields().length) {
                  jsonString += ",";
                }
              }
              jsonString += "}";
              final JsonElement jsonObject = JsonParser.parseString(jsonString);
              if (hasInvalidKey) {
                CustomAssertions.assertStaticMethodThrowsWhenInvoked(
                    validateJsonElementMethod,
                    hasReplacedFieldOwnValidateJsonElement
                        ? IllegalStateException.class
                        : IllegalArgumentException.class,
                    jsonObject);
              } else {
                CustomAssertions.assertStaticMethodCanBeInvoked(
                    validateJsonElementMethod, jsonObject);
              }
            }
          }
        }

        @Nested
        @DisplayName("Testing Generating `CustomTypeAdapterFactory`-class")
        class CustomTypeAdapterFactoryTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT})
          @DisplayName(
              "When `library` is NOT `okhttp-gson` Then inner-class `CustomTypeAdapterFactory` is NOT generated")
          void whenLibraryIsNotOkHttpGsonThenInnerClassCustomTypeAdapterFactoryIsNotGenerated(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassDoesNotHaveInnerClass(
                generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
          @DisplayName(
              "When `library` IS `okhttp-gson` Then inner-class `CustomTypeAdapterFactory` IS generated")
          void whenLibraryIsOkHttpGsonThenInnerClassCustomTypeAdapterFactoryIsGenerated(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassHasInnerClass(
                generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
          @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
          @DisplayName(
              "`CustomTypeAdapterFactory`-class `implements` the `TypeAdapterFactory`-interface")
          void customTypeAdapterFactoryClassImplementsTheTypeAdapterFactoryInterface(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassImplementsInterface(
                CustomAssertions.assertClassHasInnerClass(
                    generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory"),
                TypeAdapterFactory.class);
          }

          @Nested
          @DisplayName("Testing the `create(Gson, TypeToken<T>)` method")
          @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
          class CreateMethodTests {

            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
            @DisplayName("`create(Gson, TypeToken<T>)` method is generated")
            void createMethodIsGenerated(final GeneratedSource generatedSource) {
              CustomAssertions.assertClassHasMethod(
                  CustomAssertions.assertClassHasInnerClass(
                      generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory"),
                  "create",
                  Gson.class,
                  TypeToken.class);
            }

            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
            @DisplayName(
                "`create(Gson, TypeToken<T>)` throws `NullPointerException` when `gson` is `null`")
            void createMethodThrowsNullPointerExceptionWhenGsonIsNull(
                final GeneratedSource generatedSource) {
              final Class<?> customTypeAdapterFactory =
                  CustomAssertions.assertClassHasInnerClass(
                      generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
              final Method method =
                  CustomAssertions.assertClassHasMethod(
                      customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
              final Object object =
                  CustomAssertions.assertConstructorCanInstantiateObject(
                      CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
              CustomAssertions.assertInstanceMethodThrowsWhenInvoked(
                  method,
                  NullPointerException.class,
                  object,
                  (Gson) null,
                  TypeToken.get(generatedSource.getClassUnderTest()));
            }

            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
            @DisplayName(
                "`create(Gson, TypeToken<T>)` throws `NullPointerException` when `typeToken` is `null`")
            void createMethodThrowsNullPointerExceptionWhenTypeTokenIsNull(
                final GeneratedSource generatedSource) {
              final Class<?> customTypeAdapterFactory =
                  CustomAssertions.assertClassHasInnerClass(
                      generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
              final Method method =
                  CustomAssertions.assertClassHasMethod(
                      customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
              final Object object =
                  CustomAssertions.assertConstructorCanInstantiateObject(
                      CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
              CustomAssertions.assertInstanceMethodThrowsWhenInvoked(
                  method, NullPointerException.class, object, new Gson(), (TypeToken) null);
            }

            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
            @DisplayName(
                "`create(Gson, TypeToken<T>)` returns `null` when `typeToken` is NOT the parent class")
            void createMethodReturnsNullWhenTypeTokenIsNotTheParentClass(
                final GeneratedSource generatedSource) {
              final Class<?> customTypeAdapterFactory =
                  CustomAssertions.assertClassHasInnerClass(
                      generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
              final Method method =
                  CustomAssertions.assertClassHasMethod(
                      customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
              final Object object =
                  CustomAssertions.assertConstructorCanInstantiateObject(
                      CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
              CustomAssertions.assertInstanceMethodReturnsNull(
                  method, object, new Gson(), TypeToken.get(Object.class));
            }

            @ParameterizedTest
            @ArgumentsSource(GeneratedRecordProvider.class)
            @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
            @DisplayName(
                "`create(Gson, TypeToken<T>)` returns non-null `TypeAdapter` when `typeToken` IS the parent class")
            void createMethodReturnsNonNullTypeAdapterWhenTypeTokenIsTheParentClass(
                final GeneratedSource generatedSource) {
              final Class<?> customTypeAdapterFactory =
                  CustomAssertions.assertClassHasInnerClass(
                      generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
              final Method method =
                  CustomAssertions.assertClassHasMethod(
                      customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
              final Object object =
                  CustomAssertions.assertConstructorCanInstantiateObject(
                      CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
              CustomAssertions.assertInstanceMethodReturnsNonNull(
                  method, object, new Gson(), TypeToken.get(generatedSource.getClassUnderTest()));
            }

            @Nested
            @DisplayName("Testing the returned `TypeAdapter` object")
            class TypeAdapterTests {

              @ParameterizedTest
              @ArgumentsSource(GeneratedRecordProvider.class)
              @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
              @DisplayName("`create(Gson, TypeToken<T>)` returns `NullSafeTypeAdapter`")
              void createMethodReturnsNullSafeTypeAdapter(final GeneratedSource generatedSource) {
                final Class<?> customTypeAdapterFactory =
                    CustomAssertions.assertClassHasInnerClass(
                        generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                final Method method =
                    CustomAssertions.assertClassHasMethod(
                        customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                final Object object =
                    CustomAssertions.assertConstructorCanInstantiateObject(
                        CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                final Object returnedObject =
                    CustomAssertions.assertInstanceMethodReturnsNonNull(
                        method,
                        object,
                        new Gson(),
                        TypeToken.get(generatedSource.getClassUnderTest()));
                Assertions.assertEquals(
                    "com.google.gson.TypeAdapter$NullSafeTypeAdapter",
                    returnedObject.getClass().getName());
              }

              @Nested
              @DisplayName("Testing the `write(JsonWriter, T)`-method")
              class writeMethodTests {

                @ParameterizedTest
                @ArgumentsSource(GeneratedRecordProvider.class)
                @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
                @DisplayName("when `JsonWriter` is `null` Then `NullPointerException` is thrown")
                void whenJsonWriterIsNullThenNullPointerExceptionIsThrown(
                    final GeneratedSource generatedSource) {
                  final Class<?> customTypeAdapterFactory =
                      CustomAssertions.assertClassHasInnerClass(
                          generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                  final Method method =
                      CustomAssertions.assertClassHasMethod(
                          customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                  final Object object =
                      CustomAssertions.assertConstructorCanInstantiateObject(
                          CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                  final Object typeAdapterObject =
                      CustomAssertions.assertInstanceMethodReturnsNonNull(
                          method,
                          object,
                          new Gson(),
                          TypeToken.get(generatedSource.getClassUnderTest()));
                  final Method writeMethod =
                      CustomAssertions.assertClassHasMethod(
                          typeAdapterObject.getClass(), "write", JsonWriter.class, Object.class);
                  writeMethod.setAccessible(true);
                  CustomAssertions.assertInstanceMethodThrowsWhenInvoked(
                      writeMethod,
                      NullPointerException.class,
                      typeAdapterObject,
                      (JsonWriter) null,
                      GeneratedRecordTestUtils
                          .assertInstantiatingRecordWithValuesSetsFieldsToProvidedValue(
                              generatedSource));
                }

                @ParameterizedTest
                @ArgumentsSource(GeneratedRecordProvider.class)
                @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
                @DisplayName("when `JsonWriter` is NOT `null` Then nothing is thrown")
                void whenJsonWriterIsNotNullThenNothingIsThrown(
                    final GeneratedSource generatedSource) {
                  final Class<?> customTypeAdapterFactory =
                      CustomAssertions.assertClassHasInnerClass(
                          generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                  final Method method =
                      CustomAssertions.assertClassHasMethod(
                          customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                  final Object object =
                      CustomAssertions.assertConstructorCanInstantiateObject(
                          CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                  final Object typeAdapterObject =
                      CustomAssertions.assertInstanceMethodReturnsNonNull(
                          method,
                          object,
                          new Gson(),
                          TypeToken.get(generatedSource.getClassUnderTest()));
                  final Method writeMethod =
                      CustomAssertions.assertClassHasMethod(
                          typeAdapterObject.getClass(), "write", JsonWriter.class, Object.class);
                  writeMethod.setAccessible(true);
                  CustomAssertions.assertInstanceMethodCanBeInvoked(
                      writeMethod,
                      typeAdapterObject,
                      new JsonWriter(
                          new OutputStreamWriter(
                              OutputStream.nullOutputStream(), StandardCharsets.UTF_8)),
                      GeneratedRecordTestUtils
                          .assertInstantiatingRecordWithValuesSetsFieldsToProvidedValue(
                              generatedSource));
                }
              }

              @Nested
              @DisplayName("Testing the `read(JsonReader)`-method")
              class ReadMethodTests {

                @ParameterizedTest
                @ArgumentsSource(GeneratedRecordProvider.class)
                @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
                @DisplayName("when `jsonReader` is `null` Then `NullPointerException` is thrown")
                void whenJsonReaderIsNullThenNullPointerExceptionIsThrown(
                    final GeneratedSource generatedSource) {
                  final Class<?> customTypeAdapterFactory =
                      CustomAssertions.assertClassHasInnerClass(
                          generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                  final Method method =
                      CustomAssertions.assertClassHasMethod(
                          customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                  final Object object =
                      CustomAssertions.assertConstructorCanInstantiateObject(
                          CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                  final Object typeAdapterObject =
                      CustomAssertions.assertInstanceMethodReturnsNonNull(
                          method,
                          object,
                          new Gson(),
                          TypeToken.get(generatedSource.getClassUnderTest()));
                  final Method readMethod =
                      CustomAssertions.assertClassHasMethod(
                          typeAdapterObject.getClass(), "read", JsonReader.class);
                  readMethod.setAccessible(true);
                  CustomAssertions.assertInstanceMethodThrowsWhenInvoked(
                      readMethod, NullPointerException.class, typeAdapterObject, (JsonReader) null);
                }

                @ParameterizedTest
                @ArgumentsSource(GeneratedRecordProvider.class)
                @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
                @DisplayName("when `jsonReader` is `nullInputStream` Then `EOFException` is thrown")
                void whenJsonReaderIsNullInputStreamThenEOFExceptionIsThrown(
                    final GeneratedSource generatedSource) {
                  final Class<?> customTypeAdapterFactory =
                      CustomAssertions.assertClassHasInnerClass(
                          generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                  final Method method =
                      CustomAssertions.assertClassHasMethod(
                          customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                  final Object object =
                      CustomAssertions.assertConstructorCanInstantiateObject(
                          CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                  final Object typeAdapterObject =
                      CustomAssertions.assertInstanceMethodReturnsNonNull(
                          method,
                          object,
                          new Gson(),
                          TypeToken.get(generatedSource.getClassUnderTest()));
                  final Method readMethod =
                      CustomAssertions.assertClassHasMethod(
                          typeAdapterObject.getClass(), "read", JsonReader.class);
                  readMethod.setAccessible(true);
                  CustomAssertions.assertInstanceMethodThrowsWhenInvoked(
                      readMethod,
                      EOFException.class,
                      typeAdapterObject,
                      new JsonReader(
                          new InputStreamReader(
                              InputStream.nullInputStream(), StandardCharsets.UTF_8)));
                }

                @ParameterizedTest
                @ArgumentsSource(GeneratedRecordProvider.class)
                @AssumptionFilter(isOneOfLibraries = {Library.OKHTTP_GSON})
                @DisplayName("when `jsonReader` is valid Then nothing is thrown")
                void whenJsonReaderIsValidThenNothingIsThrown(
                    final GeneratedSource generatedSource) {
                  final Class<?> customTypeAdapterFactory =
                      CustomAssertions.assertClassHasInnerClass(
                          generatedSource.getClassUnderTest(), "CustomTypeAdapterFactory");
                  final Method method =
                      CustomAssertions.assertClassHasMethod(
                          customTypeAdapterFactory, "create", Gson.class, TypeToken.class);
                  final Object object =
                      CustomAssertions.assertConstructorCanInstantiateObject(
                          CustomAssertions.assertClassHasConstructor(customTypeAdapterFactory));
                  final Object typeAdapterObject =
                      CustomAssertions.assertInstanceMethodReturnsNonNull(
                          method,
                          object,
                          new Gson(),
                          TypeToken.get(generatedSource.getClassUnderTest()));
                  final Method readMethod =
                      CustomAssertions.assertClassHasMethod(
                          typeAdapterObject.getClass(), "read", JsonReader.class);
                  readMethod.setAccessible(true);
                  CustomAssertions.assertInstanceMethodCanBeInvoked(
                      readMethod,
                      typeAdapterObject,
                      new JsonReader(new StringReader(generatedSource.getClassAsJsonString())));
                }
              }
            }
          }
        }
      }

      @Nested
      @DisplayName("Testing `<library>webclient</library>`")
      class WebClientTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT})
        @DisplayName("Generated `record` does NOT have `openapiFields`-field")
        void whenLibraryIsWebClientThenGeneratedRecordDoesNotHaveOpenApiFieldsField(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassDoesNotHaveFieldWithName(
              generatedSource.getClassUnderTest(), "openapiFields");
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT})
        @DisplayName("Generated `record` does NOT have `openapiRequiredFields`-field")
        void whenLibraryIsWebClientThenGeneratedRecordDoesNotHaveOpenApiRequiredFieldsField(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassDoesNotHaveFieldWithName(
              generatedSource.getClassUnderTest(), "openapiRequiredFields");
        }

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = {Library.WEBCLIENT, Library.SPRING_BOOT})
        @DisplayName("Generated `record` does NOT have `validateJsonElement`-method")
        void whenLibraryIsWebClientThenGeneratedRecordDoesNotHaveValidateJsonElementMethod(
            final GeneratedSource generatedSource) {
          CustomAssertions.assertClassDoesNotHaveMethod(
              generatedSource.getClassUnderTest(), "validateJsonElement", JsonElement.class);
        }
      }
    }

    @Nested
    @DisplayName("Testing `<configOptions>`")
    class ConfigOptionsTests {

      @Nested
      @DisplayName("Testing `<additionalModelTypeAnnotations>`")
      class AdditionalModelTypeAnnotationsTests {

        @Nested
        @DisplayName("Testing `<additionalModelTypeAnnotations></additionalModelTypeAnnotations>`")
        class AdditionalModelTypeAnnotationsUnsetTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(hasAdditionalModelTypeAnnotations = Condition.FALSE)
          @DisplayName("Generated `record` does NOT have additional annotations")
          void
              whenAdditionalModelTypeAnnotationsIsNotSetThenGeneratedRecordClassDoesNotHaveAdditionalAnnotations(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationOne.class);
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationTwo.class);
            CustomAssertions.assertClassIsNotAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationThree.class);
          }
        }

        @Nested
        @DisplayName(
            "Testing `<additionalModelTypeAnnotations>@TestAnnotationOne;@TestAnnotationTwo;@TestAnnotationThree</additionalModelTypeAnnotations>`")
        class AdditionalModelTypeAnnotationsSetTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(hasAdditionalModelTypeAnnotations = Condition.TRUE)
          @DisplayName("Generated `record` has additional annotations")
          void
              whenConfigOptionAdditionalModelTypeAnnotationsIsSetThenGeneratedRecordClassHasAdditionalAnnotations(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassIsAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationOne.class);
            CustomAssertions.assertClassIsAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationTwo.class);
            CustomAssertions.assertClassIsAnnotatedWith(
                generatedSource.getClassUnderTest(), TestAnnotationThree.class);
          }
        }
      }

      @Nested
      @DisplayName("Testing `<serializableModel>`")
      class SerializableModelTests {

        @Nested
        @DisplayName("Testing `<serializableModel>false</serializableModel>`")
        class SerializableModelFalseTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(disabledConfigOptions = ConfigOption.SERIALIZABLE_MODEL)
          @DisplayName("Generated `record` does NOT implement `Serializable`")
          void
              whenConfigOptionSerializableModelIsFalseThenGeneratedRecordClassDoesNotImplementSerializable(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassDoesNotImplementInterface(
                generatedSource.getClassUnderTest(), Serializable.class);
          }

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(disabledConfigOptions = ConfigOption.SERIALIZABLE_MODEL)
          @DisplayName("Generated `record` does NOT have `serialVersionUID`-field")
          void
              whenConfigOptionSerializableModelIsFalseThenGeneratedRecordClassDoesNotHaveSerialVersionUidField(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassDoesNotHaveFieldWithName(
                generatedSource.getClassUnderTest(), "serialVersionUID");
          }
        }

        @Nested
        @DisplayName("Testing `<serializableModel>true</serializableModel>`")
        class SerializableModelTrueTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(enabledConfigOptions = {ConfigOption.SERIALIZABLE_MODEL})
          @DisplayName("Generated `record` implement `Serializable`")
          void
              whenConfigOptionSerializableModelIsTrueThenGeneratedRecordClassImplementsSerializable(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassImplementsInterface(
                generatedSource.getClassUnderTest(), Serializable.class);
          }
        }
      }

      @Nested
      @DisplayName("Testing `<generateBuilders>`")
      class GenerateBuildersTests {

        @Nested
        @DisplayName("Testing `<generateBuilders>false</generateBuilders>`")
        class GenerateBuildersFalseTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(disabledConfigOptions = ConfigOption.GENERATE_BUILDERS)
          @DisplayName("Generated `record` does NOT have inner `Builder`-class")
          void
              whenConfigOptionGenerateBuildersIsFalseThenGeneratedRecordDoesNotHaveInnerBuilderClass(
                  final GeneratedSource generatedSource) {
            CustomAssertions.assertClassDoesNotHaveMethod(
                generatedSource.getClassUnderTest(), "builder");
            CustomAssertions.assertClassDoesNotHaveInnerClass(
                generatedSource.getClassUnderTest(), "Builder");
          }
        }

        @Nested
        @DisplayName("Testing `<generateBuilders>true</generateBuilders>`")
        class GenerateBuildersTrueTests {
          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(enabledConfigOptions = ConfigOption.GENERATE_BUILDERS)
          @DisplayName("Generated `record` has inner `Builder`-class")
          void whenConfigOptionGenerateBuildersIsSetThenGeneratedRecordHasInnerBuilderClass(
              final GeneratedSource generatedSource) {
            CustomAssertions.assertClassHasMethod(generatedSource.getClassUnderTest(), "builder");
            CustomAssertions.assertClassHasInnerClass(
                generatedSource.getClassUnderTest(), "Builder");
            AssertionUtils.assertInnerBuilderClassExistsAndCanBuildRecord(generatedSource);
          }
        }
      }

      @Nested
      @DisplayName("Testing `<useBeanValidation>`")
      class UseBeanValidationTests {

        @ParameterizedTest
        @ArgumentsSource(GeneratedRecordProvider.class)
        @AssumptionFilter(isOneOfLibraries = Library.SPRING_BOOT)
        @DisplayName(
            "[spring-boot] Generated `record` ALWAYS use Jakarta Bean Validation annotations on fields")
        @EnabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        void
            whenLibraryIsSpringBootThenFieldsAreAlwaysAnnotatedWithJakartaBeanValidationAnnotations(
                final GeneratedSource generatedSource) {
          AssertionUtils.assertRecordHasFieldsOfTypeWithNullableAnnotations(generatedSource);
        }

        @Nested
        @DisplayName("Testing `<useBeanValidation>false</useBeanValidation>`")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        class UseBeanValidationFalseTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(
              disabledConfigOptions = ConfigOption.USE_BEAN_VALIDATION,
              isOneOfLibraries = {Library.OKHTTP_GSON, Library.WEBCLIENT})
          @DisplayName(
              "Generated `record` does NOT use Jakarta Bean Validation annotations on fields")
          void
              whenUseBeanValidationIsFalseThenFieldsAreNotAnnotatedWithJakartaBeanValidationAnnotations(
                  final GeneratedSource generatedSource) {
            for (final GeneratedField<?> generatedField : generatedSource.generatedFields()) {
              final Field field =
                  CustomAssertions.assertClassHasField(
                      generatedSource.getClassUnderTest(),
                      generatedField.name(),
                      generatedField.type());

              for (final Class<? extends Annotation> annotation :
                  generatedSource.getBeanValidationAnnotations().values()) {
                CustomAssertions.assertFieldIsNotAnnotatedWith(field, annotation);
              }
            }
          }
        }

        @Nested
        @DisplayName("Testing `<useBeanValidation>true</useBeanValidation>`")
        @DisabledIf("io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests#isSpringGenerator")
        class UseBeanValidationTrueTests {

          @ParameterizedTest
          @ArgumentsSource(GeneratedRecordProvider.class)
          @AssumptionFilter(enabledConfigOptions = ConfigOption.USE_BEAN_VALIDATION)
          @DisplayName("Generated `record` use Jakarta Bean Validation annotations on fields")
          void
              whenUseBeanValidationIsTrueThenFieldsAreAnnotatedWithJakartaBeanValidationAnnotations(
                  final GeneratedSource generatedSource) {
            AssertionUtils.assertRecordHasFieldsOfTypeWithNullableAnnotations(generatedSource);
          }
        }
      }
    }
  }
}
