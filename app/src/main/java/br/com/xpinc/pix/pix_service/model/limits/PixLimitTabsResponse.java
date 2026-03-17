package br.com.xpinc.pix.pix_service.model.limits;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeTabResponse;", "dayTimeTab", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;", "nightTab", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitWithdrawTabResponse;", "withdrawTab", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeTabResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitWithdrawTabResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeTabResponse;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitWithdrawTabResponse;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeTabResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitWithdrawTabResponse;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitTabsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeTabResponse;", "getDayTimeTab", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitNightTabResponse;", "getNightTab", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitWithdrawTabResponse;", "getWithdrawTab"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitTabsResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final PixLimitDayTimeTabResponse dayTimeTab;
    private final PixLimitNightTabResponse nightTab;
    private final PixLimitWithdrawTabResponse withdrawTab;

    public PixLimitTabsResponse(PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse, PixLimitNightTabResponse pixLimitNightTabResponse, PixLimitWithdrawTabResponse pixLimitWithdrawTabResponse) {
        Intrinsics.checkNotNullParameter(pixLimitDayTimeTabResponse, "");
        Intrinsics.checkNotNullParameter(pixLimitNightTabResponse, "");
        Intrinsics.checkNotNullParameter(pixLimitWithdrawTabResponse, "");
        this.dayTimeTab = pixLimitDayTimeTabResponse;
        this.nightTab = pixLimitNightTabResponse;
        this.withdrawTab = pixLimitWithdrawTabResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse = this.dayTimeTab;
        PixLimitNightTabResponse pixLimitNightTabResponse = this.nightTab;
        PixLimitWithdrawTabResponse pixLimitWithdrawTabResponse = this.withdrawTab;
        StringBuilder sb = new StringBuilder("PixLimitTabsResponse(dayTimeTab=");
        sb.append(pixLimitDayTimeTabResponse);
        sb.append(", nightTab=");
        sb.append(pixLimitNightTabResponse);
        sb.append(", withdrawTab=");
        sb.append(pixLimitWithdrawTabResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.dayTimeTab.hashCode() * 31) + this.nightTab.hashCode()) * 31) + this.withdrawTab.hashCode();
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final PixLimitWithdrawTabResponse getWithdrawTab() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixLimitWithdrawTabResponse pixLimitWithdrawTabResponse = this.withdrawTab;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return pixLimitWithdrawTabResponse;
    }

    public final PixLimitNightTabResponse getNightTab() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixLimitNightTabResponse pixLimitNightTabResponse = this.nightTab;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 75 / 0;
        }
        return pixLimitNightTabResponse;
    }

    public final PixLimitDayTimeTabResponse getDayTimeTab() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse = this.dayTimeTab;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return pixLimitDayTimeTabResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitTabsResponse)) {
            return false;
        }
        PixLimitTabsResponse pixLimitTabsResponse = (PixLimitTabsResponse) other;
        if (!Intrinsics.areEqual(this.dayTimeTab, pixLimitTabsResponse.dayTimeTab)) {
            int i4 = FlutterError + 47;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.nightTab, pixLimitTabsResponse.nightTab)) {
            int i5 = FlutterError + 21;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.withdrawTab, pixLimitTabsResponse.withdrawTab)) {
            return true;
        }
        int i6 = FlutterError + 37;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixLimitTabsResponse copy(PixLimitDayTimeTabResponse dayTimeTab, PixLimitNightTabResponse nightTab, PixLimitWithdrawTabResponse withdrawTab) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dayTimeTab, "");
        Intrinsics.checkNotNullParameter(nightTab, "");
        Intrinsics.checkNotNullParameter(withdrawTab, "");
        PixLimitTabsResponse pixLimitTabsResponse = new PixLimitTabsResponse(dayTimeTab, nightTab, withdrawTab);
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitTabsResponse;
    }

    public final PixLimitWithdrawTabResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixLimitWithdrawTabResponse pixLimitWithdrawTabResponse = this.withdrawTab;
        int i4 = i3 + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return pixLimitWithdrawTabResponse;
    }

    public final PixLimitNightTabResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixLimitNightTabResponse pixLimitNightTabResponse = this.nightTab;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitNightTabResponse;
    }

    public final PixLimitDayTimeTabResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse = this.dayTimeTab;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeTabResponse;
    }

    public static /* synthetic */ PixLimitTabsResponse copy$default(PixLimitTabsResponse pixLimitTabsResponse, PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse, PixLimitNightTabResponse pixLimitNightTabResponse, PixLimitWithdrawTabResponse pixLimitWithdrawTabResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 101;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                PixLimitDayTimeTabResponse pixLimitDayTimeTabResponse2 = pixLimitTabsResponse.dayTimeTab;
                throw null;
            }
            pixLimitDayTimeTabResponse = pixLimitTabsResponse.dayTimeTab;
        }
        if ((i & 2) != 0) {
            pixLimitNightTabResponse = pixLimitTabsResponse.nightTab;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            pixLimitWithdrawTabResponse = pixLimitTabsResponse.withdrawTab;
        }
        return pixLimitTabsResponse.copy(pixLimitDayTimeTabResponse, pixLimitNightTabResponse, pixLimitWithdrawTabResponse);
    }
}
