package br.com.xpinc.finance.navigations.model.limits.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;", "Landroid/os/Parcelable;", "", "value", "id", "availabilityDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/limits/model/LimitAnalysis;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getValue", "getId", "getAvailabilityDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LimitAnalysis implements Parcelable {
    public static final Parcelable.Creator<LimitAnalysis> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String availabilityDate;
    private final String id;
    private final String value;

    public LimitAnalysis(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.value = str;
        this.id = str2;
        this.availabilityDate = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.value);
        dest.writeString(this.id);
        dest.writeString(this.availabilityDate);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.value;
        String str2 = this.id;
        String str3 = this.availabilityDate;
        StringBuilder sb = new StringBuilder("LimitAnalysis(value=");
        sb.append(str);
        sb.append(", id=");
        sb.append(str2);
        sb.append(", availabilityDate=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.value.hashCode() * 31) + this.id.hashCode()) * 31) + this.availabilityDate.hashCode();
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAvailabilityDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.availabilityDate;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof LimitAnalysis) {
            LimitAnalysis limitAnalysis = (LimitAnalysis) other;
            return Intrinsics.areEqual(this.value, limitAnalysis.value) && !(Intrinsics.areEqual(this.id, limitAnalysis.id) ^ true) && Intrinsics.areEqual(this.availabilityDate, limitAnalysis.availabilityDate);
        }
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        return i4 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LimitAnalysis> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LimitAnalysis[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 109;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            LimitAnalysis[] limitAnalysisArrFlutterError = FlutterError(i);
            int i5 = ColorUtilsCompanion + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return limitAnalysisArrFlutterError;
        }

        private static LimitAnalysis[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 37;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            LimitAnalysis[] limitAnalysisArr = new LimitAnalysis[i];
            int i6 = i4 + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 20 / 0;
            }
            return limitAnalysisArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LimitAnalysis createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            LimitAnalysis limitAnalysisFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 99;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return limitAnalysisFlutterError;
        }

        private static LimitAnalysis FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            LimitAnalysis limitAnalysis = new LimitAnalysis(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 99;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return limitAnalysis;
        }
    }

    public final LimitAnalysis copy(String value, String id, String availabilityDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(availabilityDate, "");
        LimitAnalysis limitAnalysis = new LimitAnalysis(value, id, availabilityDate);
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return limitAnalysis;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.availabilityDate;
        int i5 = i3 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.id;
            int i4 = 16 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return str;
    }

    public static /* synthetic */ LimitAnalysis copy$default(LimitAnalysis limitAnalysis, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = limitAnalysis.value;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = limitAnalysis.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = limitAnalysis.id;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            str3 = limitAnalysis.availabilityDate;
        }
        LimitAnalysis limitAnalysisCopy = limitAnalysis.copy(str, str2, str3);
        int i6 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 32 / 0;
        }
        return limitAnalysisCopy;
    }

    static {
        int i = ColorUtils + 29;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
