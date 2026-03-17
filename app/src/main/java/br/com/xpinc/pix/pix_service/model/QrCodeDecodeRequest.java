package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodeRequest;", "", "", "qrcode", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/QrCodeDecodeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getQrcode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QrCodeDecodeRequest {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String qrcode;

    public QrCodeDecodeRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.qrcode = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.qrcode;
        StringBuilder sb = new StringBuilder("QrCodeDecodeRequest(qrcode=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.qrcode.hashCode();
            int i3 = 72 / 0;
        } else {
            iHashCode = this.qrcode.hashCode();
        }
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getQrcode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.qrcode;
        int i4 = i2 + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof QrCodeDecodeRequest)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.qrcode, ((QrCodeDecodeRequest) other).qrcode))) {
            return true;
        }
        int i6 = IsEnabledMessage + 125;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final QrCodeDecodeRequest copy(String qrcode) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(qrcode, "");
        QrCodeDecodeRequest qrCodeDecodeRequest = new QrCodeDecodeRequest(qrcode);
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return qrCodeDecodeRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.qrcode;
        int i5 = i2 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return str;
    }

    public static /* synthetic */ QrCodeDecodeRequest copy$default(QrCodeDecodeRequest qrCodeDecodeRequest, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = qrCodeDecodeRequest.qrcode;
            int i6 = i3 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return qrCodeDecodeRequest.copy(str);
    }
}
