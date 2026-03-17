package br.com.xp.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xp/base/BankData;", "Landroid/os/Parcelable;", "", "bankCode", "", "name", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xp/base/BankData;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getBankCode", "Ljava/lang/String;", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankData implements Parcelable {
    public static final Parcelable.Creator<BankData> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int bankCode;
    private final String name;

    public BankData(@Json(name = "codigoBanco") int i, @Json(name = "nomeBanco") String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.bankCode = i;
        this.name = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeInt(this.bankCode);
            dest.writeString(this.name);
            obj.hashCode();
            throw null;
        }
        dest.writeInt(this.bankCode);
        dest.writeString(this.name);
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.bankCode;
        String str = this.name;
        StringBuilder sb = new StringBuilder("BankData(bankCode=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.bankCode * 31) + this.name.hashCode();
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bankCode;
        int i6 = i2 + 25;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankData)) {
            return false;
        }
        BankData bankData = (BankData) other;
        if (this.bankCode == bankData.bankCode) {
            return Intrinsics.areEqual(this.name, bankData.name);
        }
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BankData> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BankData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            BankData[] bankDataArrNewArray = newArray(i);
            if (i4 != 0) {
                int i5 = 56 / 0;
            }
            return bankDataArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 121;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            BankData[] bankDataArr = new BankData[i];
            int i6 = i3 + 71;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return bankDataArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BankData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return createFromParcel(parcel);
            }
            createFromParcel(parcel);
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BankData bankData = new BankData(parcel.readInt(), parcel.readString());
            int i2 = FlutterError + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return bankData;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return 0;
    }

    public final BankData copy(@Json(name = "codigoBanco") int bankCode, @Json(name = "nomeBanco") String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        BankData bankData = new BankData(bankCode, name);
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bankData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.bankCode;
        int i6 = i3 + 43;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BankData copy$default(BankData bankData, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 37;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i5 + 79;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = bankData.bankCode;
        }
        if ((i2 & 2) != 0) {
            int i9 = i5 + 9;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str = bankData.name;
            if (i10 != 0) {
                int i11 = 87 / 0;
            }
        }
        return bankData.copy(i, str);
    }

    static {
        int i = IsEnabledMessage + 121;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
