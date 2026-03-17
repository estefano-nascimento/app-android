package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern;

import br.com.xpinc.financecomponenents.patterns.validation.CNPJValidationStrategy;
import br.com.xpinc.financecomponenents.patterns.validation.CPFValidationStrategy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/DocumentValidationCommand;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/IDocumentValidationCommand;", "Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/validation/CPFValidationStrategy;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/validation/CNPJValidationStrategy;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DocumentValidationCommand implements IDocumentValidationCommand {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CPFValidationStrategy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CNPJValidationStrategy FlutterError;

    @Inject
    public DocumentValidationCommand(CPFValidationStrategy cPFValidationStrategy, CNPJValidationStrategy cNPJValidationStrategy) {
        Intrinsics.checkNotNullParameter(cPFValidationStrategy, "");
        Intrinsics.checkNotNullParameter(cNPJValidationStrategy, "");
        this.IsEnabledMessage = cPFValidationStrategy;
        this.FlutterError = cNPJValidationStrategy;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.IDocumentValidationCommand
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.ColorUtils(p0)) {
            return true;
        }
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (CNPJValidationStrategy.ColorUtils(p0)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
