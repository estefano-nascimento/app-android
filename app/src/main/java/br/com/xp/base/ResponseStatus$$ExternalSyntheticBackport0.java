package br.com.xp.base;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResponseStatus$$ExternalSyntheticBackport0 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static /* synthetic */ int m(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (!z) {
            return 1237;
        }
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 1231;
    }

    public static /* synthetic */ int m(long j) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = (int) (j ^ (j >>> 32));
        int i6 = i2 + 81;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ int m(double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        int i4 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        int i5 = ColorUtilsCompanion + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
