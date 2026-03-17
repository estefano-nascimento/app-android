package br.com.xpinc.pix.pix_service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0012\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001dJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b-\u0010$J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001dJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001dJ\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u001dJ\u0012\u00101\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b1\u00102JÈ\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u00020\t2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b:\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\b@\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\bA\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bC\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\bD\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\bE\u0010\u001dR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010F\u001a\u0004\bG\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010H\u001a\u0004\bI\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\bK\u0010,R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bL\u0010$R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010;\u001a\u0004\bM\u0010\u001dR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\bN\u0010\u001dR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\bO\u0010\u001dR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bQ\u00102"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "", "", "correlationId", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "purpose", "", "amount", "amountWithdraw", "", "canEditAmount", "maxScheduleDate", "description", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyValueResponse;", "data", "Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;", ErrorBundle.SUMMARY_ENTRY, "", "antiFraudProductId", "useAntiFraudSDK", "endToEndId", "account", "isbpNumber", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "paymentType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "component3", "()Ljava/lang/Double;", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "()Ljava/util/List;", "component9", "()Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;", "component10", "()Ljava/lang/Integer;", "component11", "component12", "component13", "component14", "component15", "()Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;)Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodedDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCorrelationId", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "getPurpose", "Ljava/lang/Double;", "getAmount", "getAmountWithdraw", "Ljava/lang/Boolean;", "getCanEditAmount", "getMaxScheduleDate", "getDescription", "Ljava/util/List;", "getData", "Lbr/com/xpinc/pix/pix_service/model/QrCodeSummaryResponse;", "getSummary", "Ljava/lang/Integer;", "getAntiFraudProductId", "getUseAntiFraudSDK", "getEndToEndId", "getAccount", "getIsbpNumber", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "getPaymentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QrCodeDecodedDataResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String account;
    private final Double amount;
    private final Double amountWithdraw;
    private final Integer antiFraudProductId;
    private final Boolean canEditAmount;
    private final String correlationId;
    private final List<PixKeyValueResponse> data;
    private final String description;
    private final String endToEndId;
    private final String isbpNumber;
    private final String maxScheduleDate;
    private final PaymentType paymentType;
    private final PixQrCodePurposeResponse purpose;
    private final QrCodeSummaryResponse summary;
    private final Boolean useAntiFraudSDK;

    public QrCodeDecodedDataResponse(String str, PixQrCodePurposeResponse pixQrCodePurposeResponse, Double d, Double d2, Boolean bool, String str2, String str3, List<PixKeyValueResponse> list, QrCodeSummaryResponse qrCodeSummaryResponse, Integer num, Boolean bool2, String str4, String str5, String str6, PaymentType paymentType) {
        Intrinsics.checkNotNullParameter(list, "");
        this.correlationId = str;
        this.purpose = pixQrCodePurposeResponse;
        this.amount = d;
        this.amountWithdraw = d2;
        this.canEditAmount = bool;
        this.maxScheduleDate = str2;
        this.description = str3;
        this.data = list;
        this.summary = qrCodeSummaryResponse;
        this.antiFraudProductId = num;
        this.useAntiFraudSDK = bool2;
        this.endToEndId = str4;
        this.account = str5;
        this.isbpNumber = str6;
        this.paymentType = paymentType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QrCodeDecodedDataResponse(String str, PixQrCodePurposeResponse pixQrCodePurposeResponse, Double d, Double d2, Boolean bool, String str2, String str3, List list, QrCodeSummaryResponse qrCodeSummaryResponse, Integer num, Boolean bool2, String str4, String str5, String str6, PaymentType paymentType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Double d3;
        Double d4;
        Boolean bool3;
        String str7;
        QrCodeSummaryResponse qrCodeSummaryResponse2;
        String str8;
        String str9;
        String str10;
        PaymentType paymentType2;
        String str11 = (i & 1) != 0 ? null : str;
        PixQrCodePurposeResponse pixQrCodePurposeResponse2 = (i & 2) != 0 ? null : pixQrCodePurposeResponse;
        if ((i & 4) != 0) {
            int i2 = 2 % 2;
            d3 = null;
        } else {
            d3 = d;
        }
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessageCompanion + 83;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            d4 = null;
        } else {
            d4 = d2;
        }
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            bool3 = null;
        } else {
            bool3 = bool;
        }
        if ((i & 32) != 0) {
            int i8 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        String str12 = (i & 64) != 0 ? null : str3;
        List listEmptyList = (i & 128) != 0 ? CollectionsKt.emptyList() : list;
        if ((i & 256) != 0) {
            int i9 = ColorUtils + 27;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            qrCodeSummaryResponse2 = null;
        } else {
            qrCodeSummaryResponse2 = qrCodeSummaryResponse;
        }
        Integer num2 = (i & 512) != 0 ? null : num;
        Boolean bool4 = (i & 1024) != 0 ? null : bool2;
        String str13 = (i & 2048) != 0 ? null : str4;
        if ((i & 4096) != 0) {
            int i12 = IsEnabledMessageCompanion + 51;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 83 / 0;
            }
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 8192) != 0) {
            int i14 = IsEnabledMessageCompanion + 121;
            str9 = str8;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            int i16 = 2 % 2;
            str10 = null;
        } else {
            str9 = str8;
            str10 = str6;
        }
        if ((i & 16384) != 0) {
            int i17 = ColorUtils + 95;
            IsEnabledMessageCompanion = i17 % 128;
            int i18 = i17 % 2;
            paymentType2 = null;
        } else {
            paymentType2 = paymentType;
        }
        this(str11, pixQrCodePurposeResponse2, d3, d4, bool3, str7, str12, listEmptyList, qrCodeSummaryResponse2, num2, bool4, str13, str9, str10, paymentType2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        Double d = this.amount;
        Double d2 = this.amountWithdraw;
        Boolean bool = this.canEditAmount;
        String str2 = this.maxScheduleDate;
        String str3 = this.description;
        List<PixKeyValueResponse> list = this.data;
        QrCodeSummaryResponse qrCodeSummaryResponse = this.summary;
        Integer num = this.antiFraudProductId;
        Boolean bool2 = this.useAntiFraudSDK;
        String str4 = this.endToEndId;
        String str5 = this.account;
        String str6 = this.isbpNumber;
        PaymentType paymentType = this.paymentType;
        StringBuilder sb = new StringBuilder("QrCodeDecodedDataResponse(correlationId=");
        sb.append(str);
        sb.append(", purpose=");
        sb.append(pixQrCodePurposeResponse);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", amountWithdraw=");
        sb.append(d2);
        sb.append(", canEditAmount=");
        sb.append(bool);
        sb.append(", maxScheduleDate=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", data=");
        sb.append(list);
        sb.append(", summary=");
        sb.append(qrCodeSummaryResponse);
        sb.append(", antiFraudProductId=");
        sb.append(num);
        sb.append(", useAntiFraudSDK=");
        sb.append(bool2);
        sb.append(", endToEndId=");
        sb.append(str4);
        sb.append(", account=");
        sb.append(str5);
        sb.append(", isbpNumber=");
        sb.append(str6);
        sb.append(", paymentType=");
        sb.append(paymentType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int iHashCode6 = (i2 % 2 != 0 ? (str = this.correlationId) != null : (str = this.correlationId) != null) ? str.hashCode() : 0;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        if (pixQrCodePurposeResponse == null) {
            int i3 = ColorUtils + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = pixQrCodePurposeResponse.hashCode();
        }
        Double d = this.amount;
        if (d == null) {
            int i5 = ColorUtils + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        Double d2 = this.amountWithdraw;
        int iHashCode7 = d2 == null ? 0 : d2.hashCode();
        Boolean bool = this.canEditAmount;
        if (bool == null) {
            int i7 = IsEnabledMessageCompanion + 113;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = bool.hashCode();
        }
        String str2 = this.maxScheduleDate;
        if (str2 == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = str2.hashCode();
            int i9 = IsEnabledMessageCompanion + 117;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        }
        String str3 = this.description;
        if (str3 == null) {
            int i11 = IsEnabledMessageCompanion + 119;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str3.hashCode();
        }
        int iHashCode8 = this.data.hashCode();
        QrCodeSummaryResponse qrCodeSummaryResponse = this.summary;
        int iHashCode9 = qrCodeSummaryResponse == null ? 0 : qrCodeSummaryResponse.hashCode();
        Integer num = this.antiFraudProductId;
        int iHashCode10 = num == null ? 0 : num.hashCode();
        Boolean bool2 = this.useAntiFraudSDK;
        int iHashCode11 = bool2 == null ? 0 : bool2.hashCode();
        String str4 = this.endToEndId;
        int iHashCode12 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.account;
        int iHashCode13 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.isbpNumber;
        int iHashCode14 = str6 == null ? 0 : str6.hashCode();
        PaymentType paymentType = this.paymentType;
        return (((((((((((((((((((((((((((iHashCode6 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + (paymentType != null ? paymentType.hashCode() : 0);
    }

    public final Boolean getUseAntiFraudSDK() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.useAntiFraudSDK;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return bool;
    }

    public final QrCodeSummaryResponse getSummary() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        QrCodeSummaryResponse qrCodeSummaryResponse = this.summary;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return qrCodeSummaryResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixQrCodePurposeResponse getPurpose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixQrCodePurposeResponse;
    }

    public final PaymentType getPaymentType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PaymentType paymentType = this.paymentType;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return paymentType;
        }
        throw null;
    }

    public final String getMaxScheduleDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.maxScheduleDate;
        int i4 = i3 + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIsbpNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.isbpNumber;
        int i4 = i2 + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getEndToEndId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.endToEndId;
            int i4 = 56 / 0;
        } else {
            str = this.endToEndId;
        }
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<PixKeyValueResponse> getData() {
        List<PixKeyValueResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.data;
            int i4 = 53 / 0;
        } else {
            list = this.data;
        }
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getCanEditAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.canEditAmount;
        int i4 = i3 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final Integer getAntiFraudProductId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.antiFraudProductId;
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return num;
    }

    public final Double getAmountWithdraw() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountWithdraw;
        }
        throw null;
    }

    public final Double getAmount() {
        Double d;
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            d = this.amount;
            int i4 = 57 / 0;
        } else {
            d = this.amount;
        }
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrCodeDecodedDataResponse)) {
            return false;
        }
        QrCodeDecodedDataResponse qrCodeDecodedDataResponse = (QrCodeDecodedDataResponse) other;
        if (!Intrinsics.areEqual(this.correlationId, qrCodeDecodedDataResponse.correlationId)) {
            return false;
        }
        if (this.purpose != qrCodeDecodedDataResponse.purpose) {
            int i2 = ColorUtils + 51;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual((Object) this.amount, (Object) qrCodeDecodedDataResponse.amount)) {
            if (Intrinsics.areEqual((Object) this.amountWithdraw, (Object) qrCodeDecodedDataResponse.amountWithdraw)) {
                if (!Intrinsics.areEqual(this.canEditAmount, qrCodeDecodedDataResponse.canEditAmount) || !Intrinsics.areEqual(this.maxScheduleDate, qrCodeDecodedDataResponse.maxScheduleDate)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.description, qrCodeDecodedDataResponse.description)) {
                    int i7 = IsEnabledMessageCompanion + 121;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.data, qrCodeDecodedDataResponse.data)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.summary, qrCodeDecodedDataResponse.summary)) {
                    int i9 = IsEnabledMessageCompanion + 67;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.antiFraudProductId, qrCodeDecodedDataResponse.antiFraudProductId) || !Intrinsics.areEqual(this.useAntiFraudSDK, qrCodeDecodedDataResponse.useAntiFraudSDK)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.endToEndId, qrCodeDecodedDataResponse.endToEndId)) {
                    int i11 = ColorUtils + 91;
                    IsEnabledMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.account, qrCodeDecodedDataResponse.account)) {
                    int i13 = IsEnabledMessageCompanion + 115;
                    ColorUtils = i13 % 128;
                    int i14 = i13 % 2;
                    return false;
                }
                if (!Intrinsics.areEqual(this.isbpNumber, qrCodeDecodedDataResponse.isbpNumber)) {
                    int i15 = IsEnabledMessageCompanion + 111;
                    ColorUtils = i15 % 128;
                    return i15 % 2 == 0;
                }
                if (this.paymentType != qrCodeDecodedDataResponse.paymentType) {
                    return false;
                }
                int i16 = ColorUtils + 65;
                IsEnabledMessageCompanion = i16 % 128;
                if (i16 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            int i17 = ColorUtils + 31;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 != 0) {
                return true;
            }
        }
        return false;
    }

    public final QrCodeDecodedDataResponse copy(String correlationId, PixQrCodePurposeResponse purpose, Double amount, Double amountWithdraw, Boolean canEditAmount, String maxScheduleDate, String description, List<PixKeyValueResponse> data, QrCodeSummaryResponse summary, Integer antiFraudProductId, Boolean useAntiFraudSDK, String endToEndId, String account, String isbpNumber, PaymentType paymentType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        QrCodeDecodedDataResponse qrCodeDecodedDataResponse = new QrCodeDecodedDataResponse(correlationId, purpose, amount, amountWithdraw, canEditAmount, maxScheduleDate, description, data, summary, antiFraudProductId, useAntiFraudSDK, endToEndId, account, isbpNumber, paymentType);
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return qrCodeDecodedDataResponse;
    }

    public final QrCodeSummaryResponse component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        QrCodeSummaryResponse qrCodeSummaryResponse = this.summary;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return qrCodeSummaryResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixKeyValueResponse> component8() {
        List<PixKeyValueResponse> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.data;
            int i4 = 15 / 0;
        } else {
            list = this.data;
        }
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return list;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.maxScheduleDate;
        int i4 = i2 + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.canEditAmount;
        }
        throw null;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amountWithdraw;
        int i4 = i3 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amount;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final PixQrCodePurposeResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return pixQrCodePurposeResponse;
    }

    public final PaymentType component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        PaymentType paymentType = this.paymentType;
        int i4 = i3 + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return paymentType;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.isbpNumber;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.account;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.useAntiFraudSDK;
        int i4 = i3 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final Integer component10() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            num = this.antiFraudProductId;
            int i4 = 94 / 0;
        } else {
            num = this.antiFraudProductId;
        }
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.correlationId;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QrCodeDecodedDataResponse copy$default(QrCodeDecodedDataResponse qrCodeDecodedDataResponse, String str, PixQrCodePurposeResponse pixQrCodePurposeResponse, Double d, Double d2, Boolean bool, String str2, String str3, List list, QrCodeSummaryResponse qrCodeSummaryResponse, Integer num, Boolean bool2, String str4, String str5, String str6, PaymentType paymentType, int i, Object obj) {
        Boolean bool3;
        Boolean bool4;
        String str7;
        String str8;
        String str9;
        String str10;
        PaymentType paymentType2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        String str11 = (i4 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : qrCodeDecodedDataResponse.correlationId;
        PixQrCodePurposeResponse pixQrCodePurposeResponse2 = (i & 2) != 0 ? qrCodeDecodedDataResponse.purpose : pixQrCodePurposeResponse;
        Double d3 = (i & 4) != 0 ? qrCodeDecodedDataResponse.amount : d;
        Double d4 = (i & 8) != 0 ? qrCodeDecodedDataResponse.amountWithdraw : d2;
        if ((i & 16) != 0) {
            int i5 = i3 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            bool3 = qrCodeDecodedDataResponse.canEditAmount;
        } else {
            bool3 = bool;
        }
        String str12 = (i & 32) != 0 ? qrCodeDecodedDataResponse.maxScheduleDate : str2;
        String str13 = (i & 64) != 0 ? qrCodeDecodedDataResponse.description : str3;
        List list2 = (i & 128) != 0 ? qrCodeDecodedDataResponse.data : list;
        QrCodeSummaryResponse qrCodeSummaryResponse2 = (i & 256) != 0 ? qrCodeDecodedDataResponse.summary : qrCodeSummaryResponse;
        Integer num2 = (i & 512) != 0 ? qrCodeDecodedDataResponse.antiFraudProductId : num;
        if ((i & 1024) != 0) {
            int i7 = IsEnabledMessageCompanion + 97;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            bool4 = qrCodeDecodedDataResponse.useAntiFraudSDK;
        } else {
            bool4 = bool2;
        }
        String str14 = (i & 2048) != 0 ? qrCodeDecodedDataResponse.endToEndId : str4;
        if ((i & 4096) != 0) {
            int i9 = ColorUtils + 3;
            str7 = str14;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                String str15 = qrCodeDecodedDataResponse.account;
                throw null;
            }
            str8 = qrCodeDecodedDataResponse.account;
        } else {
            str7 = str14;
            str8 = str5;
        }
        if ((i & 8192) != 0) {
            int i10 = ColorUtils + 1;
            str9 = str8;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str10 = qrCodeDecodedDataResponse.isbpNumber;
        } else {
            str9 = str8;
            str10 = str6;
        }
        if ((i & 16384) != 0) {
            int i12 = ColorUtils + 21;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            paymentType2 = qrCodeDecodedDataResponse.paymentType;
        } else {
            paymentType2 = paymentType;
        }
        return qrCodeDecodedDataResponse.copy(str11, pixQrCodePurposeResponse2, d3, d4, bool3, str12, str13, list2, qrCodeSummaryResponse2, num2, bool4, str7, str9, str10, paymentType2);
    }

    public QrCodeDecodedDataResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }
}
