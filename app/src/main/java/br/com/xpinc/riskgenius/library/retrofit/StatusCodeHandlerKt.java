package br.com.xpinc.riskgenius.library.retrofit;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003"}, d2 = {"", "", "ColorUtilsCompanion", "(I)Z", "FlutterError", "IsEnabledMessage"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StatusCodeHandlerKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final boolean ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if (i == 200) {
            return true;
        }
        int i6 = i3 + 41;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public static final boolean IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 ? i == 401 : i == 8628) {
            return true;
        }
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static final boolean FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? i == 202 : i == 12400) {
            return true;
        }
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }
}
