package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response;

import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "status", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)V", "component1", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "copy", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/UserStatusResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserStatusResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final FacialBiometricsUserStatusEnum status;

    public UserStatusResponse(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
        this.status = facialBiometricsUserStatusEnum;
    }

    public final String toString() {
        int i = 2 % 2;
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
        StringBuilder sb = new StringBuilder("UserStatusResponse(status=");
        sb.append(facialBiometricsUserStatusEnum);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.status.hashCode();
        int i4 = ColorUtils + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final FacialBiometricsUserStatusEnum getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return facialBiometricsUserStatusEnum;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof UserStatusResponse) {
            return this.status == ((UserStatusResponse) other).status;
        }
        int i4 = i2 + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i2 + 11;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 27 / 0;
        }
        return false;
    }

    public final UserStatusResponse copy(FacialBiometricsUserStatusEnum status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(status, "");
        UserStatusResponse userStatusResponse = new UserStatusResponse(status);
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return userStatusResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FacialBiometricsUserStatusEnum component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum = this.status;
        int i4 = i2 + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsUserStatusEnum;
    }

    public static /* synthetic */ UserStatusResponse copy$default(UserStatusResponse userStatusResponse, FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 55;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i & 1;
        if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 25;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum2 = userStatusResponse.status;
                throw null;
            }
            facialBiometricsUserStatusEnum = userStatusResponse.status;
        }
        UserStatusResponse userStatusResponseCopy = userStatusResponse.copy(facialBiometricsUserStatusEnum);
        int i7 = ColorUtils + 69;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return userStatusResponseCopy;
    }
}
