package br.com.xpinc.financecomponenents.biometric.base;

import android.content.Intent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAuth;", "", "", "p0", "Landroid/content/Intent;", "p1", "", "FlutterError", "(ILandroid/content/Intent;)V", "Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "IsEnabledMessage", "()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface BiometryAuth {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    void FlutterError(int p0, Intent p1);

    BaseBiometryAuthViewModel IsEnabledMessage();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAuth$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = FlutterError + 91;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 10 / 0;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX WARN: Removed duplicated region for block: B:40:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x002b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void FlutterError(br.com.xpinc.financecomponenents.biometric.base.BiometryAuth r3, int r4, android.content.Intent r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.FlutterError
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r1 = 567(0x237, float:7.95E-43)
                if (r4 != r1) goto L38
                int r2 = r2 + 107
                int r4 = r2 % 128
                br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.FlutterError = r4
                int r2 = r2 % r0
                br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthViewModel r3 = r3.IsEnabledMessage()
                if (r2 != 0) goto L24
                r4 = 96
                int r4 = r4 / 0
                if (r5 == 0) goto L2b
                goto L26
            L24:
                if (r5 == 0) goto L2b
            L26:
                br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult r4 = br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt.IsEnabledMessage(r5)
                goto L2c
            L2b:
                r4 = 0
            L2c:
                r3.FlutterError(r4)
                int r3 = br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.FlutterError
                int r3 = r3 + 119
                int r4 = r3 % 128
                br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.ColorUtilsCompanion = r4
                int r3 = r3 % r0
            L38:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.base.BiometryAuth.DefaultImpls.FlutterError(br.com.xpinc.financecomponenents.biometric.base.BiometryAuth, int, android.content.Intent):void");
        }
    }
}
