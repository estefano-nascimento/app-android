package br.com.xpinc.finance.transference.scheduled_list.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000eJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "", "withdrawalCode", "", "amount", "bankName", "bankInfo", "requestDate", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getWithdrawalCode", "Ljava/lang/String;", "getAmount", "getBankName", "getBankInfo", "getRequestDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Withdrawal extends WithdrawalListable {
    public static final Parcelable.Creator<Withdrawal> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String amount;
    private final String bankInfo;
    private final String bankName;
    private final String requestDate;
    private final long withdrawalCode;

    public Withdrawal(long j, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.withdrawalCode = j;
        this.amount = str;
        this.bankName = str2;
        this.bankInfo = str3;
        this.requestDate = str4;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeLong(this.withdrawalCode);
        dest.writeString(this.amount);
        dest.writeString(this.bankName);
        dest.writeString(this.bankInfo);
        dest.writeString(this.requestDate);
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.withdrawalCode;
        String str = this.amount;
        String str2 = this.bankName;
        String str3 = this.bankInfo;
        String str4 = this.requestDate;
        StringBuilder sb = new StringBuilder("Withdrawal(withdrawalCode=");
        sb.append(j);
        sb.append(", amount=");
        sb.append(str);
        sb.append(", bankName=");
        sb.append(str2);
        sb.append(", bankInfo=");
        sb.append(str3);
        sb.append(", requestDate=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) * 31) + this.amount.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.bankInfo.hashCode()) * 31) + this.requestDate.hashCode();
        int i4 = FlutterError + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        throw null;
    }

    public final long getWithdrawalCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.withdrawalCode;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.requestDate;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        int i4 = i3 % 128;
        FlutterError = i4;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 35;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof Withdrawal)) {
            int i6 = i2 + 71;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        Withdrawal withdrawal = (Withdrawal) other;
        if (this.withdrawalCode != withdrawal.withdrawalCode || (!Intrinsics.areEqual(this.amount, withdrawal.amount)) || !Intrinsics.areEqual(this.bankName, withdrawal.bankName)) {
            return false;
        }
        if (Intrinsics.areEqual(this.bankInfo, withdrawal.bankInfo)) {
            return Intrinsics.areEqual(this.requestDate, withdrawal.requestDate);
        }
        int i8 = FlutterError + 125;
        ColorUtils = i8 % 128;
        return i8 % 2 != 0;
    }

    @Override // br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalListable, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Withdrawal copy(long withdrawalCode, String amount, String bankName, String bankInfo, String requestDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(bankInfo, "");
        Intrinsics.checkNotNullParameter(requestDate, "");
        Withdrawal withdrawal = new Withdrawal(withdrawalCode, amount, bankName, bankInfo, requestDate);
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 36 / 0;
        }
        return withdrawal;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requestDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Withdrawal> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Withdrawal[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Withdrawal[] withdrawalArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return withdrawalArrColorUtilsCompanion;
            }
            throw null;
        }

        private static Withdrawal[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 9;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            Withdrawal[] withdrawalArr = new Withdrawal[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return withdrawalArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Withdrawal createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Withdrawal withdrawalIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return withdrawalIsEnabledMessage;
            }
            throw null;
        }

        private static Withdrawal IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Withdrawal withdrawal = new Withdrawal(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return withdrawal;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankInfo;
        int i4 = i2 + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.withdrawalCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Withdrawal copy$default(Withdrawal withdrawal, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        String str5;
        String str6;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        long j2 = (i4 % 2 == 0 && (i & 1) != 0) ? withdrawal.withdrawalCode : j;
        if ((i & 2) != 0) {
            int i5 = i3 + 81;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str5 = withdrawal.amount;
        } else {
            str5 = str;
        }
        String str7 = (i & 4) != 0 ? withdrawal.bankName : str2;
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 109;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                str6 = withdrawal.bankInfo;
                int i8 = 53 / 0;
            } else {
                str6 = withdrawal.bankInfo;
            }
        } else {
            str6 = str3;
        }
        Withdrawal withdrawalCopy = withdrawal.copy(j2, str5, str7, str6, (i & 16) != 0 ? withdrawal.requestDate : str4);
        int i9 = ColorUtils + 31;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return withdrawalCopy;
    }

    static {
        int i = IsEnabledMessage + 53;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
