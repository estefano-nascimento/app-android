package br.com.xpinc.stock.commons.remoteConfig.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;", "Landroid/os/Parcelable;", "", "source", "medium", "campaign", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSource", "getMedium", "getCampaign"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharingAnalytics implements Parcelable {
    public static final Parcelable.Creator<SharingAnalytics> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String campaign;
    private final String medium;
    private final String source;

    public SharingAnalytics(String str, String str2, String str3) {
        this.source = str;
        this.medium = str2;
        this.campaign = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharingAnalytics(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.source);
            dest.writeString(this.medium);
            dest.writeString(this.campaign);
            int i4 = 14 / 0;
        } else {
            dest.writeString(this.source);
            dest.writeString(this.medium);
            dest.writeString(this.campaign);
        }
        int i5 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.source;
        String str2 = this.medium;
        String str3 = this.campaign;
        StringBuilder sb = new StringBuilder("SharingAnalytics(source=");
        sb.append(str);
        sb.append(", medium=");
        sb.append(str2);
        sb.append(", campaign=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v11 java.lang.String) = (r1v4 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v5 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.IsEnabledMessageCompanion
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            java.lang.String r1 = r6.source
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r6.source
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r6.medium
            if (r4 != 0) goto L2e
            int r4 = br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.IsEnabledMessageCompanion
            int r4 = r4 + 113
            int r5 = r4 % 128
            br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            goto L32
        L2e:
            int r2 = r4.hashCode()
        L32:
            java.lang.String r4 = r6.campaign
            if (r4 == 0) goto L43
            int r3 = r4.hashCode()
            int r4 = br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.IsEnabledMessageCompanion
            int r4 = r4 + 117
            int r5 = r4 % 128
            br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.ColorUtilsCompanion = r5
            int r4 = r4 % r0
        L43:
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.remoteConfig.model.SharingAnalytics.hashCode():int");
    }

    public final String getSource() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.source;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getMedium() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.medium;
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCampaign() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.campaign;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SharingAnalytics)) {
            return false;
        }
        SharingAnalytics sharingAnalytics = (SharingAnalytics) other;
        if (!Intrinsics.areEqual(this.source, sharingAnalytics.source)) {
            int i7 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.medium, sharingAnalytics.medium)) {
            return Intrinsics.areEqual(this.campaign, sharingAnalytics.campaign);
        }
        int i9 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        return 1 ^ (i2 % 2 != 0 ? 0 : 1);
    }

    public final SharingAnalytics copy(String source, String medium, String campaign) {
        int i = 2 % 2;
        SharingAnalytics sharingAnalytics = new SharingAnalytics(source, medium, campaign);
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sharingAnalytics;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharingAnalytics> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingAnalytics[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 45;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            SharingAnalytics[] sharingAnalyticsArrFlutterError = FlutterError(i);
            int i5 = FlutterError + 7;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return sharingAnalyticsArrFlutterError;
            }
            throw null;
        }

        private static SharingAnalytics[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 49;
            int i4 = i3 % 128;
            FlutterError = i4;
            Object obj = null;
            SharingAnalytics[] sharingAnalyticsArr = new SharingAnalytics[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 119;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return sharingAnalyticsArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingAnalytics createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SharingAnalytics sharingAnalyticsColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return sharingAnalyticsColorUtils;
        }

        private static SharingAnalytics ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SharingAnalytics sharingAnalytics = new SharingAnalytics(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = FlutterError + 121;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return sharingAnalytics;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.campaign;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.medium;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.source;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SharingAnalytics copy$default(SharingAnalytics sharingAnalytics, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = sharingAnalytics.source;
                int i4 = 22 / 0;
            } else {
                str = sharingAnalytics.source;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = sharingAnalytics.medium;
                throw null;
            }
            str2 = sharingAnalytics.medium;
        }
        if ((i & 4) != 0) {
            str3 = sharingAnalytics.campaign;
            int i6 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return sharingAnalytics.copy(str, str2, str3);
    }

    public SharingAnalytics() {
        this(null, null, null, 7, null);
    }

    static {
        int i = ColorUtils + 51;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
