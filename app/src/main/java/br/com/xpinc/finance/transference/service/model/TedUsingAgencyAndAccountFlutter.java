package br.com.xpinc.finance.transference.service.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0080\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b0\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b1\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b2\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b8\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b9\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b\u000f\u0010\""}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "", "", "transferenceValue", "", "correlationId", "receiptComment", "requesterFingerPrint", "transferenceDate", "Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;", "beneficiary", "", "useOverdraft", "amountOverdraft", "amountOverdraftBefore", "isToSameOwnership", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Z)V", "toJson", "()Ljava/lang/String;", "component1", "()D", "component2", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;", "component7", "()Ljava/lang/Boolean;", "component8", "()Ljava/lang/Double;", "component9", "component10", "()Z", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Z)Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getTransferenceValue", "Ljava/lang/String;", "getCorrelationId", "getReceiptComment", "getRequesterFingerPrint", "getTransferenceDate", "Lbr/com/xpinc/finance/transference/service/model/BeneficiaryTed;", "getBeneficiary", "Ljava/lang/Boolean;", "getUseOverdraft", "Ljava/lang/Double;", "getAmountOverdraft", "getAmountOverdraftBefore", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TedUsingAgencyAndAccountFlutter {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Double amountOverdraft;
    private final Double amountOverdraftBefore;
    private final BeneficiaryTed beneficiary;
    private final String correlationId;
    private final boolean isToSameOwnership;
    private final String receiptComment;
    private final String requesterFingerPrint;
    private final String transferenceDate;
    private final double transferenceValue;
    private final Boolean useOverdraft;

    public TedUsingAgencyAndAccountFlutter(double d, String str, String str2, String str3, String str4, BeneficiaryTed beneficiaryTed, Boolean bool, Double d2, Double d3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(beneficiaryTed, "");
        this.transferenceValue = d;
        this.correlationId = str;
        this.receiptComment = str2;
        this.requesterFingerPrint = str3;
        this.transferenceDate = str4;
        this.beneficiary = beneficiaryTed;
        this.useOverdraft = bool;
        this.amountOverdraft = d2;
        this.amountOverdraftBefore = d3;
        this.isToSameOwnership = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TedUsingAgencyAndAccountFlutter(double d, String str, String str2, String str3, String str4, BeneficiaryTed beneficiaryTed, Boolean bool, Double d2, Double d3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        Boolean bool2;
        Double dValueOf;
        Double d4;
        String str6 = (i & 4) != 0 ? null : str2;
        if ((i & 8) != 0) {
            int i2 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        String str7 = (i & 16) != 0 ? null : str4;
        if ((i & 64) != 0) {
            int i3 = IsEnabledMessageCompanion + 27;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessageCompanion + 81;
            ColorUtils = i5 % 128;
            dValueOf = i5 % 2 == 0 ? Double.valueOf(1.0d) : Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d2;
        }
        if ((i & 256) != 0) {
            Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            int i6 = IsEnabledMessageCompanion + 31;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            d4 = dValueOf2;
        } else {
            d4 = d3;
        }
        this(d, str, str6, str5, str7, beneficiaryTed, bool2, dValueOf, d4, z);
    }

    public final String toJson() throws JSONException {
        int i = 2 % 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("transferenceValue", this.transferenceValue);
        jSONObject.put("correlationId", this.correlationId);
        jSONObject.put("receiptComment", this.receiptComment);
        jSONObject.put("requesterFingerPrint", this.requesterFingerPrint);
        jSONObject.put("transferenceDate", this.transferenceDate);
        jSONObject.put("beneficiary", this.beneficiary.toJson());
        jSONObject.put("useOverdraft", this.useOverdraft);
        jSONObject.put("amountOverdraft", this.amountOverdraft);
        jSONObject.put("amountOverdraftBefore", this.amountOverdraftBefore);
        jSONObject.put("isToSameOwnership", this.isToSameOwnership);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.transferenceValue;
        String str = this.correlationId;
        String str2 = this.receiptComment;
        String str3 = this.requesterFingerPrint;
        String str4 = this.transferenceDate;
        BeneficiaryTed beneficiaryTed = this.beneficiary;
        Boolean bool = this.useOverdraft;
        Double d2 = this.amountOverdraft;
        Double d3 = this.amountOverdraftBefore;
        boolean z = this.isToSameOwnership;
        StringBuilder sb = new StringBuilder("TedUsingAgencyAndAccountFlutter(transferenceValue=");
        sb.append(d);
        sb.append(", correlationId=");
        sb.append(str);
        sb.append(", receiptComment=");
        sb.append(str2);
        sb.append(", requesterFingerPrint=");
        sb.append(str3);
        sb.append(", transferenceDate=");
        sb.append(str4);
        sb.append(", beneficiary=");
        sb.append(beneficiaryTed);
        sb.append(", useOverdraft=");
        sb.append(bool);
        sb.append(", amountOverdraft=");
        sb.append(d2);
        sb.append(", amountOverdraftBefore=");
        sb.append(d3);
        sb.append(", isToSameOwnership=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isToSameOwnership() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isToSameOwnership;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.transferenceValue);
        int iHashCode3 = this.correlationId.hashCode();
        String str = this.receiptComment;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.requesterFingerPrint;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.transferenceDate;
        if (str3 == null) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int iHashCode7 = this.beneficiary.hashCode();
        Boolean bool = this.useOverdraft;
        int iHashCode8 = bool == null ? 0 : bool.hashCode();
        Double d = this.amountOverdraft;
        if (d == null) {
            int i4 = ColorUtils + 101;
            IsEnabledMessageCompanion = i4 % 128;
            iHashCode2 = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.amountOverdraftBefore;
        if (d2 != null) {
            int i5 = IsEnabledMessageCompanion + 31;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode4 = d2.hashCode();
        }
        return (((((((((((((((((iM * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isToSameOwnership);
    }

    public final Boolean getUseOverdraft() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.useOverdraft;
        int i4 = i3 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return bool;
    }

    public final double getTransferenceValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transferenceValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTransferenceDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transferenceDate;
        }
        throw null;
    }

    public final String getRequesterFingerPrint() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requesterFingerPrint;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiptComment() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiptComment;
        int i5 = i2 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final BeneficiaryTed getBeneficiary() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        BeneficiaryTed beneficiaryTed = this.beneficiary;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryTed;
    }

    public final Double getAmountOverdraftBefore() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.amountOverdraftBefore;
            int i4 = 61 / 0;
        } else {
            d = this.amountOverdraftBefore;
        }
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAmountOverdraft() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.amountOverdraft;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof TedUsingAgencyAndAccountFlutter)) {
            return false;
        }
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter = (TedUsingAgencyAndAccountFlutter) other;
        if (Double.compare(this.transferenceValue, tedUsingAgencyAndAccountFlutter.transferenceValue) != 0 || !Intrinsics.areEqual(this.correlationId, tedUsingAgencyAndAccountFlutter.correlationId) || !Intrinsics.areEqual(this.receiptComment, tedUsingAgencyAndAccountFlutter.receiptComment) || (!Intrinsics.areEqual(this.requesterFingerPrint, tedUsingAgencyAndAccountFlutter.requesterFingerPrint))) {
            return false;
        }
        if (!Intrinsics.areEqual(this.transferenceDate, tedUsingAgencyAndAccountFlutter.transferenceDate)) {
            int i3 = ColorUtils + 31;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.beneficiary, tedUsingAgencyAndAccountFlutter.beneficiary)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.useOverdraft, tedUsingAgencyAndAccountFlutter.useOverdraft)) {
            int i4 = ColorUtils + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual((Object) this.amountOverdraft, (Object) tedUsingAgencyAndAccountFlutter.amountOverdraft)) {
            int i5 = ColorUtils + 91;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!Intrinsics.areEqual((Object) this.amountOverdraftBefore, (Object) tedUsingAgencyAndAccountFlutter.amountOverdraftBefore)) {
            return false;
        }
        if (this.isToSameOwnership != tedUsingAgencyAndAccountFlutter.isToSameOwnership) {
            int i6 = ColorUtils + 55;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = ColorUtils + 33;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final TedUsingAgencyAndAccountFlutter copy(double transferenceValue, String correlationId, String receiptComment, String requesterFingerPrint, String transferenceDate, BeneficiaryTed beneficiary, Boolean useOverdraft, Double amountOverdraft, Double amountOverdraftBefore, boolean isToSameOwnership) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(beneficiary, "");
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter = new TedUsingAgencyAndAccountFlutter(transferenceValue, correlationId, receiptComment, requesterFingerPrint, transferenceDate, beneficiary, useOverdraft, amountOverdraft, amountOverdraftBefore, isToSameOwnership);
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return tedUsingAgencyAndAccountFlutter;
        }
        throw null;
    }

    public final Double component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraftBefore;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraft;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.useOverdraft;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final BeneficiaryTed component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BeneficiaryTed beneficiaryTed = this.beneficiary;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return beneficiaryTed;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transferenceDate;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.requesterFingerPrint;
        int i4 = i2 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.receiptComment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isToSameOwnership;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final double component1() {
        double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            d = this.transferenceValue;
            int i4 = 38 / 0;
        } else {
            d = this.transferenceValue;
        }
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static /* synthetic */ TedUsingAgencyAndAccountFlutter copy$default(TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutter, double d, String str, String str2, String str3, String str4, BeneficiaryTed beneficiaryTed, Boolean bool, Double d2, Double d3, boolean z, int i, Object obj) {
        String str5;
        String str6;
        BeneficiaryTed beneficiaryTed2;
        Boolean bool2;
        boolean z2;
        int i2 = 2 % 2;
        double d4 = (i & 1) != 0 ? tedUsingAgencyAndAccountFlutter.transferenceValue : d;
        String str7 = (i & 2) != 0 ? tedUsingAgencyAndAccountFlutter.correlationId : str;
        String str8 = (i & 4) != 0 ? tedUsingAgencyAndAccountFlutter.receiptComment : str2;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessageCompanion + 103;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            str5 = tedUsingAgencyAndAccountFlutter.requesterFingerPrint;
            int i6 = i4 + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str5 = str3;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtils + 93;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                String str9 = tedUsingAgencyAndAccountFlutter.transferenceDate;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str6 = tedUsingAgencyAndAccountFlutter.transferenceDate;
        } else {
            str6 = str4;
        }
        if ((i & 32) != 0) {
            int i9 = ColorUtils + 19;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            beneficiaryTed2 = tedUsingAgencyAndAccountFlutter.beneficiary;
        } else {
            beneficiaryTed2 = beneficiaryTed;
        }
        if ((i & 64) != 0) {
            int i11 = ColorUtils + 49;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            bool2 = tedUsingAgencyAndAccountFlutter.useOverdraft;
        } else {
            bool2 = bool;
        }
        Double d5 = (i & 128) != 0 ? tedUsingAgencyAndAccountFlutter.amountOverdraft : d2;
        Double d6 = (i & 256) != 0 ? tedUsingAgencyAndAccountFlutter.amountOverdraftBefore : d3;
        if ((i & 512) != 0) {
            int i13 = ColorUtils + 25;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            z2 = tedUsingAgencyAndAccountFlutter.isToSameOwnership;
        } else {
            z2 = z;
        }
        return tedUsingAgencyAndAccountFlutter.copy(d4, str7, str8, str5, str6, beneficiaryTed2, bool2, d5, d6, z2);
    }
}
