package br.com.xpinc.mobile.facialbiometrics.shared.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/log/SDKLogger;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;", "<init>", "()V", "", "p0", "p1", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SDKLogger implements FacialBiometricsLogger {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricsLogger
    public final void ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            throw null;
        }
    }
}
