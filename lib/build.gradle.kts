import org.gradle.nativeplatform.platform.internal.DefaultNativePlatform

plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

kotlin {
    // 実行しているOS・CPUに合わせて、ターゲットを1組だけ有効にする
    val hostOs = DefaultNativePlatform.getCurrentOperatingSystem()
    val hostArch = DefaultNativePlatform.getCurrentArchitecture()
    val hostTarget = when {
        hostOs.isMacOsX && hostArch.isArm64 -> macosArm64()
        hostOs.isMacOsX && hostArch.isAmd64 -> macosX64()
        hostOs.isLinux && hostArch.isAmd64 -> linuxX64()
        hostOs.isLinux && hostArch.isArm64 -> linuxArm64()
        hostOs.isWindows && hostArch.isAmd64 -> mingwX64()
        else -> throw GradleException("$hostOs:$hostArch is not supported in Kotlin/Native.")
    }
    hostTarget.compilations.getByName("main") {
        cinterops {
            create("lib") {
                headers("$projectDir/rs/src/lib.h")
                defFile(project.file("src/nativeMain/lib.def"))
            }
        }
    }
}
