package br.com.xpinc.financecomponenents.patterns;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V", "CopyBranchClicked", "CopyAccountClicked", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction$CopyAccountClicked;", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction$CopyBranchClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class OnBankCardAction implements IHomeAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction$CopyBranchClicked;", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CopyBranchClicked extends OnBankCardAction {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final CopyBranchClicked INSTANCE = new CopyBranchClicked();

        private CopyBranchClicked() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 103;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private OnBankCardAction() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction$CopyAccountClicked;", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CopyAccountClicked extends OnBankCardAction {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final CopyAccountClicked INSTANCE = new CopyAccountClicked();

        private CopyAccountClicked() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 75;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 43 / 0;
            }
        }
    }

    public /* synthetic */ OnBankCardAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
