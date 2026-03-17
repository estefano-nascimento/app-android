package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.DocumentException;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/TransferenceToOtherOwnershipFormValidationStrategy;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "p0", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceToOtherOwnershipFormValidationStrategy implements ITransferenceFormValidationStrategy {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IDocumentValidationCommand IsEnabledMessageCompanion;

    @Inject
    public TransferenceToOtherOwnershipFormValidationStrategy(IDocumentValidationCommand iDocumentValidationCommand) {
        Intrinsics.checkNotNullParameter(iDocumentValidationCommand, "");
        this.IsEnabledMessageCompanion = iDocumentValidationCommand;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/TransferenceToOtherOwnershipFormValidationStrategy$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy
    public final void IsEnabledMessage(InputTransferenceData p0) throws DocumentException.Length, DocumentException.Invalid {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getAccountType();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getAccountType() == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        FlutterError(p0.getBranch());
        IsEnabledMessageCompanion(p0.getAccount());
        ColorUtilsCompanion(p0.getCorporateName());
        ColorUtils(p0.getDocument());
        int i3 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (!(!StringsKt.isBlank(p0))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private static void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if ((!StringsKt.isBlank(p0)) && p0.length() >= 2) {
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private static void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (!StringsKt.isBlank(p0)) {
            int i3 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (p0.length() == 4) {
                int i5 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final void ColorUtils(String p0) throws DocumentException.Length, DocumentException.Invalid {
        int i = 2 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0.length() != 14 && p0.length() != 18) {
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw DocumentException.Length.INSTANCE;
            }
            int i5 = 63 / 0;
            throw DocumentException.Length.INSTANCE;
        }
        if (!this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0)) {
            throw DocumentException.Invalid.INSTANCE;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 13;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
