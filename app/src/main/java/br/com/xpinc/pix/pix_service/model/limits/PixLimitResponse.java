package br.com.xpinc.pix.pix_service.model.limits;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "current", "Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;", "consumed", "Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "requested", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixCurrentLimitResponse;", "getCurrent", "Lbr/com/xpinc/pix/pix_service/model/limits/PixConsumedLimitResponse;", "getConsumed", "Lbr/com/xpinc/pix/pix_service/model/limits/PixRequestedLimitResponse;", "getRequested"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final PixConsumedLimitResponse consumed;
    private final PixCurrentLimitResponse current;
    private final PixRequestedLimitResponse requested;

    public PixLimitResponse(@Json(name = "actual") PixCurrentLimitResponse pixCurrentLimitResponse, PixConsumedLimitResponse pixConsumedLimitResponse, PixRequestedLimitResponse pixRequestedLimitResponse) {
        Intrinsics.checkNotNullParameter(pixCurrentLimitResponse, "");
        Intrinsics.checkNotNullParameter(pixConsumedLimitResponse, "");
        this.current = pixCurrentLimitResponse;
        this.consumed = pixConsumedLimitResponse;
        this.requested = pixRequestedLimitResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        PixCurrentLimitResponse pixCurrentLimitResponse = this.current;
        PixConsumedLimitResponse pixConsumedLimitResponse = this.consumed;
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        StringBuilder sb = new StringBuilder("PixLimitResponse(current=");
        sb.append(pixCurrentLimitResponse);
        sb.append(", consumed=");
        sb.append(pixConsumedLimitResponse);
        sb.append(", requested=");
        sb.append(pixRequestedLimitResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.current.hashCode();
        int iHashCode3 = this.consumed.hashCode();
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        if (pixRequestedLimitResponse == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 99;
            ColorUtils = i3 % 128;
            iHashCode = i3 % 2 != 0 ? 1 : 0;
            int i4 = i2 + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 4;
            }
        } else {
            iHashCode = pixRequestedLimitResponse.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final PixRequestedLimitResponse getRequested() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pixRequestedLimitResponse;
    }

    public final PixCurrentLimitResponse getCurrent() {
        PixCurrentLimitResponse pixCurrentLimitResponse;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            pixCurrentLimitResponse = this.current;
            int i4 = 82 / 0;
        } else {
            pixCurrentLimitResponse = this.current;
        }
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixCurrentLimitResponse;
        }
        throw null;
    }

    public final PixConsumedLimitResponse getConsumed() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        PixConsumedLimitResponse pixConsumedLimitResponse = this.consumed;
        int i4 = i3 + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pixConsumedLimitResponse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitResponse)) {
            int i4 = ColorUtils + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PixLimitResponse pixLimitResponse = (PixLimitResponse) other;
        if (!Intrinsics.areEqual(this.current, pixLimitResponse.current)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.consumed, pixLimitResponse.consumed)) {
            int i6 = IsEnabledMessage + 45;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.requested, pixLimitResponse.requested)) {
            return true;
        }
        int i8 = IsEnabledMessage;
        int i9 = i8 + 17;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i8 + 57;
        ColorUtils = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final PixLimitResponse copy(@Json(name = "actual") PixCurrentLimitResponse current, PixConsumedLimitResponse consumed, PixRequestedLimitResponse requested) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(current, "");
        Intrinsics.checkNotNullParameter(consumed, "");
        PixLimitResponse pixLimitResponse = new PixLimitResponse(current, consumed, requested);
        int i2 = ColorUtils + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitResponse;
    }

    public final PixRequestedLimitResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixRequestedLimitResponse pixRequestedLimitResponse = this.requested;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return pixRequestedLimitResponse;
    }

    public final PixConsumedLimitResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.consumed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixCurrentLimitResponse component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixCurrentLimitResponse pixCurrentLimitResponse = this.current;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return pixCurrentLimitResponse;
    }

    public static /* synthetic */ PixLimitResponse copy$default(PixLimitResponse pixLimitResponse, PixCurrentLimitResponse pixCurrentLimitResponse, PixConsumedLimitResponse pixConsumedLimitResponse, PixRequestedLimitResponse pixRequestedLimitResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            pixCurrentLimitResponse = pixLimitResponse.current;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            pixConsumedLimitResponse = pixLimitResponse.consumed;
        }
        if ((i & 4) != 0) {
            pixRequestedLimitResponse = pixLimitResponse.requested;
        }
        return pixLimitResponse.copy(pixCurrentLimitResponse, pixConsumedLimitResponse, pixRequestedLimitResponse);
    }
}
