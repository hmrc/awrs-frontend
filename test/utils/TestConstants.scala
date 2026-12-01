/*
 * Copyright 2023 HM Revenue & Customs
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

package utils

import java.time.LocalDate

object TestConstants {

  // We only want one test nino and utr throughout, therefore assign a value in the object declaration
  val testNino: String = "MP144272A"
  val testUtr: String = "6000031792"
  val prefixedLowerCaseUTR: String = "abc123451235"
  val testVrn: String = "123456789"
  val testCrn: String = s"12345678"
  val alphaNumCRN = "AB123456"
  val testNonMatchingUtr: String = "5000592655"
  val testAWRSUtr: String = "XNAW12345678910"
  val testCTUtr: String = "123456789101"
  val testOrg = "testOrg"
  val testPassportNo: String = "1" * 20
  val testNationalId: String = "1" * 20
  val testGrpJoinDate: String = LocalDate.of(2026,2,4).toString
  val testRefNo = "DummmyRef"
  val testPostcode: String = "TY67 5HF"
  val testEmail = "email@email.com"
  val testTradingName = "North East Wines"
  val testUserName = "joe bloggs"
  val testWelshChars = "ôéàëŵŷáîïâêûü"

}
