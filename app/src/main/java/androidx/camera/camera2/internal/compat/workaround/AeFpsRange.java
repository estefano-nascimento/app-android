package androidx.camera.camera2.internal.compat.workaround;

import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.impl.Quirks;

/* JADX INFO: loaded from: classes6.dex */
public class AeFpsRange {
    public final Range<Integer> ColorUtils;

    public AeFpsRange(Quirks quirks) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) quirks.IsEnabledMessageCompanion(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.ColorUtils = null;
        } else {
            this.ColorUtils = aeFpsRangeLegacyQuirk.IsEnabledMessage;
        }
    }
}
