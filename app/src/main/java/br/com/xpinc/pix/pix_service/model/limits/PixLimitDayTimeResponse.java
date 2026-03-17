package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "pixCurrentLimitResponse", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;", "consumed", "Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "requested", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "getPixCurrentLimitResponse", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitConsumedResponse;", "getConsumed", "Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "getRequested"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitDayTimeResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PixLimitConsumedResponse consumed;
    private final PixCurrentLimitResponse pixCurrentLimitResponse;
    private final PixRequestedLimitResponse requested;

    public PixLimitDayTimeResponse(PixCurrentLimitResponse pixCurrentLimitResponse, PixLimitConsumedResponse pixLimitConsumedResponse, PixRequestedLimitResponse pixRequestedLimitResponse) {
        Intrinsics.checkNotNullParameter(pixCurrentLimitResponse, "");
        Intrinsics.checkNotNullParameter(pixLimitConsumedResponse, "");
        this.pixCurrentLimitResponse = pixCurrentLimitResponse;
        this.consumed = pixLimitConsumedResponse;
        this.requested = pixRequestedLimitResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        PixCurrentLimitResponse pixCurrentLimitResponse = this.pixCurrentLimitResponse;
        PixLimitConsumedResponse pixLimitConsumedResponse = this.consumed;
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        StringBuilder sb = new StringBuilder("PixLimitDayTimeResponse(pixCurrentLimitResponse=");
        sb.append(pixCurrentLimitResponse);
        sb.append(", consumed=");
        sb.append(pixLimitConsumedResponse);
        sb.append(", requested=");
        sb.append(pixRequestedLimitResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.pixCurrentLimitResponse.hashCode();
        int iHashCode3 = this.consumed.hashCode();
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        if (pixRequestedLimitResponse == null) {
            int i2 = FlutterError + 63;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = pixRequestedLimitResponse.hashCode();
        }
        int i3 = (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return i3;
    }

    public final PixRequestedLimitResponse getRequested() {
        PixRequestedLimitResponse pixRequestedLimitResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            pixRequestedLimitResponse = this.requested;
            int i4 = 58 / 0;
        } else {
            pixRequestedLimitResponse = this.requested;
        }
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixRequestedLimitResponse;
        }
        throw null;
    }

    public final PixCurrentLimitResponse getPixCurrentLimitResponse() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixCurrentLimitResponse pixCurrentLimitResponse = this.pixCurrentLimitResponse;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return pixCurrentLimitResponse;
    }

    public final PixLimitConsumedResponse getConsumed() {
        PixLimitConsumedResponse pixLimitConsumedResponse;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            pixLimitConsumedResponse = this.consumed;
            int i4 = 80 / 0;
        } else {
            pixLimitConsumedResponse = this.consumed;
        }
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return pixLimitConsumedResponse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixLimitDayTimeResponse)) {
            return false;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse = (PixLimitDayTimeResponse) other;
        if (!Intrinsics.areEqual(this.pixCurrentLimitResponse, pixLimitDayTimeResponse.pixCurrentLimitResponse)) {
            return false;
        }
        if (Intrinsics.areEqual(this.consumed, pixLimitDayTimeResponse.consumed)) {
            return Intrinsics.areEqual(this.requested, pixLimitDayTimeResponse.requested);
        }
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        return i4 % 2 == 0;
    }

    public final PixLimitDayTimeResponse copy(PixCurrentLimitResponse pixCurrentLimitResponse, PixLimitConsumedResponse consumed, PixRequestedLimitResponse requested) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixCurrentLimitResponse, "");
        Intrinsics.checkNotNullParameter(consumed, "");
        PixLimitDayTimeResponse pixLimitDayTimeResponse = new PixLimitDayTimeResponse(pixCurrentLimitResponse, consumed, requested);
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixLimitDayTimeResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixRequestedLimitResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return pixRequestedLimitResponse;
    }

    public final PixLimitConsumedResponse component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixLimitConsumedResponse pixLimitConsumedResponse = this.consumed;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return pixLimitConsumedResponse;
    }

    public final PixCurrentLimitResponse component1() {
        PixCurrentLimitResponse pixCurrentLimitResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            pixCurrentLimitResponse = this.pixCurrentLimitResponse;
            int i4 = 67 / 0;
        } else {
            pixCurrentLimitResponse = this.pixCurrentLimitResponse;
        }
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixCurrentLimitResponse;
    }

    public static /* synthetic */ PixLimitDayTimeResponse copy$default(PixLimitDayTimeResponse pixLimitDayTimeResponse, PixCurrentLimitResponse pixCurrentLimitResponse, PixLimitConsumedResponse pixLimitConsumedResponse, PixRequestedLimitResponse pixRequestedLimitResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 83;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                PixCurrentLimitResponse pixCurrentLimitResponse2 = pixLimitDayTimeResponse.pixCurrentLimitResponse;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            pixCurrentLimitResponse = pixLimitDayTimeResponse.pixCurrentLimitResponse;
        }
        if ((i & 2) != 0) {
            pixLimitConsumedResponse = pixLimitDayTimeResponse.consumed;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            pixRequestedLimitResponse = pixLimitDayTimeResponse.requested;
        }
        return pixLimitDayTimeResponse.copy(pixCurrentLimitResponse, pixLimitConsumedResponse, pixRequestedLimitResponse);
    }
}
