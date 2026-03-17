package br.com.xpinc.stock.commons.remoteConfig.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u0011J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "Landroid/os/Parcelable;", "", "enabled", "fixedIncomeEnabled", "", "sharingTextPrefix", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;", "socialMedia", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;", "analytics", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;)V", "component1", "()Ljava/lang/Boolean;", "component2", "component3", "()Ljava/lang/String;", "component4", "()Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;", "component5", "()Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;)Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Boolean;", "getEnabled", "getFixedIncomeEnabled", "Ljava/lang/String;", "getSharingTextPrefix", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;", "getSocialMedia", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingAnalytics;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharingData implements Parcelable {
    public static final Parcelable.Creator<SharingData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final SharingAnalytics analytics;
    private final Boolean enabled;
    private final Boolean fixedIncomeEnabled;
    private final String sharingTextPrefix;
    private final SharingSocialMedia socialMedia;

    public SharingData(Boolean bool, Boolean bool2, String str, SharingSocialMedia sharingSocialMedia, SharingAnalytics sharingAnalytics) {
        this.enabled = bool;
        this.fixedIncomeEnabled = bool2;
        this.sharingTextPrefix = str;
        this.socialMedia = sharingSocialMedia;
        this.analytics = sharingAnalytics;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharingData(Boolean bool, Boolean bool2, String str, SharingSocialMedia sharingSocialMedia, SharingAnalytics sharingAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool3;
        Boolean bool4;
        SharingSocialMedia sharingSocialMedia2;
        SharingAnalytics sharingAnalytics2;
        Boolean bool5 = Boolean.FALSE;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            bool3 = bool5;
        } else {
            bool3 = bool;
        }
        if ((i & 2) != 0) {
            int i4 = 2 % 2;
            bool4 = bool5;
        } else {
            bool4 = bool2;
        }
        String str2 = (i & 4) != 0 ? null : str;
        if ((i & 8) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 115;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = i5 + 115;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            sharingSocialMedia2 = null;
        } else {
            sharingSocialMedia2 = sharingSocialMedia;
        }
        if ((i & 16) != 0) {
            int i10 = 2 % 2;
            sharingAnalytics2 = null;
        } else {
            sharingAnalytics2 = sharingAnalytics;
        }
        this(bool3, bool4, str2, sharingSocialMedia2, sharingAnalytics2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        Boolean bool = this.enabled;
        if (bool == null) {
            int i2 = IsEnabledMessage + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.fixedIncomeEnabled;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        dest.writeString(this.sharingTextPrefix);
        SharingSocialMedia sharingSocialMedia = this.socialMedia;
        if (sharingSocialMedia == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            sharingSocialMedia.writeToParcel(dest, flags);
        }
        SharingAnalytics sharingAnalytics = this.analytics;
        if (sharingAnalytics == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        sharingAnalytics.writeToParcel(dest, flags);
        int i5 = IsEnabledMessage + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Boolean bool = this.enabled;
        Boolean bool2 = this.fixedIncomeEnabled;
        String str = this.sharingTextPrefix;
        SharingSocialMedia sharingSocialMedia = this.socialMedia;
        SharingAnalytics sharingAnalytics = this.analytics;
        StringBuilder sb = new StringBuilder("SharingData(enabled=");
        sb.append(bool);
        sb.append(", fixedIncomeEnabled=");
        sb.append(bool2);
        sb.append(", sharingTextPrefix=");
        sb.append(str);
        sb.append(", socialMedia=");
        sb.append(sharingSocialMedia);
        sb.append(", analytics=");
        sb.append(sharingAnalytics);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        Boolean bool = this.enabled;
        int iHashCode3 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.fixedIncomeEnabled;
        int iHashCode4 = 1;
        if (bool2 == null) {
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = bool2.hashCode();
        }
        String str = this.sharingTextPrefix;
        if (str == null) {
            int i3 = FlutterError + 25;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                iHashCode4 = 0;
            }
        } else {
            iHashCode4 = str.hashCode();
            int i4 = FlutterError + 43;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        SharingSocialMedia sharingSocialMedia = this.socialMedia;
        if (sharingSocialMedia == null) {
            int i6 = FlutterError + 21;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = sharingSocialMedia.hashCode();
        }
        SharingAnalytics sharingAnalytics = this.analytics;
        return (((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode2) * 31) + (sharingAnalytics != null ? sharingAnalytics.hashCode() : 0);
    }

    public final SharingSocialMedia getSocialMedia() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SharingSocialMedia sharingSocialMedia = this.socialMedia;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return sharingSocialMedia;
    }

    public final String getSharingTextPrefix() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.sharingTextPrefix;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getFixedIncomeEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fixedIncomeEnabled;
        }
        throw null;
    }

    public final Boolean getEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.enabled;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final SharingAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SharingAnalytics sharingAnalytics = this.analytics;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return sharingAnalytics;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharingData)) {
            return false;
        }
        SharingData sharingData = (SharingData) other;
        if ((!Intrinsics.areEqual(this.enabled, sharingData.enabled)) || !Intrinsics.areEqual(this.fixedIncomeEnabled, sharingData.fixedIncomeEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sharingTextPrefix, sharingData.sharingTextPrefix)) {
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.socialMedia, sharingData.socialMedia)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.analytics, sharingData.analytics))) {
            return true;
        }
        int i4 = FlutterError + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 74 / 0;
        }
        return 0;
    }

    public final SharingData copy(Boolean enabled, Boolean fixedIncomeEnabled, String sharingTextPrefix, SharingSocialMedia socialMedia, SharingAnalytics analytics) {
        int i = 2 % 2;
        SharingData sharingData = new SharingData(enabled, fixedIncomeEnabled, sharingTextPrefix, socialMedia, analytics);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return sharingData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SharingAnalytics component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        SharingAnalytics sharingAnalytics = this.analytics;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return sharingAnalytics;
    }

    public final SharingSocialMedia component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SharingSocialMedia sharingSocialMedia = this.socialMedia;
        int i5 = i2 + 71;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return sharingSocialMedia;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharingData> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 109;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static SharingData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 103;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            SharingData[] sharingDataArr = new SharingData[i];
            int i6 = i4 + 23;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 88 / 0;
            }
            return sharingDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SharingData sharingDataFlutterError = FlutterError(parcel);
            int i4 = FlutterError + 93;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return sharingDataFlutterError;
        }

        private static SharingData FlutterError(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SharingAnalytics sharingAnalyticsCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    int i2 = ColorUtilsCompanion + 121;
                    FlutterError = i2 % 128;
                    int i3 = i2 % 2;
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                int i4 = FlutterError + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            SharingSocialMedia sharingSocialMediaCreateFromParcel = parcel.readInt() == 0 ? null : SharingSocialMedia.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i6 = FlutterError + 111;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else {
                sharingAnalyticsCreateFromParcel = SharingAnalytics.CREATOR.createFromParcel(parcel);
            }
            return new SharingData(boolValueOf, boolValueOf2, string, sharingSocialMediaCreateFromParcel, sharingAnalyticsCreateFromParcel);
        }
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.sharingTextPrefix;
            int i4 = 2 / 0;
        } else {
            str = this.sharingTextPrefix;
        }
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fixedIncomeEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.enabled;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public static /* synthetic */ SharingData copy$default(SharingData sharingData, Boolean bool, Boolean bool2, String str, SharingSocialMedia sharingSocialMedia, SharingAnalytics sharingAnalytics, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 59;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 85;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                Boolean bool3 = sharingData.enabled;
                throw null;
            }
            bool = sharingData.enabled;
            int i7 = i4 + 21;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        Boolean bool4 = bool;
        if ((i & 2) != 0) {
            int i9 = i4 + 81;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                Boolean bool5 = sharingData.fixedIncomeEnabled;
                throw null;
            }
            bool2 = sharingData.fixedIncomeEnabled;
        }
        Boolean bool6 = bool2;
        if ((i & 4) != 0) {
            str = sharingData.sharingTextPrefix;
            int i10 = i4 + 11;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            int i12 = i4 + 29;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            sharingSocialMedia = sharingData.socialMedia;
        }
        SharingSocialMedia sharingSocialMedia2 = sharingSocialMedia;
        if ((i & 16) != 0) {
            sharingAnalytics = sharingData.analytics;
        }
        return sharingData.copy(bool4, bool6, str2, sharingSocialMedia2, sharingAnalytics);
    }

    public SharingData() {
        this(null, null, null, null, null, 31, null);
    }

    static {
        int i = ColorUtils + 107;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
