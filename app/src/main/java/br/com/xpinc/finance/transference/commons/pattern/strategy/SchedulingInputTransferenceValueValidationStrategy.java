package br.com.xpinc.finance.transference.commons.pattern.strategy;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.model.OverdraftData;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy;", "", "<init>", "()V", "validate", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "inputTransferenceValue", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "availableBalanceToTransfer", "", "Companion", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SchedulingInputTransferenceValueValidationStrategy {
    private static int ColorUtils = 1;
    private static final Companion ColorUtilsCompanion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/strategy/SchedulingInputTransferenceValueValidationStrategy$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ OperationType IsEnabledMessageCompanion(InputTransferenceValue inputTransferenceValue) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OperationType operationTypeIsEnabledMessageCompanion = IsEnabledMessageCompanion(inputTransferenceValue, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return operationTypeIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static OperationType IsEnabledMessageCompanion(InputTransferenceValue inputTransferenceValue, double d) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValue, "");
        if (inputTransferenceValue.getAmount() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (inputTransferenceValue.getAmount().doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            inputTransferenceValue.getSchedulingDate();
            throw null;
        }
        if (inputTransferenceValue.getSchedulingDate() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!inputTransferenceValue.isDateToggleEnabled()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (inputTransferenceValue.getAmount().doubleValue() > d) {
            int i3 = FlutterError + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            OverdraftData overdraftData = inputTransferenceValue.getOverdraftData();
            if (overdraftData != null) {
                int i5 = IsEnabledMessageCompanion + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                if (overdraftData.getAmountWithOverdraft() >= inputTransferenceValue.getAmount().doubleValue()) {
                    if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        d = 0.0d;
                    }
                    OperationType.Schedule schedule = new OperationType.Schedule(inputTransferenceValue.getAmount().doubleValue(), inputTransferenceValue.getSchedulingDate(), inputTransferenceValue.getAmount().doubleValue() - d);
                    int i7 = FlutterError + 91;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 39 / 0;
                    }
                    return schedule;
                }
            }
        }
        OperationType.Schedule schedule2 = new OperationType.Schedule(inputTransferenceValue.getAmount().doubleValue(), inputTransferenceValue.getSchedulingDate(), inputTransferenceValue.getConsumedValue());
        int i9 = FlutterError + 59;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return schedule2;
    }

    static {
        int i = ColorUtils + 115;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
