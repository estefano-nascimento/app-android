package br.com.xpinc.finance.activation.termsandcondition.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", "", "UsingAntiFraud", "UsingOTP", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate$UsingAntiFraud;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate$UsingOTP;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Activate {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate$UsingAntiFraud;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UsingAntiFraud implements Activate {
        private static int ColorUtilsCompanion = 1;
        public static final UsingAntiFraud INSTANCE = new UsingAntiFraud();
        private static int IsEnabledMessage;

        private UsingAntiFraud() {
        }

        static {
            int i = IsEnabledMessage + 125;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate$UsingOTP;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UsingOTP implements Activate {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final UsingOTP INSTANCE = new UsingOTP();

        private UsingOTP() {
        }

        static {
            int i = ColorUtilsCompanion + 71;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
