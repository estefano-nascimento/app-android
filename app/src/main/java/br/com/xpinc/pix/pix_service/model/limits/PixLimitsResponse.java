package br.com.xpinc.pix.pix_service.model.limits;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJV\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\r"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitsResponse;", "", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;", "day", "night", "nonBusinessDay", "nightBeneficiary", "dayWithdraw", "nightWithdraw", "nightJuridicPerson", "<init>", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;)Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/limits/PixLimitDayTimeResponse;", "getDay", "getNight", "getNonBusinessDay", "getNightBeneficiary", "getDayWithdraw", "getNightWithdraw", "getNightJuridicPerson"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitsResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final PixLimitDayTimeResponse day;
    private final PixLimitDayTimeResponse dayWithdraw;
    private final PixLimitDayTimeResponse night;
    private final PixLimitDayTimeResponse nightBeneficiary;
    private final PixLimitDayTimeResponse nightJuridicPerson;
    private final PixLimitDayTimeResponse nightWithdraw;
    private final PixLimitDayTimeResponse nonBusinessDay;

    public PixLimitsResponse(@Json(name = "dayTime") PixLimitDayTimeResponse pixLimitDayTimeResponse, PixLimitDayTimeResponse pixLimitDayTimeResponse2, PixLimitDayTimeResponse pixLimitDayTimeResponse3, PixLimitDayTimeResponse pixLimitDayTimeResponse4, PixLimitDayTimeResponse pixLimitDayTimeResponse5, PixLimitDayTimeResponse pixLimitDayTimeResponse6, PixLimitDayTimeResponse pixLimitDayTimeResponse7) {
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse2, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse3, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse4, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse5, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse6, "");
        Intrinsics.checkNotNullParameter(pixLimitDayTimeResponse7, "");
        this.day = pixLimitDayTimeResponse;
        this.night = pixLimitDayTimeResponse2;
        this.nonBusinessDay = pixLimitDayTimeResponse3;
        this.nightBeneficiary = pixLimitDayTimeResponse4;
        this.dayWithdraw = pixLimitDayTimeResponse5;
        this.nightWithdraw = pixLimitDayTimeResponse6;
        this.nightJuridicPerson = pixLimitDayTimeResponse7;
    }

    public final String toString() {
        int i = 2 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.day;
        PixLimitDayTimeResponse pixLimitDayTimeResponse2 = this.night;
        PixLimitDayTimeResponse pixLimitDayTimeResponse3 = this.nonBusinessDay;
        PixLimitDayTimeResponse pixLimitDayTimeResponse4 = this.nightBeneficiary;
        PixLimitDayTimeResponse pixLimitDayTimeResponse5 = this.dayWithdraw;
        PixLimitDayTimeResponse pixLimitDayTimeResponse6 = this.nightWithdraw;
        PixLimitDayTimeResponse pixLimitDayTimeResponse7 = this.nightJuridicPerson;
        StringBuilder sb = new StringBuilder("PixLimitsResponse(day=");
        sb.append(pixLimitDayTimeResponse);
        sb.append(", night=");
        sb.append(pixLimitDayTimeResponse2);
        sb.append(", nonBusinessDay=");
        sb.append(pixLimitDayTimeResponse3);
        sb.append(", nightBeneficiary=");
        sb.append(pixLimitDayTimeResponse4);
        sb.append(", dayWithdraw=");
        sb.append(pixLimitDayTimeResponse5);
        sb.append(", nightWithdraw=");
        sb.append(pixLimitDayTimeResponse6);
        sb.append(", nightJuridicPerson=");
        sb.append(pixLimitDayTimeResponse7);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.day.hashCode() * 31) + this.night.hashCode()) * 31) + this.nonBusinessDay.hashCode()) * 31) + this.nightBeneficiary.hashCode()) * 31) + this.dayWithdraw.hashCode()) * 31) + this.nightWithdraw.hashCode()) * 31) + this.nightJuridicPerson.hashCode();
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitDayTimeResponse getNonBusinessDay() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.nonBusinessDay;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse getNightWithdraw() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nightWithdraw;
        }
        throw null;
    }

    public final PixLimitDayTimeResponse getNightJuridicPerson() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.nightJuridicPerson;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse getNightBeneficiary() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.nightBeneficiary;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitDayTimeResponse getNight() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.night;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse getDayWithdraw() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dayWithdraw;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitDayTimeResponse getDay() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.day;
        int i4 = i2 + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pixLimitDayTimeResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitsResponse)) {
            return false;
        }
        PixLimitsResponse pixLimitsResponse = (PixLimitsResponse) other;
        if (!Intrinsics.areEqual(this.day, pixLimitsResponse.day)) {
            int i4 = FlutterError + 113;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.night, pixLimitsResponse.night) || !Intrinsics.areEqual(this.nonBusinessDay, pixLimitsResponse.nonBusinessDay)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nightBeneficiary, pixLimitsResponse.nightBeneficiary)) {
            int i5 = FlutterError + 27;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dayWithdraw, pixLimitsResponse.dayWithdraw)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nightWithdraw, pixLimitsResponse.nightWithdraw)) {
            int i7 = FlutterError + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.nightJuridicPerson, pixLimitsResponse.nightJuridicPerson)) {
            return true;
        }
        int i9 = FlutterError + 73;
        IsEnabledMessage = i9 % 128;
        return i9 % 2 == 0;
    }

    public final PixLimitsResponse copy(@Json(name = "dayTime") PixLimitDayTimeResponse day, PixLimitDayTimeResponse night, PixLimitDayTimeResponse nonBusinessDay, PixLimitDayTimeResponse nightBeneficiary, PixLimitDayTimeResponse dayWithdraw, PixLimitDayTimeResponse nightWithdraw, PixLimitDayTimeResponse nightJuridicPerson) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(day, "");
        Intrinsics.checkNotNullParameter(night, "");
        Intrinsics.checkNotNullParameter(nonBusinessDay, "");
        Intrinsics.checkNotNullParameter(nightBeneficiary, "");
        Intrinsics.checkNotNullParameter(dayWithdraw, "");
        Intrinsics.checkNotNullParameter(nightWithdraw, "");
        Intrinsics.checkNotNullParameter(nightJuridicPerson, "");
        PixLimitsResponse pixLimitsResponse = new PixLimitsResponse(day, night, nonBusinessDay, nightBeneficiary, dayWithdraw, nightWithdraw, nightJuridicPerson);
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return pixLimitsResponse;
    }

    public final PixLimitDayTimeResponse component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.nightJuridicPerson;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.nightWithdraw;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitDayTimeResponse component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.dayWithdraw;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.nightBeneficiary;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.nonBusinessDay;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.night;
        int i5 = i2 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixLimitDayTimeResponse;
    }

    public final PixLimitDayTimeResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PixLimitDayTimeResponse pixLimitDayTimeResponse = this.day;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return pixLimitDayTimeResponse;
        }
        throw null;
    }

    public static /* synthetic */ PixLimitsResponse copy$default(PixLimitsResponse pixLimitsResponse, PixLimitDayTimeResponse pixLimitDayTimeResponse, PixLimitDayTimeResponse pixLimitDayTimeResponse2, PixLimitDayTimeResponse pixLimitDayTimeResponse3, PixLimitDayTimeResponse pixLimitDayTimeResponse4, PixLimitDayTimeResponse pixLimitDayTimeResponse5, PixLimitDayTimeResponse pixLimitDayTimeResponse6, PixLimitDayTimeResponse pixLimitDayTimeResponse7, int i, Object obj) {
        PixLimitDayTimeResponse pixLimitDayTimeResponse8;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 121;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                PixLimitDayTimeResponse pixLimitDayTimeResponse9 = pixLimitsResponse.day;
                throw null;
            }
            pixLimitDayTimeResponse8 = pixLimitsResponse.day;
            int i5 = i3 + 103;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            pixLimitDayTimeResponse8 = pixLimitDayTimeResponse;
        }
        if ((i & 2) != 0) {
            pixLimitDayTimeResponse2 = pixLimitsResponse.night;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse10 = pixLimitDayTimeResponse2;
        if ((i & 4) != 0) {
            pixLimitDayTimeResponse3 = pixLimitsResponse.nonBusinessDay;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse11 = pixLimitDayTimeResponse3;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 111;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            pixLimitDayTimeResponse4 = pixLimitsResponse.nightBeneficiary;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse12 = pixLimitDayTimeResponse4;
        if ((i & 16) != 0) {
            pixLimitDayTimeResponse5 = pixLimitsResponse.dayWithdraw;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse13 = pixLimitDayTimeResponse5;
        if ((i & 32) != 0) {
            pixLimitDayTimeResponse6 = pixLimitsResponse.nightWithdraw;
        }
        PixLimitDayTimeResponse pixLimitDayTimeResponse14 = pixLimitDayTimeResponse6;
        if ((i & 64) != 0) {
            int i9 = FlutterError + 3;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            pixLimitDayTimeResponse7 = pixLimitsResponse.nightJuridicPerson;
        }
        return pixLimitsResponse.copy(pixLimitDayTimeResponse8, pixLimitDayTimeResponse10, pixLimitDayTimeResponse11, pixLimitDayTimeResponse12, pixLimitDayTimeResponse13, pixLimitDayTimeResponse14, pixLimitDayTimeResponse7);
    }
}
