package com.exini.dicom.data

import com.exini.dicom.data.DicomElements._
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

import java.time.ZoneOffset

class ElementsBuilderTest extends AnyFlatSpec with Matchers {

  "ElementsBuilder" should "use the system zone by default" in {
    Elements.newBuilder().build().zoneOffset shouldBe systemZone
  }

  it should "set zone offset from TimezoneOffsetFromUTC" in {
    // DICOM format is &ZZXX, i.e. 5 characters, so the SH value is padded with a trailing space to "+0345 "
    val builder = Elements.newBuilder()
    builder += ValueElement.fromString(Tag.TimezoneOffsetFromUTC, "+0345")
    builder.build().zoneOffset shouldBe ZoneOffset.of("+03:45")
  }

  it should "keep the default zone offset when TimezoneOffsetFromUTC cannot be parsed" in {
    val builder = Elements.newBuilder()
    builder += ValueElement.fromString(Tag.TimezoneOffsetFromUTC, "+1900") // out of range
    builder.build().zoneOffset shouldBe systemZone
  }

}
