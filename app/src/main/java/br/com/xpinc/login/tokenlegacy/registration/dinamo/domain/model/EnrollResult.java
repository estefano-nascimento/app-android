package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/EnrollResult;", "", "", "otpCode", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getOtpCode", "()Ljava/lang/String;", "getChannel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnrollResult {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String channel;
    private final String otpCode;

    public EnrollResult(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.otpCode = str;
        this.channel = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EnrollResult(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 75 / 0;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 38 / 0;
            }
            int i6 = 2 % 2;
            str2 = "";
        }
        this(str, str2);
    }

    public final String getOtpCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.otpCode;
        }
        throw null;
    }

    public final String getChannel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.channel;
        int i4 = i3 + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public EnrollResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
