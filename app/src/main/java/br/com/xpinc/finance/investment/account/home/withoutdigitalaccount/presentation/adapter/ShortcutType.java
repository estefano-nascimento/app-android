package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType;", "", "<init>", "()V", "Activation", "Transfer", "Statement", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Activation;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Statement;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Transfer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ShortcutType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Activation;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Activation extends ShortcutType {
        private static int ColorUtils = 1;
        public static final Activation INSTANCE = new Activation();
        private static int IsEnabledMessageCompanion;

        private Activation() {
            super(null);
        }

        static {
            int i = ColorUtils + 21;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private ShortcutType() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Transfer;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Transfer extends ShortcutType {
        private static int ColorUtilsCompanion = 1;
        public static final Transfer INSTANCE = new Transfer();
        private static int IsEnabledMessage;

        private Transfer() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 71;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType$Statement;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Statement extends ShortcutType {
        private static int ColorUtils = 1;
        public static final Statement INSTANCE = new Statement();
        private static int IsEnabledMessage;

        private Statement() {
            super(null);
        }

        static {
            int i = ColorUtils + 29;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ShortcutType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
