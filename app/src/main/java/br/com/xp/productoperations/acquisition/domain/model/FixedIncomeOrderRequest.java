package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b&\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u009b\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001aJ\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJ´\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0003¢\u0006\u0004\b0\u0010&J\u001a\u00103\u001a\u00020\u00132\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b5\u0010&J\u0010\u00106\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b6\u0010(J\u001d\u0010;\u001a\u00020:2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0003¢\u0006\u0004\b;\u0010<R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010=\u001a\u0004\b>\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b?\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010=\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010BR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010C\u001a\u0004\bD\u0010\u001eR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010E\u001a\u0004\bF\u0010 \"\u0004\bG\u0010HR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010I\u001a\u0004\bJ\u0010\"\"\u0004\bK\u0010LR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010I\u001a\u0004\bM\u0010\"R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010=\u001a\u0004\bN\u0010\u001a\"\u0004\bO\u0010BR\"\u0010\u000f\u001a\u00020\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010P\u001a\u0004\bQ\u0010&\"\u0004\bR\u0010SR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010T\u001a\u0004\bU\u0010(\"\u0004\bV\u0010WR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\bX\u0010\u001aR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010Y\u001a\u0004\bZ\u0010+\"\u0004\b[\u0010\\R$\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010Y\u001a\u0004\b]\u0010+\"\u0004\b^\u0010\\R$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010=\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010B"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "Landroid/os/Parcelable;", "", "brokerageFirm", "unitPriceId", "assetQuantity", "", "customerPercentIndexValue", "", "customerAccountNumber", "", "customerRate", "customerUnitPrice", "typeTerm", "id", "", "ip", "saleType", "", "customerBoundCompany", "privateCredit", "automaticQuotationId", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;JLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "()Ljava/lang/Float;", "component5", "()J", "component6", "()Ljava/lang/Double;", "component7", "component8", "component9", "()I", "component10", "()Ljava/lang/String;", "component11", "component12", "()Ljava/lang/Boolean;", "component13", "component14", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;JLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;)Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Integer;", "getBrokerageFirm", "getUnitPriceId", "getAssetQuantity", "setAssetQuantity", "(Ljava/lang/Integer;)V", "Ljava/lang/Float;", "getCustomerPercentIndexValue", "J", "getCustomerAccountNumber", "setCustomerAccountNumber", "(J)V", "Ljava/lang/Double;", "getCustomerRate", "setCustomerRate", "(Ljava/lang/Double;)V", "getCustomerUnitPrice", "getTypeTerm", "setTypeTerm", "I", "getId", "setId", "(I)V", "Ljava/lang/String;", "getIp", "setIp", "(Ljava/lang/String;)V", "getSaleType", "Ljava/lang/Boolean;", "getCustomerBoundCompany", "setCustomerBoundCompany", "(Ljava/lang/Boolean;)V", "getPrivateCredit", "setPrivateCredit", "getAutomaticQuotationId", "setAutomaticQuotationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FixedIncomeOrderRequest extends OrderRequest implements Parcelable {
    public static final Parcelable.Creator<FixedIncomeOrderRequest> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Integer assetQuantity;
    private Integer automaticQuotationId;
    private final Integer brokerageFirm;
    private long customerAccountNumber;
    private Boolean customerBoundCompany;
    private final Float customerPercentIndexValue;
    private Double customerRate;
    private final Double customerUnitPrice;
    private int id;
    private String ip;
    private Boolean privateCredit;
    private final Integer saleType;
    private Integer typeTerm;
    private final Integer unitPriceId;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FixedIncomeOrderRequest(Integer num, Integer num2, Integer num3, Float f, long j, Double d, Double d2, Integer num4, int i, String str, Integer num5, Boolean bool, Boolean bool2, Integer num6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num7;
        Boolean bool3;
        Boolean bool4;
        if ((i2 & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            num7 = null;
        } else {
            num7 = num;
        }
        Integer num8 = (i2 & 2) != 0 ? null : num2;
        Float f2 = (i2 & 8) != 0 ? null : f;
        Double d3 = (i2 & 64) != 0 ? null : d2;
        if ((i2 & 2048) != 0) {
            int i6 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
            bool3 = null;
        } else {
            bool3 = bool;
        }
        if ((i2 & 4096) != 0) {
            int i8 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            bool4 = null;
        } else {
            bool4 = bool2;
        }
        this(num7, num8, num3, f2, j, d, d3, num4, i, str, num5, bool3, bool4, num6);
    }

    public FixedIncomeOrderRequest(Integer num, Integer num2, Integer num3, Float f, long j, Double d, Double d2, Integer num4, int i, String str, Integer num5, Boolean bool, Boolean bool2, Integer num6) {
        super(null, null, null, null, 15, null);
        this.brokerageFirm = num;
        this.unitPriceId = num2;
        this.assetQuantity = num3;
        this.customerPercentIndexValue = f;
        this.customerAccountNumber = j;
        this.customerRate = d;
        this.customerUnitPrice = d2;
        this.typeTerm = num4;
        this.id = i;
        this.ip = str;
        this.saleType = num5;
        this.customerBoundCompany = bool;
        this.privateCredit = bool2;
        this.automaticQuotationId = num6;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        Integer num = this.brokerageFirm;
        if (num == null) {
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.unitPriceId;
        if (num2 == null) {
            int i3 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.assetQuantity;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Float f = this.customerPercentIndexValue;
        if (f == null) {
            int i4 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
            int i6 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeLong(this.customerAccountNumber);
        Double d = this.customerRate;
        if (d == null) {
            int i8 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.customerUnitPrice;
        if (d2 == null) {
            int i10 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Integer num4 = this.typeTerm;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeInt(this.id);
        dest.writeString(this.ip);
        Integer num5 = this.saleType;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Boolean bool = this.customerBoundCompany;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.privateCredit;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Integer num6 = this.automaticQuotationId;
        if (num6 != null) {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
            return;
        }
        int i12 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i12 % 128;
        int i13 = i12 % 2;
        dest.writeInt(0);
        int i14 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i14 % 128;
        int i15 = i14 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.brokerageFirm;
        Integer num2 = this.unitPriceId;
        Integer num3 = this.assetQuantity;
        Float f = this.customerPercentIndexValue;
        long j = this.customerAccountNumber;
        Double d = this.customerRate;
        Double d2 = this.customerUnitPrice;
        Integer num4 = this.typeTerm;
        int i2 = this.id;
        String str = this.ip;
        Integer num5 = this.saleType;
        Boolean bool = this.customerBoundCompany;
        Boolean bool2 = this.privateCredit;
        Integer num6 = this.automaticQuotationId;
        StringBuilder sb = new StringBuilder("FixedIncomeOrderRequest(brokerageFirm=");
        sb.append(num);
        sb.append(", unitPriceId=");
        sb.append(num2);
        sb.append(", assetQuantity=");
        sb.append(num3);
        sb.append(", customerPercentIndexValue=");
        sb.append(f);
        sb.append(", customerAccountNumber=");
        sb.append(j);
        sb.append(", customerRate=");
        sb.append(d);
        sb.append(", customerUnitPrice=");
        sb.append(d2);
        sb.append(", typeTerm=");
        sb.append(num4);
        sb.append(", id=");
        sb.append(i2);
        sb.append(", ip=");
        sb.append(str);
        sb.append(", saleType=");
        sb.append(num5);
        sb.append(", customerBoundCompany=");
        sb.append(bool);
        sb.append(", privateCredit=");
        sb.append(bool2);
        sb.append(", automaticQuotationId=");
        sb.append(num6);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTypeTerm(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.typeTerm = num;
        if (i4 != 0) {
            int i5 = 15 / 0;
        }
        int i6 = i2 + 79;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPrivateCredit(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.privateCredit = bool;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIp(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ip = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setId(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        this.id = i;
        int i6 = i3 + 125;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final void setCustomerRate(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.customerRate = d;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCustomerBoundCompany(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.customerBoundCompany = bool;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
    }

    public final void setCustomerAccountNumber(long j) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.customerAccountNumber = j;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAutomaticQuotationId(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.automaticQuotationId = num;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setAssetQuantity(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.assetQuantity = num;
        int i5 = i3 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        Integer num = this.brokerageFirm;
        int iHashCode6 = num == null ? 0 : num.hashCode();
        Integer num2 = this.unitPriceId;
        int iHashCode7 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.assetQuantity;
        if (num3 == null) {
            int i2 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num3.hashCode();
        }
        Float f = this.customerPercentIndexValue;
        int iHashCode8 = f == null ? 0 : f.hashCode();
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.customerAccountNumber);
        Double d = this.customerRate;
        if (d == null) {
            int i4 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.customerUnitPrice;
        int iHashCode9 = d2 == null ? 0 : d2.hashCode();
        Integer num4 = this.typeTerm;
        if (num4 == null) {
            int i6 = IsEnabledMessage + 111;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = num4.hashCode();
        }
        int i8 = this.id;
        String str = this.ip;
        if (str == null) {
            int i9 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str.hashCode();
        }
        Integer num5 = this.saleType;
        int iHashCode10 = num5 == null ? 0 : num5.hashCode();
        Boolean bool = this.customerBoundCompany;
        int iHashCode11 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.privateCredit;
        if (bool2 == null) {
            int i11 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i11 % 128;
            iHashCode5 = i11 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode5 = bool2.hashCode();
        }
        Integer num6 = this.automaticQuotationId;
        return (((((((((((((((((((((((((iHashCode6 * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode8) * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode9) * 31) + iHashCode3) * 31) + i8) * 31) + iHashCode4) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode5) * 31) + (num6 != null ? num6.hashCode() : 0);
    }

    public final Integer getUnitPriceId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.unitPriceId;
        int i4 = i2 + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Integer getTypeTerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.typeTerm;
        int i4 = i2 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Integer getSaleType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.saleType;
        int i4 = i3 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Boolean getPrivateCredit() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.privateCredit;
        int i4 = i3 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final String getIp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ip;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 71;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Double getCustomerUnitPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerUnitPrice;
        }
        throw null;
    }

    public final Double getCustomerRate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.customerRate;
        int i4 = i2 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Float getCustomerPercentIndexValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Float f = this.customerPercentIndexValue;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return f;
    }

    public final Boolean getCustomerBoundCompany() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerBoundCompany;
        }
        throw null;
    }

    public final long getCustomerAccountNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.customerAccountNumber;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final Integer getBrokerageFirm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.brokerageFirm;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final Integer getAutomaticQuotationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.automaticQuotationId;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer getAssetQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.assetQuantity;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof FixedIncomeOrderRequest)) {
            return false;
        }
        FixedIncomeOrderRequest fixedIncomeOrderRequest = (FixedIncomeOrderRequest) other;
        if (!Intrinsics.areEqual(this.brokerageFirm, fixedIncomeOrderRequest.brokerageFirm)) {
            int i3 = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.unitPriceId, fixedIncomeOrderRequest.unitPriceId) || !Intrinsics.areEqual(this.assetQuantity, fixedIncomeOrderRequest.assetQuantity) || !Intrinsics.areEqual((Object) this.customerPercentIndexValue, (Object) fixedIncomeOrderRequest.customerPercentIndexValue) || this.customerAccountNumber != fixedIncomeOrderRequest.customerAccountNumber || !Intrinsics.areEqual((Object) this.customerRate, (Object) fixedIncomeOrderRequest.customerRate) || !Intrinsics.areEqual((Object) this.customerUnitPrice, (Object) fixedIncomeOrderRequest.customerUnitPrice) || !Intrinsics.areEqual(this.typeTerm, fixedIncomeOrderRequest.typeTerm) || this.id != fixedIncomeOrderRequest.id || !Intrinsics.areEqual(this.ip, fixedIncomeOrderRequest.ip)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.saleType, fixedIncomeOrderRequest.saleType)) {
            int i5 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.customerBoundCompany, fixedIncomeOrderRequest.customerBoundCompany)) {
            return false;
        }
        if (Intrinsics.areEqual(this.privateCredit, fixedIncomeOrderRequest.privateCredit)) {
            return Intrinsics.areEqual(this.automaticQuotationId, fixedIncomeOrderRequest.automaticQuotationId);
        }
        int i7 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final FixedIncomeOrderRequest copy(Integer brokerageFirm, Integer unitPriceId, Integer assetQuantity, Float customerPercentIndexValue, long customerAccountNumber, Double customerRate, Double customerUnitPrice, Integer typeTerm, int id, String ip, Integer saleType, Boolean customerBoundCompany, Boolean privateCredit, Integer automaticQuotationId) {
        int i = 2 % 2;
        FixedIncomeOrderRequest fixedIncomeOrderRequest = new FixedIncomeOrderRequest(brokerageFirm, unitPriceId, assetQuantity, customerPercentIndexValue, customerAccountNumber, customerRate, customerUnitPrice, typeTerm, id, ip, saleType, customerBoundCompany, privateCredit, automaticQuotationId);
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return fixedIncomeOrderRequest;
    }

    public final int component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 31;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 17 / 0;
        }
        return i5;
    }

    public final Integer component8() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.typeTerm;
            int i4 = 22 / 0;
        } else {
            num = this.typeTerm;
        }
        int i5 = i2 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.customerUnitPrice;
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final Double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.customerRate;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final long component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.customerAccountNumber;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final Float component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Float f = this.customerPercentIndexValue;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final Integer component3() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            num = this.assetQuantity;
            int i4 = 24 / 0;
        } else {
            num = this.assetQuantity;
        }
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return num;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.unitPriceId;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return num;
    }

    public final Integer component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.automaticQuotationId;
        int i4 = i3 + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return num;
    }

    public final Boolean component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.privateCredit;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FixedIncomeOrderRequest> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FixedIncomeOrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            FixedIncomeOrderRequest[] fixedIncomeOrderRequestArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return fixedIncomeOrderRequestArrIsEnabledMessage;
        }

        private static FixedIncomeOrderRequest[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 57;
            IsEnabledMessageCompanion = i3 % 128;
            FixedIncomeOrderRequest[] fixedIncomeOrderRequestArr = new FixedIncomeOrderRequest[i];
            if (i3 % 2 != 0) {
                return fixedIncomeOrderRequestArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FixedIncomeOrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FixedIncomeOrderRequest fixedIncomeOrderRequestColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return fixedIncomeOrderRequestColorUtilsCompanion;
        }

        private static FixedIncomeOrderRequest ColorUtilsCompanion(Parcel parcel) {
            Integer num;
            Integer num2;
            Boolean boolValueOf;
            boolean z;
            Boolean boolValueOf2;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                Integer numValueOf2 = Integer.valueOf(parcel.readInt());
                int i2 = FlutterError + 93;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                num = numValueOf2;
            }
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
            long j = parcel.readLong();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i4 = parcel.readInt();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                Integer numValueOf6 = Integer.valueOf(parcel.readInt());
                int i5 = IsEnabledMessageCompanion + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                num2 = numValueOf6;
            }
            if (parcel.readInt() == 0) {
                int i7 = FlutterError + 109;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 40 / 0;
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                int i9 = FlutterError + 105;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i11 = FlutterError + 123;
                    IsEnabledMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf2 = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                int i13 = FlutterError + 55;
                IsEnabledMessageCompanion = i13 % 128;
                if (i13 % 2 == 0) {
                    throw null;
                }
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new FixedIncomeOrderRequest(num, numValueOf3, numValueOf4, fValueOf, j, dValueOf, dValueOf2, numValueOf5, i4, string, num2, boolValueOf, boolValueOf2, numValueOf);
        }
    }

    public final Boolean component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.customerBoundCompany;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Integer component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.saleType;
        int i4 = i2 + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.ip;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.brokerageFirm;
        int i4 = i2 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public static /* synthetic */ FixedIncomeOrderRequest copy$default(FixedIncomeOrderRequest fixedIncomeOrderRequest, Integer num, Integer num2, Integer num3, Float f, long j, Double d, Double d2, Integer num4, int i, String str, Integer num5, Boolean bool, Boolean bool2, Integer num6, int i2, Object obj) {
        Integer num7;
        Float f2;
        Integer num8;
        int i3;
        Integer num9;
        Boolean bool3;
        Boolean bool4;
        Integer num10;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage + 101;
        int i6 = i5 % 128;
        IsEnabledMessageCompanion = i6;
        Integer num11 = (i5 % 2 != 0 ? (i2 & 1) == 0 : (i2 & 1) == 0) ? num : fixedIncomeOrderRequest.brokerageFirm;
        Integer num12 = (i2 & 2) != 0 ? fixedIncomeOrderRequest.unitPriceId : num2;
        if ((i2 & 4) != 0) {
            int i7 = i6 + 51;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            num7 = fixedIncomeOrderRequest.assetQuantity;
        } else {
            num7 = num3;
        }
        if ((i2 & 8) != 0) {
            int i9 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                Float f3 = fixedIncomeOrderRequest.customerPercentIndexValue;
                throw null;
            }
            f2 = fixedIncomeOrderRequest.customerPercentIndexValue;
        } else {
            f2 = f;
        }
        long j2 = (i2 & 16) != 0 ? fixedIncomeOrderRequest.customerAccountNumber : j;
        Double d3 = (i2 & 32) != 0 ? fixedIncomeOrderRequest.customerRate : d;
        Double d4 = (i2 & 64) != 0 ? fixedIncomeOrderRequest.customerUnitPrice : d2;
        if ((i2 & 128) != 0) {
            int i10 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                Integer num13 = fixedIncomeOrderRequest.typeTerm;
                throw null;
            }
            num8 = fixedIncomeOrderRequest.typeTerm;
        } else {
            num8 = num4;
        }
        if ((i2 & 256) != 0) {
            int i11 = IsEnabledMessageCompanion + 61;
            int i12 = i11 % 128;
            IsEnabledMessage = i12;
            int i13 = i11 % 2;
            i3 = fixedIncomeOrderRequest.id;
            int i14 = i12 + 29;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            i3 = i;
        }
        String str2 = (i2 & 512) != 0 ? fixedIncomeOrderRequest.ip : str;
        if ((i2 & 1024) != 0) {
            Integer num14 = fixedIncomeOrderRequest.saleType;
            int i16 = IsEnabledMessage + 63;
            num9 = num14;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
        } else {
            num9 = num5;
        }
        Boolean bool5 = (i2 & 2048) != 0 ? fixedIncomeOrderRequest.customerBoundCompany : bool;
        if ((i2 & 4096) != 0) {
            int i18 = IsEnabledMessage + 117;
            bool3 = bool5;
            IsEnabledMessageCompanion = i18 % 128;
            int i19 = i18 % 2;
            bool4 = fixedIncomeOrderRequest.privateCredit;
        } else {
            bool3 = bool5;
            bool4 = bool2;
        }
        if ((i2 & 8192) != 0) {
            int i20 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i20 % 128;
            if (i20 % 2 == 0) {
                Integer num15 = fixedIncomeOrderRequest.automaticQuotationId;
                throw null;
            }
            num10 = fixedIncomeOrderRequest.automaticQuotationId;
        } else {
            num10 = num6;
        }
        FixedIncomeOrderRequest fixedIncomeOrderRequestCopy = fixedIncomeOrderRequest.copy(num11, num12, num7, f2, j2, d3, d4, num8, i3, str2, num9, bool3, bool4, num10);
        int i21 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i21 % 128;
        if (i21 % 2 != 0) {
            return fixedIncomeOrderRequestCopy;
        }
        throw null;
    }

    static {
        int i = FlutterError + 79;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
