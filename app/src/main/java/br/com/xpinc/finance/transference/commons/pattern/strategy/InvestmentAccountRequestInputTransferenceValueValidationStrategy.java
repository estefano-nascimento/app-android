package br.com.xpinc.finance.transference.commons.pattern.strategy;

import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/strategy/InvestmentAccountRequestInputTransferenceValueValidationStrategy;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "p0", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lbr/com/xpinc/finance/transference/commons/model/OperationType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountRequestInputTransferenceValueValidationStrategy {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public InvestmentAccountRequestInputTransferenceValueValidationStrategy() {
    }

    public static OperationType IsEnabledMessageCompanion(InputTransferenceValue p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getAmount() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if (p0.getAmount().doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (p0.getSchedulingDate() != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i6 = ColorUtils + 7;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0 ? !(!p0.isDateToggleEnabled()) : !p0.isDateToggleEnabled()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        OperationType.Request request = new OperationType.Request(p0.getAmount().doubleValue());
        int i7 = IsEnabledMessageCompanion + 29;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 74 / 0;
        }
        return request;
    }
}
