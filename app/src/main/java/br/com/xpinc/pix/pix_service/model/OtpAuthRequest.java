package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/OtpAuthRequest;", "Lbr/com/xpinc/pix/pix_service/model/AuthenticallyRequest;", "", "otpCode", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getOtpCode", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class OtpAuthRequest implements AuthenticallyRequest {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final transient String otpCode;

    public OtpAuthRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.otpCode = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OtpAuthRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 57 / 0;
            }
            int i4 = 2 % 2;
            str = "";
        }
        this(str);
    }

    public String getOtpCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.otpCode;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public OtpAuthRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
