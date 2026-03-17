package br.com.xpinc.stock.services.cancellation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "", "", "id", "", "text", "type", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationBanner;", "banner", "analyticsScreenValue", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationBanner;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationBanner;", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationBanner;Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getText", "getType", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationBanner;", "getBanner", "getAnalyticsScreenValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationReason {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String analyticsScreenValue;
    private final CancellationBanner banner;
    private final int id;
    private final String text;
    private final String type;

    public CancellationReason(int i, String str, String str2, CancellationBanner cancellationBanner, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = i;
        this.text = str;
        this.type = str2;
        this.banner = cancellationBanner;
        this.analyticsScreenValue = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.text;
        String str2 = this.type;
        CancellationBanner cancellationBanner = this.banner;
        String str3 = this.analyticsScreenValue;
        StringBuilder sb = new StringBuilder("CancellationReason(id=");
        sb.append(i2);
        sb.append(", text=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", banner=");
        sb.append(cancellationBanner);
        sb.append(", analyticsScreenValue=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 86 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        int iHashCode = this.text.hashCode();
        int iHashCode2 = this.type.hashCode();
        CancellationBanner cancellationBanner = this.banner;
        int iHashCode3 = 0;
        int iHashCode4 = cancellationBanner == null ? 0 : cancellationBanner.hashCode();
        String str = this.analyticsScreenValue;
        if (str != null) {
            int i5 = IsEnabledMessageCompanion + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = str.hashCode();
        }
        int i7 = (((((((i4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3;
        int i8 = FlutterError + 87;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 == 0) {
            int i5 = 89 / 0;
        }
        return i4;
    }

    public final CancellationBanner getBanner() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.banner;
        }
        throw null;
    }

    public final String getAnalyticsScreenValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.analyticsScreenValue;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 111;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof CancellationReason)) {
            int i3 = FlutterError + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        CancellationReason cancellationReason = (CancellationReason) other;
        if (this.id != cancellationReason.id || (!Intrinsics.areEqual(this.text, cancellationReason.text))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.type, cancellationReason.type)) {
            int i5 = FlutterError + 73;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.banner, cancellationReason.banner)) {
            if (Intrinsics.areEqual(this.analyticsScreenValue, cancellationReason.analyticsScreenValue)) {
                return true;
            }
            int i7 = FlutterError + 113;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        int i8 = IsEnabledMessageCompanion + 61;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final CancellationReason copy(int id, String text, String type, CancellationBanner banner, String analyticsScreenValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(type, "");
        CancellationReason cancellationReason = new CancellationReason(id, text, type, banner, analyticsScreenValue);
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return cancellationReason;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticsScreenValue;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final CancellationBanner component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.banner;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.text;
            int i4 = 51 / 0;
        } else {
            str = this.text;
        }
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CancellationReason copy$default(CancellationReason cancellationReason, int i, String str, String str2, CancellationBanner cancellationBanner, String str3, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError + 29;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            i = cancellationReason.id;
        }
        int i7 = i;
        if ((i2 & 2) != 0) {
            int i8 = i5 + 29;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = cancellationReason.text;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = cancellationReason.type;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            cancellationBanner = cancellationReason.banner;
        }
        CancellationBanner cancellationBanner2 = cancellationBanner;
        if ((i2 & 16) != 0) {
            str3 = cancellationReason.analyticsScreenValue;
        }
        CancellationReason cancellationReasonCopy = cancellationReason.copy(i7, str4, str5, cancellationBanner2, str3);
        int i10 = FlutterError + 89;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return cancellationReasonCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
