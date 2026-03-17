package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;", "", "", "content", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderStamp {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String content;

    public PixPaymentOrderStamp(@Json(name = "content") String str) {
        this.content = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderStamp(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 19;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.content;
        StringBuilder sb = new StringBuilder("PixPaymentOrderStamp(content=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        String str = this.content;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        int iHashCode = str.hashCode();
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.content;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (!(!(other instanceof PixPaymentOrderStamp))) {
                return Intrinsics.areEqual(this.content, ((PixPaymentOrderStamp) other).content);
            }
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        int i3 = FlutterError + 63;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 91;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 40 / 0;
        }
        return true;
    }

    public final PixPaymentOrderStamp copy(@Json(name = "content") String content) {
        int i = 2 % 2;
        PixPaymentOrderStamp pixPaymentOrderStamp = new PixPaymentOrderStamp(content);
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixPaymentOrderStamp;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.content;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixPaymentOrderStamp copy$default(PixPaymentOrderStamp pixPaymentOrderStamp, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = pixPaymentOrderStamp.content;
            if (i7 == 0) {
                int i8 = 80 / 0;
            }
        }
        return pixPaymentOrderStamp.copy(str);
    }

    public PixPaymentOrderStamp() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
