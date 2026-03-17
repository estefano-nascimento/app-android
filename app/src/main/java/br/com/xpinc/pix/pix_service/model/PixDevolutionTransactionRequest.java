package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixDevolutionTransactionRequest;", "", "", "correlationId", "parentCorrelationId", "devolutionReason", "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)Lbr/com/xpinc/pix/pix_service/model/PixDevolutionTransactionRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "setCorrelationId", "(Ljava/lang/String;)V", "getParentCorrelationId", "setParentCorrelationId", "getDevolutionReason", "setDevolutionReason", "D", "getAmount", "setAmount", "(D)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixDevolutionTransactionRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private double amount;
    private String correlationId;
    private String devolutionReason;
    private String parentCorrelationId;

    public PixDevolutionTransactionRequest(String str, String str2, String str3, double d) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.correlationId = str;
        this.parentCorrelationId = str2;
        this.devolutionReason = str3;
        this.amount = d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixDevolutionTransactionRequest(String str, String str2, String str3, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 27;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        this(str, str2, str3, d);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.parentCorrelationId;
        String str3 = this.devolutionReason;
        double d = this.amount;
        StringBuilder sb = new StringBuilder("PixDevolutionTransactionRequest(correlationId=");
        sb.append(str);
        sb.append(", parentCorrelationId=");
        sb.append(str2);
        sb.append(", devolutionReason=");
        sb.append(str3);
        sb.append(", amount=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setParentCorrelationId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.parentCorrelationId = str;
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDevolutionReason(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.devolutionReason = str;
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCorrelationId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.correlationId = str;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
    }

    public final void setAmount(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.amount = d;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.correlationId.hashCode() * 31) + this.parentCorrelationId.hashCode()) * 31) + this.devolutionReason.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.amount);
        int i4 = ColorUtilsCompanion + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getParentCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.parentCorrelationId;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDevolutionReason() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.devolutionReason;
            int i4 = 41 / 0;
        } else {
            str = this.devolutionReason;
        }
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.correlationId;
        }
        throw null;
    }

    public final double getAmount() {
        double d;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.amount;
            int i4 = 21 / 0;
        } else {
            d = this.amount;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 1;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixDevolutionTransactionRequest)) {
            return false;
        }
        PixDevolutionTransactionRequest pixDevolutionTransactionRequest = (PixDevolutionTransactionRequest) other;
        if (!Intrinsics.areEqual(this.correlationId, pixDevolutionTransactionRequest.correlationId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.parentCorrelationId, pixDevolutionTransactionRequest.parentCorrelationId)) {
            int i4 = FlutterError + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.devolutionReason, pixDevolutionTransactionRequest.devolutionReason)) {
            return Double.compare(this.amount, pixDevolutionTransactionRequest.amount) == 0;
        }
        int i6 = FlutterError + 87;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixDevolutionTransactionRequest copy(String correlationId, String parentCorrelationId, String devolutionReason, double amount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(parentCorrelationId, "");
        Intrinsics.checkNotNullParameter(devolutionReason, "");
        PixDevolutionTransactionRequest pixDevolutionTransactionRequest = new PixDevolutionTransactionRequest(correlationId, parentCorrelationId, devolutionReason, amount);
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixDevolutionTransactionRequest;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return d;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.devolutionReason;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.parentCorrelationId;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixDevolutionTransactionRequest copy$default(PixDevolutionTransactionRequest pixDevolutionTransactionRequest, String str, String str2, String str3, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 115;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = pixDevolutionTransactionRequest.correlationId;
            int i5 = i4 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = pixDevolutionTransactionRequest.parentCorrelationId;
            int i7 = ColorUtilsCompanion + 103;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = pixDevolutionTransactionRequest.devolutionReason;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            int i9 = FlutterError + 103;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            d = pixDevolutionTransactionRequest.amount;
        }
        PixDevolutionTransactionRequest pixDevolutionTransactionRequestCopy = pixDevolutionTransactionRequest.copy(str4, str5, str6, d);
        int i11 = ColorUtilsCompanion + 55;
        FlutterError = i11 % 128;
        if (i11 % 2 != 0) {
            return pixDevolutionTransactionRequestCopy;
        }
        throw null;
    }
}
