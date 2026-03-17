package br.com.xpinc.pix.pix_charge.flow.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\fJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "Landroid/os/Parcelable;", "", "qrcodeBase64", "qrcodePayload", "maskedKey", "description", "", "amount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getQrcodeBase64", "getQrcodePayload", "getMaskedKey", "getDescription", "Ljava/lang/Double;", "getAmount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QrCodeData implements Parcelable {
    public static final Parcelable.Creator<QrCodeData> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final Double amount;
    private final String description;
    private final String maskedKey;
    private final String qrcodeBase64;
    private final String qrcodePayload;

    public QrCodeData(String str, String str2, String str3, String str4, Double d) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.qrcodeBase64 = str;
        this.qrcodePayload = str2;
        this.maskedKey = str3;
        this.description = str4;
        this.amount = d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.qrcodeBase64);
            dest.writeString(this.qrcodePayload);
            dest.writeString(this.maskedKey);
            dest.writeString(this.description);
            throw null;
        }
        dest.writeString(this.qrcodeBase64);
        dest.writeString(this.qrcodePayload);
        dest.writeString(this.maskedKey);
        dest.writeString(this.description);
        Double d = this.amount;
        if (d == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeDouble(d.doubleValue());
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.qrcodeBase64;
        String str2 = this.qrcodePayload;
        String str3 = this.maskedKey;
        String str4 = this.description;
        Double d = this.amount;
        StringBuilder sb = new StringBuilder("QrCodeData(qrcodeBase64=");
        sb.append(str);
        sb.append(", qrcodePayload=");
        sb.append(str2);
        sb.append(", maskedKey=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", amount=");
        sb.append(d);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.qrcodeBase64.hashCode();
        int iHashCode2 = this.qrcodePayload.hashCode();
        int iHashCode3 = this.maskedKey.hashCode();
        String str = this.description;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        Double d = this.amount;
        if (d != null) {
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode4 = d.hashCode();
        }
        int i6 = (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode4;
        int i7 = IsEnabledMessageCompanion + 55;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final String getQrcodePayload() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.qrcodePayload;
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        return str;
    }

    public final String getQrcodeBase64() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.qrcodeBase64;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final String getMaskedKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.maskedKey;
        int i4 = i2 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double getAmount() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.amount;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrCodeData)) {
            return false;
        }
        QrCodeData qrCodeData = (QrCodeData) other;
        if (!Intrinsics.areEqual(this.qrcodeBase64, qrCodeData.qrcodeBase64)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.qrcodePayload, qrCodeData.qrcodePayload)) {
            int i3 = FlutterError + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.maskedKey, qrCodeData.maskedKey) || !Intrinsics.areEqual(this.description, qrCodeData.description)) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.amount, (Object) qrCodeData.amount)) {
            return true;
        }
        int i5 = FlutterError + 115;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final QrCodeData copy(String qrcodeBase64, String qrcodePayload, String maskedKey, String description, Double amount) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(qrcodeBase64, "");
        Intrinsics.checkNotNullParameter(qrcodePayload, "");
        Intrinsics.checkNotNullParameter(maskedKey, "");
        QrCodeData qrCodeData = new QrCodeData(qrcodeBase64, qrcodePayload, maskedKey, description, amount);
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return qrCodeData;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.amount;
        int i4 = i3 + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QrCodeData> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QrCodeData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            QrCodeData[] qrCodeDataArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return qrCodeDataArrIsEnabledMessage;
        }

        private static QrCodeData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i3 % 128;
            QrCodeData[] qrCodeDataArr = new QrCodeData[i];
            if (i3 % 2 != 0) {
                return qrCodeDataArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QrCodeData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            QrCodeData qrCodeDataIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return qrCodeDataIsEnabledMessage;
        }

        private static QrCodeData IsEnabledMessage(Parcel parcel) {
            Double dValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i2 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
                int i4 = ColorUtilsCompanion + 51;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 3 / 3;
                }
            }
            return new QrCodeData(string, string2, string3, string4, dValueOf);
        }
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 31 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.maskedKey;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.qrcodePayload;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.qrcodeBase64;
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ QrCodeData copy$default(QrCodeData qrCodeData, String str, String str2, String str3, String str4, Double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = qrCodeData.qrcodeBase64;
            int i3 = FlutterError + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 51;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = qrCodeData.qrcodePayload;
            if (i6 == 0) {
                int i7 = 61 / 0;
            }
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = qrCodeData.maskedKey;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = qrCodeData.description;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            d = qrCodeData.amount;
        }
        return qrCodeData.copy(str5, str6, str7, str8, d);
    }

    static {
        int i = IsEnabledMessage + 15;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
