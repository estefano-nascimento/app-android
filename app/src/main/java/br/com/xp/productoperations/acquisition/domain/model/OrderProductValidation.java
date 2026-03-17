package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010%J\u008e\u0001\u0010&\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020(HÖ\u0001¢\u0006\u0004\b0\u0010*J\u0010\u00101\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b1\u0010%J\u001d\u00106\u001a\u0002052\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020(¢\u0006\u0004\b6\u00107R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b9\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b=\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bA\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bC\u0010 R&\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\bD\u0010\u0016R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010E\u001a\u0004\bF\u0010#R$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010G\u001a\u0004\bH\u0010%\"\u0004\bI\u0010J"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Landroid/os/Parcelable;", "", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "validations", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "fundsOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "fixedIncomeOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "treasuryOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "coeOrder", "plusData", "Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;", "riskGenius", "orderTrackId", "<init>", "(Ljava/util/List;Lbr/com/xp/productoperations/acquisition/domain/model/Validations;Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Ljava/util/List;Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "component3", "()Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "component4", "()Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "component5", "()Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "component6", "()Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "component7", "component8", "()Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;", "component9", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lbr/com/xp/productoperations/acquisition/domain/model/Validations;Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;Ljava/util/List;Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getAdditionalData", "Lbr/com/xp/productoperations/acquisition/domain/model/Validations;", "getValidations", "Lbr/com/xp/productoperations/acquisition/domain/model/FundsOrderRequest;", "getFundsOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/FixedIncomeOrderRequest;", "getFixedIncomeOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "getTreasuryOrder", "Lbr/com/xp/productoperations/acquisition/domain/model/CoeOrderRequest;", "getCoeOrder", "getPlusData", "Lbr/com/xp/productoperations/acquisition/domain/model/RiskGenius;", "getRiskGenius", "Ljava/lang/String;", "getOrderTrackId", "setOrderTrackId", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OrderProductValidation implements Parcelable {
    public static final Parcelable.Creator<OrderProductValidation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final List<List<String>> additionalData;
    private final CoeOrderRequest coeOrder;
    private final FixedIncomeOrderRequest fixedIncomeOrder;
    private final FundsOrderRequest fundsOrder;
    private String orderTrackId;
    private final List<List<String>> plusData;
    private final RiskGenius riskGenius;
    private final TreasuryOrderRequest treasuryOrder;
    private final Validations validations;

    /* JADX WARN: Multi-variable type inference failed */
    public OrderProductValidation(List<? extends List<String>> list, Validations validations, FundsOrderRequest fundsOrderRequest, FixedIncomeOrderRequest fixedIncomeOrderRequest, TreasuryOrderRequest treasuryOrderRequest, CoeOrderRequest coeOrderRequest, List<? extends List<String>> list2, RiskGenius riskGenius, String str) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(validations, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.additionalData = list;
        this.validations = validations;
        this.fundsOrder = fundsOrderRequest;
        this.fixedIncomeOrder = fixedIncomeOrderRequest;
        this.treasuryOrder = treasuryOrderRequest;
        this.coeOrder = coeOrderRequest;
        this.plusData = list2;
        this.riskGenius = riskGenius;
        this.orderTrackId = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderProductValidation(List list, Validations validations, FundsOrderRequest fundsOrderRequest, FixedIncomeOrderRequest fixedIncomeOrderRequest, TreasuryOrderRequest treasuryOrderRequest, CoeOrderRequest coeOrderRequest, List list2, RiskGenius riskGenius, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CoeOrderRequest coeOrderRequest2;
        String str2;
        if ((i & 32) != 0) {
            int i2 = 2 % 2;
            coeOrderRequest2 = null;
        } else {
            coeOrderRequest2 = coeOrderRequest;
        }
        if ((i & 256) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 11;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str2 = null;
        } else {
            str2 = str;
        }
        this(list, validations, fundsOrderRequest, fixedIncomeOrderRequest, treasuryOrderRequest, coeOrderRequest2, list2, riskGenius, str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<List<String>> list = this.additionalData;
        dest.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        while (it.hasNext()) {
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            dest.writeStringList(it.next());
        }
        this.validations.writeToParcel(dest, flags);
        FundsOrderRequest fundsOrderRequest = this.fundsOrder;
        if (fundsOrderRequest == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fundsOrderRequest.writeToParcel(dest, flags);
            int i4 = FlutterError + 87;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        FixedIncomeOrderRequest fixedIncomeOrderRequest = this.fixedIncomeOrder;
        if (fixedIncomeOrderRequest == null) {
            int i6 = ColorUtilsCompanion + 9;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fixedIncomeOrderRequest.writeToParcel(dest, flags);
        }
        TreasuryOrderRequest treasuryOrderRequest = this.treasuryOrder;
        if (treasuryOrderRequest == null) {
            int i8 = FlutterError + 63;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            treasuryOrderRequest.writeToParcel(dest, flags);
        }
        CoeOrderRequest coeOrderRequest = this.coeOrder;
        if (coeOrderRequest == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coeOrderRequest.writeToParcel(dest, flags);
        }
        List<List<String>> list2 = this.plusData;
        dest.writeInt(list2.size());
        Iterator<List<String>> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i10 = FlutterError + 75;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                dest.writeStringList(it2.next());
                throw null;
            }
            dest.writeStringList(it2.next());
        }
        RiskGenius riskGenius = this.riskGenius;
        if (riskGenius == null) {
            int i11 = ColorUtilsCompanion + 45;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            riskGenius.writeToParcel(dest, flags);
        }
        dest.writeString(this.orderTrackId);
    }

    public final String toString() {
        int i = 2 % 2;
        List<List<String>> list = this.additionalData;
        Validations validations = this.validations;
        FundsOrderRequest fundsOrderRequest = this.fundsOrder;
        FixedIncomeOrderRequest fixedIncomeOrderRequest = this.fixedIncomeOrder;
        TreasuryOrderRequest treasuryOrderRequest = this.treasuryOrder;
        CoeOrderRequest coeOrderRequest = this.coeOrder;
        List<List<String>> list2 = this.plusData;
        RiskGenius riskGenius = this.riskGenius;
        String str = this.orderTrackId;
        StringBuilder sb = new StringBuilder("OrderProductValidation(additionalData=");
        sb.append(list);
        sb.append(", validations=");
        sb.append(validations);
        sb.append(", fundsOrder=");
        sb.append(fundsOrderRequest);
        sb.append(", fixedIncomeOrder=");
        sb.append(fixedIncomeOrderRequest);
        sb.append(", treasuryOrder=");
        sb.append(treasuryOrderRequest);
        sb.append(", coeOrder=");
        sb.append(coeOrderRequest);
        sb.append(", plusData=");
        sb.append(list2);
        sb.append(", riskGenius=");
        sb.append(riskGenius);
        sb.append(", orderTrackId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setOrderTrackId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.orderTrackId = str;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode3 = this.additionalData.hashCode();
        int iHashCode4 = this.validations.hashCode();
        FundsOrderRequest fundsOrderRequest = this.fundsOrder;
        if (fundsOrderRequest == null) {
            int i4 = ColorUtilsCompanion + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = fundsOrderRequest.hashCode();
        }
        FixedIncomeOrderRequest fixedIncomeOrderRequest = this.fixedIncomeOrder;
        if (fixedIncomeOrderRequest == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = fixedIncomeOrderRequest.hashCode();
            int i6 = FlutterError + 123;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        TreasuryOrderRequest treasuryOrderRequest = this.treasuryOrder;
        int iHashCode5 = treasuryOrderRequest == null ? 0 : treasuryOrderRequest.hashCode();
        CoeOrderRequest coeOrderRequest = this.coeOrder;
        int iHashCode6 = coeOrderRequest == null ? 0 : coeOrderRequest.hashCode();
        int iHashCode7 = this.plusData.hashCode();
        RiskGenius riskGenius = this.riskGenius;
        int iHashCode8 = riskGenius == null ? 0 : riskGenius.hashCode();
        String str = this.orderTrackId;
        return (((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + (str != null ? str.hashCode() : 0);
    }

    public final Validations getValidations() {
        Validations validations;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            validations = this.validations;
            int i4 = 34 / 0;
        } else {
            validations = this.validations;
        }
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return validations;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TreasuryOrderRequest getTreasuryOrder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        TreasuryOrderRequest treasuryOrderRequest = this.treasuryOrder;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return treasuryOrderRequest;
    }

    public final RiskGenius getRiskGenius() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.riskGenius;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<String>> getPlusData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<List<String>> list = this.plusData;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getOrderTrackId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.orderTrackId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FundsOrderRequest getFundsOrder() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FundsOrderRequest fundsOrderRequest = this.fundsOrder;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return fundsOrderRequest;
    }

    public final FixedIncomeOrderRequest getFixedIncomeOrder() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FixedIncomeOrderRequest fixedIncomeOrderRequest = this.fixedIncomeOrder;
        int i4 = i2 + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeOrderRequest;
    }

    public final CoeOrderRequest getCoeOrder() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CoeOrderRequest coeOrderRequest = this.coeOrder;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return coeOrderRequest;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderProductValidation)) {
            int i2 = FlutterError;
            int i3 = i2 + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        OrderProductValidation orderProductValidation = (OrderProductValidation) other;
        if (!Intrinsics.areEqual(this.additionalData, orderProductValidation.additionalData)) {
            int i7 = ColorUtilsCompanion + 119;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.validations, orderProductValidation.validations) || !Intrinsics.areEqual(this.fundsOrder, orderProductValidation.fundsOrder) || !Intrinsics.areEqual(this.fixedIncomeOrder, orderProductValidation.fixedIncomeOrder)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.treasuryOrder, orderProductValidation.treasuryOrder)) {
            int i9 = ColorUtilsCompanion + 67;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.coeOrder, orderProductValidation.coeOrder) || !Intrinsics.areEqual(this.plusData, orderProductValidation.plusData) || !Intrinsics.areEqual(this.riskGenius, orderProductValidation.riskGenius)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.orderTrackId, orderProductValidation.orderTrackId))) {
            return true;
        }
        int i11 = FlutterError + 67;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final OrderProductValidation copy(List<? extends List<String>> additionalData, Validations validations, FundsOrderRequest fundsOrder, FixedIncomeOrderRequest fixedIncomeOrder, TreasuryOrderRequest treasuryOrder, CoeOrderRequest coeOrder, List<? extends List<String>> plusData, RiskGenius riskGenius, String orderTrackId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(additionalData, "");
        Intrinsics.checkNotNullParameter(validations, "");
        Intrinsics.checkNotNullParameter(plusData, "");
        OrderProductValidation orderProductValidation = new OrderProductValidation(additionalData, validations, fundsOrder, fixedIncomeOrder, treasuryOrder, coeOrder, plusData, riskGenius, orderTrackId);
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return orderProductValidation;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderTrackId;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final RiskGenius component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskGenius riskGenius = this.riskGenius;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return riskGenius;
    }

    public final List<List<String>> component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<List<String>> list = this.plusData;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final CoeOrderRequest component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CoeOrderRequest coeOrderRequest = this.coeOrder;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return coeOrderRequest;
    }

    public final TreasuryOrderRequest component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        TreasuryOrderRequest treasuryOrderRequest = this.treasuryOrder;
        int i4 = i3 + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return treasuryOrderRequest;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrderProductValidation> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OrderProductValidation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 111;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return FlutterError(i);
            }
            FlutterError(i);
            throw null;
        }

        private static OrderProductValidation[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 103;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            OrderProductValidation[] orderProductValidationArr = new OrderProductValidation[i];
            int i6 = i3 + 45;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return orderProductValidationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OrderProductValidation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            OrderProductValidation orderProductValidationColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 93;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return orderProductValidationColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static OrderProductValidation ColorUtils(Parcel parcel) {
            FundsOrderRequest fundsOrderRequestCreateFromParcel;
            TreasuryOrderRequest treasuryOrderRequestCreateFromParcel;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.createStringArrayList());
            }
            ArrayList arrayList2 = arrayList;
            Validations validationsCreateFromParcel = Validations.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i4 = ColorUtils;
                int i5 = i4 + 7;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 57;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                fundsOrderRequestCreateFromParcel = null;
            } else {
                fundsOrderRequestCreateFromParcel = FundsOrderRequest.CREATOR.createFromParcel(parcel);
                int i9 = ColorUtils + 93;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
            FundsOrderRequest fundsOrderRequest = fundsOrderRequestCreateFromParcel;
            FixedIncomeOrderRequest fixedIncomeOrderRequestCreateFromParcel = parcel.readInt() == 0 ? null : FixedIncomeOrderRequest.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                int i11 = FlutterError + 13;
                ColorUtils = i11 % 128;
                if (i11 % 2 != 0) {
                    riskGenius.hashCode();
                    throw null;
                }
                treasuryOrderRequestCreateFromParcel = null;
            } else {
                treasuryOrderRequestCreateFromParcel = TreasuryOrderRequest.CREATOR.createFromParcel(parcel);
            }
            TreasuryOrderRequest treasuryOrderRequest = treasuryOrderRequestCreateFromParcel;
            CoeOrderRequest coeOrderRequestCreateFromParcel = parcel.readInt() == 0 ? null : CoeOrderRequest.CREATOR.createFromParcel(parcel);
            int i12 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i12);
            for (int i13 = 0; i13 != i12; i13++) {
                arrayList3.add(parcel.createStringArrayList());
            }
            return new OrderProductValidation(arrayList2, validationsCreateFromParcel, fundsOrderRequest, fixedIncomeOrderRequestCreateFromParcel, treasuryOrderRequest, coeOrderRequestCreateFromParcel, arrayList3, parcel.readInt() != 0 ? RiskGenius.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }
    }

    public final FixedIncomeOrderRequest component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        FixedIncomeOrderRequest fixedIncomeOrderRequest = this.fixedIncomeOrder;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return fixedIncomeOrderRequest;
    }

    public final FundsOrderRequest component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fundsOrder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Validations component2() {
        Validations validations;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            validations = this.validations;
            int i4 = 65 / 0;
        } else {
            validations = this.validations;
        }
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 37 / 0;
        }
        return validations;
    }

    public final List<List<String>> component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderProductValidation copy$default(OrderProductValidation orderProductValidation, List list, Validations validations, FundsOrderRequest fundsOrderRequest, FixedIncomeOrderRequest fixedIncomeOrderRequest, TreasuryOrderRequest treasuryOrderRequest, CoeOrderRequest coeOrderRequest, List list2, RiskGenius riskGenius, String str, int i, Object obj) {
        List list3;
        Validations validations2;
        List list4;
        RiskGenius riskGenius2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list3 = orderProductValidation.additionalData;
        } else {
            list3 = list;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                Validations validations3 = orderProductValidation.validations;
                obj2.hashCode();
                throw null;
            }
            validations2 = orderProductValidation.validations;
        } else {
            validations2 = validations;
        }
        FundsOrderRequest fundsOrderRequest2 = (i & 4) != 0 ? orderProductValidation.fundsOrder : fundsOrderRequest;
        FixedIncomeOrderRequest fixedIncomeOrderRequest2 = (i & 8) != 0 ? orderProductValidation.fixedIncomeOrder : fixedIncomeOrderRequest;
        TreasuryOrderRequest treasuryOrderRequest2 = (i & 16) != 0 ? orderProductValidation.treasuryOrder : treasuryOrderRequest;
        CoeOrderRequest coeOrderRequest2 = (i & 32) != 0 ? orderProductValidation.coeOrder : coeOrderRequest;
        if ((i & 64) != 0) {
            list4 = orderProductValidation.plusData;
            int i6 = FlutterError + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            list4 = list2;
        }
        if ((i & 128) != 0) {
            int i8 = FlutterError + 109;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                RiskGenius riskGenius3 = orderProductValidation.riskGenius;
                obj2.hashCode();
                throw null;
            }
            riskGenius2 = orderProductValidation.riskGenius;
        } else {
            riskGenius2 = riskGenius;
        }
        return orderProductValidation.copy(list3, validations2, fundsOrderRequest2, fixedIncomeOrderRequest2, treasuryOrderRequest2, coeOrderRequest2, list4, riskGenius2, (i & 256) != 0 ? orderProductValidation.orderTrackId : str);
    }

    static {
        int i = IsEnabledMessage + 9;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
