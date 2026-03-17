package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor;

import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BankInformation;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.agent.Global;
import io.reactivex.Single;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/StepTransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryInteractor implements IStepTransferenceSummaryInteractor {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private final IUsingXPAccountTransferenceBuilder ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final UsingAnXPAccount FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDateHelper ColorUtilsCompanion;

    @Inject
    public StepTransferenceSummaryInteractor(IReporter iReporter, IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder, IDateHelper iDateHelper) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iUsingXPAccountTransferenceBuilder, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        this.IsEnabledMessage = iReporter;
        this.ColorUtils = iUsingXPAccountTransferenceBuilder;
        this.ColorUtilsCompanion = iDateHelper;
        this.FlutterError = iUsingXPAccountTransferenceBuilder.IsEnabledMessageCompanion();
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.IStepTransferenceSummaryInteractor
    public final Single<TransferenceSummary> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<TransferenceSummary> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.StepTransferenceSummaryInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StepTransferenceSummaryInteractor.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    throw null;
                }
                TransferenceSummary transferenceSummaryIsEnabledMessage = StepTransferenceSummaryInteractor.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 101;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return transferenceSummaryIsEnabledMessage;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ToggleMessageCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final TransferenceSummary ColorUtilsCompanion(StepTransferenceSummaryInteractor stepTransferenceSummaryInteractor) {
        String strColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryInteractor, "");
        BankInformation bankInformation = stepTransferenceSummaryInteractor.FlutterError.getBeneficiaryInformation().getBankInformation();
        String strIsEnabledMessage = FinanceCurrencyExtKt.IsEnabledMessage(stepTransferenceSummaryInteractor.FlutterError.getValue(), null, null, 3);
        String schedulingDate = stepTransferenceSummaryInteractor.FlutterError.getSchedulingDate();
        if (schedulingDate == null) {
            int i4 = IsEnabledMessageCompanion + 11;
            ToggleMessageCompanion = i4 % 128;
            strColorUtilsCompanion = i4 % 2 == 0 ? FinanceDateExtKt.ColorUtilsCompanion(stepTransferenceSummaryInteractor.ColorUtilsCompanion.ColorUtilsCompanion(), null, null, null, 4) : FinanceDateExtKt.ColorUtilsCompanion(stepTransferenceSummaryInteractor.ColorUtilsCompanion.ColorUtilsCompanion(), null, null, null, 7);
        } else {
            strColorUtilsCompanion = schedulingDate;
        }
        return new TransferenceSummary(bankInformation, strIsEnabledMessage, strColorUtilsCompanion, stepTransferenceSummaryInteractor.FlutterError.getBeneficiaryInformation().getDocument(), stepTransferenceSummaryInteractor.FlutterError.getBeneficiaryInformation().getName(), stepTransferenceSummaryInteractor.FlutterError(stepTransferenceSummaryInteractor.FlutterError.getBeneficiaryInformation().getName()), null, 64, null);
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.IStepTransferenceSummaryInteractor
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage(p0);
        int i3 = ToggleMessageCompanion + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final String FlutterError(String p0) {
        int i = 2 % 2;
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) p0, new String[]{" "}, false, 0, 6, (Object) null);
            char cFirst = StringsKt.first((CharSequence) CollectionsKt.first(listSplit$default));
            char cFirst2 = StringsKt.first((CharSequence) CollectionsKt.last(listSplit$default));
            StringBuilder sb = new StringBuilder();
            sb.append(cFirst);
            sb.append(cFirst2);
            String string = sb.toString();
            int i2 = ToggleMessageCompanion + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        } catch (Throwable th) {
            this.IsEnabledMessage.FlutterError(th);
            return Global.HYPHEN;
        }
    }

    public static /* synthetic */ TransferenceSummary IsEnabledMessage(StepTransferenceSummaryInteractor stepTransferenceSummaryInteractor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceSummary transferenceSummaryColorUtilsCompanion = ColorUtilsCompanion(stepTransferenceSummaryInteractor);
        int i4 = IsEnabledMessageCompanion + 7;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return transferenceSummaryColorUtilsCompanion;
    }
}
