package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJJ\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\u00020\u00038\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010+R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b.\u0010\r\"\u0004\b/\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b0\u0010\r\"\u0004\b1\u0010'"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/QuantityOrderRequest;", "Landroid/os/Parcelable;", "", "customerCode", "", "orderId", "negotiationPeriodId", FirebaseAnalytics.Event.LOGIN, "ip", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getCustomerCode", "setCustomerCode", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getOrderId", "setOrderId", "(Ljava/lang/Integer;)V", "getNegotiationPeriodId", "setNegotiationPeriodId", "getLogin", "setLogin", "getIp", "setIp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CoeOrderRequest extends QuantityOrderRequest implements Parcelable {
    public static final Parcelable.Creator<CoeOrderRequest> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String customerCode;
    private String ip;
    private String login;
    private Integer negotiationPeriodId;
    private Integer orderId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoeOrderRequest(String str, Integer num, Integer num2, String str2, String str3) {
        super(null, null, null, null, 15, null);
        Intrinsics.checkNotNullParameter(str, "");
        this.customerCode = str;
        this.orderId = num;
        this.negotiationPeriodId = num2;
        this.login = str2;
        this.ip = str3;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest, br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.customerCode);
        Integer num = this.orderId;
        if (num == null) {
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.negotiationPeriodId;
        if (num2 == null) {
            int i3 = FlutterError + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.login);
        dest.writeString(this.ip);
        int i5 = IsEnabledMessageCompanion + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.customerCode;
        Integer num = this.orderId;
        Integer num2 = this.negotiationPeriodId;
        String str2 = this.login;
        String str3 = this.ip;
        StringBuilder sb = new StringBuilder("CoeOrderRequest(customerCode=");
        sb.append(str);
        sb.append(", orderId=");
        sb.append(num);
        sb.append(", negotiationPeriodId=");
        sb.append(num2);
        sb.append(", login=");
        sb.append(str2);
        sb.append(", ip=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setOrderId(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.orderId = num;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setNegotiationPeriodId(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.negotiationPeriodId = num;
        if (i4 != 0) {
            int i5 = 33 / 0;
        }
        int i6 = i2 + 17;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 79 / 0;
        }
    }

    public final void setLogin(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.login = str;
        int i5 = i3 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setIp(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.ip = str;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCustomerCode(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.customerCode = str;
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        int i5 = FlutterError + 59;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.customerCode.hashCode();
        Integer num = this.orderId;
        int iHashCode4 = 0;
        int iHashCode5 = num == null ? 0 : num.hashCode();
        Integer num2 = this.negotiationPeriodId;
        if (num2 == null) {
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 25;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num2.hashCode();
        }
        String str = this.login;
        if (str == null) {
            int i7 = FlutterError + 1;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.ip;
        if (str2 != null) {
            int i9 = IsEnabledMessageCompanion + 77;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            iHashCode4 = str2.hashCode();
        }
        return (((((((iHashCode3 * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    public final Integer getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.orderId;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer getNegotiationPeriodId() {
        Integer num;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            num = this.negotiationPeriodId;
            int i4 = 14 / 0;
        } else {
            num = this.negotiationPeriodId;
        }
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLogin() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.login;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.ip;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCustomerCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.customerCode;
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoeOrderRequest)) {
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CoeOrderRequest coeOrderRequest = (CoeOrderRequest) other;
        if (!Intrinsics.areEqual(this.customerCode, coeOrderRequest.customerCode)) {
            int i4 = IsEnabledMessageCompanion + 19;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.orderId, coeOrderRequest.orderId) || !Intrinsics.areEqual(this.negotiationPeriodId, coeOrderRequest.negotiationPeriodId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.login, coeOrderRequest.login)) {
            if (!(!Intrinsics.areEqual(this.ip, coeOrderRequest.ip))) {
                return true;
            }
            int i5 = IsEnabledMessageCompanion + 43;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = IsEnabledMessageCompanion + 93;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest, br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final CoeOrderRequest copy(String customerCode, Integer orderId, Integer negotiationPeriodId, String login, String ip) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(customerCode, "");
        CoeOrderRequest coeOrderRequest = new CoeOrderRequest(customerCode, orderId, negotiationPeriodId, login, ip);
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return coeOrderRequest;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ip;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CoeOrderRequest> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CoeOrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 69;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            CoeOrderRequest[] coeOrderRequestArrFlutterError = FlutterError(i);
            int i5 = ColorUtils + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return coeOrderRequestArrFlutterError;
        }

        private static CoeOrderRequest[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 121;
            int i4 = i3 % 128;
            ColorUtils = i4;
            CoeOrderRequest[] coeOrderRequestArr = new CoeOrderRequest[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return coeOrderRequestArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CoeOrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            CoeOrderRequest coeOrderRequestColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 49;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 26 / 0;
            }
            return coeOrderRequestColorUtils;
        }

        private static CoeOrderRequest ColorUtils(Parcel parcel) {
            Integer numValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                int i2 = ColorUtils;
                int i3 = i2 + 111;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 23;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            CoeOrderRequest coeOrderRequest = new CoeOrderRequest(string, numValueOf2, numValueOf, parcel.readString(), parcel.readString());
            int i7 = IsEnabledMessage + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return coeOrderRequest;
        }
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.login;
            int i4 = 74 / 0;
        } else {
            str = this.login;
        }
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.negotiationPeriodId;
        }
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.customerCode;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 19 / 0;
        }
        return str;
    }

    public static /* synthetic */ CoeOrderRequest copy$default(CoeOrderRequest coeOrderRequest, String str, Integer num, Integer num2, String str2, String str3, int i, Object obj) {
        String str4;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = coeOrderRequest.customerCode;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            num = coeOrderRequest.orderId;
        }
        Integer num3 = num;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Integer num4 = coeOrderRequest.negotiationPeriodId;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            num2 = coeOrderRequest.negotiationPeriodId;
        }
        Integer num5 = num2;
        if ((i & 8) != 0) {
            str2 = coeOrderRequest.login;
        }
        String str6 = str2;
        if ((i & 16) != 0) {
            int i4 = FlutterError + 105;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                str4 = coeOrderRequest.ip;
                int i5 = 38 / 0;
            } else {
                str4 = coeOrderRequest.ip;
            }
            str3 = str4;
        }
        return coeOrderRequest.copy(str5, num3, num5, str6, str3);
    }

    static {
        int i = ColorUtils + 63;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
