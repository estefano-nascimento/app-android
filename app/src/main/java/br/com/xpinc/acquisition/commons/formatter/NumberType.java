package br.com.xpinc.acquisition.commons.formatter;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/acquisition/commons/formatter/NumberType;", "", "Currency", "Percent", "Lbr/com/xpinc/acquisition/commons/formatter/NumberType$Currency;", "Lbr/com/xpinc/acquisition/commons/formatter/NumberType$Percent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NumberType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/commons/formatter/NumberType$Currency;", "Lbr/com/xpinc/acquisition/commons/formatter/NumberType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Currency implements NumberType {
        private static int FlutterError = 0;
        public static final Currency INSTANCE = new Currency();
        private static int IsEnabledMessage = 1;

        private Currency() {
        }

        static {
            int i = IsEnabledMessage + 67;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/commons/formatter/NumberType$Percent;", "Lbr/com/xpinc/acquisition/commons/formatter/NumberType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Percent implements NumberType {
        private static int ColorUtils = 0;
        public static final Percent INSTANCE = new Percent();
        private static int IsEnabledMessage = 1;

        private Percent() {
        }

        static {
            int i = ColorUtils + 111;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
