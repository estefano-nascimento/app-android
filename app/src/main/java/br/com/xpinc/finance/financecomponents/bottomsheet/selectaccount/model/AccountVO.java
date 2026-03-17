package br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/AccountVO;", "Landroid/os/Parcelable;", "", "iconRes", "", "name", "balance", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/AccountVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getIconRes", "Ljava/lang/String;", "getName", "getBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AccountVO implements Parcelable {
    public static final Parcelable.Creator<AccountVO> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String balance;
    private final int iconRes;
    private final String name;

    public AccountVO(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.iconRes = i;
        this.name = str;
        this.balance = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.iconRes);
        dest.writeString(this.name);
        dest.writeString(this.balance);
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.iconRes;
        String str = this.name;
        String str2 = this.balance;
        StringBuilder sb = new StringBuilder("AccountVO(iconRes=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", balance=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.iconRes;
        return i3 != 0 ? (((i4 >> 93) - this.name.hashCode()) * 103) / this.balance.hashCode() : (((i4 * 31) + this.name.hashCode()) * 31) + this.balance.hashCode();
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return str;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.iconRes;
        int i6 = i3 + 59;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountVO)) {
            int i2 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AccountVO accountVO = (AccountVO) other;
        if (this.iconRes != accountVO.iconRes) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, accountVO.name)) {
            int i4 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.balance, accountVO.balance)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i6 % 128;
        return i6 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AccountVO> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AccountVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            AccountVO[] accountVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = FlutterError + 23;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 79 / 0;
            }
            return accountVOArrColorUtilsCompanion;
        }

        private static AccountVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 89;
            FlutterError = i3 % 128;
            AccountVO[] accountVOArr = new AccountVO[i];
            if (i3 % 2 == 0) {
                return accountVOArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AccountVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                FlutterError(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AccountVO accountVOFlutterError = FlutterError(parcel);
            int i3 = ColorUtils + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return accountVOFlutterError;
        }

        private static AccountVO FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            AccountVO accountVO = new AccountVO(parcel.readInt(), parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return accountVO;
        }
    }

    public final AccountVO copy(int iconRes, String name, String balance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(balance, "");
        AccountVO accountVO = new AccountVO(iconRes, name, balance);
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return accountVO;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.iconRes;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ AccountVO copy$default(AccountVO accountVO, int i, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = accountVO.iconRes;
                obj2.hashCode();
                throw null;
            }
            i = accountVO.iconRes;
        }
        if ((i2 & 2) != 0) {
            int i6 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = accountVO.name;
                throw null;
            }
            str = accountVO.name;
        }
        if ((i2 & 4) != 0) {
            str2 = accountVO.balance;
        }
        return accountVO.copy(i, str, str2);
    }

    static {
        int i = FlutterError + 67;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 81 / 0;
        }
    }
}
