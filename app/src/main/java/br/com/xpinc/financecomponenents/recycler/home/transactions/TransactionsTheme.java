package br.com.xpinc.financecomponenents.recycler.home.transactions;

import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\r\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;", "", "", "p0", "<init>", "(I)V", "ColorUtilsCompanion", "I", "ColorUtils", "()I", "IsEnabledMessage", "Normal", "Inverse", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme$Inverse;", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme$Normal;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransactionsTheme {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme$Normal;", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Normal extends TransactionsTheme {
        private static int ColorUtils = 1;
        public static final Normal INSTANCE = new Normal();
        private static int IsEnabledMessageCompanion;

        private Normal() {
            super(R.style.ToggleMessage, null);
        }

        static {
            int i = ColorUtils + 125;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private TransactionsTheme(int i) {
        this.IsEnabledMessage = i;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme$Inverse;", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsTheme;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Inverse extends TransactionsTheme {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final Inverse INSTANCE = new Inverse();

        private Inverse() {
            super(R.style.WakelockPlusApiCompanion, null);
        }

        static {
            int i = ColorUtilsCompanion + 57;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ TransactionsTheme(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
