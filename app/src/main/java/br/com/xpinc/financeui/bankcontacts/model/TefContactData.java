package br.com.xpinc.financeui.bankcontacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/model/TefContactData;", "Lbr/com/xpinc/financeui/bankcontacts/model/IContactTransferenceData;", "", "agency", "accountNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/model/TefContactData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getAgency", "getAccountNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TefContactData implements IContactTransferenceData {
    public static final Parcelable.Creator<TefContactData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final String accountNumber;
    private final String agency;

    public TefContactData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.agency = str;
        this.accountNumber = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.agency);
        dest.writeString(this.accountNumber);
        int i4 = IsEnabledMessage + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.agency;
        String str2 = this.accountNumber;
        StringBuilder sb = new StringBuilder("TefContactData(agency=");
        sb.append(str);
        sb.append(", accountNumber=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.agency.hashCode() * 31) + this.accountNumber.hashCode();
        int i4 = FlutterError + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getAgency() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.agency;
            int i4 = 82 / 0;
        } else {
            str = this.agency;
        }
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof TefContactData)) {
            int i3 = IsEnabledMessage + 65;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 69;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        TefContactData tefContactData = (TefContactData) other;
        if (!Intrinsics.areEqual(this.agency, tefContactData.agency)) {
            int i8 = IsEnabledMessage + 7;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountNumber, tefContactData.accountNumber)) {
            int i10 = IsEnabledMessage + 85;
            FlutterError = i10 % 128;
            return i10 % 2 == 0;
        }
        int i11 = FlutterError + 45;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TefContactData> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TefContactData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 3;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            TefContactData[] tefContactDataArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = FlutterError + 79;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return tefContactDataArrColorUtilsCompanion;
            }
            throw null;
        }

        private static TefContactData[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 47;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            TefContactData[] tefContactDataArr = new TefContactData[i];
            int i6 = i4 + 23;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return tefContactDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TefContactData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            throw null;
        }

        private static TefContactData IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            TefContactData tefContactData = new TefContactData(parcel.readString(), parcel.readString());
            int i2 = FlutterError + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return tefContactData;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TefContactData copy(String agency, String accountNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(accountNumber, "");
        TefContactData tefContactData = new TefContactData(agency, accountNumber);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return tefContactData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountNumber;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TefContactData copy$default(TefContactData tefContactData, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = tefContactData.agency;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = tefContactData.accountNumber;
        }
        TefContactData tefContactDataCopy = tefContactData.copy(str, str2);
        int i7 = FlutterError + 83;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return tefContactDataCopy;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 9;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
