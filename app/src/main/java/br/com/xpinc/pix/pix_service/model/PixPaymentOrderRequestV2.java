package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b,\b\u0086\b\u0018\u0000 =2\u00020\u0001:\u0001=Bq\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b$\u0010%Jz\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0003\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b+\u0010\u0019J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u00100R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b3\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b4\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010#R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b<\u0010%"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequestV2;", "", "", "correlationId", "endToEndId", "", "productId", "", "amount", "comments", "scheduleDate", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "paymentType", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;", "stamp", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;", "receiver", "", "saveBeneficiary", "<init>", "(Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()D", "component5", "component6", "component7", "()Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "component8", "()Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;", "component9", "()Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;", "component10", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PaymentType;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;Ljava/lang/Boolean;)Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequestV2;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getCorrelationId", "getEndToEndId", "I", "D", "getAmount", "getComments", "getScheduleDate", "Lbr/com/xpinc/pix/pix_service/model/PaymentType;", "getPaymentType", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderStamp;", "getStamp", "Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderReceiverRequest;", "getReceiver", "Ljava/lang/Boolean;", "getSaveBeneficiary", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixPaymentOrderRequestV2 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;

    @Deprecated
    public static final int PRODUCT_ID = 1;
    private final double amount;
    private final String comments;
    private final String correlationId;
    private final String endToEndId;
    private final PaymentType paymentType;
    private final int productId;
    private final PixPaymentOrderReceiverRequest receiver;
    private final Boolean saveBeneficiary;
    private final String scheduleDate;
    private final PixPaymentOrderStamp stamp;

    public PixPaymentOrderRequestV2(@Json(name = "correlationId") String str, @Json(name = "endToEndId") String str2, @Json(name = "productId") int i, @Json(name = "amount") double d, @Json(name = "comments") String str3, @Json(name = "scheduleDate") String str4, @Json(name = "paymentType") PaymentType paymentType, @Json(name = "stamp") PixPaymentOrderStamp pixPaymentOrderStamp, @Json(name = "receiver") PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest, @Json(name = "saveBeneficiary") Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(pixPaymentOrderStamp, "");
        Intrinsics.checkNotNullParameter(pixPaymentOrderReceiverRequest, "");
        this.correlationId = str;
        this.endToEndId = str2;
        this.productId = i;
        this.amount = d;
        this.comments = str3;
        this.scheduleDate = str4;
        this.paymentType = paymentType;
        this.stamp = pixPaymentOrderStamp;
        this.receiver = pixPaymentOrderReceiverRequest;
        this.saveBeneficiary = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixPaymentOrderRequestV2(String str, String str2, int i, double d, String str3, String str4, PaymentType paymentType, PixPaymentOrderStamp pixPaymentOrderStamp, PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        if ((i2 & 4) != 0) {
            int i4 = IsEnabledMessage + 11;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 107;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            i3 = 1;
        } else {
            i3 = i;
        }
        this(str, str2, i3, d, str3, str4, paymentType, pixPaymentOrderStamp, pixPaymentOrderReceiverRequest, bool);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixPaymentOrderRequestV2$Companion;", "", "<init>", "()V", "", "PRODUCT_ID", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.endToEndId;
        int i2 = this.productId;
        double d = this.amount;
        String str3 = this.comments;
        String str4 = this.scheduleDate;
        PaymentType paymentType = this.paymentType;
        PixPaymentOrderStamp pixPaymentOrderStamp = this.stamp;
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest = this.receiver;
        Boolean bool = this.saveBeneficiary;
        StringBuilder sb = new StringBuilder("PixPaymentOrderRequestV2(correlationId=");
        sb.append(str);
        sb.append(", endToEndId=");
        sb.append(str2);
        sb.append(", productId=");
        sb.append(i2);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", comments=");
        sb.append(str3);
        sb.append(", scheduleDate=");
        sb.append(str4);
        sb.append(", paymentType=");
        sb.append(paymentType);
        sb.append(", stamp=");
        sb.append(pixPaymentOrderStamp);
        sb.append(", receiver=");
        sb.append(pixPaymentOrderReceiverRequest);
        sb.append(", saveBeneficiary=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.correlationId.hashCode();
        int iHashCode4 = this.endToEndId.hashCode();
        int i2 = this.productId;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode5 = this.comments.hashCode();
        String str = this.scheduleDate;
        int iHashCode6 = 0;
        if (str == null) {
            int i3 = IsEnabledMessage + 35;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        PaymentType paymentType = this.paymentType;
        if (paymentType == null) {
            int i5 = IsEnabledMessage + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = paymentType.hashCode();
            int i7 = ColorUtils + 91;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        int iHashCode7 = this.stamp.hashCode();
        int iHashCode8 = this.receiver.hashCode();
        Boolean bool = this.saveBeneficiary;
        if (bool != null) {
            int i9 = ColorUtils + 29;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            iHashCode6 = bool.hashCode();
        }
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + i2) * 31) + iM) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode6;
    }

    public final PixPaymentOrderStamp getStamp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        PixPaymentOrderStamp pixPaymentOrderStamp = this.stamp;
        int i4 = i2 + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pixPaymentOrderStamp;
        }
        obj.hashCode();
        throw null;
    }

    public final String getScheduleDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scheduleDate;
        }
        throw null;
    }

    public final Boolean getSaveBeneficiary() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.saveBeneficiary;
        int i5 = i2 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final PixPaymentOrderReceiverRequest getReceiver() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest = this.receiver;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return pixPaymentOrderReceiverRequest;
    }

    public final PaymentType getPaymentType() {
        PaymentType paymentType;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            paymentType = this.paymentType;
            int i4 = 75 / 0;
        } else {
            paymentType = this.paymentType;
        }
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return paymentType;
    }

    public final String getEndToEndId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getComments() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.comments;
        int i4 = i2 + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixPaymentOrderRequestV2)) {
            int i4 = i3 + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PixPaymentOrderRequestV2 pixPaymentOrderRequestV2 = (PixPaymentOrderRequestV2) other;
        if (!Intrinsics.areEqual(this.correlationId, pixPaymentOrderRequestV2.correlationId)) {
            int i6 = IsEnabledMessage + 31;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.endToEndId, pixPaymentOrderRequestV2.endToEndId)) {
            int i8 = ColorUtils + 71;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.productId != pixPaymentOrderRequestV2.productId || Double.compare(this.amount, pixPaymentOrderRequestV2.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.comments, pixPaymentOrderRequestV2.comments)) {
            int i10 = IsEnabledMessage + 31;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.scheduleDate, pixPaymentOrderRequestV2.scheduleDate)) {
            int i12 = ColorUtils + 115;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (this.paymentType == pixPaymentOrderRequestV2.paymentType) {
            return Intrinsics.areEqual(this.stamp, pixPaymentOrderRequestV2.stamp) && Intrinsics.areEqual(this.receiver, pixPaymentOrderRequestV2.receiver) && Intrinsics.areEqual(this.saveBeneficiary, pixPaymentOrderRequestV2.saveBeneficiary);
        }
        int i14 = IsEnabledMessage + 9;
        ColorUtils = i14 % 128;
        int i15 = i14 % 2;
        return false;
    }

    public final PixPaymentOrderRequestV2 copy(@Json(name = "correlationId") String correlationId, @Json(name = "endToEndId") String endToEndId, @Json(name = "productId") int productId, @Json(name = "amount") double amount, @Json(name = "comments") String comments, @Json(name = "scheduleDate") String scheduleDate, @Json(name = "paymentType") PaymentType paymentType, @Json(name = "stamp") PixPaymentOrderStamp stamp, @Json(name = "receiver") PixPaymentOrderReceiverRequest receiver, @Json(name = "saveBeneficiary") Boolean saveBeneficiary) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(endToEndId, "");
        Intrinsics.checkNotNullParameter(comments, "");
        Intrinsics.checkNotNullParameter(stamp, "");
        Intrinsics.checkNotNullParameter(receiver, "");
        PixPaymentOrderRequestV2 pixPaymentOrderRequestV2 = new PixPaymentOrderRequestV2(correlationId, endToEndId, productId, amount, comments, scheduleDate, paymentType, stamp, receiver, saveBeneficiary);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return pixPaymentOrderRequestV2;
        }
        throw null;
    }

    public final PixPaymentOrderReceiverRequest component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest = this.receiver;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return pixPaymentOrderReceiverRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixPaymentOrderStamp component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixPaymentOrderStamp pixPaymentOrderStamp = this.stamp;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return pixPaymentOrderStamp;
    }

    public final PaymentType component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PaymentType paymentType = this.paymentType;
        int i5 = i2 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return paymentType;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.scheduleDate;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.comments;
        }
        throw null;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.endToEndId;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.saveBeneficiary;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixPaymentOrderRequestV2 copy$default(PixPaymentOrderRequestV2 pixPaymentOrderRequestV2, String str, String str2, int i, double d, String str3, String str4, PaymentType paymentType, PixPaymentOrderStamp pixPaymentOrderStamp, PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest, Boolean bool, int i2, Object obj) {
        double d2;
        String str5;
        String str6;
        PixPaymentOrderReceiverRequest pixPaymentOrderReceiverRequest2;
        Boolean bool2;
        int i3 = 2 % 2;
        String str7 = (i2 & 1) != 0 ? pixPaymentOrderRequestV2.correlationId : str;
        String str8 = (i2 & 2) != 0 ? pixPaymentOrderRequestV2.endToEndId : str2;
        int i4 = (i2 & 4) != 0 ? pixPaymentOrderRequestV2.productId : i;
        Object obj2 = null;
        if ((i2 & 8) != 0) {
            int i5 = ColorUtils + 41;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                double d3 = pixPaymentOrderRequestV2.amount;
                throw null;
            }
            d2 = pixPaymentOrderRequestV2.amount;
        } else {
            d2 = d;
        }
        if ((i2 & 16) != 0) {
            int i6 = ColorUtils + 7;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str9 = pixPaymentOrderRequestV2.comments;
                throw null;
            }
            str5 = pixPaymentOrderRequestV2.comments;
        } else {
            str5 = str3;
        }
        if ((i2 & 32) != 0) {
            int i7 = ColorUtils + 61;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                String str10 = pixPaymentOrderRequestV2.scheduleDate;
                throw null;
            }
            str6 = pixPaymentOrderRequestV2.scheduleDate;
        } else {
            str6 = str4;
        }
        PaymentType paymentType2 = (i2 & 64) != 0 ? pixPaymentOrderRequestV2.paymentType : paymentType;
        PixPaymentOrderStamp pixPaymentOrderStamp2 = (i2 & 128) != 0 ? pixPaymentOrderRequestV2.stamp : pixPaymentOrderStamp;
        if ((i2 & 256) != 0) {
            int i8 = ColorUtils + 77;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            pixPaymentOrderReceiverRequest2 = pixPaymentOrderRequestV2.receiver;
        } else {
            pixPaymentOrderReceiverRequest2 = pixPaymentOrderReceiverRequest;
        }
        if ((i2 & 512) != 0) {
            int i10 = ColorUtils + 5;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                Boolean bool3 = pixPaymentOrderRequestV2.saveBeneficiary;
                obj2.hashCode();
                throw null;
            }
            bool2 = pixPaymentOrderRequestV2.saveBeneficiary;
        } else {
            bool2 = bool;
        }
        return pixPaymentOrderRequestV2.copy(str7, str8, i4, d2, str5, str6, paymentType2, pixPaymentOrderStamp2, pixPaymentOrderReceiverRequest2, bool2);
    }

    private final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.productId;
        int i6 = i3 + 39;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    static {
        int i = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
