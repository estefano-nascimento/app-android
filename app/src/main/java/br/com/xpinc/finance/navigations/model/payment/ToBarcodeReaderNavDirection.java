package br.com.xpinc.finance.navigations.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToBarcodeReaderNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "", "intentByUser", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "paymentFlowType", "<init>", "(ZLbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)V", "component1", "()Z", "component2", "()Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "copy", "(ZLbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)Lbr/com/xpinc/finance/navigations/model/payment/ToBarcodeReaderNavDirection;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Z", "getIntentByUser", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "getPaymentFlowType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToBarcodeReaderNavDirection implements NavDirection, Parcelable {
    public static final Parcelable.Creator<ToBarcodeReaderNavDirection> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean intentByUser;
    private final PaymentFlowType paymentFlowType;

    public ToBarcodeReaderNavDirection(boolean z, PaymentFlowType paymentFlowType) {
        Intrinsics.checkNotNullParameter(paymentFlowType, "");
        this.intentByUser = z;
        this.paymentFlowType = paymentFlowType;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeInt(this.intentByUser ? 1 : 0);
            dest.writeString(this.paymentFlowType.name());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeInt(this.intentByUser ? 1 : 0);
        dest.writeString(this.paymentFlowType.name());
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 79 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.intentByUser;
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        StringBuilder sb = new StringBuilder("ToBarcodeReaderNavDirection(intentByUser=");
        sb.append(z);
        sb.append(", paymentFlowType=");
        sb.append(paymentFlowType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (UByte$$ExternalSyntheticBackport0.m(this.intentByUser) * 31) + this.paymentFlowType.hashCode();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return iM;
    }

    public final PaymentFlowType getPaymentFlowType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return paymentFlowType;
    }

    public final boolean getIntentByUser() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.intentByUser;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ToBarcodeReaderNavDirection)) {
            int i4 = ColorUtils + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ToBarcodeReaderNavDirection toBarcodeReaderNavDirection = (ToBarcodeReaderNavDirection) other;
        if (this.intentByUser != toBarcodeReaderNavDirection.intentByUser) {
            int i6 = ColorUtils + 85;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.paymentFlowType == toBarcodeReaderNavDirection.paymentFlowType) {
            int i8 = ColorUtils + 105;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        int i10 = ColorUtils + 103;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ToBarcodeReaderNavDirection> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ToBarcodeReaderNavDirection[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            ToBarcodeReaderNavDirection[] toBarcodeReaderNavDirectionArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 22 / 0;
            }
            int i6 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return toBarcodeReaderNavDirectionArrIsEnabledMessageCompanion;
        }

        private static ToBarcodeReaderNavDirection[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i3 % 128;
            ToBarcodeReaderNavDirection[] toBarcodeReaderNavDirectionArr = new ToBarcodeReaderNavDirection[i];
            if (i3 % 2 != 0) {
                int i4 = 91 / 0;
            }
            return toBarcodeReaderNavDirectionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ToBarcodeReaderNavDirection createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ToBarcodeReaderNavDirection toBarcodeReaderNavDirectionColorUtils = ColorUtils(parcel);
            if (i3 == 0) {
                int i4 = 22 / 0;
            }
            int i5 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return toBarcodeReaderNavDirectionColorUtils;
        }

        private static ToBarcodeReaderNavDirection ColorUtils(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readInt();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (parcel.readInt() != 0) {
                int i4 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            return new ToBarcodeReaderNavDirection(z, PaymentFlowType.valueOf(parcel.readString()));
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return 0;
    }

    public final ToBarcodeReaderNavDirection copy(boolean intentByUser, PaymentFlowType paymentFlowType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(paymentFlowType, "");
        ToBarcodeReaderNavDirection toBarcodeReaderNavDirection = new ToBarcodeReaderNavDirection(intentByUser, paymentFlowType);
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toBarcodeReaderNavDirection;
    }

    public final PaymentFlowType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        int i4 = i2 + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return paymentFlowType;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.intentByUser;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ ToBarcodeReaderNavDirection copy$default(ToBarcodeReaderNavDirection toBarcodeReaderNavDirection, boolean z, PaymentFlowType paymentFlowType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 23;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            z = toBarcodeReaderNavDirection.intentByUser;
            int i8 = i4 + 23;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 2) != 0) {
            int i10 = IsEnabledMessageCompanion + 47;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                paymentFlowType = toBarcodeReaderNavDirection.paymentFlowType;
                int i11 = 69 / 0;
            } else {
                paymentFlowType = toBarcodeReaderNavDirection.paymentFlowType;
            }
        }
        return toBarcodeReaderNavDirection.copy(z, paymentFlowType);
    }

    static {
        int i = IsEnabledMessage + 63;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
