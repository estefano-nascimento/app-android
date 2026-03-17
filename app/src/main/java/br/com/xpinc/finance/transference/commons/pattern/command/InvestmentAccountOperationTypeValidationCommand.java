package br.com.xpinc.finance.transference.commons.pattern.command;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.pattern.strategy.InvestmentAccountRequestInputTransferenceValueValidationStrategy;
import br.com.xpinc.finance.transference.commons.pattern.strategy.SchedulingInputTransferenceValueValidationStrategy;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\n8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001b\u0010\u000b\u001a\u00020\u000f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/InvestmentAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IInvestmentAccountOperationTypeValidationCommand;", "<init>", "()V", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/pattern/strategy/InvestmentAccountRequestInputTransferenceValueValidationStrategy;", "FlutterError", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/commons/pattern/strategy/InvestmentAccountRequestInputTransferenceValueValidationStrategy;", "ColorUtils", "Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountOperationTypeValidationCommand implements IInvestmentAccountOperationTypeValidationCommand {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.InvestmentAccountOperationTypeValidationCommand$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            InvestmentAccountRequestInputTransferenceValueValidationStrategy investmentAccountRequestInputTransferenceValueValidationStrategyColorUtils = InvestmentAccountOperationTypeValidationCommand.ColorUtils();
            int i4 = ColorUtilsCompanion + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return investmentAccountRequestInputTransferenceValueValidationStrategyColorUtils;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.InvestmentAccountOperationTypeValidationCommand$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                InvestmentAccountOperationTypeValidationCommand.ColorUtilsCompanion();
                obj.hashCode();
                throw null;
            }
            SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategyColorUtilsCompanion = InvestmentAccountOperationTypeValidationCommand.ColorUtilsCompanion();
            int i3 = ColorUtilsCompanion + 105;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return schedulingInputTransferenceValueValidationStrategyColorUtilsCompanion;
            }
            obj.hashCode();
            throw null;
        }
    });

    @Inject
    public InvestmentAccountOperationTypeValidationCommand() {
    }

    private final InvestmentAccountRequestInputTransferenceValueValidationStrategy FlutterError() {
        InvestmentAccountRequestInputTransferenceValueValidationStrategy investmentAccountRequestInputTransferenceValueValidationStrategy;
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            investmentAccountRequestInputTransferenceValueValidationStrategy = (InvestmentAccountRequestInputTransferenceValueValidationStrategy) this.ColorUtils.getValue();
            int i3 = 77 / 0;
        } else {
            investmentAccountRequestInputTransferenceValueValidationStrategy = (InvestmentAccountRequestInputTransferenceValueValidationStrategy) this.ColorUtils.getValue();
        }
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountRequestInputTransferenceValueValidationStrategy;
    }

    private static final InvestmentAccountRequestInputTransferenceValueValidationStrategy IsEnabledMessageCompanion() {
        int i = 2 % 2;
        InvestmentAccountRequestInputTransferenceValueValidationStrategy investmentAccountRequestInputTransferenceValueValidationStrategy = new InvestmentAccountRequestInputTransferenceValueValidationStrategy();
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return investmentAccountRequestInputTransferenceValueValidationStrategy;
    }

    private final SchedulingInputTransferenceValueValidationStrategy IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategy = (SchedulingInputTransferenceValueValidationStrategy) this.FlutterError.getValue();
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return schedulingInputTransferenceValueValidationStrategy;
    }

    private static final SchedulingInputTransferenceValueValidationStrategy Messages_gKt() {
        int i = 2 % 2;
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategy = new SchedulingInputTransferenceValueValidationStrategy();
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return schedulingInputTransferenceValueValidationStrategy;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IOperationTypeValidationCommand
    public final Single<OperationType> ColorUtilsCompanion(final InputTransferenceValue p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<OperationType> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.commons.pattern.command.InvestmentAccountOperationTypeValidationCommand$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InputTransferenceValue inputTransferenceValue = p0;
                if (i4 == 0) {
                    return InvestmentAccountOperationTypeValidationCommand.ColorUtilsCompanion(inputTransferenceValue, this);
                }
                InvestmentAccountOperationTypeValidationCommand.ColorUtilsCompanion(inputTransferenceValue, this);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final OperationType IsEnabledMessage(InputTransferenceValue inputTransferenceValue, InvestmentAccountOperationTypeValidationCommand investmentAccountOperationTypeValidationCommand) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValue, "");
        Intrinsics.checkNotNullParameter(investmentAccountOperationTypeValidationCommand, "");
        boolean zIsDateToggleEnabled = inputTransferenceValue.isDateToggleEnabled();
        if (zIsDateToggleEnabled) {
            int i4 = ColorUtils + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            investmentAccountOperationTypeValidationCommand.IsEnabledMessage();
            return SchedulingInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(inputTransferenceValue);
        }
        if (zIsDateToggleEnabled) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = IsEnabledMessageCompanion + 101;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            investmentAccountOperationTypeValidationCommand.FlutterError();
            return InvestmentAccountRequestInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(inputTransferenceValue);
        }
        investmentAccountOperationTypeValidationCommand.FlutterError();
        int i7 = 42 / 0;
        return InvestmentAccountRequestInputTransferenceValueValidationStrategy.IsEnabledMessageCompanion(inputTransferenceValue);
    }

    public static /* synthetic */ OperationType ColorUtilsCompanion(InputTransferenceValue inputTransferenceValue, InvestmentAccountOperationTypeValidationCommand investmentAccountOperationTypeValidationCommand) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(inputTransferenceValue, investmentAccountOperationTypeValidationCommand);
        }
        IsEnabledMessage(inputTransferenceValue, investmentAccountOperationTypeValidationCommand);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SchedulingInputTransferenceValueValidationStrategy ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SchedulingInputTransferenceValueValidationStrategy schedulingInputTransferenceValueValidationStrategyMessages_gKt = Messages_gKt();
        int i4 = ColorUtils + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return schedulingInputTransferenceValueValidationStrategyMessages_gKt;
    }

    public static /* synthetic */ InvestmentAccountRequestInputTransferenceValueValidationStrategy ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountRequestInputTransferenceValueValidationStrategy investmentAccountRequestInputTransferenceValueValidationStrategyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 95 / 0;
        }
        return investmentAccountRequestInputTransferenceValueValidationStrategyIsEnabledMessageCompanion;
    }
}
