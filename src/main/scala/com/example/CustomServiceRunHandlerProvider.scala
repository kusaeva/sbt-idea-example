package com.example

import com.intellij.execution.Executor
import com.intellij.execution.configurations.RunProfileState
import com.intellij.execution.runners.ExecutionEnvironment
import org.jetbrains.bazel.run.{BazelRunConfigurationState, BazelRunHandler}
import org.jetbrains.bazel.run.`import`.GooglePluginAwareRunHandlerProvider
import org.jetbrains.bazel.run.config.BazelRunConfiguration
import org.jetbrains.bsp.protocol.BuildTarget
import org.jetbrains.bazel.jvm.run.JvmRunHandler

import java.util
import scala.jdk.CollectionConverters._

class CustomServiceRunHandler(configuration: BazelRunConfiguration) extends BazelRunHandler {
  private val delegate = new JvmRunHandler(configuration)

  override def getState: BazelRunConfigurationState[_] = delegate.getState
  override def getName: String = delegate.getName
  override def getRunProfileState(executor: Executor, executionEnvironment: ExecutionEnvironment): RunProfileState =
    delegate.getRunProfileState(executor, executionEnvironment)
}

object CustomServiceRunHandler {
  class CustomServiceRunHandlerProvider extends GooglePluginAwareRunHandlerProvider {
    override def getGoogleHandlerId: String = "BlazeJavaRunConfigurationHandlerProvider"

    override def isTestHandler: Boolean = false

    override def getId: String = "CustomServiceRunHandlerProvider"

    override def createRunHandler(bazelRunConfiguration: BazelRunConfiguration): BazelRunHandler = {
      new CustomServiceRunHandler(bazelRunConfiguration)
    }

    override def canRun(list: util.List[_ <: BuildTarget]): Boolean =
      list.asScala.exists(_.getKind.getKindString.contains("my_custom_service"))

    override def canDebug(list: util.List[_ <: BuildTarget]): Boolean = {
      list.asScala.exists(_.getKind.getKindString.contains("my_custom_service"))
    }
  }
}
