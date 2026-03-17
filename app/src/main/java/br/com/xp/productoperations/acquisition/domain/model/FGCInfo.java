package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;", "Landroid/os/Parcelable;", "", DynamicLink.Builder.KEY_LINK, "", "issuerAmount", "fgcLimit", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xp/productoperations/acquisition/domain/model/FGCInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getLink", "Ljava/lang/Double;", "getIssuerAmount", "getFgcLimit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FGCInfo implements Parcelable {
    public static final Parcelable.Creator<FGCInfo> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final Double fgcLimit;
    private final Double issuerAmount;
    private final String link;

    public FGCInfo(String str, Double d, Double d2) {
        this.link = str;
        this.issuerAmount = d;
        this.fgcLimit = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.link);
        Double d = this.issuerAmount;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
            int i4 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Double d2 = this.fgcLimit;
        if (d2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeDouble(d2.doubleValue());
        int i6 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.link;
        Double d = this.issuerAmount;
        Double d2 = this.fgcLimit;
        StringBuilder sb = new StringBuilder("FGCInfo(link=");
        sb.append(str);
        sb.append(", issuerAmount=");
        sb.append(d);
        sb.append(", fgcLimit=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.link;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        Double d = this.issuerAmount;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i2 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Double d2 = this.fgcLimit;
        if (d2 != null) {
            iHashCode2 = d2.hashCode();
            int i4 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.link;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public final Double getIssuerAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.issuerAmount;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getFgcLimit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.fgcLimit;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FGCInfo)) {
            int i4 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        FGCInfo fGCInfo = (FGCInfo) other;
        if (Intrinsics.areEqual(this.link, fGCInfo.link)) {
            return Intrinsics.areEqual((Object) this.issuerAmount, (Object) fGCInfo.issuerAmount) && Intrinsics.areEqual((Object) this.fgcLimit, (Object) fGCInfo.fgcLimit);
        }
        int i5 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FGCInfo> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FGCInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 15;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static FGCInfo[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 17;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            FGCInfo[] fGCInfoArr = new FGCInfo[i];
            int i6 = i3 + 1;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return fGCInfoArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FGCInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FGCInfo fGCInfoIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = FlutterError + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return fGCInfoIsEnabledMessage;
            }
            throw null;
        }

        private static FGCInfo IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Double dValueOf = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readInt();
                dValueOf.hashCode();
                throw null;
            }
            String string = parcel.readString();
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() != 0) {
                dValueOf = Double.valueOf(parcel.readDouble());
                int i4 = FlutterError + 29;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            return new FGCInfo(string, dValueOf2, dValueOf);
        }
    }

    public final FGCInfo copy(String link, Double issuerAmount, Double fgcLimit) {
        int i = 2 % 2;
        FGCInfo fGCInfo = new FGCInfo(link, issuerAmount, fgcLimit);
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return fGCInfo;
        }
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fgcLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.issuerAmount;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.link;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ FGCInfo copy$default(FGCInfo fGCInfo, String str, Double d, Double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = fGCInfo.link;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            d = fGCInfo.issuerAmount;
        }
        if ((i & 4) != 0) {
            d2 = fGCInfo.fgcLimit;
        }
        return fGCInfo.copy(str, d, d2);
    }

    static {
        int i = IsEnabledMessageCompanion + 3;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
