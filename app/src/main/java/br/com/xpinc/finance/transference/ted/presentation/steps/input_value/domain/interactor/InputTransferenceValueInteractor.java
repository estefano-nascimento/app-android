package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.service.core.model.AntifraudRequest;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.service.model.DigitalAccountLimitResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountTransferenceContextResponse;
import br.com.xpinc.finance.transference.service.model.DigitalAccountValidationDateResponse;
import br.com.xpinc.finance.transference.service.model.TedUsingAgencyAndAccountFlutter;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data.IInputTransferenceValueRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.CheckLimit;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.IBalanceProvider;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 L2\u00020\u0001:\u0001LB\u009f\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0004\u0012\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0003\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J)\u0010*\u001a\u00020)2\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\b\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\f\u0012\b\u0012\u0006*\u00020,0,0$H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070$2\u0006\u0010\u0003\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070$2\u0006\u0010\u0003\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00101J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0$H\u0016¢\u0006\u0004\b*\u0010.J#\u0010*\u001a\u00020)2\b\u0010\u0003\u001a\u0004\u0018\u00010(2\b\u0010\b\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b*\u00103J)\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0$2\b\u0010\u0003\u001a\u0004\u0018\u00010(2\b\u0010\b\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b&\u00104J\u001f\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0$2\b\u0010\u0003\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b-\u00105J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u0002060$H\u0016¢\u0006\u0004\b&\u0010.R\u0014\u00102\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R&\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00109R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R,\u0010*\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0004\u0012\u00020\u000f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010;R\u0014\u0010-\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<R\u0014\u0010:\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010=R\u0014\u0010@\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u00107\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010FR\u0014\u0010H\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010GR\u0014\u0010A\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010I\u001a\u00020(8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b2\u0010K"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "p1", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountLimitResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/CheckLimit;", "p2", "Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/transference/service/model/DigitalAccountTransferenceContextResponse;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "p3", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "p4", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p5", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "p6", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p7", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "p8", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "p9", "", "p10", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p11", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lio/reactivex/functions/BiFunction;Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;ZLbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)V", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;DLjava/lang/Double;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/service/model/TedUsingAgencyAndAccountFlutter;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Completable;", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Single;", "(Ljava/lang/Double;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/data/IInputTransferenceValueRepository;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "ToggleMessage", "Lio/reactivex/functions/BiFunction;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/IBalanceProvider;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "Messages_gKt", "ArtificialStackFrames", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "WakelockPlusApi", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "D", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueInteractor implements IInputTransferenceValueInteractor {
    private static final Companion Companion = new Companion(null);
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder WakelockPlusApi;
    private final IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDateHelper ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public double WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IBalanceProvider ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IMapper<DigitalAccountLimitResponse, CheckLimit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IInputTransferenceValueRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IOverdraftFeatureToggle ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final UserSessionManager ArtificialStackFrames;
    private final IDigitalAccountOperationTypeValidationCommand WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final IDuplicityFeatureToggle Messages_gKt;

    @Inject
    public InputTransferenceValueInteractor(IInputTransferenceValueRepository iInputTransferenceValueRepository, IMapper<XPDigitalAccountBody<DigitalAccountValidationDateResponse>, BusinessDayValidation> iMapper, IMapper<DigitalAccountLimitResponse, CheckLimit> iMapper2, BiFunction<AccountBalance, XPDigitalAccountBody<DigitalAccountTransferenceContextResponse>, InputValue> biFunction, IBalanceProvider iBalanceProvider, IDateHelper iDateHelper, IDuplicityFeatureToggle iDuplicityFeatureToggle, ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, IDigitalAccountOperationTypeValidationCommand iDigitalAccountOperationTypeValidationCommand, IOverdraftFeatureToggle iOverdraftFeatureToggle, boolean z, UserSessionManager userSessionManager) {
        Intrinsics.checkNotNullParameter(iInputTransferenceValueRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(biFunction, "");
        Intrinsics.checkNotNullParameter(iBalanceProvider, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        Intrinsics.checkNotNullParameter(iDuplicityFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountOperationTypeValidationCommand, "");
        Intrinsics.checkNotNullParameter(iOverdraftFeatureToggle, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        this.FlutterError = iInputTransferenceValueRepository;
        this.ColorUtils = iMapper;
        this.IsEnabledMessageCompanion = iMapper2;
        this.IsEnabledMessage = biFunction;
        this.ColorUtilsCompanion = iBalanceProvider;
        this.ToggleMessage = iDateHelper;
        this.Messages_gKt = iDuplicityFeatureToggle;
        this.WakelockPlusApi = iTransferenceUsingAgencyAndAccountBuilder;
        this.WakelockPlusApiCompanion = iDigitalAccountOperationTypeValidationCommand;
        this.ToggleMessageCompanion = iOverdraftFeatureToggle;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        this.ArtificialStackFrames = userSessionManager;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<OperationType> ColorUtils(InputTransferenceValue p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.WakelockPlusApiCodec).ColorUtilsCompanion(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Single<OperationType> singleColorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.WakelockPlusApiCodec).ColorUtilsCompanion(p0);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Completable IsEnabledMessage(final OperationType p0, final double p1, final Double p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = WakelockPlusApiCompanion + 51;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    OperationType operationType = p0;
                    InputTransferenceValueInteractor inputTransferenceValueInteractor = this;
                    double d = p1;
                    objIsEnabledMessageCompanion = InputTransferenceValueInteractor.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1013270088, new Object[]{operationType, inputTransferenceValueInteractor, Double.valueOf(d), p2}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1013270090, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                    int i4 = 81 / 0;
                } else {
                    OperationType operationType2 = p0;
                    InputTransferenceValueInteractor inputTransferenceValueInteractor2 = this;
                    double d2 = p1;
                    objIsEnabledMessageCompanion = InputTransferenceValueInteractor.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1013270088, new Object[]{operationType2, inputTransferenceValueInteractor2, Double.valueOf(d2), p2}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1013270090, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                }
                int i5 = IsEnabledMessage + 105;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 27 / 0;
                }
                return objIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromCallable;
        }
        throw null;
    }

    private static final Object ColorUtilsCompanion(OperationType operationType, InputTransferenceValueInteractor inputTransferenceValueInteractor, double d, Double d2) {
        String schedulingDate;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(operationType, "");
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        AntifraudRequest antifraudRequest = null;
        if ((operationType instanceof OperationType.Request) || (operationType instanceof OperationType.RequestWithOverdraft)) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            schedulingDate = null;
        } else {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            if (!(operationType instanceof OperationType.Schedule)) {
                StringBuilder sb = new StringBuilder("You shall not pass! Unknown operationType ");
                sb.append(operationType);
                throw new IllegalArgumentException(sb.toString());
            }
            schedulingDate = ((OperationType.Schedule) operationType).getSchedulingDate();
        }
        if (inputTransferenceValueInteractor.ToggleMessageCompanion.IsEnabledMessageCompanion()) {
            antifraudRequest = new AntifraudRequest(d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Double.valueOf(d), d2);
        }
        return inputTransferenceValueInteractor.WakelockPlusApi.ColorUtils(operationType.getAmount()).ToggleMessageCompanion(schedulingDate).ColorUtilsCompanion(d).IsEnabledMessage(antifraudRequest);
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<TedUsingAgencyAndAccountFlutter> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<TedUsingAgencyAndAccountFlutter> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutterColorUtilsCompanion = InputTransferenceValueInteractor.ColorUtilsCompanion(this.IsEnabledMessage);
                int i5 = ColorUtils + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return tedUsingAgencyAndAccountFlutterColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final TedUsingAgencyAndAccountFlutter IsEnabledMessageCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutterColorUtilsCompanion = inputTransferenceValueInteractor.WakelockPlusApi.IsEnabledMessage(inputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0).WakelockPlusApi(inputTransferenceValueInteractor.ArtificialStackFrames.ColorUtilsCompanion()).ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return tedUsingAgencyAndAccountFlutterColorUtilsCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidation businessDayValidation = (BusinessDayValidation) InputTransferenceValueInteractor.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 624763646, new Object[]{str}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -624763642, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 61;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return businessDayValidation;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final BusinessDayValidation ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        BusinessDayValidation businessDayValidation = new BusinessDayValidation(str, false);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return businessDayValidation;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final InputTransferenceValueInteractor inputTransferenceValueInteractor = (InputTransferenceValueInteractor) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single<XPDigitalAccountBody<DigitalAccountValidationDateResponse>> singleColorUtils = inputTransferenceValueInteractor.FlutterError.ColorUtils(str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidation businessDayValidationIsEnabledMessage = InputTransferenceValueInteractor.IsEnabledMessage(this.IsEnabledMessageCompanion, (XPDigitalAccountBody) obj);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return businessDayValidationIsEnabledMessage;
                }
                throw null;
            }
        };
        SingleSource map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidation businessDayValidation = (BusinessDayValidation) InputTransferenceValueInteractor.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1186002483, new Object[]{function1, obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1186002483, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessage + 73;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return businessDayValidation;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final BusinessDayValidation WakelockPlusApiCompanion(Function1 function1, Object obj) {
        BusinessDayValidation businessDayValidation;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            businessDayValidation = (BusinessDayValidation) function1.invoke(obj);
            int i3 = 94 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            businessDayValidation = (BusinessDayValidation) function1.invoke(obj);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidation;
    }

    private static final BusinessDayValidation FlutterError(InputTransferenceValueInteractor inputTransferenceValueInteractor, XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        BusinessDayValidation businessDayValidationIsEnabledMessageCompanion = inputTransferenceValueInteractor.ColorUtils.IsEnabledMessageCompanion(xPDigitalAccountBody);
        inputTransferenceValueInteractor.WakelockPlusApi.ToggleMessageCompanion(businessDayValidationIsEnabledMessageCompanion.getDate());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationIsEnabledMessageCompanion;
    }

    private static final InputValue FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InputValue inputValue = (InputValue) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return inputValue;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<InputValue> IsEnabledMessage() {
        int i = 2 % 2;
        Single singleZip = Single.zip(this.ColorUtilsCompanion.ColorUtilsCompanion(), this.FlutterError.IsEnabledMessageCompanion(), this.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InputTransferenceValueInteractor.ColorUtils(this.IsEnabledMessageCompanion, (InputValue) obj);
                    throw null;
                }
                InputValue inputValueColorUtils = InputTransferenceValueInteractor.ColorUtils(this.IsEnabledMessageCompanion, (InputValue) obj);
                int i4 = ColorUtilsCompanion + 107;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return inputValueColorUtils;
                }
                throw null;
            }
        };
        Single<InputValue> map = singleZip.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                InputValue inputValueColorUtilsCompanion = InputTransferenceValueInteractor.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return inputValueColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final InputValue IsEnabledMessageCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor, InputValue inputValue) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(inputValue, "");
        inputTransferenceValueInteractor.WakelockPlusApiCodec = inputValue.getFrom().getBalance();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return inputValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Completable IsEnabledMessage(java.lang.Double r14, java.lang.String r15) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle r1 = r13.Messages_gKt
            boolean r1 = r1.ColorUtilsCompanion()
            r4 = 33
            int r4 = r4 / 0
            if (r1 == 0) goto L5a
            goto L26
        L1d:
            br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle r1 = r13.Messages_gKt
            boolean r1 = r1.ColorUtilsCompanion()
            r1 = r1 ^ r3
            if (r1 == r3) goto L5a
        L26:
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 89
            int r4 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4
            int r1 = r1 % r0
            if (r14 == 0) goto L4e
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.data.IInputTransferenceValueRepository r1 = r13.FlutterError
            double r4 = r14.doubleValue()
            if (r15 == 0) goto L48
            r7 = 0
            java.lang.String r8 = "dd/MM/yyyy"
            java.lang.String r9 = "yyyy-MM-dd"
            r10 = 0
            r11 = 0
            r12 = 25
            r6 = r15
            java.lang.String r14 = br.com.xpinc.finance.extensions.FinanceDateExtKt.IsEnabledMessageCompanion(r6, r7, r8, r9, r10, r11, r12)
            goto L49
        L48:
            r14 = r2
        L49:
            io.reactivex.Completable r14 = r1.FlutterError(r4, r14)
            goto L68
        L4e:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Required value was null."
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L5a:
            br.com.xpinc.finance.remoteconfig.transfer.model.DuplicityException r14 = new br.com.xpinc.finance.remoteconfig.transfer.model.DuplicityException
            r14.<init>()
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            io.reactivex.Completable r14 = io.reactivex.Completable.error(r14)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
        L68:
            int r15 = br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r15 = r15 + r3
            int r1 = r15 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = r1
            int r15 = r15 % r0
            if (r15 == 0) goto L73
            return r14
        L73:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor.IsEnabledMessage(java.lang.Double, java.lang.String):io.reactivex.Completable");
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<CheckLimit> ColorUtils(Double p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        String strIsEnabledMessageCompanion = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        IInputTransferenceValueRepository iInputTransferenceValueRepository = this.FlutterError;
        double dDoubleValue = p0.doubleValue();
        if (p1 != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            strIsEnabledMessageCompanion = FinanceDateExtKt.IsEnabledMessageCompanion(p1, null, "dd/MM/yyyy", "yyyy-MM-dd", null, null, 25);
        } else {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
        }
        Single<DigitalAccountLimitResponse> singleColorUtilsCompanion = iInputTransferenceValueRepository.ColorUtilsCompanion(dDoubleValue, strIsEnabledMessageCompanion, 1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 37;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    InputTransferenceValueInteractor.IsEnabledMessage(this.ColorUtils, (DigitalAccountLimitResponse) obj);
                    throw null;
                }
                CheckLimit checkLimitIsEnabledMessage = InputTransferenceValueInteractor.IsEnabledMessage(this.ColorUtils, (DigitalAccountLimitResponse) obj);
                int i9 = IsEnabledMessageCompanion + 73;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return checkLimitIsEnabledMessage;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 1;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                CheckLimit checkLimit = (CheckLimit) InputTransferenceValueInteractor.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1990986355, new Object[]{function1, obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1990986350, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
                int i10 = ColorUtils + 49;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                return checkLimit;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        return map;
    }

    private static final CheckLimit ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CheckLimit checkLimit = (CheckLimit) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return checkLimit;
    }

    private static final CheckLimit ColorUtils(InputTransferenceValueInteractor inputTransferenceValueInteractor, DigitalAccountLimitResponse digitalAccountLimitResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(digitalAccountLimitResponse, "");
        CheckLimit checkLimitIsEnabledMessageCompanion = inputTransferenceValueInteractor.IsEnabledMessageCompanion.IsEnabledMessageCompanion(digitalAccountLimitResponse);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return checkLimitIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<CheckLimit> ColorUtilsCompanion(Double p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Single<DigitalAccountLimitResponse> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0.doubleValue(), 1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 15;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                CheckLimit checkLimitIsEnabledMessageCompanion = InputTransferenceValueInteractor.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (DigitalAccountLimitResponse) obj);
                int i7 = ColorUtils + 117;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return checkLimitIsEnabledMessageCompanion;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                CheckLimit checkLimitColorUtils = InputTransferenceValueInteractor.ColorUtils(function1, obj);
                int i7 = FlutterError + 105;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    return checkLimitColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static final CheckLimit Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CheckLimit) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final CheckLimit ColorUtilsCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor, DigitalAccountLimitResponse digitalAccountLimitResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(digitalAccountLimitResponse, "");
        CheckLimit checkLimitIsEnabledMessageCompanion = inputTransferenceValueInteractor.IsEnabledMessageCompanion.IsEnabledMessageCompanion(digitalAccountLimitResponse);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return checkLimitIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<Calendar> ColorUtils() {
        int i = 2 % 2;
        IDateHelper iDateHelper = this.ToggleMessage;
        Object obj = null;
        final Date dateColorUtils = FinanceDateExtKt.ColorUtils(FinanceDateExtKt.ColorUtilsCompanion(iDateHelper.IsEnabledMessage(iDateHelper.ColorUtilsCompanion()), null, null, null, 7), "dd/MM/yyyy");
        Single<Calendar> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Date date = dateColorUtils;
                if (i4 != 0) {
                    return InputTransferenceValueInteractor.FlutterError(date);
                }
                InputTransferenceValueInteractor.FlutterError(date);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        obj.hashCode();
        throw null;
    }

    private static final Calendar ColorUtils(Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Calendar calendar = new Calendar(date, date, null, 4, null);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return calendar;
        }
        throw null;
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~(i2 | i4)) | i5;
        int i8 = i4 | i2 | i5;
        int i9 = ~i2;
        int i10 = i2 + i5 + i + ((-421447895) * i6) + ((-859425246) * i3);
        int i11 = i10 * i10;
        int i12 = (i2 * (-629045104)) + 1817116672 + ((-629045104) * i5) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i) + ((-2125594624) * i6) + (888930304 * i3) + (441384960 * i11);
        int i13 = (i2 * 1303038832) + 2077918271 + (i5 * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i * 1303038783) + (i6 * 1583617559) + (i3 * (-1102559138)) + (i11 * 510722048);
        int i14 = i12 + (i13 * i13 * 607191040);
        if (i14 == 1) {
            return FlutterError(objArr);
        }
        if (i14 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i14 == 3) {
            return ColorUtils(objArr);
        }
        if (i14 == 4) {
            return ColorUtilsCompanion(objArr);
        }
        if (i14 == 5) {
            return IsEnabledMessage(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i15 = 2 % 2;
        int i16 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i16 % 128;
        int i17 = i16 % 2;
        BusinessDayValidation businessDayValidationWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i18 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i18 % 128;
        int i19 = i18 % 2;
        return businessDayValidationWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        CheckLimit checkLimitToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return checkLimitToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidation businessDayValidationColorUtils = ColorUtils(str);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return businessDayValidationColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        OperationType operationType = (OperationType) objArr[0];
        InputTransferenceValueInteractor inputTransferenceValueInteractor = (InputTransferenceValueInteractor) objArr[1];
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        Double d = (Double) objArr[3];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(operationType, inputTransferenceValueInteractor, dDoubleValue, d);
            obj.hashCode();
            throw null;
        }
        Object objColorUtilsCompanion = ColorUtilsCompanion(operationType, inputTransferenceValueInteractor, dDoubleValue, d);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return objColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<BusinessDayValidation> FlutterError(String p0) {
        return (Single) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1116901661, new Object[]{this, p0}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1116901664, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<BusinessDayValidation> IsEnabledMessageCompanion(String p0) {
        return (Single) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -544626374, new Object[]{this, p0}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 544626375, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    static {
        int i = CoroutineDebuggingKt + 119;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ CheckLimit IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (CheckLimit) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1990986355, new Object[]{function1, obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1990986350, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ CheckLimit IsEnabledMessageCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor, DigitalAccountLimitResponse digitalAccountLimitResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        CheckLimit checkLimitColorUtilsCompanion = ColorUtilsCompanion(inputTransferenceValueInteractor, digitalAccountLimitResponse);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return checkLimitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ BusinessDayValidation IsEnabledMessage(String str) {
        return (BusinessDayValidation) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 624763646, new Object[]{str}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -624763642, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ CheckLimit ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Messages_gKt(function1, obj);
            throw null;
        }
        CheckLimit checkLimitMessages_gKt = Messages_gKt(function1, obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return checkLimitMessages_gKt;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ TedUsingAgencyAndAccountFlutter ColorUtilsCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        TedUsingAgencyAndAccountFlutter tedUsingAgencyAndAccountFlutterIsEnabledMessageCompanion = IsEnabledMessageCompanion(inputTransferenceValueInteractor);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return tedUsingAgencyAndAccountFlutterIsEnabledMessageCompanion;
    }

    public static /* synthetic */ BusinessDayValidation IsEnabledMessage(Function1 function1, Object obj) {
        return (BusinessDayValidation) IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -1186002483, new Object[]{function1, obj}, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), 1186002483, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ BusinessDayValidation IsEnabledMessage(InputTransferenceValueInteractor inputTransferenceValueInteractor, XPDigitalAccountBody xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidation businessDayValidationFlutterError = FlutterError(inputTransferenceValueInteractor, xPDigitalAccountBody);
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return businessDayValidationFlutterError;
    }

    public static /* synthetic */ Calendar FlutterError(Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(date);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Calendar calendarColorUtils = ColorUtils(date);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return calendarColorUtils;
    }

    public static /* synthetic */ InputValue ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        InputValue inputValueFlutterError = FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return inputValueFlutterError;
    }

    public static /* synthetic */ InputValue ColorUtils(InputTransferenceValueInteractor inputTransferenceValueInteractor, InputValue inputValue) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        InputValue inputValueIsEnabledMessageCompanion = IsEnabledMessageCompanion(inputTransferenceValueInteractor, inputValue);
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return inputValueIsEnabledMessageCompanion;
    }

    public static /* synthetic */ CheckLimit IsEnabledMessage(InputTransferenceValueInteractor inputTransferenceValueInteractor, DigitalAccountLimitResponse digitalAccountLimitResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(inputTransferenceValueInteractor, digitalAccountLimitResponse);
        }
        ColorUtils(inputTransferenceValueInteractor, digitalAccountLimitResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
