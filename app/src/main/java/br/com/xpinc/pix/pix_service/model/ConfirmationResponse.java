package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ConfirmationResponse;", "", "", "correlationId", "endToEndId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/ConfirmationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "getEndToEndId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConfirmationResponse {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String correlationId;
    private final String endToEndId;

    public ConfirmationResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.correlationId = str;
        this.endToEndId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.endToEndId;
        StringBuilder sb = new StringBuilder("ConfirmationResponse(correlationId=");
        sb.append(str);
        sb.append(", endToEndId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.correlationId.hashCode() * 31) + this.endToEndId.hashCode();
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getEndToEndId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.correlationId;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof ConfirmationResponse)) {
            return false;
        }
        ConfirmationResponse confirmationResponse = (ConfirmationResponse) other;
        if (!Intrinsics.areEqual(this.correlationId, confirmationResponse.correlationId)) {
            int i3 = ColorUtilsCompanion + 73;
            ColorUtils = i3 % 128;
            return i3 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.endToEndId, confirmationResponse.endToEndId)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 81;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 77;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ConfirmationResponse copy(String correlationId, String endToEndId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(endToEndId, "");
        ConfirmationResponse confirmationResponse = new ConfirmationResponse(correlationId, endToEndId);
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return confirmationResponse;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.endToEndId;
        int i4 = i3 + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public static /* synthetic */ ConfirmationResponse copy$default(ConfirmationResponse confirmationResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            String str3 = confirmationResponse.correlationId;
            int i6 = i3 + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = str3;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtilsCompanion + 71;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                str2 = confirmationResponse.endToEndId;
                int i9 = 26 / 0;
            } else {
                str2 = confirmationResponse.endToEndId;
            }
        }
        return confirmationResponse.copy(str, str2);
    }
}
