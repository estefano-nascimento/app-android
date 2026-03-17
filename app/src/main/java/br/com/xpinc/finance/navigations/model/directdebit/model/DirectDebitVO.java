package br.com.xpinc.finance.navigations.model.directdebit.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;", "Landroid/os/Parcelable;", "", "id", "agreementName", "agreementCode", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;", "status", "", "illustrationRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;", "component5", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;I)Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "getAgreementName", "getAgreementCode", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitStatus;", "getStatus", "I", "getIllustrationRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DirectDebitVO implements Parcelable {
    public static final Parcelable.Creator<DirectDebitVO> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String agreementCode;
    private final String agreementName;
    private final String id;
    private final int illustrationRes;
    private final DirectDebitStatus status;

    public DirectDebitVO(String str, String str2, String str3, DirectDebitStatus directDebitStatus, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(directDebitStatus, "");
        this.id = str;
        this.agreementName = str2;
        this.agreementCode = str3;
        this.status = directDebitStatus;
        this.illustrationRes = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DirectDebitVO(String str, String str2, String str3, DirectDebitStatus directDebitStatus, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        if ((i2 & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            str4 = "";
        } else {
            str4 = str;
        }
        this(str4, str2, str3, directDebitStatus, i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.agreementName);
        dest.writeString(this.agreementCode);
        this.status.writeToParcel(dest, flags);
        dest.writeInt(this.illustrationRes);
        int i4 = ColorUtils + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.agreementName;
        String str3 = this.agreementCode;
        DirectDebitStatus directDebitStatus = this.status;
        int i2 = this.illustrationRes;
        StringBuilder sb = new StringBuilder("DirectDebitVO(id=");
        sb.append(str);
        sb.append(", agreementName=");
        sb.append(str2);
        sb.append(", agreementCode=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(directDebitStatus);
        sb.append(", illustrationRes=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((((this.id.hashCode() * 22) * this.agreementName.hashCode()) + PaymentManager.ERROR_SPAY_RESET) + this.agreementCode.hashCode()) - 10) - this.status.hashCode()) << 30) << this.illustrationRes : (((((((this.id.hashCode() * 31) + this.agreementName.hashCode()) * 31) + this.agreementCode.hashCode()) * 31) + this.status.hashCode()) * 31) + this.illustrationRes;
        int i3 = ColorUtils + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final DirectDebitStatus getStatus() {
        DirectDebitStatus directDebitStatus;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            directDebitStatus = this.status;
            int i4 = 30 / 0;
        } else {
            directDebitStatus = this.status;
        }
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return directDebitStatus;
    }

    public final int getIllustrationRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.illustrationRes;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 66 / 0;
        }
        return i4;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAgreementName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agreementName;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final String getAgreementCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.agreementCode;
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectDebitVO)) {
            return false;
        }
        DirectDebitVO directDebitVO = (DirectDebitVO) other;
        if (!Intrinsics.areEqual(this.id, directDebitVO.id)) {
            int i2 = ColorUtils + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.agreementName, directDebitVO.agreementName) || !Intrinsics.areEqual(this.agreementCode, directDebitVO.agreementCode) || !Intrinsics.areEqual(this.status, directDebitVO.status)) {
            return false;
        }
        if (this.illustrationRes != directDebitVO.illustrationRes) {
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = ColorUtils + 33;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 15 / 0;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final DirectDebitVO copy(String id, String agreementName, String agreementCode, DirectDebitStatus status, int illustrationRes) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(agreementName, "");
        Intrinsics.checkNotNullParameter(agreementCode, "");
        Intrinsics.checkNotNullParameter(status, "");
        DirectDebitVO directDebitVO = new DirectDebitVO(id, agreementName, agreementCode, status, illustrationRes);
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return directDebitVO;
    }

    public final int component5() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0) {
            i = this.illustrationRes;
            int i5 = 67 / 0;
        } else {
            i = this.illustrationRes;
        }
        int i6 = i4 + 85;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitVO> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            DirectDebitVO[] directDebitVOArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 == 0) {
                int i5 = 4 / 0;
            }
            return directDebitVOArrIsEnabledMessage;
        }

        private static DirectDebitVO[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 115;
            FlutterError = i4 % 128;
            Object obj = null;
            DirectDebitVO[] directDebitVOArr = new DirectDebitVO[i];
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return directDebitVOArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            DirectDebitVO directDebitVOColorUtils = ColorUtils(parcel);
            int i4 = FlutterError + 37;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return directDebitVOColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static DirectDebitVO ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            DirectDebitVO directDebitVO = new DirectDebitVO(parcel.readString(), parcel.readString(), parcel.readString(), DirectDebitStatus.CREATOR.createFromParcel(parcel), parcel.readInt());
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return directDebitVO;
        }
    }

    public final DirectDebitStatus component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.agreementCode;
            int i4 = 40 / 0;
        } else {
            str = this.agreementCode;
        }
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agreementName;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DirectDebitVO copy$default(DirectDebitVO directDebitVO, String str, String str2, String str3, DirectDebitStatus directDebitStatus, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = directDebitVO.id;
        }
        String str4 = str;
        if ((i2 & 2) != 0) {
            str2 = directDebitVO.agreementName;
        }
        String str5 = str2;
        Object obj2 = null;
        if ((i2 & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                String str6 = directDebitVO.agreementCode;
                obj2.hashCode();
                throw null;
            }
            str3 = directDebitVO.agreementCode;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            directDebitStatus = directDebitVO.status;
        }
        DirectDebitStatus directDebitStatus2 = directDebitStatus;
        if ((i2 & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = directDebitVO.illustrationRes;
        }
        DirectDebitVO directDebitVOCopy = directDebitVO.copy(str4, str5, str7, directDebitStatus2, i);
        int i7 = IsEnabledMessageCompanion + 85;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return directDebitVOCopy;
        }
        obj2.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 101;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
