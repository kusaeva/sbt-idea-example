package com.example

import org.jetbrains.bazel.run.`import`.GooglePluginAwareRunHandlerProvider
import org.jetbrains.bazel.run.config.BazelRunConfiguration
import org.jetbrains.bsp.protocol.BuildTarget
import org.jetbrains.bazel.jvm.run.JvmRunHandler

import java.util
import scala.jdk.CollectionConverters._

class CustomServiceRunHandlerProvider extends GooglePluginAwareRunHandlerProvider {
  override def getGoogleHandlerId: String = "BlazeJavaRunConfigurationHandlerProvider"

  override def isTestHandler: Boolean = false

  override def getId: String = "CustomServiceRunHandlerProvider"

  override def createRunHandler(bazelRunConfiguration: BazelRunConfiguration): JvmRunHandler = {
    new JvmRunHandler(bazelRunConfiguration)
  }

  override def canRun(list: util.List[_ <: BuildTarget]): Boolean =
    list.asScala.exists(_.getKind.getKindString.contains("shiva_service"))

  override def canDebug(list: util.List[_ <: BuildTarget]): Boolean = {
    list.asScala.exists(_.getKind.getKindString.contains("shiva_service"))
  }
}
