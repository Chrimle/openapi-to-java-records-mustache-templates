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

package io.github.chrimle.o2jrm.test.meta.filters;

import org.jspecify.annotations.NullMarked;

@NullMarked
public enum ArgumentSource {
  ENUM(
      "io.github.chrimle.o2jrm.tests.GeneratedEnumImplTests",
      "allPluginExecutionsAndGeneratedEnumCombinations"),
  RECORD(
      "io.github.chrimle.o2jrm.tests.GeneratedRecordImplTests",
      "allPluginExecutionsAndGeneratedRecordCombinations");

  public final String className;
  public final String methodName;

  ArgumentSource(final String className, final String methodName) {
    this.className = className;
    this.methodName = methodName;
  }
}
