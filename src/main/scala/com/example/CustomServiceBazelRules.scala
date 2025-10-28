package com.example

import org.jetbrains.bazel.commons.{LanguageClass, RuleType, TargetKind}
import org.jetbrains.bazel.info.BspTargetInfo
import org.jetbrains.bazel.sync.TargetKindProvider

import java.util
import scala.jdk.CollectionConverters._

class CustomServiceBazelRules extends TargetKindProvider {

  private val MY_CUSTOM_SERVICE: TargetKind =
    new TargetKind("my_custom_service", Set(LanguageClass.SCALA).asJava, RuleType.BINARY)

  override def getTargetKinds: util.Set[TargetKind] = {
    Set(MY_CUSTOM_SERVICE).asJava
  }

  override def getTargetKindHeuristics: kotlin.jvm.functions.Function1[BspTargetInfo.TargetInfo, TargetKind] =
    new kotlin.jvm.functions.Function1[BspTargetInfo.TargetInfo, TargetKind] {
      override def invoke(targetInfo: BspTargetInfo.TargetInfo): TargetKind = {
        val ruleName = targetInfo.getKind
        // Все правила, начинающиеся с "service_", считаем бинарными
        if (ruleName.contains("my_custom_service")) {
          new TargetKind(ruleName, Set(LanguageClass.SCALA).asJava, RuleType.BINARY)
        }
        else {
          null
        }
      }
    }
}
