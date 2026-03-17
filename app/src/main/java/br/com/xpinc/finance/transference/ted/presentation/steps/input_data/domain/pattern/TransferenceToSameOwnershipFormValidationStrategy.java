package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/TransferenceToSameOwnershipFormValidationStrategy;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceToSameOwnershipFormValidationStrategy implements ITransferenceFormValidationStrategy {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public TransferenceToSameOwnershipFormValidationStrategy() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/TransferenceToSameOwnershipFormValidationStrategy$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy
    public final void IsEnabledMessage(InputTransferenceData p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getAccountType() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        IsEnabledMessageCompanion(p0.getAccount());
        ColorUtils(p0.getBranch());
        int i4 = FlutterError + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!StringsKt.isBlank(p0)) {
            int i4 = FlutterError + 121;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 ? p0.length() >= 2 : p0.length() >= 4) {
                int i5 = FlutterError + 91;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static void ColorUtils(String p0) {
        int i = 2 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0 ? (!StringsKt.isBlank(p0)) : StringsKt.isBlank(p0)) {
            if (p0.length() >= 4) {
                int i3 = IsEnabledMessageCompanion + 17;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 46 / 0;
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    static {
        int i = ColorUtils + 103;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }
}
