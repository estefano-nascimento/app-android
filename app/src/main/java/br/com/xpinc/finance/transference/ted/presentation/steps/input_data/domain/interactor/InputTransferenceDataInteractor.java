package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor;

import br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.data.repository.IInputTransferenceDataRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceData;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.pattern.ITransferenceFormValidationStrategy;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.BiFunction;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R,\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010 \u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0014\u0010(\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010)"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/InputTransferenceDataInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;", "p0", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "p1", "Lio/reactivex/functions/BiFunction;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "p2", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p3", "p4", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;", "p5", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "p6", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;Lio/reactivex/functions/BiFunction;Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;ZLbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;)V", "Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;)Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/data/repository/IInputTransferenceDataRepository;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "Lio/reactivex/functions/BiFunction;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "Z", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/pattern/ITransferenceFormValidationStrategy;", "ToggleMessage", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceDataInteractor implements IInputTransferenceDataInteractor {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IInputTransferenceDataRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ISummaryTEDScreenInFlutterFeatureToggle WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceFormValidationStrategy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion;

    @Inject
    public InputTransferenceDataInteractor(IInputTransferenceDataRepository iInputTransferenceDataRepository, ITransferenceUsingAgencyAndAccountRepository iTransferenceUsingAgencyAndAccountRepository, BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm> biFunction, ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, boolean z, ITransferenceFormValidationStrategy iTransferenceFormValidationStrategy, ISummaryTEDScreenInFlutterFeatureToggle iSummaryTEDScreenInFlutterFeatureToggle) {
        Intrinsics.checkNotNullParameter(iInputTransferenceDataRepository, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountRepository, "");
        Intrinsics.checkNotNullParameter(biFunction, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(iTransferenceFormValidationStrategy, "");
        Intrinsics.checkNotNullParameter(iSummaryTEDScreenInFlutterFeatureToggle, "");
        this.IsEnabledMessageCompanion = iInputTransferenceDataRepository;
        this.IsEnabledMessage = iTransferenceUsingAgencyAndAccountRepository;
        this.ColorUtils = biFunction;
        this.ColorUtilsCompanion = iTransferenceUsingAgencyAndAccountBuilder;
        this.FlutterError = z;
        this.ToggleMessage = iTransferenceFormValidationStrategy;
        this.WakelockPlusApi = iSummaryTEDScreenInFlutterFeatureToggle;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor
    public final Single<InputBeneficiaryDataForm> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<InputBeneficiaryDataForm> singleZip = Single.zip(this.IsEnabledMessageCompanion.ColorUtils(), Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.InputTransferenceDataInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                InputTransferenceDataInteractor inputTransferenceDataInteractor = this.IsEnabledMessage;
                if (i4 == 0) {
                    return InputTransferenceDataInteractor.ColorUtilsCompanion(inputTransferenceDataInteractor);
                }
                InputTransferenceDataInteractor.ColorUtilsCompanion(inputTransferenceDataInteractor);
                throw null;
            }
        }), this.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleZip;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean ColorUtils(InputTransferenceDataInteractor inputTransferenceDataInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceDataInteractor, "");
        Boolean boolValueOf = Boolean.valueOf(inputTransferenceDataInteractor.FlutterError);
        int i4 = Messages_gKt + 63;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor
    public final Completable IsEnabledMessage(final InputTransferenceData p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.InputTransferenceDataInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InputTransferenceDataInteractor inputTransferenceDataInteractor = this.IsEnabledMessage;
                if (i4 == 0) {
                    return InputTransferenceDataInteractor.ColorUtils(inputTransferenceDataInteractor, p0);
                }
                int i5 = 10 / 0;
                return InputTransferenceDataInteractor.ColorUtils(inputTransferenceDataInteractor, p0);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return completableFromCallable;
    }

    private static final Object IsEnabledMessage(InputTransferenceDataInteractor inputTransferenceDataInteractor, InputTransferenceData inputTransferenceData) {
        String document;
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputTransferenceDataInteractor, "");
            Intrinsics.checkNotNullParameter(inputTransferenceData, "");
            inputTransferenceDataInteractor.ToggleMessage.IsEnabledMessage(inputTransferenceData);
            ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder = inputTransferenceDataInteractor.ColorUtilsCompanion;
            boolean z = inputTransferenceDataInteractor.FlutterError;
            str.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputTransferenceDataInteractor, "");
        Intrinsics.checkNotNullParameter(inputTransferenceData, "");
        inputTransferenceDataInteractor.ToggleMessage.IsEnabledMessage(inputTransferenceData);
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder2 = inputTransferenceDataInteractor.ColorUtilsCompanion;
        if (inputTransferenceDataInteractor.FlutterError) {
            int i3 = Messages_gKt + 9;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 % 2;
            }
            document = null;
        } else {
            document = inputTransferenceData.getDocument();
        }
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderMessages_gKt = iTransferenceUsingAgencyAndAccountBuilder2.IsEnabledMessage(document).Messages_gKt(inputTransferenceDataInteractor.FlutterError ? null : inputTransferenceData.getCorporateName());
        AccountType accountType = inputTransferenceData.getAccountType();
        Intrinsics.checkNotNull(accountType);
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessageCompanion = iTransferenceUsingAgencyAndAccountBuilderMessages_gKt.IsEnabledMessageCompanion(accountType);
        String branch = inputTransferenceData.getBranch();
        Intrinsics.checkNotNull(branch);
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderFlutterError = iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessageCompanion.FlutterError(branch);
        String account = inputTransferenceData.getAccount();
        Intrinsics.checkNotNull(account);
        return iTransferenceUsingAgencyAndAccountBuilderFlutterError.ColorUtils(account).ColorUtils(inputTransferenceData.getSaveContact());
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.InputTransferenceDataInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = InputTransferenceDataInteractor.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 35 / 0;
        }
        return completableFromCallable;
    }

    private static final Unit FlutterError(InputTransferenceDataInteractor inputTransferenceDataInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceDataInteractor, "");
        if (inputTransferenceDataInteractor.WakelockPlusApi.IsEnabledMessage()) {
            int i4 = Messages_gKt;
            int i5 = i4 + 5;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            if (!(!inputTransferenceDataInteractor.FlutterError)) {
                int i7 = i4 + 105;
                ToggleMessage = i7 % 128;
                int i8 = i7 % 2;
                AccountDetailsResponse accountDetailsResponseBlockingGet = inputTransferenceDataInteractor.IsEnabledMessage.ColorUtilsCompanion().blockingGet();
                inputTransferenceDataInteractor.ColorUtilsCompanion.IsEnabledMessage(accountDetailsResponseBlockingGet.getPersonalInformation().getDocument()).Messages_gKt(accountDetailsResponseBlockingGet.getPersonalInformation().getName());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit IsEnabledMessage(InputTransferenceDataInteractor inputTransferenceDataInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(inputTransferenceDataInteractor);
        }
        FlutterError(inputTransferenceDataInteractor);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Object ColorUtils(InputTransferenceDataInteractor inputTransferenceDataInteractor, InputTransferenceData inputTransferenceData) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(inputTransferenceDataInteractor, inputTransferenceData);
        int i4 = Messages_gKt + 15;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Boolean ColorUtilsCompanion(InputTransferenceDataInteractor inputTransferenceDataInteractor) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(inputTransferenceDataInteractor);
            throw null;
        }
        Boolean boolColorUtils = ColorUtils(inputTransferenceDataInteractor);
        int i3 = Messages_gKt + 111;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return boolColorUtils;
        }
        obj.hashCode();
        throw null;
    }
}
