package br.com.xpinc.stock.services.cancellation.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b#\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonResponse;", "", "", "id", "", "text", "type", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;", "banner", "analyticsScreenValue", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;Ljava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getText", "getType", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationBannerResponse;", "getBanner", "getAnalyticsScreenValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationReasonResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String analyticsScreenValue;
    private final CancellationBannerResponse banner;
    private final int id;
    private final String text;
    private final String type;

    public CancellationReasonResponse(int i, String str, String str2, CancellationBannerResponse cancellationBannerResponse, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.id = i;
        this.text = str;
        this.type = str2;
        this.banner = cancellationBannerResponse;
        this.analyticsScreenValue = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.text;
        String str2 = this.type;
        CancellationBannerResponse cancellationBannerResponse = this.banner;
        String str3 = this.analyticsScreenValue;
        StringBuilder sb = new StringBuilder("CancellationReasonResponse(id=");
        sb.append(i2);
        sb.append(", text=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", banner=");
        sb.append(cancellationBannerResponse);
        sb.append(", analyticsScreenValue=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        int iHashCode2 = this.text.hashCode();
        int iHashCode3 = this.type.hashCode();
        CancellationBannerResponse cancellationBannerResponse = this.banner;
        int iHashCode4 = 0;
        if (cancellationBannerResponse == null) {
            iHashCode = 0;
        } else {
            iHashCode = cancellationBannerResponse.hashCode();
            int i5 = IsEnabledMessage + 73;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 / 3;
            }
        }
        String str = this.analyticsScreenValue;
        if (str != null) {
            int i7 = FlutterError + 91;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = str.hashCode();
        }
        return (((((((i4 * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 81;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CancellationBannerResponse getBanner() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        CancellationBannerResponse cancellationBannerResponse = this.banner;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return cancellationBannerResponse;
        }
        throw null;
    }

    public final String getAnalyticsScreenValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.analyticsScreenValue;
        int i4 = i3 + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 91 / 0;
            }
            return true;
        }
        if (!(other instanceof CancellationReasonResponse)) {
            return false;
        }
        CancellationReasonResponse cancellationReasonResponse = (CancellationReasonResponse) other;
        if (this.id == cancellationReasonResponse.id) {
            return !(Intrinsics.areEqual(this.text, cancellationReasonResponse.text) ^ true) && Intrinsics.areEqual(this.type, cancellationReasonResponse.type) && Intrinsics.areEqual(this.banner, cancellationReasonResponse.banner) && Intrinsics.areEqual(this.analyticsScreenValue, cancellationReasonResponse.analyticsScreenValue);
        }
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final CancellationReasonResponse copy(int id, String text, String type, CancellationBannerResponse banner, String analyticsScreenValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(type, "");
        CancellationReasonResponse cancellationReasonResponse = new CancellationReasonResponse(id, text, type, banner, analyticsScreenValue);
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return cancellationReasonResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.analyticsScreenValue;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final CancellationBannerResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        CancellationBannerResponse cancellationBannerResponse = this.banner;
        int i4 = i2 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return cancellationBannerResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.id;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ CancellationReasonResponse copy$default(CancellationReasonResponse cancellationReasonResponse, int i, String str, String str2, CancellationBannerResponse cancellationBannerResponse, String str3, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 65;
        int i5 = i4 % 128;
        FlutterError = i5;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            i = cancellationReasonResponse.id;
        }
        int i6 = i;
        if ((i2 & 2) != 0) {
            int i7 = i5 + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str = cancellationReasonResponse.text;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = cancellationReasonResponse.type;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            int i9 = i5 + 3;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                CancellationBannerResponse cancellationBannerResponse2 = cancellationReasonResponse.banner;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            cancellationBannerResponse = cancellationReasonResponse.banner;
        }
        CancellationBannerResponse cancellationBannerResponse3 = cancellationBannerResponse;
        if ((i2 & 16) != 0) {
            str3 = cancellationReasonResponse.analyticsScreenValue;
        }
        return cancellationReasonResponse.copy(i6, str4, str5, cancellationBannerResponse3, str3);
    }
}
