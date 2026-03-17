package br.com.xpinc.mobile.facade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facade/AntifraudValidationChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "", "productType", "", "transactionId", "", "antifraudValidation", "(ILjava/lang/String;)V", "antifraudValidationNotLoggedIn", "getChannelName", "()Ljava/lang/String;", "getEventChannelName"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface AntifraudValidationChannel extends BaseChannel, BaseEventChannel {
    void antifraudValidation(int productType, String transactionId);

    void antifraudValidationNotLoggedIn(int productType, String transactionId);

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    String getEventChannelName();

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        public static String getEventChannelName(AntifraudValidationChannel antifraudValidationChannel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 109;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return "xpinc.flutter.facade/antifraud_validation_listener";
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static String getChannelName(AntifraudValidationChannel antifraudValidationChannel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 13;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return "xpinc.flutter.facade/antifraud_validation";
        }
    }
}
