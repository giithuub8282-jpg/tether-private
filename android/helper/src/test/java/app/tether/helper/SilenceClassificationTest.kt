package app.tether.helper

import org.junit.Assert.assertEquals
import org.junit.Test

/** Samsung SoCs must be classified by their audio HAL, not by the handset brand alone. */
class SilenceClassificationTest {
    @Test fun samsungGalaxyA07MediaTekUsesMediaTekCallControls() {
        val mode = CallAudio.pickSilence("samsung", "MediaTek", "mt6789", "mt6789")
        assertEquals(CallAudio.Silence.MEDIATEK, mode)
        assertEquals(
            listOf("Set_SpeechCall_DL_Mute=1", "Set_SpeechCall_UL_Mute=1"),
            CallAudio.localKeys(mode, muted = true, mic = true)
        )
        assertEquals("Set_SpeechCall_UL_Mute=1", CallAudio.micKey(mode, true))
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
