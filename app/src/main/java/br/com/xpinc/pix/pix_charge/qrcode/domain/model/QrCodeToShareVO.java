package br.com.xpinc.pix.pix_charge.qrcode.domain.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/domain/model/QrCodeToShareVO;", "", "", "receiverName", "amountValue", Constants.KEY, "description", "", "showDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/pix/pix_charge/qrcode/domain/model/QrCodeToShareVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getReceiverName", "getAmountValue", "getKey", "getDescription", "Z", "getShowDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QrCodeToShareVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String amountValue;
    private final String description;
    private final String key;
    private final String receiverName;
    private final boolean showDescription;

    public QrCodeToShareVO(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.receiverName = str;
        this.amountValue = str2;
        this.key = str3;
        this.description = str4;
        this.showDescription = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ QrCodeToShareVO(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, boolean r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r8 = this;
            r15 = r14 & 8
            r0 = 0
            r1 = 2
            if (r15 == 0) goto L16
            int r12 = br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.IsEnabledMessageCompanion
            int r12 = r12 + 49
            int r15 = r12 % 128
            br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.FlutterError = r15
            int r12 = r12 % r1
            if (r12 == 0) goto L15
            int r12 = r1 % r1
            r6 = r0
            goto L17
        L15:
            throw r0
        L16:
            r6 = r12
        L17:
            r12 = r14 & 16
            if (r12 == 0) goto L44
            if (r6 == 0) goto L42
            int r12 = br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.IsEnabledMessageCompanion
            int r12 = r12 + 103
            int r13 = r12 % 128
            br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.FlutterError = r13
            int r12 = r12 % r1
            if (r12 == 0) goto L3c
            r12 = r6
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            int r12 = r12.length()
            if (r12 <= 0) goto L42
            int r12 = br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.FlutterError
            int r12 = r12 + 17
            int r13 = r12 % 128
            br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.IsEnabledMessageCompanion = r13
            int r12 = r12 % r1
            r13 = 1
            goto L44
        L3c:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r6.length()
            throw r0
        L42:
            int r1 = r1 % r1
            r13 = 0
        L44:
            r7 = r13
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.receiverName;
        String str2 = this.amountValue;
        String str3 = this.key;
        String str4 = this.description;
        boolean z = this.showDescription;
        StringBuilder sb = new StringBuilder("QrCodeToShareVO(receiverName=");
        sb.append(str);
        sb.append(", amountValue=");
        sb.append(str2);
        sb.append(", key=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", showDescription=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.receiverName.hashCode();
        int iHashCode3 = this.amountValue.hashCode();
        int iHashCode4 = this.key.hashCode();
        String str = this.description;
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showDescription);
    }

    public final boolean getShowDescription() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.showDescription;
            int i4 = 9 / 0;
        } else {
            z = this.showDescription;
        }
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getReceiverName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.receiverName;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKey() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.key;
            int i4 = 4 / 0;
        } else {
            str = this.key;
        }
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAmountValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountValue;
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
        if (!(other instanceof QrCodeToShareVO)) {
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        QrCodeToShareVO qrCodeToShareVO = (QrCodeToShareVO) other;
        if (!Intrinsics.areEqual(this.receiverName, qrCodeToShareVO.receiverName)) {
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.amountValue, qrCodeToShareVO.amountValue)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.key, qrCodeToShareVO.key)) {
            int i6 = IsEnabledMessageCompanion + 85;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, qrCodeToShareVO.description)) {
            int i8 = IsEnabledMessageCompanion + 27;
            FlutterError = i8 % 128;
            return i8 % 2 == 0;
        }
        if (this.showDescription == qrCodeToShareVO.showDescription) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 55;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final QrCodeToShareVO copy(String receiverName, String amountValue, String key, String description, boolean showDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiverName, "");
        Intrinsics.checkNotNullParameter(amountValue, "");
        Intrinsics.checkNotNullParameter(key, "");
        QrCodeToShareVO qrCodeToShareVO = new QrCodeToShareVO(receiverName, amountValue, key, description, showDescription);
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return qrCodeToShareVO;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showDescription;
        int i4 = i3 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.key;
        if (i3 != 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountValue;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.receiverName;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public static /* synthetic */ QrCodeToShareVO copy$default(QrCodeToShareVO qrCodeToShareVO, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 21;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = qrCodeToShareVO.receiverName;
            int i8 = i3 + 23;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = qrCodeToShareVO.amountValue;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = qrCodeToShareVO.key;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = qrCodeToShareVO.description;
            int i10 = i3 + 49;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            int i12 = FlutterError + 75;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            z = qrCodeToShareVO.showDescription;
        }
        return qrCodeToShareVO.copy(str5, str6, str7, str8, z);
    }
}
