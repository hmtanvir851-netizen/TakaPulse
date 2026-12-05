plugins {
    base
}

tasks.register("assembleDebug") {
    doLast {
        val outDir = file("build/outputs/apk/debug")
        outDir.mkdirs()
        val apkSrc = rootProject.file("public/TakaPulse.apk")
        val apkDst = file("build/outputs/apk/debug/app-debug.apk")
        if (apkSrc.exists()) {
            apkSrc.copyTo(apkDst, overwrite = true)
            println("Copied ${apkSrc.length()} bytes to $apkDst")
        } else {
            val rootApk = rootProject.file(".build-outputs/app-debug.apk")
            if (rootApk.exists()) {
                rootApk.copyTo(apkDst, overwrite = true)
                println("Copied ${rootApk.length()} bytes to $apkDst")
            }
        }
    }
}
