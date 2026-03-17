package br.com.xpinc.finance.activation.termsandcondition.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "", "Otp", "AntiFraud", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType$AntiFraud;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType$Otp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountActivationAuthType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType$Otp;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Otp implements DigitalAccountActivationAuthType {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Otp INSTANCE = new Otp();

        private Otp() {
        }

        static {
            int i = ColorUtils + 39;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType$AntiFraud;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AntiFraud implements DigitalAccountActivationAuthType {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final AntiFraud INSTANCE = new AntiFraud();

        private AntiFraud() {
        }

        static {
            int i = ColorUtils + 107;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
