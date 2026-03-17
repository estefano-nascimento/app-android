package br.com.xpinc.pix.pix_service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ2\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/GenerateStaticQrCodeRequest;", "", "", "amount", "", Constants.KEY, "description", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/GenerateStaticQrCodeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Double;", "getAmount", "setAmount", "(Ljava/lang/Double;)V", "Ljava/lang/String;", "getKey", "setKey", "(Ljava/lang/String;)V", "getDescription", "setDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GenerateStaticQrCodeRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private Double amount;
    private String description;
    private String key;

    public GenerateStaticQrCodeRequest(Double d, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.amount = d;
        this.key = str;
        this.description = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GenerateStaticQrCodeRequest(Double d, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 81;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                int i4 = 95 / 0;
            }
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(d, str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        Double d = this.amount;
        String str = this.key;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("GenerateStaticQrCodeRequest(amount=");
        sb.append(d);
        sb.append(", key=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setKey(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
        int i4 = FlutterError + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.description = str;
        int i5 = i3 + 39;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
    }

    public final void setAmount(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.amount = d;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        Double d;
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int iHashCode2 = 0;
        if (i2 % 2 != 0) {
            d = this.amount;
            iHashCode = 1;
            if (d != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = d.hashCode();
            }
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            d = this.amount;
            if (d == null) {
                iHashCode = 0;
                int i42 = i3 + 119;
                FlutterError = i42 % 128;
                int i52 = i42 % 2;
            }
            iHashCode = iHashCode2;
            iHashCode2 = d.hashCode();
        }
        int iHashCode3 = this.key.hashCode();
        String str = this.description;
        if (str != null) {
            int i6 = ColorUtilsCompanion + 43;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                str.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode = str.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.key;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateStaticQrCodeRequest)) {
            return false;
        }
        GenerateStaticQrCodeRequest generateStaticQrCodeRequest = (GenerateStaticQrCodeRequest) other;
        if (!Intrinsics.areEqual((Object) this.amount, (Object) generateStaticQrCodeRequest.amount) || !Intrinsics.areEqual(this.key, generateStaticQrCodeRequest.key)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, generateStaticQrCodeRequest.description)) {
            return true;
        }
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final GenerateStaticQrCodeRequest copy(Double amount, String key, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        GenerateStaticQrCodeRequest generateStaticQrCodeRequest = new GenerateStaticQrCodeRequest(amount, key, description);
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return generateStaticQrCodeRequest;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return d;
    }

    public static /* synthetic */ GenerateStaticQrCodeRequest copy$default(GenerateStaticQrCodeRequest generateStaticQrCodeRequest, Double d, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            d = generateStaticQrCodeRequest.amount;
        }
        if ((i & 2) != 0) {
            str = generateStaticQrCodeRequest.key;
            int i5 = i3 + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            str2 = generateStaticQrCodeRequest.description;
        }
        return generateStaticQrCodeRequest.copy(d, str, str2);
    }
}
