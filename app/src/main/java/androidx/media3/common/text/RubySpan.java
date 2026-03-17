package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class RubySpan implements LanguageFeatureSpan {
    public final String ColorUtilsCompanion;
    public final int IsEnabledMessage;
    static final String FlutterError = Util.WakelockPlusApi(0);
    static final String ColorUtils = Util.WakelockPlusApi(1);

    public RubySpan(String str, int i) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = i;
    }

    public static RubySpan IsEnabledMessage(Bundle bundle) {
        return new RubySpan((String) Assertions.FlutterError(bundle.getString(FlutterError)), bundle.getInt(ColorUtils));
    }
}
