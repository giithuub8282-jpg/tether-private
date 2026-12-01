package app.tether.helper

import org.junit.Assert.assertEquals
import org.junit.Test

/** Samsung SoCs must be classified by their audio HAL, not by the handset brand alone. */
class SilenceClassificationTest {
    @Test fun samsungGalaxyA07MediaTekUsesMediaTekCallControls() {
        assertEquals(
            CallAudio.Silence.MEDIATEK,
            CallAudio.pickSilence("samsung", "MediaTek", "mt6789", "mt6789")
        )
    }

    @Test fun samsungExynosKeepsSamsungCallControls() {
        assertEquals(
            CallAudio.Silence.SAMSUNG,
            CallAudio.pickSilence("samsung", "Samsung", "exynos", "exynos")
        )
    }

    @Test fun samsungQualcommKeepsTheSafeQualcommPath() {
        assertEquals(
            CallAudio.Silence.SAMSUNG_QUALCOMM,
            CallAudio.pickSilence("samsung", "Qualcomm", "sm7325", "qcom")
        )
    }
}
