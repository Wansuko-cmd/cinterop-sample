import org.gradle.nativeplatform.platform.internal.DefaultNativePlatform

plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    val hostOs = DefaultNativePlatform.getCurrentOperatingSystem()
    val hostArch = DefaultNativePlatform.getCurrentArchitecture()
    val target = when {
        hostOs.isMacOsX && hostArch.isArm64 -> macosArm64()
        hostOs.isMacOsX && hostArch.isAmd64 -> macosX64()
        hostOs.isLinux && hostArch.isAmd64 -> linuxX64()
        hostOs.isLinux && hostArch.isArm64 -> linuxArm64()
        hostOs.isWindows && hostArch.isAmd64 -> mingwX64()
        else -> throw GradleException("$hostOs:$hostArch is not supported in Kotlin/Native.")
    }

    target.binaries {
        executable {
            entryPoint = "main"
        }
    }

    sourceSets {
        nativeMain.dependencies {
            implementation(projects.lib)
        }
    }
}
