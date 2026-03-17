package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013JR\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b/\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyValueResponse;", "data", "", "paymentDate", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;", "status", "Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;", "transactionType", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "purpose", "info", "<init>", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;", "component4", "()Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;", "component5", "()Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getData", "Ljava/lang/String;", "getPaymentDate", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptStatusType;", "getStatus", "Lbr/com/xpinc/pix/pix_service/model/TransactionTypeResponse;", "getTransactionType", "Lbr/com/xpinc/pix/pix_service/model/PixQrCodePurposeResponse;", "getPurpose", "getInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixReceiptResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<PixKeyValueResponse> data;
    private final String info;
    private final String paymentDate;
    private final PixQrCodePurposeResponse purpose;
    private final PixReceiptStatusType status;
    private final TransactionTypeResponse transactionType;

    public PixReceiptResponse(List<PixKeyValueResponse> list, String str, PixReceiptStatusType pixReceiptStatusType, TransactionTypeResponse transactionTypeResponse, @Json(name = "transactionPurpose") PixQrCodePurposeResponse pixQrCodePurposeResponse, @Json(name = "transactionInfo") String str2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pixReceiptStatusType, "");
        Intrinsics.checkNotNullParameter(transactionTypeResponse, "");
        Intrinsics.checkNotNullParameter(pixQrCodePurposeResponse, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.data = list;
        this.paymentDate = str;
        this.status = pixReceiptStatusType;
        this.transactionType = transactionTypeResponse;
        this.purpose = pixQrCodePurposeResponse;
        this.info = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PixKeyValueResponse> list = this.data;
        String str = this.paymentDate;
        PixReceiptStatusType pixReceiptStatusType = this.status;
        TransactionTypeResponse transactionTypeResponse = this.transactionType;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        String str2 = this.info;
        StringBuilder sb = new StringBuilder("PixReceiptResponse(data=");
        sb.append(list);
        sb.append(", paymentDate=");
        sb.append(str);
        sb.append(", status=");
        sb.append(pixReceiptStatusType);
        sb.append(", transactionType=");
        sb.append(transactionTypeResponse);
        sb.append(", purpose=");
        sb.append(pixQrCodePurposeResponse);
        sb.append(", info=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.data.hashCode() * 31) + this.paymentDate.hashCode()) * 31) + this.status.hashCode()) * 31) + this.transactionType.hashCode()) * 31) + this.purpose.hashCode()) * 31) + this.info.hashCode();
        int i4 = FlutterError + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final TransactionTypeResponse getTransactionType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransactionTypeResponse transactionTypeResponse = this.transactionType;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return transactionTypeResponse;
    }

    public final PixReceiptStatusType getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixReceiptStatusType pixReceiptStatusType = this.status;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixReceiptStatusType;
    }

    public final PixQrCodePurposeResponse getPurpose() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        int i5 = i3 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return pixQrCodePurposeResponse;
    }

    public final String getPaymentDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.paymentDate;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.info;
        if (i3 == 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final List<PixKeyValueResponse> getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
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
        if (!(other instanceof PixReceiptResponse)) {
            return false;
        }
        PixReceiptResponse pixReceiptResponse = (PixReceiptResponse) other;
        if (!Intrinsics.areEqual(this.data, pixReceiptResponse.data)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.paymentDate, pixReceiptResponse.paymentDate)) {
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.status != pixReceiptResponse.status) {
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.transactionType != pixReceiptResponse.transactionType) {
            return false;
        }
        if (this.purpose == pixReceiptResponse.purpose) {
            return Intrinsics.areEqual(this.info, pixReceiptResponse.info);
        }
        int i6 = ColorUtilsCompanion + 101;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 43;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final PixReceiptResponse copy(List<PixKeyValueResponse> data, String paymentDate, PixReceiptStatusType status, TransactionTypeResponse transactionType, @Json(name = "transactionPurpose") PixQrCodePurposeResponse purpose, @Json(name = "transactionInfo") String info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        Intrinsics.checkNotNullParameter(paymentDate, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(transactionType, "");
        Intrinsics.checkNotNullParameter(purpose, "");
        Intrinsics.checkNotNullParameter(info, "");
        PixReceiptResponse pixReceiptResponse = new PixReceiptResponse(data, paymentDate, status, transactionType, purpose, info);
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptResponse;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.info;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PixQrCodePurposeResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        PixQrCodePurposeResponse pixQrCodePurposeResponse = this.purpose;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return pixQrCodePurposeResponse;
    }

    public final TransactionTypeResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TransactionTypeResponse transactionTypeResponse = this.transactionType;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return transactionTypeResponse;
        }
        throw null;
    }

    public final PixReceiptStatusType component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixReceiptStatusType pixReceiptStatusType = this.status;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return pixReceiptStatusType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.paymentDate;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<PixKeyValueResponse> component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<PixKeyValueResponse> list = this.data;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixReceiptResponse copy$default(PixReceiptResponse pixReceiptResponse, List list, String str, PixReceiptStatusType pixReceiptStatusType, TransactionTypeResponse transactionTypeResponse, PixQrCodePurposeResponse pixQrCodePurposeResponse, String str2, int i, Object obj) {
        PixReceiptStatusType pixReceiptStatusType2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            list = pixReceiptResponse.data;
        }
        List list2 = list;
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = pixReceiptResponse.paymentDate;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            int i7 = FlutterError + 33;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                pixReceiptStatusType2 = pixReceiptResponse.status;
                int i8 = 65 / 0;
            } else {
                pixReceiptStatusType2 = pixReceiptResponse.status;
            }
            pixReceiptStatusType = pixReceiptStatusType2;
        }
        PixReceiptStatusType pixReceiptStatusType3 = pixReceiptStatusType;
        if ((i & 8) != 0) {
            transactionTypeResponse = pixReceiptResponse.transactionType;
        }
        TransactionTypeResponse transactionTypeResponse2 = transactionTypeResponse;
        if ((i & 16) != 0) {
            pixQrCodePurposeResponse = pixReceiptResponse.purpose;
        }
        PixQrCodePurposeResponse pixQrCodePurposeResponse2 = pixQrCodePurposeResponse;
        if ((i & 32) != 0) {
            str2 = pixReceiptResponse.info;
        }
        return pixReceiptResponse.copy(list2, str3, pixReceiptStatusType3, transactionTypeResponse2, pixQrCodePurposeResponse2, str2);
    }
}
