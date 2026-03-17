package br.com.xpinc.mobile.facialbiometrics.core.data.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;", "", "", "code", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FaceTypeResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String code;
    private final String image;

    public FaceTypeResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.code = str;
        this.image = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.image;
        StringBuilder sb = new StringBuilder("FaceTypeResponse(code=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.code.hashCode();
        return i3 != 0 ? (iHashCode % 76) >>> this.image.hashCode() : (iHashCode * 31) + this.image.hashCode();
    }

    public final String getImage() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.image;
            int i4 = 37 / 0;
        } else {
            str = this.image;
        }
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceTypeResponse)) {
            int i2 = FlutterError + 119;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 89 / 0;
            }
            return false;
        }
        FaceTypeResponse faceTypeResponse = (FaceTypeResponse) other;
        if (!Intrinsics.areEqual(this.code, faceTypeResponse.code)) {
            int i7 = FlutterError + 31;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.image, faceTypeResponse.image)) {
            return true;
        }
        int i9 = FlutterError + 31;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final FaceTypeResponse copy(String code, String image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(code, "");
        Intrinsics.checkNotNullParameter(image, "");
        FaceTypeResponse faceTypeResponse = new FaceTypeResponse(code, image);
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return faceTypeResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.image;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.code;
            int i4 = 15 / 0;
        } else {
            str = this.code;
        }
        int i5 = i2 + 19;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ FaceTypeResponse copy$default(FaceTypeResponse faceTypeResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 119;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 95;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = faceTypeResponse.code;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage + 19;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str3 = faceTypeResponse.image;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = faceTypeResponse.image;
        }
        FaceTypeResponse faceTypeResponseCopy = faceTypeResponse.copy(str, str2);
        int i9 = IsEnabledMessage + 89;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return faceTypeResponseCopy;
    }
}
