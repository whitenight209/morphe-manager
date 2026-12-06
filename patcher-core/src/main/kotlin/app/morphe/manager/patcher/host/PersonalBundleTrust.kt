package app.morphe.manager.patcher.host

import app.morphe.patcher.patch.PatchBundleSignature
import java.io.File

/** Only bundles signed offline by the owner may execute in this build. */
object PersonalBundleTrust {
    const val PUBLIC_KEY = "nSeXfmlCqdjWvT2gpOV4S/yzbB0fJVbchmdzp4VfpYs="

    fun verify(file: File) {
        if (PatchBundleSignature.verify(file) != PUBLIC_KEY) {
            throw SecurityException("The bundle was not signed by the pinned personal key")
        }
    }
}
