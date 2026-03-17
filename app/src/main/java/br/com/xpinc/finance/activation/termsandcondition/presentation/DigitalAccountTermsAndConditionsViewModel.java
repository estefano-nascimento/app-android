package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.finance.activation.R;
import br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.Activate;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.DigitalAccountActivationAuthType;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.finance.activation.termsandcondition.presentation.analytics.IDigitalAccountTermsAndConditionsAnalytics;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountTermsAndConditionsViewModelState;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import br.com.xpinc.finance.financecomponents.otp.IOtpCommand;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import x.u;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001bBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u000209H\u0014J\u0016\u0010;\u001a\u0002092\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u000200J\u000e\u0010?\u001a\u0002092\u0006\u0010@\u001a\u000200J\u0006\u0010A\u001a\u000209J\u0006\u0010B\u001a\u000209J\u001e\u0010C\u001a\u0002092\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u0002002\u0006\u0010>\u001a\u000200J\u0006\u0010G\u001a\u000209J\u0010\u0010H\u001a\u00020$2\u0006\u0010I\u001a\u000200H\u0002J\b\u0010J\u001a\u000209H\u0002J\b\u0010K\u001a\u000209H\u0002J\u0010\u0010L\u001a\u00020(2\u0006\u0010M\u001a\u00020NH\u0002J\u0010\u0010O\u001a\u0002092\u0006\u0010P\u001a\u000200H\u0002J\u0018\u0010Q\u001a\u0002092\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u000200H\u0002J\u0018\u0010U\u001a\u0002092\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020EH\u0002J\u0018\u0010Y\u001a\u0002092\u0006\u0010Z\u001a\u00020E2\u0006\u0010X\u001a\u00020EH\u0002J\t\u0010[\u001a\u000209H\u0096\u0001J\u0017\u0010\\\u001a\u0002092\f\u0010]\u001a\b\u0012\u0004\u0012\u0002090^H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\u0018R!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b%\u0010\u0018R!\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b)\u0010\u0018R!\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b-\u0010\u0018R(\u0010/\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u00107\u0012\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000f\u0010_\u001a\b\u0012\u0004\u0012\u0002090\u0015X\u0096\u0005R\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u0015X\u0096\u0005¨\u0006c"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;", "interactor", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;", "schedulerFacade", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "uiModel", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;", "analytics", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/IDigitalAccountTermsAndConditionsAnalytics;", "antifraudCommand", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "uuidGenerator", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "otpCommand", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/activation/termsandcondition/presentation/IDigitalAccountTermsAndConditionsUIModel;Lbr/com/xpinc/finance/activation/termsandcondition/presentation/analytics/IDigitalAccountTermsAndConditionsAnalytics;Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;Lbr/com/xpinc/finance/financecomponents/otp/IOtpCommand;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "stateLiveData", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "getStateLiveData", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "stateLiveData$delegate", "Lkotlin/Lazy;", "toastLiveData", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "getToastLiveData", "toastLiveData$delegate", "termActionLiveData", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "getTermActionLiveData", "termActionLiveData$delegate", "buttonStateLiveData", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "getButtonStateLiveData", "buttonStateLiveData$delegate", "activateLiveData", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", "getActivateLiveData", "activateLiveData$delegate", "digitalAccountActivationResultLiveData", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "getDigitalAccountActivationResultLiveData", "digitalAccountActivationResultLiveData$delegate", "hasActivatedAccount", "", "getHasActivatedAccount$annotations", "()V", "getHasActivatedAccount", "()Ljava/lang/Boolean;", "setHasActivatedAccount", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "onCreate", "", "onCleared", "onTermAndConditionClicked", "item", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionVO;", "isCheckboxChecked", "onAcceptAllTermsClicked", "checked", "onContinueButtonClicked", "requestDigitalAccountActivation", "onTermResult", "termID", "", "hasAcceptedTerms", "runAntiFraudAnalysis", "handleLoadingState", "isEnabled", "getTermsAndConditions", "resolveAuth", "mapAuthTypeToState", "authType", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "onRequestDigitalAccountActivationSuccess", "activated", "onRequestDigitalAccountActivationError", "throwable", "", "isLegacy", "onAntiFraudAnalysisResult", "result", "Lbr/com/xpinc/antifraud/AntifraudResult;", "productAggregateId", "onAntiFraudAnalysisSuccess", "antiFraudId", "dispose", "execute", "takeAction", "Lkotlin/Function0;", "otpLiveData", "stopWatchLiveData", "", "Companion", "activation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsViewModel extends BaseViewModel implements IOtpCommand {
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 0;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;
    private final SchedulerFacade ArtificialStackFrames;
    private final Lazy ColorUtils;
    private final FinanceAntifraudCommand ColorUtilsCompanion;
    private final IUUIDGenerationStrategy CoroutineDebuggingKt;
    private final IDigitalAccountTermsAndConditionsAnalytics FlutterError;
    private final Lazy IsEnabledMessage;
    private final IOtpCommand Messages_gKt;
    private final Lazy ToggleMessage;
    private final IDigitalAccountTermsAndConditionsInteractor ToggleMessageCompanion;
    private final IReporter WakelockPlusApi;
    private final Lazy WakelockPlusApiCodec;
    private Boolean WakelockPlusApiCompanion;
    private final IDigitalAccountTermsAndConditionsUIModel WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Lazy WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~((~i3) | i7);
        int i9 = i5 | i8 | (~(i | i3));
        int i10 = (~(i3 | i5)) | (~(i7 | i3)) | (~(i7 | i5));
        int i11 = i5 + i + i4 + (1351532378 * i6) + (1237199896 * i2);
        int i12 = i11 * i11;
        int i13 = ((-211156802) * i5) + 1314914304 + ((-491389116) * i) + (2007367491 * i9) + (i10 * (-2007367491)) + ((-2007367491) * i8) + (1796210688 * i4) + ((-1818230784) * i6) + ((-914358272) * i2) + ((-2051670016) * i12);
        int i14 = ((i5 * 406040238) - 634933780) + (i * 406038884) + (i9 * (-677)) + (i10 * 677) + (i8 * 677) + (i4 * 406039561) + (i6 * 1283666474) + (i2 * 1712827608) + (i12 * (-77201408));
        switch (i13 + (i14 * i14 * 1831469056)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ArtificialStackFrames(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 14:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 15:
                return ICustomTabsCallbackDefault(objArr);
            case 16:
                DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i15 = 2 % 2;
                int i16 = _BOUNDARY + 41;
                ICustomTabsCallbackDefault = i16 % 128;
                int i17 = i16 % 2;
                Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(digitalAccountTermsAndConditionsViewModel, zBooleanValue);
                int i18 = _BOUNDARY + 67;
                ICustomTabsCallbackDefault = i18 % 128;
                int i19 = i18 % 2;
                return unitIsEnabledMessageCompanion;
            case 17:
                return CoroutineDebuggingKt(objArr);
            case 18:
                return _CREATION(objArr);
            case 19:
                return ICustomTabsCallback(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    public static final /* synthetic */ Activate ColorUtils(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, DigitalAccountActivationAuthType digitalAccountActivationAuthType) {
        Activate activate;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            activate = (Activate) IsEnabledMessage(1558807477, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1558807470, new Object[]{digitalAccountTermsAndConditionsViewModel, digitalAccountActivationAuthType}, u.IsEnabledMessageCompanion());
            int i3 = 39 / 0;
        } else {
            activate = (Activate) IsEnabledMessage(1558807477, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1558807470, new Object[]{digitalAccountTermsAndConditionsViewModel, digitalAccountActivationAuthType}, u.IsEnabledMessageCompanion());
        }
        int i4 = _BOUNDARY + 27;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return activate;
        }
        throw null;
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 91;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(z);
        int i4 = _BOUNDARY + 125;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Inject
    public DigitalAccountTermsAndConditionsViewModel(IDigitalAccountTermsAndConditionsInteractor iDigitalAccountTermsAndConditionsInteractor, SchedulerFacade schedulerFacade, IDigitalAccountTermsAndConditionsUIModel iDigitalAccountTermsAndConditionsUIModel, IDigitalAccountTermsAndConditionsAnalytics iDigitalAccountTermsAndConditionsAnalytics, FinanceAntifraudCommand financeAntifraudCommand, IUUIDGenerationStrategy iUUIDGenerationStrategy, IOtpCommand iOtpCommand, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iDigitalAccountTermsAndConditionsInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountTermsAndConditionsUIModel, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountTermsAndConditionsAnalytics, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommand, "");
        Intrinsics.checkNotNullParameter(iUUIDGenerationStrategy, "");
        Intrinsics.checkNotNullParameter(iOtpCommand, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ToggleMessageCompanion = iDigitalAccountTermsAndConditionsInteractor;
        this.ArtificialStackFrames = schedulerFacade;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iDigitalAccountTermsAndConditionsUIModel;
        this.FlutterError = iDigitalAccountTermsAndConditionsAnalytics;
        this.ColorUtilsCompanion = financeAntifraudCommand;
        this.CoroutineDebuggingKt = iUUIDGenerationStrategy;
        this.Messages_gKt = iOtpCommand;
        this.WakelockPlusApi = iReporter;
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 17;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    DigitalAccountTermsAndConditionsViewModel.FlutterError();
                    throw null;
                }
                SingleLiveEvent singleLiveEventFlutterError = DigitalAccountTermsAndConditionsViewModel.FlutterError();
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return singleLiveEventFlutterError;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApi = DigitalAccountTermsAndConditionsViewModel.WakelockPlusApi();
                int i4 = FlutterError + 27;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventWakelockPlusApi;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 97;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = u.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(593447240, u.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, -593447226, new Object[0], iIsEnabledMessageCompanion3);
                int i4 = ColorUtils + 31;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda30
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion();
                }
                DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion();
                throw null;
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 49;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion();
                }
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda32
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 63;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
                int iIsEnabledMessageCompanion3 = u.IsEnabledMessageCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-667704615, u.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, 667704625, new Object[0], iIsEnabledMessageCompanion3);
                int i4 = ColorUtils + 1;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEvent;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleLiveEvent ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 51;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<DigitalAccountTermsAndConditionsViewModelState> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        SingleLiveEvent<DigitalAccountTermsAndConditionsViewModelState> singleLiveEvent;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 123;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
            int i3 = 69 / 0;
        } else {
            singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
        }
        int i4 = ICustomTabsCallbackDefault + 55;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 51;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<SomaAlertVO.SomaAlertResVO> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 87;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<SomaAlertVO.SomaAlertResVO> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        int i4 = ICustomTabsCallbackDefault + 9;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallbackDefault + 115;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<TermActionVO> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<TermActionVO> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        int i4 = _BOUNDARY + 55;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return singleLiveEvent;
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 59;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<FinanceButtonState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<FinanceButtonState> singleLiveEvent = (SingleLiveEvent) this.IsEnabledMessage.getValue();
        int i4 = ICustomTabsCallbackDefault + 59;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 89;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Activate> ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ColorUtils.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<DigitalAccountActivationResultVO> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 113;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<DigitalAccountActivationResultVO> singleLiveEvent = (SingleLiveEvent) this.ToggleMessage.getValue();
        int i4 = _BOUNDARY + 59;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.FlutterError.IsEnabledMessage();
            ICustomTabsCallbackStub();
            int i3 = _BOUNDARY + 123;
            ICustomTabsCallbackDefault = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 26 / 0;
                return;
            }
            return;
        }
        super.onCreate();
        this.FlutterError.IsEnabledMessage();
        ICustomTabsCallbackStub();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 99;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        super.onCleared();
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i4 = _BOUNDARY + 37;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ICustomTabsCallback_Parcel(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 103;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 35;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(new FinanceButtonState.Loading(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackDefault + 43;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
        }
        return unit;
    }

    private static final void ICustomTabsServiceDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 13;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 47;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final TermActionVO ICustomTabsCallbackStubProxy(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 71;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (TermActionVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TermActionVO termActionVO = (TermActionVO) function1.invoke(obj);
        int i3 = 26 / 0;
        return termActionVO;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        TermAndConditionVO termAndConditionVO = (TermAndConditionVO) objArr[1];
        TermAndConditionContent termAndConditionContent = (TermAndConditionContent) objArr[2];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(termAndConditionVO, "");
        Intrinsics.checkNotNullParameter(termAndConditionContent, "");
        TermActionVO termActionVOColorUtils = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(termAndConditionContent, termAndConditionVO.getTermId(), digitalAccountTermsAndConditionsViewModel.ToggleMessageCompanion.ColorUtils(termAndConditionVO.getTermId()));
        int i4 = ICustomTabsCallbackDefault + 23;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return termActionVOColorUtils;
    }

    private static /* synthetic */ Object _CREATION(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 47;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountTermsAndConditionsViewModel.ArtificialStackFrames().setValue(digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils());
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(ColorUtils(zBooleanValue));
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 69;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void FlutterError(final TermAndConditionVO termAndConditionVO, final boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termAndConditionVO, "");
        this.FlutterError.ColorUtils(termAndConditionVO.getTitle());
        Single singleFlutterError = RXExtKt.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage(termAndConditionVO.getTermId()), this.ArtificialStackFrames);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    unit = (Unit) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(388280105, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -388280088, new Object[]{this.IsEnabledMessage}, u.IsEnabledMessageCompanion());
                    int i4 = 96 / 0;
                } else {
                    unit = (Unit) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(388280105, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -388280088, new Object[]{this.IsEnabledMessage}, u.IsEnabledMessageCompanion());
                }
                int i5 = FlutterError + 11;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-1459492284, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 1459492292, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final DigitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$2 digitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$2 = new DigitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$2(this.WakelockPlusApi);
        Single singleDoOnError = singleDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(digitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$2, obj);
                int i5 = IsEnabledMessageCompanion + 77;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TermActionVO termActionVOIsEnabledMessage = DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, termAndConditionVO, (TermAndConditionContent) obj);
                int i5 = IsEnabledMessage + 7;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return termActionVOIsEnabledMessage;
            }
        };
        Single map = singleDoOnError.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda15
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                TermActionVO termActionVOMessages_gKt;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    termActionVOMessages_gKt = DigitalAccountTermsAndConditionsViewModel.Messages_gKt(function12, obj);
                    int i4 = 60 / 0;
                } else {
                    termActionVOMessages_gKt = DigitalAccountTermsAndConditionsViewModel.Messages_gKt(function12, obj);
                }
                int i5 = IsEnabledMessageCompanion + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return termActionVOMessages_gKt;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-63201662, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 63201663, new Object[]{this.FlutterError, Boolean.valueOf(z), (Throwable) obj}, u.IsEnabledMessageCompanion());
                int i5 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }, new DigitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$5(WakelockPlusApiCompanioncodec2())), getCompositeDisposable());
        int i2 = _BOUNDARY + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 51;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 69;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit Messages_gKt(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(new FinanceButtonState.Loading(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = _BOUNDARY + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return unit;
    }

    private static final void _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 59;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ICustomTabsCallbackDefault + 53;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit WakelockPlusApiCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(new FinanceButtonState.Disabled(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = _BOUNDARY + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
            digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(ColorUtils(z));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(ColorUtils(z));
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void ColorUtilsCompanion(final boolean z) {
        int i = 2 % 2;
        Object[] objArr = {this.ToggleMessageCompanion.ColorUtilsCompanion(z), this.ArtificialStackFrames};
        Completable completable = (Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda20
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 119;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Completable completableDoOnSubscribe = completable.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda21
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(687607266, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -687607253, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 89;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final DigitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2 digitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2 = new DigitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2(this.WakelockPlusApi);
        Completable completableDoOnError = completableDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda23
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanioncodec2(digitalAccountTermsAndConditionsViewModel$onAcceptAllTermsClicked$2, obj);
                int i5 = ColorUtils + 115;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda25
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unit = (Unit) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-278884681, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 278884697, new Object[]{this.IsEnabledMessage, Boolean.valueOf(z)}, u.IsEnabledMessageCompanion());
                int i4 = IsEnabledMessageCompanion + 51;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 55;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService();
        int i4 = _BOUNDARY + 35;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ICustomTabsCallbackDefault(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 1;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ICustomTabsCallback(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 71;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        IsEnabledMessage(-177702824, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 177702836, new Object[]{digitalAccountTermsAndConditionsViewModel, th, true}, u.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 55;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public final void _BOUNDARY() {
        int i = 2 % 2;
        Object[] objArr = {RXExtKt.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage(this.WakelockPlusApiCompanion), this.ArtificialStackFrames), Messages_gKt(), Integer.valueOf(R.string.ColorUtils)};
        Single single = (Single) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1423672017, -1423672010, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final DigitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$1 digitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$1 = new DigitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$1(this.WakelockPlusApi);
        Single singleDoOnError = single.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.ColorUtils(digitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$1, obj);
                int i5 = FlutterError + 1;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = DigitalAccountTermsAndConditionsViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }, new DigitalAccountTermsAndConditionsViewModel$requestDigitalAccountActivation$2(this)), getCompositeDisposable());
        int i2 = ICustomTabsCallbackDefault + 79;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(String str, boolean z, boolean z2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Messages_gKt().setValue(ColorUtils(z2));
        if (z) {
            int i2 = ICustomTabsCallbackDefault + 17;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                this.FlutterError.FlutterError(str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            this.FlutterError.FlutterError(str);
            int i3 = _BOUNDARY + 19;
            ICustomTabsCallbackDefault = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private static final void IEngagementSignalsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 57;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        digitalAccountTermsAndConditionsViewModel.Messages_gKt().setValue(new FinanceButtonState.Loading(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackDefault + 71;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void IEngagementSignalsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 79;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        String str = (String) objArr[1];
        AntifraudResult antifraudResult = (AntifraudResult) objArr[2];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 69;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNull(antifraudResult);
            digitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(antifraudResult, str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNull(antifraudResult);
        digitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(antifraudResult, str);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountTermsAndConditionsViewModel.FlutterError.ColorUtils();
        digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanion().setValue(digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(false));
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 69;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void _CREATION() {
        int i = 2 % 2;
        final String string = this.CoroutineDebuggingKt.ColorUtilsCompanion().toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.FlutterError.ColorUtilsCompanion();
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtilsCompanion.IsEnabledMessageCompanion(45, string), this.ArtificialStackFrames);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda33
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                    int i4 = 48 / 0;
                } else {
                    unitIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(this.ColorUtils);
                }
                int i5 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda34
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.ToggleMessageCompanion(function1, obj);
                int i5 = FlutterError + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        final DigitalAccountTermsAndConditionsViewModel$runAntiFraudAnalysis$2 digitalAccountTermsAndConditionsViewModel$runAntiFraudAnalysis$2 = new DigitalAccountTermsAndConditionsViewModel$runAntiFraudAnalysis$2(this.WakelockPlusApi);
        Single singleDoOnError = singleDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda35
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.ToggleMessage(digitalAccountTermsAndConditionsViewModel$runAntiFraudAnalysis$2, obj);
                int i5 = ColorUtilsCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda36
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
                if (i4 == 0) {
                    int i5 = 98 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = this.ColorUtilsCompanion;
                if (i4 != 0) {
                    return DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(digitalAccountTermsAndConditionsViewModel, string, (AntifraudResult) obj);
                }
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessageCompanion(digitalAccountTermsAndConditionsViewModel, string, (AntifraudResult) obj);
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 59;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static FinanceButtonState ColorUtils(boolean z) {
        FinanceButtonState.Disabled disabled;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 87;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (z) {
            disabled = new FinanceButtonState.Enabled(R.string.ColorUtils);
        } else {
            disabled = new FinanceButtonState.Disabled(R.string.ColorUtils);
        }
        int i3 = ICustomTabsCallbackDefault + 115;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return disabled;
    }

    private static final List WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = _BOUNDARY + 33;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final Unit WakelockPlusApiCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 35;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(DigitalAccountTermsAndConditionsViewModelState.OnLoading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 97;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void _CREATION(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 21;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 27;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 61;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return null;
    }

    private static final Unit ToggleMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(new DigitalAccountTermsAndConditionsViewModelState.OnError(R.string.Messages_gKt, R.string.ToggleMessage));
        Unit unit = Unit.INSTANCE;
        int i2 = _BOUNDARY + 75;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        SingleLiveEvent<DigitalAccountTermsAndConditionsViewModelState> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
        Intrinsics.checkNotNull(list);
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0.setValue(new DigitalAccountTermsAndConditionsViewModelState.OnUI(list, R.string.ColorUtils, false, R.string.IsEnabledMessage));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallbackDefault + 7;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage(), this.ArtificialStackFrames);
        final DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1 digitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1 = new DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = digitalAccountTermsAndConditionsViewModel$getTermsAndConditions$1;
                if (i4 != 0) {
                    return DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(function1, obj);
                }
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(function1, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-328690603, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 328690605, new Object[]{this.IsEnabledMessageCompanion}, u.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Single singleDoOnSubscribe = map.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
                if (i4 == 0) {
                    int i5 = 24 / 0;
                }
            }
        });
        final DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$3 digitalAccountTermsAndConditionsViewModel$getTermsAndConditions$3 = new DigitalAccountTermsAndConditionsViewModel$getTermsAndConditions$3(this.WakelockPlusApi);
        Single singleDoOnError = singleDoOnSubscribe.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-765161173, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 765161184, new Object[]{digitalAccountTermsAndConditionsViewModel$getTermsAndConditions$3, obj}, u.IsEnabledMessageCompanion());
                    throw null;
                }
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(-765161173, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 765161184, new Object[]{digitalAccountTermsAndConditionsViewModel$getTermsAndConditions$3, obj}, u.IsEnabledMessageCompanion());
                int i4 = IsEnabledMessage + 1;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return DigitalAccountTermsAndConditionsViewModel.FlutterError(digitalAccountTermsAndConditionsViewModel, th);
                }
                Unit unitFlutterError = DigitalAccountTermsAndConditionsViewModel.FlutterError(digitalAccountTermsAndConditionsViewModel, th);
                int i5 = 42 / 0;
                return unitFlutterError;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                if (i4 == 0) {
                    int i5 = 42 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Activate ICustomTabsCallbackStub(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 69;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Activate activate = (Activate) function1.invoke(obj);
        int i4 = ICustomTabsCallbackDefault + 19;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return activate;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanion().setValue(digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(false));
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 125;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ICustomTabsService() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ToggleMessageCompanion.IsEnabledMessageCompanion(), this.ArtificialStackFrames);
        final DigitalAccountTermsAndConditionsViewModel$resolveAuth$1 digitalAccountTermsAndConditionsViewModel$resolveAuth$1 = new DigitalAccountTermsAndConditionsViewModel$resolveAuth$1(this);
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = digitalAccountTermsAndConditionsViewModel$resolveAuth$1;
                if (i4 == 0) {
                    return DigitalAccountTermsAndConditionsViewModel.FlutterError(function1, obj);
                }
                DigitalAccountTermsAndConditionsViewModel.FlutterError(function1, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final DigitalAccountTermsAndConditionsViewModel$resolveAuth$2 digitalAccountTermsAndConditionsViewModel$resolveAuth$2 = new DigitalAccountTermsAndConditionsViewModel$resolveAuth$2(this.WakelockPlusApi);
        Single singleDoOnError = map.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanion(digitalAccountTermsAndConditionsViewModel$resolveAuth$2, obj);
                int i5 = FlutterError + 69;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    DigitalAccountTermsAndConditionsViewModel.ToggleMessage(this.FlutterError, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitToggleMessage = DigitalAccountTermsAndConditionsViewModel.ToggleMessage(this.FlutterError, (Throwable) obj);
                int i4 = ColorUtils + 117;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitToggleMessage;
                }
                obj2.hashCode();
                throw null;
            }
        }, new DigitalAccountTermsAndConditionsViewModel$resolveAuth$3(ToggleMessage())), getCompositeDisposable());
        int i2 = ICustomTabsCallbackDefault + 39;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        DigitalAccountActivationAuthType digitalAccountActivationAuthType = (DigitalAccountActivationAuthType) objArr[1];
        int i = 2 % 2;
        Object obj = null;
        if (!Intrinsics.areEqual(digitalAccountActivationAuthType, DigitalAccountActivationAuthType.Otp.INSTANCE)) {
            if (Intrinsics.areEqual(digitalAccountActivationAuthType, DigitalAccountActivationAuthType.AntiFraud.INSTANCE)) {
                int i2 = _BOUNDARY + 51;
                ICustomTabsCallbackDefault = i2 % 128;
                if (i2 % 2 == 0) {
                    return Activate.UsingAntiFraud.INSTANCE;
                }
                Activate.UsingAntiFraud usingAntiFraud = Activate.UsingAntiFraud.INSTANCE;
                obj.hashCode();
                throw null;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i3 = ICustomTabsCallbackDefault + 119;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            digitalAccountTermsAndConditionsViewModel.FlutterError.FlutterError();
            return Activate.UsingOTP.INSTANCE;
        }
        digitalAccountTermsAndConditionsViewModel.FlutterError.FlutterError();
        Activate.UsingOTP usingOTP = Activate.UsingOTP.INSTANCE;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<DigitalAccountActivationResultVO> singleLiveEventWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (i3 == 0) {
            singleLiveEventWakelockPlusApiCompanion.setValue(this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(z));
        } else {
            singleLiveEventWakelockPlusApiCompanion.setValue(this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(z));
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(boolean z, DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        if (z) {
            int i2 = _BOUNDARY + 29;
            ICustomTabsCallbackDefault = i2 % 128;
            int i3 = i2 % 2;
            digitalAccountTermsAndConditionsViewModel._BOUNDARY();
            if (i3 != 0) {
                throw null;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = _BOUNDARY + 87;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        r1.WakelockPlusApiCompanion().setValue(r1.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(false));
        r6 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel._BOUNDARY + 69;
        br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel.ICustomTabsCallbackDefault = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0027, code lost:
    
        if (br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r2) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r2) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        r1.IsEnabledMessage(new br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda26(r6, r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCodec(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel r1 = (br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel) r1
            r2 = 1
            r2 = r6[r2]
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r3 = 2
            r6 = r6[r3]
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            int r4 = r3 % r3
            int r4 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel._BOUNDARY
            int r4 = r4 + 43
            int r5 = r4 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel.ICustomTabsCallbackDefault = r5
            int r4 = r4 % r3
            r5 = 0
            if (r4 == 0) goto L2a
            boolean r2 = br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r2)
            r4 = 7
            int r4 = r4 / r0
            if (r2 == 0) goto L39
            goto L30
        L2a:
            boolean r2 = br.com.xpinc.finance.extensions.FinanceHttpExtKt.IsEnabledMessageCompanion(r2)
            if (r2 == 0) goto L39
        L30:
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda26 r0 = new br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda26
            r0.<init>()
            r1.IsEnabledMessage(r0)
            return r5
        L39:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r6 = r1.WakelockPlusApiCompanion()
            br.com.xpinc.finance.activation.termsandcondition.presentation.IDigitalAccountTermsAndConditionsUIModel r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0
            br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO r0 = r1.FlutterError(r0)
            r6.setValue(r0)
            int r6 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel._BOUNDARY
            int r6 = r6 + 69
            int r0 = r6 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel.ICustomTabsCallbackDefault = r0
            int r6 = r6 % r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel.WakelockPlusApiCodec(java.lang.Object[]):java.lang.Object");
    }

    private final void ColorUtilsCompanion(AntifraudResult antifraudResult, String str) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[antifraudResult.getStatus().ordinal()];
        if (i2 != 1) {
            int i3 = _BOUNDARY + 9;
            int i4 = i3 % 128;
            ICustomTabsCallbackDefault = i4;
            int i5 = i3 % 2;
            if (i2 != 2) {
                int i6 = i4 + 107;
                _BOUNDARY = i6 % 128;
                int i7 = i6 % 2;
                if (i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                this.FlutterError.ColorUtils();
                WakelockPlusApiCompanion().setValue(this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(false));
                int i8 = ICustomTabsCallbackDefault + 73;
                _BOUNDARY = i8 % 128;
                int i9 = i8 % 2;
                return;
            }
        }
        this.FlutterError.IsEnabledMessageCompanion();
        ColorUtilsCompanion(antifraudResult.getAntifraudId(), str);
    }

    private static final void CoroutineDebuggingKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 68 / 0;
        }
    }

    private static final Unit ToggleMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        SingleLiveEvent<DigitalAccountActivationResultVO> singleLiveEventWakelockPlusApiCompanion;
        DigitalAccountActivationResultVO digitalAccountActivationResultVOFlutterError;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
            singleLiveEventWakelockPlusApiCompanion = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanion();
            digitalAccountActivationResultVOFlutterError = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(false);
        } else {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
            singleLiveEventWakelockPlusApiCompanion = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanion();
            digitalAccountActivationResultVOFlutterError = digitalAccountTermsAndConditionsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(true);
        }
        singleLiveEventWakelockPlusApiCompanion.setValue(digitalAccountActivationResultVOFlutterError);
        Unit unit = Unit.INSTANCE;
        int i3 = _BOUNDARY + 89;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 5;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        IsEnabledMessage(-177702824, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 177702836, new Object[]{digitalAccountTermsAndConditionsViewModel, th, false}, u.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = ICustomTabsCallbackDefault + 59;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        Object[] objArr = {this.ToggleMessageCompanion.FlutterError(str, str2), this.ArtificialStackFrames};
        Completable completable = (Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final DigitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1 digitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1 = new DigitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1(this.WakelockPlusApi);
        Completable completableDoOnError = completable.doOnError(new Consumer() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda27
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountTermsAndConditionsViewModel.IsEnabledMessage(1029202972, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1029202967, new Object[]{digitalAccountTermsAndConditionsViewModel$onAntiFraudAnalysisSuccess$1, obj}, u.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 47;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(completableDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda28
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountTermsAndConditionsViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 81;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel$$ExternalSyntheticLambda29
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = DigitalAccountTermsAndConditionsViewModel.FlutterError(this.ColorUtils);
                if (i4 != 0) {
                    int i5 = 21 / 0;
                }
                return unitFlutterError;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 1;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object CoroutineDebuggingKt(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(digitalAccountTermsAndConditionsViewModel);
        int i4 = ICustomTabsCallbackDefault + 19;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        SingleLiveEvent singleLiveEventICustomTabsCallback_Parcel;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEventICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
            int i3 = 5 / 0;
        } else {
            singleLiveEventICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        }
        int i4 = _BOUNDARY + 61;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventICustomTabsCallback_Parcel;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackDefault(function1, obj);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(1326026112, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1326026103, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
            return null;
        }
        IsEnabledMessage(1326026112, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1326026103, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallback = ICustomTabsCallback();
        int i4 = _BOUNDARY + 23;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallback;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallback_Parcel(function1, obj);
        int i4 = _BOUNDARY + 97;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 69;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        CoroutineDebuggingKt(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 53;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 93;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanion(digitalAccountTermsAndConditionsViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(digitalAccountTermsAndConditionsViewModel);
        int i3 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Throwable th = (Throwable) objArr[2];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 19;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessage(1735585242, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1735585224, new Object[]{digitalAccountTermsAndConditionsViewModel, Boolean.valueOf(zBooleanValue), th}, u.IsEnabledMessageCompanion());
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final SingleLiveEvent<Long> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        ICustomTabsCallbackDefault = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.Messages_gKt.WakelockPlusApiCodec();
            throw null;
        }
        SingleLiveEvent<Long> singleLiveEventWakelockPlusApiCodec = this.Messages_gKt.WakelockPlusApiCodec();
        int i3 = ICustomTabsCallbackDefault + 97;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEventWakelockPlusApiCodec;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final SingleLiveEvent<Unit> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        IOtpCommand iOtpCommand = this.Messages_gKt;
        if (i3 != 0) {
            return iOtpCommand.ToggleMessageCompanion();
        }
        iOtpCommand.ToggleMessageCompanion();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.otp.IOtpCommand
    public final void IsEnabledMessage(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 79;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        this.Messages_gKt.IsEnabledMessage(function0);
        int i4 = _BOUNDARY + 53;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
    }

    private static final Unit FlutterError(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, String str, AntifraudResult antifraudResult) {
        return (Unit) IsEnabledMessage(-716624170, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 716624176, new Object[]{digitalAccountTermsAndConditionsViewModel, str, antifraudResult}, u.IsEnabledMessageCompanion());
    }

    private static final void ICustomTabsServiceStub(Function1 function1, Object obj) {
        IsEnabledMessage(1104612174, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1104612171, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
    }

    private static final Unit Messages_gKt(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        return (Unit) IsEnabledMessage(-2036767883, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 2036767902, new Object[]{digitalAccountTermsAndConditionsViewModel, th}, u.IsEnabledMessageCompanion());
    }

    private static final void ICustomTabsService(Function1 function1, Object obj) {
        IsEnabledMessage(417754554, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -417754539, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
    }

    private static final TermActionVO ColorUtilsCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, TermAndConditionVO termAndConditionVO, TermAndConditionContent termAndConditionContent) {
        return (TermActionVO) IsEnabledMessage(1867732568, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1867732564, new Object[]{digitalAccountTermsAndConditionsViewModel, termAndConditionVO, termAndConditionContent}, u.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtils(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, boolean z, Throwable th) {
        return (Unit) IsEnabledMessage(1735585242, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1735585224, new Object[]{digitalAccountTermsAndConditionsViewModel, Boolean.valueOf(z), th}, u.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessage(Throwable th, boolean z) {
        IsEnabledMessage(-177702824, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 177702836, new Object[]{this, th, Boolean.valueOf(z)}, u.IsEnabledMessageCompanion());
    }

    private static final Unit WakelockPlusApi(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        return (Unit) IsEnabledMessage(468433897, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -468433897, new Object[]{digitalAccountTermsAndConditionsViewModel, th}, u.IsEnabledMessageCompanion());
    }

    private final Activate FlutterError(DigitalAccountActivationAuthType digitalAccountActivationAuthType) {
        return (Activate) IsEnabledMessage(1558807477, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1558807470, new Object[]{this, digitalAccountActivationAuthType}, u.IsEnabledMessageCompanion());
    }

    private static final void ICustomTabsCallback(Function1 function1, Object obj) {
        IsEnabledMessage(1326026112, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1326026103, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
    }

    static {
        int i = ICustomTabsCallback + 81;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            int i2 = 99 / 0;
        }
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = _BOUNDARY + 77;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit ToggleMessage(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountTermsAndConditionsViewModel, th);
        int i4 = ICustomTabsCallbackDefault + 81;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 33;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return CoroutineDebuggingKt();
        }
        CoroutineDebuggingKt();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = u.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(-667704615, u.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, 667704625, new Object[0], iIsEnabledMessageCompanion3);
    }

    public static /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 105;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        _CREATION(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 17;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, List list) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 97;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(digitalAccountTermsAndConditionsViewModel, list);
        int i4 = _BOUNDARY + 25;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 47;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(digitalAccountTermsAndConditionsViewModel);
        int i4 = ICustomTabsCallbackDefault + 113;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 7;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(digitalAccountTermsAndConditionsViewModel, th);
            throw null;
        }
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(digitalAccountTermsAndConditionsViewModel, th);
        int i3 = _BOUNDARY + 109;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ TermActionVO IsEnabledMessage(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, TermAndConditionVO termAndConditionVO, TermAndConditionContent termAndConditionContent) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return (TermActionVO) IsEnabledMessage(1867732568, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1867732564, new Object[]{digitalAccountTermsAndConditionsViewModel, termAndConditionVO, termAndConditionContent}, u.IsEnabledMessageCompanion());
        }
        Object[] objArr = {digitalAccountTermsAndConditionsViewModel, termAndConditionVO, termAndConditionContent};
        int i3 = 90 / 0;
        return (TermActionVO) IsEnabledMessage(1867732568, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1867732564, objArr, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        _BOUNDARY(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 17;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, boolean z) {
        return (Unit) IsEnabledMessage(-278884681, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 278884697, new Object[]{digitalAccountTermsAndConditionsViewModel, Boolean.valueOf(z)}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Messages_gKt(digitalAccountTermsAndConditionsViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitMessages_gKt = Messages_gKt(digitalAccountTermsAndConditionsViewModel);
        int i3 = ICustomTabsCallbackDefault + 25;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = u.IsEnabledMessageCompanion();
        return (SingleLiveEvent) IsEnabledMessage(593447240, u.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, -593447226, new Object[0], iIsEnabledMessageCompanion3);
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 1;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallback(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 33;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        return (Unit) IsEnabledMessage(388280105, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -388280088, new Object[]{digitalAccountTermsAndConditionsViewModel}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 29;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanioncodec2(digitalAccountTermsAndConditionsViewModel, th);
        }
        WakelockPlusApiCompanioncodec2(digitalAccountTermsAndConditionsViewModel, th);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(boolean z, DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(z, digitalAccountTermsAndConditionsViewModel);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        return (Unit) IsEnabledMessage(-328690603, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 328690605, new Object[]{digitalAccountTermsAndConditionsViewModel}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 119;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        IEngagementSignalsCallbackDefault(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = _BOUNDARY + 45;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) IsEnabledMessage(468433897, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -468433897, new Object[]{digitalAccountTermsAndConditionsViewModel, th}, u.IsEnabledMessageCompanion());
        int i3 = _BOUNDARY + 59;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 25;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(1104612174, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1104612171, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
        } else {
            IsEnabledMessage(1104612174, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -1104612171, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
            throw null;
        }
    }

    public static /* synthetic */ TermActionVO Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        TermActionVO termActionVOICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 45;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return termActionVOICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        int i4 = ICustomTabsCallbackDefault + 87;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallbackDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessage(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(digitalAccountTermsAndConditionsViewModel, th);
        int i4 = ICustomTabsCallbackDefault + 1;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 87;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsServiceDefault(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 67;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, String str, AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 101;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(-716624170, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 716624176, new Object[]{digitalAccountTermsAndConditionsViewModel, str, antifraudResult}, u.IsEnabledMessageCompanion());
        }
        Object[] objArr = {digitalAccountTermsAndConditionsViewModel, str, antifraudResult};
        int i3 = 43 / 0;
        return (Unit) IsEnabledMessage(-716624170, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 716624176, objArr, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 115;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(417754554, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -417754539, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
        } else {
            IsEnabledMessage(417754554, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), -417754539, new Object[]{function1, obj}, u.IsEnabledMessageCompanion());
            int i3 = 19 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 39;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(digitalAccountTermsAndConditionsViewModel);
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = ICustomTabsCallbackDefault + 57;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return listWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Activate FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Activate activateICustomTabsCallbackStub = ICustomTabsCallbackStub(function1, obj);
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return activateICustomTabsCallbackStub;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, boolean z, Throwable th) {
        return (Unit) IsEnabledMessage(-63201662, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 63201663, new Object[]{digitalAccountTermsAndConditionsViewModel, Boolean.valueOf(z), th}, u.IsEnabledMessageCompanion());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[AntifraudStatusResult.values().length];
            try {
                iArr[AntifraudStatusResult.FlutterError.ordinal()] = 1;
                int i = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AntifraudStatusResult.IsEnabledMessage.ordinal()] = 2;
                int i3 = IsEnabledMessageCompanion + 27;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AntifraudStatusResult.IsEnabledMessageCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AntifraudStatusResult.ColorUtilsCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 77;
        ICustomTabsCallbackDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessage(-2036767883, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), 2036767902, new Object[]{digitalAccountTermsAndConditionsViewModel, th}, u.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 111;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        int i4 = _BOUNDARY + 99;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallbackStubProxy;
    }
}
