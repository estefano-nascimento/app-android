package androidx.webkit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class WebMessageCompat {
    private final WebMessagePortCompat[] ColorUtils;
    private final String ColorUtilsCompanion;
    private final int FlutterError;
    private final byte[] IsEnabledMessageCompanion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    public WebMessageCompat(String str, WebMessagePortCompat[] webMessagePortCompatArr) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = webMessagePortCompatArr;
        this.FlutterError = 0;
    }

    public WebMessageCompat(byte[] bArr, WebMessagePortCompat[] webMessagePortCompatArr) {
        Objects.requireNonNull(bArr);
        this.IsEnabledMessageCompanion = bArr;
        this.ColorUtilsCompanion = null;
        this.ColorUtils = webMessagePortCompatArr;
        this.FlutterError = 1;
    }

    public byte[] FlutterError() {
        ColorUtils(1);
        Objects.requireNonNull(this.IsEnabledMessageCompanion);
        return this.IsEnabledMessageCompanion;
    }

    public String IsEnabledMessageCompanion() {
        ColorUtils(0);
        return this.ColorUtilsCompanion;
    }

    private void ColorUtils(int i) {
        if (i == this.FlutterError) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(FlutterError(this.FlutterError));
        sb.append(" expected, but got ");
        sb.append(FlutterError(i));
        throw new IllegalStateException(sb.toString());
    }

    public int ColorUtils() {
        return this.FlutterError;
    }

    public WebMessagePortCompat[] IsEnabledMessage() {
        return this.ColorUtils;
    }

    private String FlutterError(int i) {
        return i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String";
    }
}
