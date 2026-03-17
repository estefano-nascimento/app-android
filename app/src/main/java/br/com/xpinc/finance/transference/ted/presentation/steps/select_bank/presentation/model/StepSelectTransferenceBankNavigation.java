package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;", "", "<init>", "()V", "GoToValueStep", "GoToTransferBetweenXpAccounts", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation$GoToTransferBetweenXpAccounts;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation$GoToValueStep;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepSelectTransferenceBankNavigation {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation$GoToValueStep;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToValueStep extends StepSelectTransferenceBankNavigation {
        public static final GoToValueStep INSTANCE = new GoToValueStep();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private GoToValueStep() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private StepSelectTransferenceBankNavigation() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation$GoToTransferBetweenXpAccounts;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GoToTransferBetweenXpAccounts extends StepSelectTransferenceBankNavigation {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final GoToTransferBetweenXpAccounts INSTANCE = new GoToTransferBetweenXpAccounts();

        private GoToTransferBetweenXpAccounts() {
            super(null);
        }

        static {
            int i = ColorUtils + 3;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StepSelectTransferenceBankNavigation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
