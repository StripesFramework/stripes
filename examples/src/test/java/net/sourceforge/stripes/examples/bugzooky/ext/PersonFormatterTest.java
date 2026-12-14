/* Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.sourceforge.stripes.examples.bugzooky.ext;

import net.sourceforge.stripes.examples.bugzooky.biz.Person;
import org.junit.Assert;
import org.junit.Test;

public class PersonFormatterTest {
  private static String full(Person person, String pattern) {
    PersonFormatter formatter = new PersonFormatter();
    formatter.setFormatType("full");
    formatter.setFormatPattern(pattern);
    return formatter.format(person);
  }

  @Test
  public void testFullFormat() {
    Person person = new Person("scooby", "scooby", "Scooby", "Doo", "scooby@mystery.machine.tv");
    Assert.assertEquals("Doo, Scooby (scooby)", full(person, null));
    Assert.assertEquals("Scooby Doo <scooby@mystery.machine.tv>", full(person, "%F %L <%E>"));
  }

  /** A dollar sign or a backslash in a name is part of the name, not a regex replacement. */
  @Test
  public void testFullFormatWithDollarSignAndBackslash() {
    Person person = new Person("big$pender", "secret", "Cash$", "O\\Neil", "cash$1@example.com");
    Assert.assertEquals("O\\Neil, Cash$ (big$pender)", full(person, null));
    Assert.assertEquals("cash$1@example.com", full(person, "%E"));
  }
}
