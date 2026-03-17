package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0017J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0017J\u0010\u0010#\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010(J¨\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b8\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b9\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b:\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b=\u0010\u0017R\u001a\u0010\f\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b>\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b?\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b@\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010E\u001a\u0004\bF\u0010(R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010E\u001a\u0004\bG\u0010("}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequest;", "Lbr/com/xpinc/pix/pix_service/model/OtpAuthRequest;", "", "fingerprintSessionId", "", "amount", "amountWithdraw", "comments", "correlationId", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "purpose", "thirdpartyTaxIdNumber", "otpCode", Constants.REASON, "scheduleDate", "", "duplicatedAmountConfirmed", "useOverdraft", "amountOverdraft", "amountOverdraftBefore", "<init>", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "component7", "component8", "component9", "component10", "component11", "()Z", "component12", "()Ljava/lang/Boolean;", "component13", "()Ljava/lang/Double;", "component14", "copy", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequest;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFingerprintSessionId", "D", "getAmount", "getAmountWithdraw", "getComments", "getCorrelationId", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "getPurpose", "getThirdpartyTaxIdNumber", "getOtpCode", "getReason", "getScheduleDate", "Z", "getDuplicatedAmountConfirmed", "Ljava/lang/Boolean;", "getUseOverdraft", "Ljava/lang/Double;", "getAmountOverdraft", "getAmountOverdraftBefore"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionValidationRequest extends OtpAuthRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final double amount;
    private final Double amountOverdraft;
    private final Double amountOverdraftBefore;
    private final double amountWithdraw;
    private final String comments;
    private final String correlationId;
    private final boolean duplicatedAmountConfirmed;
    private final String fingerprintSessionId;
    private final String otpCode;
    private final PixQrCodePurposeResponse purpose;
    private final String reason;
    private final String scheduleDate;
    private final String thirdpartyTaxIdNumber;
    private final Boolean useOverdraft;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixTransactionValidationRequest(String str, double d, double d2, String str2, String str3, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, boolean z, Boolean bool, Double d3, Double d4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        boolean z2;
        Boolean bool2;
        Double dValueOf;
        String str10 = (i & 64) != 0 ? null : str4;
        if ((i & 256) != 0) {
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str8 = null;
        } else {
            str8 = str6;
        }
        if ((i & 512) != 0) {
            int i5 = ColorUtils + 123;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 30 / 0;
            }
            str9 = null;
        } else {
            str9 = str7;
        }
        if ((i & 1024) != 0) {
            int i7 = IsEnabledMessageCompanion + 123;
            int i8 = i7 % 128;
            ColorUtils = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 91;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i & 2048) != 0) {
            int i13 = IsEnabledMessageCompanion + 65;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            bool2 = Boolean.FALSE;
        } else {
            bool2 = bool;
        }
        Double dValueOf2 = (i & 4096) != 0 ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : d3;
        if ((i & 8192) != 0) {
            int i15 = ColorUtils + 77;
            IsEnabledMessageCompanion = i15 % 128;
            int i16 = i15 % 2;
            int i17 = 2 % 2;
            dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d4;
        }
        this(str, d, d2, str2, str3, pixQrCodePurposeResponse, str10, str5, str8, str9, z2, bool2, dValueOf2, dValueOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixTransactionValidationRequest(String str, double d, double d2, String str2, String str3, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, boolean z, Boolean bool, Double d3, Double d4) {
        super(str5);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(pixQrCodePurposeResponse, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.fingerprintSessionId = str;
        this.amount = d;
        this.amountWithdraw = d2;
        this.comments = str2;
        this.correlationId = str3;
        this.purpose = pixQrCodePurposeResponse;
        this.thirdpartyTaxIdNumber = str4;
        this.otpCode = str5;
        this.reason = str6;
        this.scheduleDate = str7;
        this.duplicatedAmountConfirmed = z;
        this.useOverdraft = bool;
        this.amountOverdraft = d3;
        this.amountOverdraftBefore = d4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        double d = this.amount;
        double d2 = this.amountWithdraw;
        String str2 = this.comments;
        String str3 = this.correlationId;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        String str4 = this.thirdpartyTaxIdNumber;
        String str5 = this.otpCode;
        String str6 = this.reason;
        String str7 = this.scheduleDate;
        boolean z = this.duplicatedAmountConfirmed;
        Boolean bool = this.useOverdraft;
        Double d3 = this.amountOverdraft;
        Double d4 = this.amountOverdraftBefore;
        StringBuilder sb = new StringBuilder("PixTransactionValidationRequest(fingerprintSessionId=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", amountWithdraw=");
        sb.append(d2);
        sb.append(", comments=");
        sb.append(str2);
        sb.append(", correlationId=");
        sb.append(str3);
        sb.append(", purpose=");
        sb.append(pixQrCodePurposeResponse);
        sb.append(", thirdpartyTaxIdNumber=");
        sb.append(str4);
        sb.append(", otpCode=");
        sb.append(str5);
        sb.append(", reason=");
        sb.append(str6);
        sb.append(", scheduleDate=");
        sb.append(str7);
        sb.append(", duplicatedAmountConfirmed=");
        sb.append(z);
        sb.append(", useOverdraft=");
        sb.append(bool);
        sb.append(", amountOverdraft=");
        sb.append(d3);
        sb.append(", amountOverdraftBefore=");
        sb.append(d4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.fingerprintSessionId.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.amountWithdraw);
        int iHashCode3 = this.comments.hashCode();
        int iHashCode4 = this.correlationId.hashCode();
        int iHashCode5 = this.purpose.hashCode();
        String str = this.thirdpartyTaxIdNumber;
        int iHashCode6 = str == null ? 0 : str.hashCode();
        int iHashCode7 = this.otpCode.hashCode();
        String str2 = this.reason;
        int iHashCode8 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.scheduleDate;
        int iHashCode9 = str3 == null ? 0 : str3.hashCode();
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.duplicatedAmountConfirmed);
        Boolean bool = this.useOverdraft;
        if (bool == null) {
            int i2 = ColorUtils + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        Double d = this.amountOverdraft;
        int iHashCode10 = d == null ? 0 : d.hashCode();
        Double d2 = this.amountOverdraftBefore;
        return (((((((((((((((((((((((((iHashCode2 * 31) + iM) * 31) + iM2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iM3) * 31) + iHashCode) * 31) + iHashCode10) * 31) + (d2 != null ? d2.hashCode() : 0);
    }

    public final Boolean getUseOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.useOverdraft;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getThirdpartyTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.thirdpartyTaxIdNumber;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public final String getScheduleDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.scheduleDate;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getReason() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.reason;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final PixQrCodePurposeResponse getPurpose() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.purpose;
        }
        throw null;
    }

    @Override // br.com.xpinc.pix.pix_service.model.OtpAuthRequest
    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.otpCode;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getDuplicatedAmountConfirmed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.duplicatedAmountConfirmed;
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.correlationId;
        int i4 = i3 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getComments() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.comments;
            int i4 = 15 / 0;
        } else {
            str = this.comments;
        }
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final double getAmountWithdraw() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amountWithdraw;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAmountOverdraftBefore() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            d = this.amountOverdraftBefore;
            int i4 = 3 / 0;
        } else {
            d = this.amountOverdraftBefore;
        }
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double getAmountOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraft;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.amount;
        int i4 = i2 + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixTransactionValidationRequest)) {
            return false;
        }
        PixTransactionValidationRequest pixTransactionValidationRequest = (PixTransactionValidationRequest) other;
        if (!Intrinsics.areEqual(this.fingerprintSessionId, pixTransactionValidationRequest.fingerprintSessionId) || Double.compare(this.amount, pixTransactionValidationRequest.amount) != 0) {
            return false;
        }
        if (Double.compare(this.amountWithdraw, pixTransactionValidationRequest.amountWithdraw) != 0) {
            int i4 = ColorUtils + 51;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.comments, pixTransactionValidationRequest.comments) || !Intrinsics.areEqual(this.correlationId, pixTransactionValidationRequest.correlationId) || this.purpose != pixTransactionValidationRequest.purpose || !Intrinsics.areEqual(this.thirdpartyTaxIdNumber, pixTransactionValidationRequest.thirdpartyTaxIdNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.otpCode, pixTransactionValidationRequest.otpCode)) {
            int i5 = IsEnabledMessageCompanion + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.reason, pixTransactionValidationRequest.reason) || !Intrinsics.areEqual(this.scheduleDate, pixTransactionValidationRequest.scheduleDate)) {
            return false;
        }
        if (this.duplicatedAmountConfirmed != pixTransactionValidationRequest.duplicatedAmountConfirmed) {
            int i7 = ColorUtils + 57;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.useOverdraft, pixTransactionValidationRequest.useOverdraft) || !Intrinsics.areEqual((Object) this.amountOverdraft, (Object) pixTransactionValidationRequest.amountOverdraft)) {
            return false;
        }
        if (!(!Intrinsics.areEqual((Object) this.amountOverdraftBefore, (Object) pixTransactionValidationRequest.amountOverdraftBefore))) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 63;
        int i9 = i8 % 128;
        ColorUtils = i9;
        int i10 = i8 % 2;
        int i11 = i9 + 65;
        IsEnabledMessageCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 49 / 0;
        }
        return false;
    }

    public final PixTransactionValidationRequest copy(String fingerprintSessionId, double amount, double amountWithdraw, String comments, String correlationId, PixQrCodePurposeResponse purpose, String thirdpartyTaxIdNumber, String otpCode, String reason, String scheduleDate, boolean duplicatedAmountConfirmed, Boolean useOverdraft, Double amountOverdraft, Double amountOverdraftBefore) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(comments, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(purpose, "");
        Intrinsics.checkNotNullParameter(otpCode, "");
        PixTransactionValidationRequest pixTransactionValidationRequest = new PixTransactionValidationRequest(fingerprintSessionId, amount, amountWithdraw, comments, correlationId, purpose, thirdpartyTaxIdNumber, otpCode, reason, scheduleDate, duplicatedAmountConfirmed, useOverdraft, amountOverdraft, amountOverdraftBefore);
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixTransactionValidationRequest;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.reason;
        int i4 = i2 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otpCode;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.thirdpartyTaxIdNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixQrCodePurposeResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
        return pixQrCodePurposeResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.comments;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amountWithdraw;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.amount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.amountOverdraftBefore;
        int i4 = i2 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final Double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraft;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Boolean component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.useOverdraft;
        }
        throw null;
    }

    public final boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.duplicatedAmountConfirmed;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.scheduleDate;
        int i5 = i2 + 123;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixTransactionValidationRequest copy$default(PixTransactionValidationRequest pixTransactionValidationRequest, String str, double d, double d2, String str2, String str3, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, boolean z, Boolean bool, Double d3, Double d4, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        boolean z2;
        Boolean bool2;
        Double d5;
        Double d6;
        int i2 = 2 % 2;
        String str11 = (i & 1) != 0 ? pixTransactionValidationRequest.fingerprintSessionId : str;
        double d7 = (i & 2) != 0 ? pixTransactionValidationRequest.amount : d;
        double d8 = (i & 4) != 0 ? pixTransactionValidationRequest.amountWithdraw : d2;
        if ((i & 8) != 0) {
            int i3 = ColorUtils + 5;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str8 = pixTransactionValidationRequest.comments;
                int i4 = 65 / 0;
            } else {
                str8 = pixTransactionValidationRequest.comments;
            }
        } else {
            str8 = str2;
        }
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str9 = pixTransactionValidationRequest.correlationId;
        } else {
            str9 = str3;
        }
        PixQrCodePurposeResponse pixQrCodePurposeResponse2 = (i & 32) != 0 ? pixTransactionValidationRequest.purpose : pixQrCodePurposeResponse;
        String str12 = (i & 64) != 0 ? pixTransactionValidationRequest.thirdpartyTaxIdNumber : str4;
        String str13 = (i & 128) != 0 ? pixTransactionValidationRequest.otpCode : str5;
        String str14 = (i & 256) != 0 ? pixTransactionValidationRequest.reason : str6;
        if ((i & 512) != 0) {
            String str15 = pixTransactionValidationRequest.scheduleDate;
            int i7 = ColorUtils + 61;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str10 = str15;
        } else {
            str10 = str7;
        }
        boolean z3 = (i & 1024) != 0 ? pixTransactionValidationRequest.duplicatedAmountConfirmed : z;
        if ((i & 2048) != 0) {
            Boolean bool3 = pixTransactionValidationRequest.useOverdraft;
            int i9 = ColorUtils + 61;
            z2 = z3;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 4 / 2;
            }
            bool2 = bool3;
        } else {
            z2 = z3;
            bool2 = bool;
        }
        Double d9 = (i & 4096) != 0 ? pixTransactionValidationRequest.amountOverdraft : d3;
        if ((i & 8192) != 0) {
            int i11 = ColorUtils + 81;
            d5 = d9;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            d6 = pixTransactionValidationRequest.amountOverdraftBefore;
        } else {
            d5 = d9;
            d6 = d4;
        }
        return pixTransactionValidationRequest.copy(str11, d7, d8, str8, str9, pixQrCodePurposeResponse2, str12, str13, str14, str10, z2, bool2, d5, d6);
    }
}
