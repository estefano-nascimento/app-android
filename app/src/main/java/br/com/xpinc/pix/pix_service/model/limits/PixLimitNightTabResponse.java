package br.com.xpinc.pix.pix_service.model.limits;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;", "limitTime", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTypeResponse;", "limitTypes", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;", "component2", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;Ljava/util/List;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTimeResponse;", "getLimitTime", "Ljava/util/List;", "getLimitTypes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitNightTabResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final PixLimitTimeResponse limitTime;
    private final List<PixLimitTypeResponse> limitTypes;

    public PixLimitNightTabResponse(PixLimitTimeResponse pixLimitTimeResponse, List<PixLimitTypeResponse> list) {
        Intrinsics.checkNotNullParameter(pixLimitTimeResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.limitTime = pixLimitTimeResponse;
        this.limitTypes = list;
    }

    public final String toString() {
        int i = 2 % 2;
        PixLimitTimeResponse pixLimitTimeResponse = this.limitTime;
        List<PixLimitTypeResponse> list = this.limitTypes;
        StringBuilder sb = new StringBuilder("PixLimitNightTabResponse(limitTime=");
        sb.append(pixLimitTimeResponse);
        sb.append(", limitTypes=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.limitTime.hashCode();
        return i3 != 0 ? (iHashCode + 14) * this.limitTypes.hashCode() : (iHashCode * 31) + this.limitTypes.hashCode();
    }

    public final List<PixLimitTypeResponse> getLimitTypes() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitTypes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitTimeResponse getLimitTime() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.limitTime;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitNightTabResponse)) {
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        PixLimitNightTabResponse pixLimitNightTabResponse = (PixLimitNightTabResponse) other;
        if (!Intrinsics.areEqual(this.limitTime, pixLimitNightTabResponse.limitTime)) {
            return false;
        }
        if (Intrinsics.areEqual(this.limitTypes, pixLimitNightTabResponse.limitTypes)) {
            return true;
        }
        int i5 = ColorUtils + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final PixLimitNightTabResponse copy(PixLimitTimeResponse limitTime, List<PixLimitTypeResponse> limitTypes) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(limitTime, "");
        Intrinsics.checkNotNullParameter(limitTypes, "");
        PixLimitNightTabResponse pixLimitNightTabResponse = new PixLimitNightTabResponse(limitTime, limitTypes);
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitNightTabResponse;
    }

    public final List<PixLimitTypeResponse> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<PixLimitTypeResponse> list = this.limitTypes;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final PixLimitTimeResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixLimitTimeResponse pixLimitTimeResponse = this.limitTime;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return pixLimitTimeResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixLimitNightTabResponse copy$default(PixLimitNightTabResponse pixLimitNightTabResponse, PixLimitTimeResponse pixLimitTimeResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            pixLimitTimeResponse = pixLimitNightTabResponse.limitTime;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 93;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                List<PixLimitTypeResponse> list2 = pixLimitNightTabResponse.limitTypes;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = pixLimitNightTabResponse.limitTypes;
        }
        return pixLimitNightTabResponse.copy(pixLimitTimeResponse, list);
    }
}
