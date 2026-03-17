package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;", "Landroid/os/Parcelable;", "", "title", TtmlNode.ATTR_TTS_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/ContractStatusBadge;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContractStatusBadge implements Parcelable {
    public static final Parcelable.Creator<ContractStatusBadge> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String color;
    private final String title;

    public ContractStatusBadge(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.color = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.color);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.color;
        StringBuilder sb = new StringBuilder("ContractStatusBadge(title=");
        sb.append(str);
        sb.append(", color=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.color.hashCode();
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.color;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ContractStatusBadge)) {
            return false;
        }
        ContractStatusBadge contractStatusBadge = (ContractStatusBadge) other;
        if (!Intrinsics.areEqual(this.title, contractStatusBadge.title)) {
            int i4 = IsEnabledMessage + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.color, contractStatusBadge.color)) {
            return true;
        }
        int i6 = IsEnabledMessage + 93;
        int i7 = i6 % 128;
        ColorUtils = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 1;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 59 / 0;
        }
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ContractStatusBadge> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ContractStatusBadge[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            ContractStatusBadge[] contractStatusBadgeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtils + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return contractStatusBadgeArrIsEnabledMessageCompanion;
        }

        private static ContractStatusBadge[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            ContractStatusBadge[] contractStatusBadgeArr = new ContractStatusBadge[i];
            int i6 = i3 + 93;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return contractStatusBadgeArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ContractStatusBadge createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtils(parcel);
                throw null;
            }
            ContractStatusBadge contractStatusBadgeColorUtils = ColorUtils(parcel);
            int i3 = IsEnabledMessageCompanion + 41;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return contractStatusBadgeColorUtils;
        }

        private static ContractStatusBadge ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ContractStatusBadge contractStatusBadge = new ContractStatusBadge(parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return contractStatusBadge;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return 0;
    }

    public final ContractStatusBadge copy(String title, String color) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(color, "");
        ContractStatusBadge contractStatusBadge = new ContractStatusBadge(title, color);
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return contractStatusBadge;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.color;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ContractStatusBadge copy$default(ContractStatusBadge contractStatusBadge, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = contractStatusBadge.title;
        }
        if ((i & 2) != 0) {
            str2 = contractStatusBadge.color;
        }
        ContractStatusBadge contractStatusBadgeCopy = contractStatusBadge.copy(str, str2);
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contractStatusBadgeCopy;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
