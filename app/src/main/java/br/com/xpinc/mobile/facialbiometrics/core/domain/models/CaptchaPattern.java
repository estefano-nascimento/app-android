package br.com.xpinc.mobile.facialbiometrics.core.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/domain/models/CaptchaPattern;", "", "", "faceTypeCode", "base64Image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/core/domain/models/CaptchaPattern;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFaceTypeCode", "getBase64Image"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CaptchaPattern {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String base64Image;
    private final String faceTypeCode;

    public CaptchaPattern(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.faceTypeCode = str;
        this.base64Image = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.faceTypeCode;
        String str2 = this.base64Image;
        StringBuilder sb = new StringBuilder("CaptchaPattern(faceTypeCode=");
        sb.append(str);
        sb.append(", base64Image=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.faceTypeCode.hashCode() - 96) - this.base64Image.hashCode() : (this.faceTypeCode.hashCode() * 31) + this.base64Image.hashCode();
        int i3 = FlutterError + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getFaceTypeCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.faceTypeCode;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBase64Image() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.base64Image;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof CaptchaPattern) {
            CaptchaPattern captchaPattern = (CaptchaPattern) other;
            return Intrinsics.areEqual(this.faceTypeCode, captchaPattern.faceTypeCode) && !(Intrinsics.areEqual(this.base64Image, captchaPattern.base64Image) ^ true);
        }
        int i4 = i2 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final CaptchaPattern copy(String faceTypeCode, String base64Image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(faceTypeCode, "");
        Intrinsics.checkNotNullParameter(base64Image, "");
        CaptchaPattern captchaPattern = new CaptchaPattern(faceTypeCode, base64Image);
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return captchaPattern;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.base64Image;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.faceTypeCode;
        int i4 = i3 + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CaptchaPattern copy$default(CaptchaPattern captchaPattern, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = captchaPattern.faceTypeCode;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 53;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = captchaPattern.base64Image;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = captchaPattern.base64Image;
        }
        return captchaPattern.copy(str, str2);
    }
}
