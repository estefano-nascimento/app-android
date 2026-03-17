package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "OnStatementItemClicked", "OnStatementMenuClicked", "OnSchedulingMenuClicked", "OnReceiptsMenuClicked", "OnFetchLastTransactions", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnFetchLastTransactions;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnReceiptsMenuClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnSchedulingMenuClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnStatementItemClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnStatementMenuClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TransactionItemAction implements IHomeAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnStatementItemClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnStatementItemClicked extends TransactionItemAction {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final OnStatementItemClicked INSTANCE = new OnStatementItemClicked();

        private OnStatementItemClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 5;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 49 / 0;
            }
        }
    }

    private TransactionItemAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnStatementMenuClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnStatementMenuClicked extends TransactionItemAction {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final OnStatementMenuClicked INSTANCE = new OnStatementMenuClicked();

        private OnStatementMenuClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 75;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnSchedulingMenuClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnSchedulingMenuClicked extends TransactionItemAction {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final OnSchedulingMenuClicked INSTANCE = new OnSchedulingMenuClicked();

        private OnSchedulingMenuClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 41;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnReceiptsMenuClicked;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnReceiptsMenuClicked extends TransactionItemAction {
        private static int FlutterError = 0;
        public static final OnReceiptsMenuClicked INSTANCE = new OnReceiptsMenuClicked();
        private static int IsEnabledMessage = 1;

        private OnReceiptsMenuClicked() {
            super(null);
        }

        static {
            int i = FlutterError + 9;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction$OnFetchLastTransactions;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnFetchLastTransactions extends TransactionItemAction {
        private static int ColorUtilsCompanion = 0;
        public static final OnFetchLastTransactions INSTANCE = new OnFetchLastTransactions();
        private static int IsEnabledMessageCompanion = 1;

        private OnFetchLastTransactions() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 47;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 77 / 0;
            }
        }
    }

    public /* synthetic */ TransactionItemAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
