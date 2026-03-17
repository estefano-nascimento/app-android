package androidx.camera.core.impl.utils;

/* JADX INFO: loaded from: classes6.dex */
class ExifTag {
    public final int ColorUtils;
    public final String ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessageCompanion;

    ExifTag(String str, int i, int i2) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.FlutterError = -1;
    }

    ExifTag(String str, int i, int i2, int i3) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.FlutterError = i3;
    }
}
