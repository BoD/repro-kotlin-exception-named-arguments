plugins {
  alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
  macosArm64()
  jvm()
}
