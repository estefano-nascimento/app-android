package br.com.xpinc.finance.digitalaccount.home.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "", "<init>", "()V", "Activation", "Transfer", "Statement", "Payment", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Activation;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Payment;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Statement;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Transfer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ShortcutType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Activation;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Activation extends ShortcutType {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Activation INSTANCE = new Activation();

        private Activation() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 125;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private ShortcutType() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Transfer;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Transfer extends ShortcutType {
        private static int ColorUtils = 0;
        public static final Transfer INSTANCE = new Transfer();
        private static int IsEnabledMessageCompanion = 1;

        private Transfer() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 121;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 7 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Statement;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Statement extends ShortcutType {
        private static int FlutterError = 1;
        public static final Statement INSTANCE = new Statement();
        private static int IsEnabledMessage;

        private Statement() {
            super(null);
        }

        static {
            int i = FlutterError + 79;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType$Payment;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Payment extends ShortcutType {
        private static int ColorUtils = 0;
        public static final Payment INSTANCE = new Payment();
        private static int IsEnabledMessageCompanion = 1;

        private Payment() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 101;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ ShortcutType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
