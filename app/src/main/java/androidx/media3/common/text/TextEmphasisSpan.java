package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
public final class TextEmphasisSpan implements LanguageFeatureSpan {
    public int ColorUtils;
    public int FlutterError;
    public final int WakelockPlusApiCompanion;
    static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(0);
    static final String IsEnabledMessage = Util.WakelockPlusApi(1);
    static final String ColorUtilsCompanion = Util.WakelockPlusApi(2);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkFill {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MarkShape {
    }

    public TextEmphasisSpan(int i, int i2, int i3) {
        this.ColorUtils = i;
        this.FlutterError = i2;
        this.WakelockPlusApiCompanion = i3;
    }

    public static TextEmphasisSpan IsEnabledMessage(Bundle bundle) {
        return new TextEmphasisSpan(bundle.getInt(IsEnabledMessageCompanion), bundle.getInt(IsEnabledMessage), bundle.getInt(ColorUtilsCompanion));
    }
}
