package br.com.xpinc.widgets.shared.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "FlutterError", "(Ljava/lang/String;)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionsKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final boolean FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (str == null || str.length() <= 0) {
            int i4 = ColorUtilsCompanion + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 67;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }
}
