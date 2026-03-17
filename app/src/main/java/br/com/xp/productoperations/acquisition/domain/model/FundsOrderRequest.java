package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B{\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u008c\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0005¢\u0006\u0004\b)\u0010\u0018J\u001a\u0010,\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b.\u0010\u0018J\u0010\u0010/\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b/\u0010\u0016J\u001d\u00104\u001a\u0002032\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0005¢\u0006\u0004\b4\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b7\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00108\u001a\u0004\b9\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00106\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010<R\u001a\u0010\b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b=\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010AR$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00106\u001a\u0004\bB\u0010\u0016\"\u0004\bC\u0010<R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00106\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010F\u001a\u0004\bG\u0010 \"\u0004\bH\u0010IR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010J\u001a\u0004\bK\u0010\"\"\u0004\bL\u0010MR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010N\u001a\u0004\b\u0011\u0010$\"\u0004\bO\u0010PR\u001a\u0010\u0012\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010Q\u001a\u0004\b\u0012\u0010&"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/QuantityOrderRequest;", "Landroid/os/Parcelable;", "", "fundId", "", "brokerageHouse", "operationType", "productType", "", "value", "scheduleDate", "requesterLogin", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "redemptionAccount", "modality", "", "isFip", "isFullTimeRedemption", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;Ljava/lang/Integer;Ljava/lang/Boolean;Z)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "()Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "component9", "()Ljava/lang/Integer;", "component10", "()Ljava/lang/Boolean;", "component11", "()Z", "copy", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;Ljava/lang/Integer;Ljava/lang/Boolean;Z)Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getFundId", "I", "getBrokerageHouse", "getOperationType", "setOperationType", "(Ljava/lang/String;)V", "getProductType", "Ljava/lang/Double;", "getValue", "setValue", "(Ljava/lang/Double;)V", "getScheduleDate", "setScheduleDate", "getRequesterLogin", "setRequesterLogin", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;", "getRedemptionAccount", "setRedemptionAccount", "(Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionAccount;)V", "Ljava/lang/Integer;", "getModality", "setModality", "(Ljava/lang/Integer;)V", "Ljava/lang/Boolean;", "setFip", "(Ljava/lang/Boolean;)V", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FundsOrderRequest extends QuantityOrderRequest implements Parcelable {
    public static final Parcelable.Creator<FundsOrderRequest> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int brokerageHouse;
    private final String fundId;
    private Boolean isFip;
    private final boolean isFullTimeRedemption;
    private Integer modality;
    private String operationType;
    private final int productType;
    private RedemptionAccount redemptionAccount;
    private String requesterLogin;
    private String scheduleDate;
    private Double value;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FundsOrderRequest(String str, int i, String str2, int i2, Double d, String str3, String str4, RedemptionAccount redemptionAccount, Integer num, Boolean bool, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Double d2;
        String str5;
        RedemptionAccount redemptionAccount2;
        boolean z2;
        if ((i3 & 16) != 0) {
            int i4 = ColorUtils + 75;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            d2 = null;
        } else {
            d2 = d;
        }
        String str6 = (i3 & 32) != 0 ? null : str3;
        if ((i3 & 64) != 0) {
            int i6 = ColorUtilsCompanion + 69;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str5 = null;
        } else {
            str5 = str4;
        }
        if ((i3 & 128) != 0) {
            int i9 = ColorUtils + 33;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            redemptionAccount2 = null;
        } else {
            redemptionAccount2 = redemptionAccount;
        }
        Integer num2 = (i3 & 256) != 0 ? null : num;
        Boolean bool2 = (i3 & 512) != 0 ? null : bool;
        if ((i3 & 1024) != 0) {
            int i12 = ColorUtils + 53;
            int i13 = i12 % 128;
            ColorUtilsCompanion = i13;
            int i14 = i12 % 2;
            int i15 = i13 + 69;
            ColorUtils = i15 % 128;
            if (i15 % 2 == 0) {
                int i16 = 2 % 2;
            }
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, i, str2, i2, d2, str6, str5, redemptionAccount2, num2, bool2, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundsOrderRequest(String str, int i, String str2, int i2, Double d, String str3, String str4, RedemptionAccount redemptionAccount, Integer num, Boolean bool, boolean z) {
        super(null, null, null, null, 15, null);
        Intrinsics.checkNotNullParameter(str, "");
        this.fundId = str;
        this.brokerageHouse = i;
        this.operationType = str2;
        this.productType = i2;
        this.value = d;
        this.scheduleDate = str3;
        this.requesterLogin = str4;
        this.redemptionAccount = redemptionAccount;
        this.modality = num;
        this.isFip = bool;
        this.isFullTimeRedemption = z;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest, br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.fundId);
        dest.writeInt(this.brokerageHouse);
        dest.writeString(this.operationType);
        dest.writeInt(this.productType);
        Double d = this.value;
        if (d == null) {
            int i2 = ColorUtilsCompanion + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeString(this.scheduleDate);
        dest.writeString(this.requesterLogin);
        RedemptionAccount redemptionAccount = this.redemptionAccount;
        if (redemptionAccount == null) {
            int i4 = ColorUtilsCompanion + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            redemptionAccount.writeToParcel(dest, flags);
        }
        Integer num = this.modality;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.isFip;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeInt(this.isFullTimeRedemption ? 1 : 0);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fundId;
        int i2 = this.brokerageHouse;
        String str2 = this.operationType;
        int i3 = this.productType;
        Double d = this.value;
        String str3 = this.scheduleDate;
        String str4 = this.requesterLogin;
        RedemptionAccount redemptionAccount = this.redemptionAccount;
        Integer num = this.modality;
        Boolean bool = this.isFip;
        boolean z = this.isFullTimeRedemption;
        StringBuilder sb = new StringBuilder("FundsOrderRequest(fundId=");
        sb.append(str);
        sb.append(", brokerageHouse=");
        sb.append(i2);
        sb.append(", operationType=");
        sb.append(str2);
        sb.append(", productType=");
        sb.append(i3);
        sb.append(", value=");
        sb.append(d);
        sb.append(", scheduleDate=");
        sb.append(str3);
        sb.append(", requesterLogin=");
        sb.append(str4);
        sb.append(", redemptionAccount=");
        sb.append(redemptionAccount);
        sb.append(", modality=");
        sb.append(num);
        sb.append(", isFip=");
        sb.append(bool);
        sb.append(", isFullTimeRedemption=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtils + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final void setValue(Double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.value = d;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
    }

    public final void setScheduleDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.scheduleDate = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setRequesterLogin(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.requesterLogin = str;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRedemptionAccount(RedemptionAccount redemptionAccount) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.redemptionAccount = redemptionAccount;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
    }

    public final void setOperationType(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.operationType = str;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setModality(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.modality = num;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
    }

    public final void setFip(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.isFip = bool;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isFullTimeRedemption() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isFullTimeRedemption;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final Boolean isFip() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isFip;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.fundId.hashCode();
        int i2 = this.brokerageHouse;
        String str = this.operationType;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        int i3 = this.productType;
        Double d = this.value;
        if (d == null) {
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
            int i4 = ColorUtils + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.scheduleDate;
        if (str2 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
            int i6 = ColorUtilsCompanion + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        String str3 = this.requesterLogin;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        RedemptionAccount redemptionAccount = this.redemptionAccount;
        int iHashCode7 = redemptionAccount == null ? 0 : redemptionAccount.hashCode();
        Integer num = this.modality;
        if (num == null) {
            int i8 = ColorUtilsCompanion + 123;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = num.hashCode();
        }
        Boolean bool = this.isFip;
        return (((((((((((((((((((iHashCode4 * 31) + i2) * 31) + iHashCode5) * 31) + i3) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode3) * 31) + (bool != null ? bool.hashCode() : 0)) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isFullTimeRedemption);
    }

    public final Double getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.value;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getScheduleDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.scheduleDate;
        int i4 = i3 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getRequesterLogin() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.requesterLogin;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final RedemptionAccount getRedemptionAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.redemptionAccount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getProductType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.productType;
        int i6 = i2 + 121;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String getOperationType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.operationType;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer getModality() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.modality;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String getFundId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.fundId;
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
        return str;
    }

    public final int getBrokerageHouse() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.brokerageHouse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FundsOrderRequest)) {
            return false;
        }
        FundsOrderRequest fundsOrderRequest = (FundsOrderRequest) other;
        if (!Intrinsics.areEqual(this.fundId, fundsOrderRequest.fundId)) {
            int i4 = ColorUtils + 1;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.brokerageHouse != fundsOrderRequest.brokerageHouse || !Intrinsics.areEqual(this.operationType, fundsOrderRequest.operationType) || this.productType != fundsOrderRequest.productType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.value, (Object) fundsOrderRequest.value)) {
            int i6 = ColorUtilsCompanion + 55;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.scheduleDate, fundsOrderRequest.scheduleDate) || !Intrinsics.areEqual(this.requesterLogin, fundsOrderRequest.requesterLogin)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.redemptionAccount, fundsOrderRequest.redemptionAccount)) {
            int i7 = ColorUtilsCompanion + 83;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.modality, fundsOrderRequest.modality)) {
            if (!Intrinsics.areEqual(this.isFip, fundsOrderRequest.isFip)) {
                int i9 = ColorUtils + 5;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (this.isFullTimeRedemption == fundsOrderRequest.isFullTimeRedemption) {
                return true;
            }
            int i11 = ColorUtils + 95;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 90 / 0;
            }
            return false;
        }
        return false;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest, br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2 == 0 ? 1 : 0;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final FundsOrderRequest copy(String fundId, int brokerageHouse, String operationType, int productType, Double value, String scheduleDate, String requesterLogin, RedemptionAccount redemptionAccount, Integer modality, Boolean isFip, boolean isFullTimeRedemption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fundId, "");
        FundsOrderRequest fundsOrderRequest = new FundsOrderRequest(fundId, brokerageHouse, operationType, productType, value, scheduleDate, requesterLogin, redemptionAccount, modality, isFip, isFullTimeRedemption);
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return fundsOrderRequest;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.modality;
        int i4 = i3 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public final RedemptionAccount component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        RedemptionAccount redemptionAccount = this.redemptionAccount;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return redemptionAccount;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.requesterLogin;
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scheduleDate;
        }
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.productType;
            int i5 = 29 / 0;
        } else {
            i = this.productType;
        }
        int i6 = i3 + 95;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.operationType;
            int i4 = 38 / 0;
        } else {
            str = this.operationType;
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FundsOrderRequest> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FundsOrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            FundsOrderRequest[] fundsOrderRequestArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtilsCompanion + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return fundsOrderRequestArrIsEnabledMessage;
        }

        private static FundsOrderRequest[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 57;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            FundsOrderRequest[] fundsOrderRequestArr = new FundsOrderRequest[i];
            int i6 = i4 + 59;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return fundsOrderRequestArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FundsOrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            FundsOrderRequest fundsOrderRequestColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return fundsOrderRequestColorUtils;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004d A[PHI: r2 r3 r6 r7
          0x004d: PHI (r2v25 java.lang.String) = (r2v4 java.lang.String), (r2v26 java.lang.String) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x004d: PHI (r3v7 int) = (r3v2 int), (r3v8 int) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x004d: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x004d: PHI (r7v2 int) = (r7v0 int), (r7v3 int) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0047 A[PHI: r2 r3 r6 r7
          0x0047: PHI (r2v5 java.lang.String) = (r2v4 java.lang.String), (r2v26 java.lang.String) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x0047: PHI (r3v3 int) = (r3v2 int), (r3v8 int) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x0047: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
          0x0047: PHI (r7v1 int) = (r7v0 int), (r7v3 int) binds: [B:8:0x0045, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest ColorUtils(android.os.Parcel r21) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest.Creator.ColorUtils(android.os.Parcel):br.com.xp.productoperations.acquisition.domain.model.FundsOrderRequest");
        }
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.brokerageHouse;
        int i6 = i3 + 61;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isFullTimeRedemption;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 34 / 0;
        }
        return z;
    }

    public final Boolean component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.isFip;
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return bool;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.fundId;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ FundsOrderRequest copy$default(FundsOrderRequest fundsOrderRequest, String str, int i, String str2, int i2, Double d, String str3, String str4, RedemptionAccount redemptionAccount, Integer num, Boolean bool, boolean z, int i3, Object obj) {
        String str5;
        int i4;
        String str6;
        String str7;
        Integer num2;
        boolean z2;
        int i5 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i6 = ColorUtils + 23;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str5 = fundsOrderRequest.fundId;
        } else {
            str5 = str;
        }
        if ((i3 & 2) != 0) {
            int i8 = ColorUtils + 81;
            int i9 = i8 % 128;
            ColorUtilsCompanion = i9;
            int i10 = i8 % 2;
            i4 = fundsOrderRequest.brokerageHouse;
            int i11 = i9 + 105;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
        } else {
            i4 = i;
        }
        String str8 = (i3 & 4) != 0 ? fundsOrderRequest.operationType : str2;
        int i13 = (i3 & 8) != 0 ? fundsOrderRequest.productType : i2;
        Double d2 = (i3 & 16) != 0 ? fundsOrderRequest.value : d;
        if ((i3 & 32) != 0) {
            int i14 = ColorUtils + 55;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
            str6 = fundsOrderRequest.scheduleDate;
        } else {
            str6 = str3;
        }
        if ((i3 & 64) != 0) {
            int i16 = ColorUtilsCompanion + 101;
            ColorUtils = i16 % 128;
            if (i16 % 2 != 0) {
                str7 = fundsOrderRequest.requesterLogin;
                int i17 = 30 / 0;
            } else {
                str7 = fundsOrderRequest.requesterLogin;
            }
        } else {
            str7 = str4;
        }
        RedemptionAccount redemptionAccount2 = (i3 & 128) != 0 ? fundsOrderRequest.redemptionAccount : redemptionAccount;
        if ((i3 & 256) != 0) {
            num2 = fundsOrderRequest.modality;
            int i18 = ColorUtils + 91;
            ColorUtilsCompanion = i18 % 128;
            int i19 = i18 % 2;
        } else {
            num2 = num;
        }
        Boolean bool2 = (i3 & 512) != 0 ? fundsOrderRequest.isFip : bool;
        if ((i3 & 1024) != 0) {
            int i20 = ColorUtilsCompanion + 83;
            ColorUtils = i20 % 128;
            if (i20 % 2 != 0) {
                boolean z3 = fundsOrderRequest.isFullTimeRedemption;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z2 = fundsOrderRequest.isFullTimeRedemption;
        } else {
            z2 = z;
        }
        return fundsOrderRequest.copy(str5, i4, str8, i13, d2, str6, str7, redemptionAccount2, num2, bool2, z2);
    }

    static {
        int i = FlutterError + 27;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
