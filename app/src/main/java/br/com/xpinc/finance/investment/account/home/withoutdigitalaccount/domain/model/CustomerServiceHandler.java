package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler;", "", "<init>", "()V", "FEEDBACK", "FAQ", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler$FAQ;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler$FEEDBACK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CustomerServiceHandler {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler$FEEDBACK;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FEEDBACK extends CustomerServiceHandler {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final FEEDBACK INSTANCE = new FEEDBACK();

        private FEEDBACK() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 19;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    private CustomerServiceHandler() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler$FAQ;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/CustomerServiceHandler;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FAQ extends CustomerServiceHandler {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final FAQ INSTANCE = new FAQ();

        private FAQ() {
            super(null);
        }

        static {
            int i = FlutterError + 119;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 52 / 0;
            }
        }
    }

    public /* synthetic */ CustomerServiceHandler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
