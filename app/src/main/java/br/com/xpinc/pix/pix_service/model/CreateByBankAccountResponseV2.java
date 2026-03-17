package br.com.xpinc.pix.pix_service.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002\u0012\b\b\u0001\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012Jt\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0003\u0010\n\u001a\u00020\u00022\b\b\u0003\u0010\u000b\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b.\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b/\u0010\u0012R\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b0\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b1\u0010\u0012"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponseV2;", "", "", "correlationId", "endToEndId", "", "antifraudProductId", "", "useAntifraudSdk", "receiverTaxIdNumber", "receiverTaxIdNumberNotAnonymized", "receiverAccountNumber", "receiverIspb", "receiverBankName", "receiverFullName", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/CreateByBankAccountResponseV2;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getCorrelationId", "getEndToEndId", "I", "getAntifraudProductId", "Z", "getUseAntifraudSdk", "getReceiverTaxIdNumber", "getReceiverTaxIdNumberNotAnonymized", "getReceiverAccountNumber", "getReceiverIspb", "getReceiverBankName", "getReceiverFullName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateByBankAccountResponseV2 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final int antifraudProductId;
    private final String correlationId;
    private final String endToEndId;
    private final String receiverAccountNumber;
    private final String receiverBankName;
    private final String receiverFullName;
    private final String receiverIspb;
    private final String receiverTaxIdNumber;
    private final String receiverTaxIdNumberNotAnonymized;
    private final boolean useAntifraudSdk;

    public CreateByBankAccountResponseV2(@Json(name = "correlationId") String str, @Json(name = "endToEndId") String str2, @Json(name = "antiFraudProductId") int i, @Json(name = "useAntiFraudSdk") boolean z, @Json(name = "receiverTaxIdNumber") String str3, @Json(name = "receiverTaxIdNumberNotAnonymized") String str4, @Json(name = "receiverAccount") String str5, @Json(name = "receiverIspb") String str6, @Json(name = "receiverBankName") String str7, @Json(name = "receiverFullName") String str8) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        Intrinsics.checkNotNullParameter(str8, "");
        this.correlationId = str;
        this.endToEndId = str2;
        this.antifraudProductId = i;
        this.useAntifraudSdk = z;
        this.receiverTaxIdNumber = str3;
        this.receiverTaxIdNumberNotAnonymized = str4;
        this.receiverAccountNumber = str5;
        this.receiverIspb = str6;
        this.receiverBankName = str7;
        this.receiverFullName = str8;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.correlationId;
        String str2 = this.endToEndId;
        int i2 = this.antifraudProductId;
        boolean z = this.useAntifraudSdk;
        String str3 = this.receiverTaxIdNumber;
        String str4 = this.receiverTaxIdNumberNotAnonymized;
        String str5 = this.receiverAccountNumber;
        String str6 = this.receiverIspb;
        String str7 = this.receiverBankName;
        String str8 = this.receiverFullName;
        StringBuilder sb = new StringBuilder("CreateByBankAccountResponseV2(correlationId=");
        sb.append(str);
        sb.append(", endToEndId=");
        sb.append(str2);
        sb.append(", antifraudProductId=");
        sb.append(i2);
        sb.append(", useAntifraudSdk=");
        sb.append(z);
        sb.append(", receiverTaxIdNumber=");
        sb.append(str3);
        sb.append(", receiverTaxIdNumberNotAnonymized=");
        sb.append(str4);
        sb.append(", receiverAccountNumber=");
        sb.append(str5);
        sb.append(", receiverIspb=");
        sb.append(str6);
        sb.append(", receiverBankName=");
        sb.append(str7);
        sb.append(", receiverFullName=");
        sb.append(str8);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.correlationId.hashCode() * 31) + this.endToEndId.hashCode()) * 31) + this.antifraudProductId) * 31) + UByte$$ExternalSyntheticBackport0.m(this.useAntifraudSdk)) * 31) + this.receiverTaxIdNumber.hashCode()) * 31) + this.receiverTaxIdNumberNotAnonymized.hashCode()) * 31) + this.receiverAccountNumber.hashCode()) * 31) + this.receiverIspb.hashCode()) * 31) + this.receiverBankName.hashCode()) * 31) + this.receiverFullName.hashCode();
        int i4 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final boolean getUseAntifraudSdk() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.useAntifraudSdk;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return z;
    }

    public final String getReceiverTaxIdNumberNotAnonymized() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.receiverTaxIdNumberNotAnonymized;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public final String getReceiverTaxIdNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.receiverTaxIdNumber;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverIspb() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.receiverIspb;
        int i4 = i2 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getReceiverFullName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiverFullName;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.receiverBankName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getReceiverAccountNumber() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.receiverAccountNumber;
            int i4 = 5 / 0;
        } else {
            str = this.receiverAccountNumber;
        }
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final String getEndToEndId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getAntifraudProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.antifraudProductId;
        int i6 = i2 + 77;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 10 / 0;
        }
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 61;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CreateByBankAccountResponseV2)) {
            return false;
        }
        CreateByBankAccountResponseV2 createByBankAccountResponseV2 = (CreateByBankAccountResponseV2) other;
        if (!Intrinsics.areEqual(this.correlationId, createByBankAccountResponseV2.correlationId)) {
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.endToEndId, createByBankAccountResponseV2.endToEndId)) {
            int i6 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (this.antifraudProductId != createByBankAccountResponseV2.antifraudProductId || this.useAntifraudSdk != createByBankAccountResponseV2.useAntifraudSdk || (!Intrinsics.areEqual(this.receiverTaxIdNumber, createByBankAccountResponseV2.receiverTaxIdNumber)) || !Intrinsics.areEqual(this.receiverTaxIdNumberNotAnonymized, createByBankAccountResponseV2.receiverTaxIdNumberNotAnonymized)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.receiverAccountNumber, createByBankAccountResponseV2.receiverAccountNumber)) {
            int i7 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.receiverIspb, createByBankAccountResponseV2.receiverIspb)) {
            if (Intrinsics.areEqual(this.receiverBankName, createByBankAccountResponseV2.receiverBankName)) {
                if (!Intrinsics.areEqual(this.receiverFullName, createByBankAccountResponseV2.receiverFullName)) {
                    return false;
                }
                int i9 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return true;
            }
            int i11 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
        }
        return false;
    }

    public final CreateByBankAccountResponseV2 copy(@Json(name = "correlationId") String correlationId, @Json(name = "endToEndId") String endToEndId, @Json(name = "antiFraudProductId") int antifraudProductId, @Json(name = "useAntiFraudSdk") boolean useAntifraudSdk, @Json(name = "receiverTaxIdNumber") String receiverTaxIdNumber, @Json(name = "receiverTaxIdNumberNotAnonymized") String receiverTaxIdNumberNotAnonymized, @Json(name = "receiverAccount") String receiverAccountNumber, @Json(name = "receiverIspb") String receiverIspb, @Json(name = "receiverBankName") String receiverBankName, @Json(name = "receiverFullName") String receiverFullName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(endToEndId, "");
        Intrinsics.checkNotNullParameter(receiverTaxIdNumber, "");
        Intrinsics.checkNotNullParameter(receiverTaxIdNumberNotAnonymized, "");
        Intrinsics.checkNotNullParameter(receiverAccountNumber, "");
        Intrinsics.checkNotNullParameter(receiverIspb, "");
        Intrinsics.checkNotNullParameter(receiverBankName, "");
        Intrinsics.checkNotNullParameter(receiverFullName, "");
        CreateByBankAccountResponseV2 createByBankAccountResponseV2 = new CreateByBankAccountResponseV2(correlationId, endToEndId, antifraudProductId, useAntifraudSdk, receiverTaxIdNumber, receiverTaxIdNumberNotAnonymized, receiverAccountNumber, receiverIspb, receiverBankName, receiverFullName);
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return createByBankAccountResponseV2;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiverBankName;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.receiverIspb;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.receiverAccountNumber;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.receiverTaxIdNumberNotAnonymized;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.receiverTaxIdNumber;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return str;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.useAntifraudSdk;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.antifraudProductId;
        int i6 = i2 + 13;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.endToEndId;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.receiverFullName;
        int i4 = i3 + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CreateByBankAccountResponseV2 copy$default(CreateByBankAccountResponseV2 createByBankAccountResponseV2, String str, String str2, int i, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Object obj) {
        boolean z2;
        String str9;
        int i3 = 2 % 2;
        String str10 = (i2 & 1) != 0 ? createByBankAccountResponseV2.correlationId : str;
        String str11 = (i2 & 2) != 0 ? createByBankAccountResponseV2.endToEndId : str2;
        int i4 = (i2 & 4) != 0 ? createByBankAccountResponseV2.antifraudProductId : i;
        if ((i2 & 8) != 0) {
            z2 = createByBankAccountResponseV2.useAntifraudSdk;
            int i5 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            z2 = z;
        }
        String str12 = (i2 & 16) != 0 ? createByBankAccountResponseV2.receiverTaxIdNumber : str3;
        if ((i2 & 32) != 0) {
            int i7 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str9 = createByBankAccountResponseV2.receiverTaxIdNumberNotAnonymized;
        } else {
            str9 = str4;
        }
        return createByBankAccountResponseV2.copy(str10, str11, i4, z2, str12, str9, (i2 & 64) != 0 ? createByBankAccountResponseV2.receiverAccountNumber : str5, (i2 & 128) != 0 ? createByBankAccountResponseV2.receiverIspb : str6, (i2 & 256) != 0 ? createByBankAccountResponseV2.receiverBankName : str7, (i2 & 512) != 0 ? createByBankAccountResponseV2.receiverFullName : str8);
    }
}
