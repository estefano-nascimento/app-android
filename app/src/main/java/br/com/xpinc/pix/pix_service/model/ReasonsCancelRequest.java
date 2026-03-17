package br.com.xpinc.pix.pix_service.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelRequest;", "", "Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;", Constants.REASON, "<init>", "(Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;)V", "component1", "()Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;", "copy", "(Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;)Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/pix/pix_service/model/ReasonsCancelResponse;", "getReason"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ReasonsCancelRequest {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ReasonsCancelResponse reason;

    public ReasonsCancelRequest(ReasonsCancelResponse reasonsCancelResponse) {
        Intrinsics.checkNotNullParameter(reasonsCancelResponse, "");
        this.reason = reasonsCancelResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        ReasonsCancelResponse reasonsCancelResponse = this.reason;
        StringBuilder sb = new StringBuilder("ReasonsCancelRequest(reason=");
        sb.append(reasonsCancelResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.reason.hashCode();
        int i4 = ColorUtils + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final ReasonsCancelResponse getReason() {
        ReasonsCancelResponse reasonsCancelResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            reasonsCancelResponse = this.reason;
            int i4 = 3 / 0;
        } else {
            reasonsCancelResponse = this.reason;
        }
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return reasonsCancelResponse;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ReasonsCancelRequest) {
            return this.reason == ((ReasonsCancelRequest) other).reason;
        }
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        return i5 % 2 == 0;
    }

    public final ReasonsCancelRequest copy(ReasonsCancelResponse reason) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(reason, "");
        ReasonsCancelRequest reasonsCancelRequest = new ReasonsCancelRequest(reason);
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return reasonsCancelRequest;
    }

    public final ReasonsCancelResponse component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reason;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ReasonsCancelRequest copy$default(ReasonsCancelRequest reasonsCancelRequest, ReasonsCancelResponse reasonsCancelResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                ReasonsCancelResponse reasonsCancelResponse2 = reasonsCancelRequest.reason;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            reasonsCancelResponse = reasonsCancelRequest.reason;
        }
        ReasonsCancelRequest reasonsCancelRequestCopy = reasonsCancelRequest.copy(reasonsCancelResponse);
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return reasonsCancelRequestCopy;
    }
}
