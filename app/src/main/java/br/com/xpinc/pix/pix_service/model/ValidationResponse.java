package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ValidationResponse;", "", "", "correlationId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/ValidationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ValidationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String correlationId;

    public ValidationResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.correlationId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        StringBuilder sb = new StringBuilder("ValidationResponse(correlationId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            return str.hashCode();
        }
        str.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationResponse)) {
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.correlationId, ((ValidationResponse) other).correlationId)) {
            return true;
        }
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final ValidationResponse copy(String correlationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        ValidationResponse validationResponse = new ValidationResponse(correlationId);
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return validationResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ValidationResponse copy$default(ValidationResponse validationResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 93;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 89;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                String str2 = validationResponse.correlationId;
                throw null;
            }
            str = validationResponse.correlationId;
        }
        ValidationResponse validationResponseCopy = validationResponse.copy(str);
        int i7 = ColorUtils + 43;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return validationResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
