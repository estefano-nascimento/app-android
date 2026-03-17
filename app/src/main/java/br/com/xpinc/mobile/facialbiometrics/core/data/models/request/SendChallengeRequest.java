package br.com.xpinc.mobile.facialbiometrics.core.data.models.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;", "", "", "transactionId", "images", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/SendChallengeRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTransactionId", "getImages"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SendChallengeRequest {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String images;
    private final String transactionId;

    public SendChallengeRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.transactionId = str;
        this.images = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.transactionId;
        String str2 = this.images;
        StringBuilder sb = new StringBuilder("SendChallengeRequest(transactionId=");
        sb.append(str);
        sb.append(", images=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.transactionId.hashCode() << 19) << this.images.hashCode() : (this.transactionId.hashCode() * 31) + this.images.hashCode();
        int i3 = ColorUtilsCompanion + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transactionId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImages() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.images;
        int i4 = i3 + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 57;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof SendChallengeRequest)) {
            int i3 = ColorUtilsCompanion + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SendChallengeRequest sendChallengeRequest = (SendChallengeRequest) other;
        if (!Intrinsics.areEqual(this.transactionId, sendChallengeRequest.transactionId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.images, sendChallengeRequest.images)) {
            return true;
        }
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final SendChallengeRequest copy(String transactionId, String images) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transactionId, "");
        Intrinsics.checkNotNullParameter(images, "");
        SendChallengeRequest sendChallengeRequest = new SendChallengeRequest(transactionId, images);
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sendChallengeRequest;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.images;
            int i4 = 70 / 0;
        } else {
            str = this.images;
        }
        int i5 = i2 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transactionId;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SendChallengeRequest copy$default(SendChallengeRequest sendChallengeRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 81;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = sendChallengeRequest.transactionId;
        }
        if ((i & 2) != 0) {
            str2 = sendChallengeRequest.images;
        }
        SendChallengeRequest sendChallengeRequestCopy = sendChallengeRequest.copy(str, str2);
        int i7 = ColorUtilsCompanion + 33;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return sendChallengeRequestCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
