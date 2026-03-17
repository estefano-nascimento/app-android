package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixStatusResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;", "status", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;)Lbr/com/xpinc/pix/pix_service/model/PixStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/PixStatusEnumResponse;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixStatusResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final PixStatusEnumResponse status;

    public PixStatusResponse(@Json(name = "status") PixStatusEnumResponse pixStatusEnumResponse) {
        Intrinsics.checkNotNullParameter(pixStatusEnumResponse, "");
        this.status = pixStatusEnumResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        PixStatusEnumResponse pixStatusEnumResponse = this.status;
        StringBuilder sb = new StringBuilder("PixStatusResponse(status=");
        sb.append(pixStatusEnumResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.status.hashCode();
            throw null;
        }
        int iHashCode = this.status.hashCode();
        int i3 = FlutterError + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final PixStatusEnumResponse getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        PixStatusEnumResponse pixStatusEnumResponse = this.status;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixStatusEnumResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this != other) {
            return (other instanceof PixStatusResponse) && this.status == ((PixStatusResponse) other).status;
        }
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 == 0;
    }

    public final PixStatusResponse copy(@Json(name = "status") PixStatusEnumResponse status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(status, "");
        PixStatusResponse pixStatusResponse = new PixStatusResponse(status);
        int i2 = ColorUtilsCompanion + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return pixStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixStatusEnumResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixStatusEnumResponse pixStatusEnumResponse = this.status;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixStatusEnumResponse;
    }

    public static /* synthetic */ PixStatusResponse copy$default(PixStatusResponse pixStatusResponse, PixStatusEnumResponse pixStatusEnumResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            pixStatusEnumResponse = pixStatusResponse.status;
        }
        PixStatusResponse pixStatusResponseCopy = pixStatusResponse.copy(pixStatusEnumResponse);
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pixStatusResponseCopy;
    }
}
