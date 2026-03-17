package br.com.xpinc.login.tokenlegacy.core.library.retrofit;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003"}, d2 = {"", "", "ColorUtilsCompanion", "(I)Z", "IsEnabledMessage", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StatusCodeHandlerKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final boolean ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? i != 200 : i != 28495) {
            return false;
        }
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public static final boolean IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        if (i != 205) {
            int i3 = IsEnabledMessageCompanion + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = FlutterError;
        int i6 = i5 + 115;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 3;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public static final boolean IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 55;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (i != 404) {
            return false;
        }
        int i6 = i4 + 5;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public static final boolean ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 41;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 ? i == 403 : i == 1285) {
            return true;
        }
        int i5 = i4 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public static final boolean FlutterError(int i) {
        boolean z;
        int i2 = 2 % 2;
        if (i == 400) {
            int i3 = FlutterError + 61;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        int i5 = IsEnabledMessageCompanion + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }
}
