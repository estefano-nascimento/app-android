package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.AntifraudSDK;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudProvider;", "", "provideAntifraudSDK", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "productId", "", "operationType", "", "otpLoadType", "Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudProvider {
    AntifraudSDK FlutterError(int i, String str, AntiFraudOtpLoadType antiFraudOtpLoadType);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ AntifraudSDK IsEnabledMessageCompanion(AntifraudProvider antifraudProvider, String str) {
            AntiFraudOtpLoadType antiFraudOtpLoadType;
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 63;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                antiFraudOtpLoadType = AntiFraudOtpLoadType.ColorUtilsCompanion;
                i = 117;
            } else {
                antiFraudOtpLoadType = AntiFraudOtpLoadType.ColorUtilsCompanion;
                i = 22;
            }
            return antifraudProvider.FlutterError(i, str, antiFraudOtpLoadType);
        }
    }
}
