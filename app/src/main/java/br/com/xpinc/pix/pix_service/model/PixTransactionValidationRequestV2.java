package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BÙ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001eJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001eJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001eJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b4\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010\u001eJ\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010\u001eJô\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010:\u001a\u00020\u00152\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010=\u001a\u00020<HÖ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b?\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010@\u001a\u0004\bB\u0010\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bC\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010\"R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010D\u001a\u0004\bF\u0010\"R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bH\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bI\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bJ\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010@\u001a\u0004\bK\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010@\u001a\u0004\bL\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bM\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010@\u001a\u0004\bN\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bO\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010@\u001a\u0004\bP\u0010\u001eR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010Q\u001a\u0004\bR\u0010/R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010S\u001a\u0004\bT\u00101R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010U\u001a\u0004\bV\u00103R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010U\u001a\u0004\bW\u00103R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\bX\u0010\u001eR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010@\u001a\u0004\bY\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequestV2;", "", "", "fingerprintSessionId", "correlationId", "parentCorrelationId", "", "amount", "amountWithdraw", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "purpose", "thirdPartyTaxIdNumber", "endToEndId", "comments", Constants.REASON, "scheduleDate", Constants.KEY, "qrCode", "thirdPartyAccount", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "paymentType", "", "useOverdraft", "amountOverdraft", "amountOverdraftBefore", "receiverFullName", "receiverIspbNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "component5", "component6", "()Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "()Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "component16", "()Ljava/lang/Boolean;", "component17", "()Ljava/lang/Double;", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixTransactionValidationRequestV2;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFingerprintSessionId", "getCorrelationId", "getParentCorrelationId", "D", "getAmount", "getAmountWithdraw", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "getPurpose", "getThirdPartyTaxIdNumber", "getEndToEndId", "getComments", "getReason", "getScheduleDate", "getKey", "getQrCode", "getThirdPartyAccount", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "getPaymentType", "Ljava/lang/Boolean;", "getUseOverdraft", "Ljava/lang/Double;", "getAmountOverdraft", "getAmountOverdraftBefore", "getReceiverFullName", "getReceiverIspbNumber"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionValidationRequestV2 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final double amount;
    private final Double amountOverdraft;
    private final Double amountOverdraftBefore;
    private final double amountWithdraw;
    private final String comments;
    private final String correlationId;
    private final String endToEndId;
    private final String fingerprintSessionId;
    private final String key;
    private final String parentCorrelationId;
    private final PaymentType paymentType;
    private final PixQrCodePurposeResponse purpose;
    private final String qrCode;
    private final String reason;
    private final String receiverFullName;
    private final String receiverIspbNumber;
    private final String scheduleDate;
    private final String thirdPartyAccount;
    private final String thirdPartyTaxIdNumber;
    private final Boolean useOverdraft;

    public PixTransactionValidationRequestV2(String str, String str2, String str3, double d, double d2, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, PaymentType paymentType, Boolean bool, Double d3, Double d4, String str12, String str13) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(pixQrCodePurposeResponse, "");
        Intrinsics.checkNotNullParameter(str6, "");
        this.fingerprintSessionId = str;
        this.correlationId = str2;
        this.parentCorrelationId = str3;
        this.amount = d;
        this.amountWithdraw = d2;
        this.purpose = pixQrCodePurposeResponse;
        this.thirdPartyTaxIdNumber = str4;
        this.endToEndId = str5;
        this.comments = str6;
        this.reason = str7;
        this.scheduleDate = str8;
        this.key = str9;
        this.qrCode = str10;
        this.thirdPartyAccount = str11;
        this.paymentType = paymentType;
        this.useOverdraft = bool;
        this.amountOverdraft = d3;
        this.amountOverdraftBefore = d4;
        this.receiverFullName = str12;
        this.receiverIspbNumber = str13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixTransactionValidationRequestV2(String str, String str2, String str3, double d, double d2, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, PaymentType paymentType, Boolean bool, Double d3, Double d4, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str14;
        String str15;
        String str16;
        Double dValueOf;
        String str17 = (i & 4) != 0 ? null : str3;
        if ((i & 64) != 0) {
            int i2 = FlutterError + 63;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 75 / 0;
            }
            int i4 = 2 % 2;
            str14 = null;
        } else {
            str14 = str4;
        }
        if ((i & 512) != 0) {
            int i5 = 2 % 2;
            str15 = null;
        } else {
            str15 = str7;
        }
        String str18 = (i & 1024) != 0 ? null : str8;
        if ((i & 2048) != 0) {
            int i6 = ColorUtils + 83;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str16 = null;
        } else {
            str16 = str9;
        }
        String str19 = (i & 4096) != 0 ? null : str10;
        Boolean bool2 = (32768 & i) != 0 ? Boolean.FALSE : bool;
        if ((65536 & i) != 0) {
            int i9 = FlutterError + 13;
            ColorUtils = i9 % 128;
            dValueOf = i9 % 2 != 0 ? Double.valueOf(1.0d) : Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        } else {
            dValueOf = d3;
        }
        this(str, str2, str17, d, d2, pixQrCodePurposeResponse, str14, str5, str6, str15, str18, str16, str19, str11, paymentType, bool2, dValueOf, (131072 & i) != 0 ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : d4, (262144 & i) != 0 ? null : str12, (i & 524288) != 0 ? null : str13);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        String str2 = this.correlationId;
        String str3 = this.parentCorrelationId;
        double d = this.amount;
        double d2 = this.amountWithdraw;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        String str4 = this.thirdPartyTaxIdNumber;
        String str5 = this.endToEndId;
        String str6 = this.comments;
        String str7 = this.reason;
        String str8 = this.scheduleDate;
        String str9 = this.key;
        String str10 = this.qrCode;
        String str11 = this.thirdPartyAccount;
        PaymentType paymentType = this.paymentType;
        Boolean bool = this.useOverdraft;
        Double d3 = this.amountOverdraft;
        Double d4 = this.amountOverdraftBefore;
        String str12 = this.receiverFullName;
        String str13 = this.receiverIspbNumber;
        StringBuilder sb = new StringBuilder("PixTransactionValidationRequestV2(fingerprintSessionId=");
        sb.append(str);
        sb.append(", correlationId=");
        sb.append(str2);
        sb.append(", parentCorrelationId=");
        sb.append(str3);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", amountWithdraw=");
        sb.append(d2);
        sb.append(", purpose=");
        sb.append(pixQrCodePurposeResponse);
        sb.append(", thirdPartyTaxIdNumber=");
        sb.append(str4);
        sb.append(", endToEndId=");
        sb.append(str5);
        sb.append(", comments=");
        sb.append(str6);
        sb.append(", reason=");
        sb.append(str7);
        sb.append(", scheduleDate=");
        sb.append(str8);
        sb.append(", key=");
        sb.append(str9);
        sb.append(", qrCode=");
        sb.append(str10);
        sb.append(", thirdPartyAccount=");
        sb.append(str11);
        sb.append(", paymentType=");
        sb.append(paymentType);
        sb.append(", useOverdraft=");
        sb.append(bool);
        sb.append(", amountOverdraft=");
        sb.append(d3);
        sb.append(", amountOverdraftBefore=");
        sb.append(d4);
        sb.append(", receiverFullName=");
        sb.append(str12);
        sb.append(", receiverIspbNumber=");
        sb.append(str13);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i;
        int iHashCode6;
        int i2;
        int iHashCode7;
        int i3 = 2 % 2;
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        int iHashCode8 = this.fingerprintSessionId.hashCode();
        int iHashCode9 = this.correlationId.hashCode();
        String str = this.parentCorrelationId;
        if (str == null) {
            int i6 = ColorUtils + 107;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.amountWithdraw);
        int iHashCode10 = this.purpose.hashCode();
        String str2 = this.thirdPartyTaxIdNumber;
        if (str2 == null) {
            int i8 = ColorUtils + 83;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.endToEndId;
        if (str3 == null) {
            int i10 = ColorUtils + 87;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str3.hashCode();
        }
        int iHashCode11 = this.comments.hashCode();
        String str4 = this.reason;
        if (str4 == null) {
            int i12 = ColorUtils + 27;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str4.hashCode();
        }
        String str5 = this.scheduleDate;
        int iHashCode12 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.key;
        if (str6 == null) {
            int i14 = ColorUtils + 21;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str6.hashCode();
        }
        String str7 = this.qrCode;
        int iHashCode13 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.thirdPartyAccount;
        if (str8 == null) {
            int i16 = FlutterError + 45;
            i = iHashCode13;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            iHashCode6 = 0;
        } else {
            i = iHashCode13;
            iHashCode6 = str8.hashCode();
        }
        PaymentType paymentType = this.paymentType;
        int iHashCode14 = paymentType == null ? 0 : paymentType.hashCode();
        Boolean bool = this.useOverdraft;
        int iHashCode15 = bool == null ? 0 : bool.hashCode();
        Double d = this.amountOverdraft;
        int iHashCode16 = d == null ? 0 : d.hashCode();
        Double d2 = this.amountOverdraftBefore;
        if (d2 == null) {
            int i18 = FlutterError + 15;
            i2 = iHashCode14;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            iHashCode7 = 0;
        } else {
            i2 = iHashCode14;
            iHashCode7 = d2.hashCode();
        }
        String str9 = this.receiverFullName;
        int iHashCode17 = str9 == null ? 0 : str9.hashCode();
        String str10 = this.receiverIspbNumber;
        return (((((((((((((((((((((((((((((((((((((iHashCode8 * 31) + iHashCode9) * 31) + iHashCode) * 31) + iM) * 31) + iM2) * 31) + iHashCode10) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode11) * 31) + iHashCode4) * 31) + iHashCode12) * 31) + iHashCode5) * 31) + i) * 31) + iHashCode6) * 31) + i2) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode7) * 31) + iHashCode17) * 31) + (str10 != null ? str10.hashCode() : 0);
    }

    public final Boolean getUseOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.useOverdraft;
        int i4 = i2 + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final String getThirdPartyTaxIdNumber() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.thirdPartyTaxIdNumber;
        int i4 = i3 + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getThirdPartyAccount() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.thirdPartyAccount;
            int i4 = 89 / 0;
        } else {
            str = this.thirdPartyAccount;
        }
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getScheduleDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.scheduleDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getReceiverIspbNumber() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.receiverIspbNumber;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverFullName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.receiverFullName;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReason() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.reason;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public final String getQrCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.qrCode;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public final PixQrCodePurposeResponse getPurpose() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        int i4 = i2 + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixQrCodePurposeResponse;
    }

    public final PaymentType getPaymentType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PaymentType paymentType = this.paymentType;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return paymentType;
        }
        throw null;
    }

    public final String getParentCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.parentCorrelationId;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.key;
        int i4 = i2 + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return str;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEndToEndId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.endToEndId;
        int i4 = i3 + 59;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.correlationId;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getComments() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.comments;
        int i4 = i2 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double getAmountWithdraw() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amountWithdraw;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAmountOverdraftBefore() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.amountOverdraftBefore;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAmountOverdraft() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.amountOverdraft;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixTransactionValidationRequestV2)) {
            int i4 = ColorUtils + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PixTransactionValidationRequestV2 pixTransactionValidationRequestV2 = (PixTransactionValidationRequestV2) other;
        if (!Intrinsics.areEqual(this.fingerprintSessionId, pixTransactionValidationRequestV2.fingerprintSessionId)) {
            int i6 = ColorUtils + 63;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.correlationId, pixTransactionValidationRequestV2.correlationId) || (!Intrinsics.areEqual(this.parentCorrelationId, pixTransactionValidationRequestV2.parentCorrelationId)) || Double.compare(this.amount, pixTransactionValidationRequestV2.amount) != 0 || Double.compare(this.amountWithdraw, pixTransactionValidationRequestV2.amountWithdraw) != 0 || this.purpose != pixTransactionValidationRequestV2.purpose) {
            return false;
        }
        if (!Intrinsics.areEqual(this.thirdPartyTaxIdNumber, pixTransactionValidationRequestV2.thirdPartyTaxIdNumber)) {
            int i8 = FlutterError + 123;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.endToEndId, pixTransactionValidationRequestV2.endToEndId) || !Intrinsics.areEqual(this.comments, pixTransactionValidationRequestV2.comments)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.reason, pixTransactionValidationRequestV2.reason)) {
            int i10 = FlutterError + 65;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.scheduleDate, pixTransactionValidationRequestV2.scheduleDate)) {
            int i12 = ColorUtils + 1;
            FlutterError = i12 % 128;
            return i12 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.key, pixTransactionValidationRequestV2.key) || !Intrinsics.areEqual(this.qrCode, pixTransactionValidationRequestV2.qrCode)) {
            return false;
        }
        if (Intrinsics.areEqual(this.thirdPartyAccount, pixTransactionValidationRequestV2.thirdPartyAccount)) {
            return this.paymentType == pixTransactionValidationRequestV2.paymentType && Intrinsics.areEqual(this.useOverdraft, pixTransactionValidationRequestV2.useOverdraft) && Intrinsics.areEqual((Object) this.amountOverdraft, (Object) pixTransactionValidationRequestV2.amountOverdraft) && !(Intrinsics.areEqual((Object) this.amountOverdraftBefore, (Object) pixTransactionValidationRequestV2.amountOverdraftBefore) ^ true) && Intrinsics.areEqual(this.receiverFullName, pixTransactionValidationRequestV2.receiverFullName) && Intrinsics.areEqual(this.receiverIspbNumber, pixTransactionValidationRequestV2.receiverIspbNumber);
        }
        int i13 = FlutterError + 115;
        ColorUtils = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final PixTransactionValidationRequestV2 copy(String fingerprintSessionId, String correlationId, String parentCorrelationId, double amount, double amountWithdraw, PixQrCodePurposeResponse purpose, String thirdPartyTaxIdNumber, String endToEndId, String comments, String reason, String scheduleDate, String key, String qrCode, String thirdPartyAccount, PaymentType paymentType, Boolean useOverdraft, Double amountOverdraft, Double amountOverdraftBefore, String receiverFullName, String receiverIspbNumber) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(purpose, "");
        Intrinsics.checkNotNullParameter(comments, "");
        PixTransactionValidationRequestV2 pixTransactionValidationRequestV2 = new PixTransactionValidationRequestV2(fingerprintSessionId, correlationId, parentCorrelationId, amount, amountWithdraw, purpose, thirdPartyTaxIdNumber, endToEndId, comments, reason, scheduleDate, key, qrCode, thirdPartyAccount, paymentType, useOverdraft, amountOverdraft, amountOverdraftBefore, receiverFullName, receiverIspbNumber);
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixTransactionValidationRequestV2;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.comments;
        int i4 = i2 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.endToEndId;
        int i5 = i2 + 33;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.thirdPartyTaxIdNumber;
        int i4 = i3 + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return str;
    }

    public final PixQrCodePurposeResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixQrCodePurposeResponse;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.amountWithdraw;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        double d = this.amount;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.parentCorrelationId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component20() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.receiverIspbNumber;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component19() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.receiverFullName;
        }
        throw null;
    }

    public final Double component18() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.amountOverdraftBefore;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amountOverdraft;
        int i4 = i3 + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Boolean component16() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.useOverdraft;
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return bool;
    }

    public final PaymentType component15() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PaymentType paymentType = this.paymentType;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return paymentType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.thirdPartyAccount;
        int i4 = i2 + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.qrCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.key;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.scheduleDate;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.reason;
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return str;
    }

    public static /* synthetic */ PixTransactionValidationRequestV2 copy$default(PixTransactionValidationRequestV2 pixTransactionValidationRequestV2, String str, String str2, String str3, double d, double d2, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, PaymentType paymentType, Boolean bool, Double d3, Double d4, String str12, String str13, int i, Object obj) {
        String str14;
        String str15;
        String str16;
        PaymentType paymentType2;
        Boolean bool2;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) {
            str14 = str;
        } else {
            int i5 = i4 + 123;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str17 = pixTransactionValidationRequestV2.fingerprintSessionId;
                throw null;
            }
            str14 = pixTransactionValidationRequestV2.fingerprintSessionId;
        }
        String str18 = (i & 2) != 0 ? pixTransactionValidationRequestV2.correlationId : str2;
        String str19 = (i & 4) != 0 ? pixTransactionValidationRequestV2.parentCorrelationId : str3;
        double d5 = (i & 8) != 0 ? pixTransactionValidationRequestV2.amount : d;
        double d6 = (i & 16) != 0 ? pixTransactionValidationRequestV2.amountWithdraw : d2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse2 = (i & 32) != 0 ? pixTransactionValidationRequestV2.purpose : pixQrCodePurposeResponse;
        String str20 = (i & 64) != 0 ? pixTransactionValidationRequestV2.thirdPartyTaxIdNumber : str4;
        String str21 = (i & 128) != 0 ? pixTransactionValidationRequestV2.endToEndId : str5;
        String str22 = (i & 256) != 0 ? pixTransactionValidationRequestV2.comments : str6;
        if ((i & 512) != 0) {
            String str23 = pixTransactionValidationRequestV2.reason;
            int i6 = i4 + 111;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str15 = str23;
        } else {
            str15 = str7;
        }
        String str24 = (i & 1024) != 0 ? pixTransactionValidationRequestV2.scheduleDate : str8;
        String str25 = (i & 2048) != 0 ? pixTransactionValidationRequestV2.key : str9;
        String str26 = (i & 4096) != 0 ? pixTransactionValidationRequestV2.qrCode : str10;
        String str27 = (i & 8192) != 0 ? pixTransactionValidationRequestV2.thirdPartyAccount : str11;
        if ((i & 16384) != 0) {
            int i8 = i4 + 95;
            str16 = str15;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                PaymentType paymentType3 = pixTransactionValidationRequestV2.paymentType;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            paymentType2 = pixTransactionValidationRequestV2.paymentType;
        } else {
            str16 = str15;
            paymentType2 = paymentType;
        }
        if ((32768 & i) != 0) {
            Boolean bool3 = pixTransactionValidationRequestV2.useOverdraft;
            int i9 = i4 + 71;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            bool2 = bool3;
        } else {
            bool2 = bool;
        }
        return pixTransactionValidationRequestV2.copy(str14, str18, str19, d5, d6, pixQrCodePurposeResponse2, str20, str21, str22, str16, str24, str25, str26, str27, paymentType2, bool2, (65536 & i) != 0 ? pixTransactionValidationRequestV2.amountOverdraft : d3, (i & 131072) != 0 ? pixTransactionValidationRequestV2.amountOverdraftBefore : d4, (i & 262144) != 0 ? pixTransactionValidationRequestV2.receiverFullName : str12, (i & 524288) != 0 ? pixTransactionValidationRequestV2.receiverIspbNumber : str13);
    }
}
