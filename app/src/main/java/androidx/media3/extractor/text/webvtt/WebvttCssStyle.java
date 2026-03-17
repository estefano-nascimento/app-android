package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class WebvttCssStyle {
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    float WakelockPlusApiCompanion;
    String ArtificialStackFrames = "";
    String WakelockPlusApiCodec = "";
    Set<String> WakelockPlusApiCompanionExternalSyntheticLambda0 = Collections.emptySet();
    String ICustomTabsCallback = "";
    String ColorUtilsCompanion = null;
    boolean ToggleMessage = false;
    boolean ToggleMessageCompanion = false;
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
    int CoroutineDebuggingKt = -1;
    int FlutterError = -1;
    int Messages_gKt = -1;
    int WakelockPlusApi = -1;
    int WakelockPlusApiCompanioncodec2 = -1;
    boolean ColorUtils = false;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    public final int ColorUtils(String str, String str2, Set<String> set, String str3) {
        if (this.ArtificialStackFrames.isEmpty() && this.WakelockPlusApiCodec.isEmpty() && this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty() && this.ICustomTabsCallback.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iFlutterError = FlutterError(FlutterError(FlutterError(0, this.ArtificialStackFrames, str, 1073741824), this.WakelockPlusApiCodec, str2, 2), this.ICustomTabsCallback, str3, 4);
        if (iFlutterError == -1 || !set.containsAll(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            return 0;
        }
        return iFlutterError + (this.WakelockPlusApiCompanionExternalSyntheticLambda0.size() * 4);
    }

    private static int FlutterError(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    public final int IsEnabledMessage() {
        int i = this.FlutterError;
        if (i == -1 && this.Messages_gKt == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.Messages_gKt == 1 ? 2 : 0);
    }
}
