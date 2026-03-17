package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "Landroid/os/Parcelable;", "", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RedemptionInformative implements Parcelable {
    public static final Parcelable.Creator<RedemptionInformative> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String title;

    public RedemptionInformative(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.description);
        int i4 = ColorUtils + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("RedemptionInformative(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.description.hashCode();
        int i4 = ColorUtilsCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 34 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RedemptionInformative)) {
            int i4 = ColorUtils + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        RedemptionInformative redemptionInformative = (RedemptionInformative) other;
        if (!Intrinsics.areEqual(this.title, redemptionInformative.title)) {
            int i6 = ColorUtils + 5;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, redemptionInformative.description)) {
            return true;
        }
        int i8 = ColorUtils + 125;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RedemptionInformative> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RedemptionInformative[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            RedemptionInformative[] redemptionInformativeArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return redemptionInformativeArrIsEnabledMessage;
        }

        private static RedemptionInformative[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 75;
            IsEnabledMessageCompanion = i3 % 128;
            RedemptionInformative[] redemptionInformativeArr = new RedemptionInformative[i];
            if (i3 % 2 != 0) {
                return redemptionInformativeArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RedemptionInformative createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static RedemptionInformative IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            RedemptionInformative redemptionInformative = new RedemptionInformative(parcel.readString(), parcel.readString());
            int i2 = FlutterError + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return redemptionInformative;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 90 / 0;
        }
        return 0;
    }

    public final RedemptionInformative copy(String title, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        RedemptionInformative redemptionInformative = new RedemptionInformative(title, description);
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return redemptionInformative;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public static /* synthetic */ RedemptionInformative copy$default(RedemptionInformative redemptionInformative, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = redemptionInformative.title;
            int i5 = i3 + 97;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = redemptionInformative.description;
        }
        return redemptionInformative.copy(str, str2);
    }

    static {
        int i = IsEnabledMessage + 63;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
