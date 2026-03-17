package br.com.xpinc.mobile.facade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facade/AntifraudFacialBiometricsChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "", "transactionId", "", "facialBiometricsResult", "(Ljava/lang/String;)V", "getChannelName", "()Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AntifraudFacialBiometricsChannel extends BaseChannel {
    void facialBiometricsResult(String transactionId);

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        public static String getChannelName(AntifraudFacialBiometricsChannel antifraudFacialBiometricsChannel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 73 / 0;
            }
            return "xpinc.flutter.facade/antifraudFacialBiometrics";
        }
    }
}
