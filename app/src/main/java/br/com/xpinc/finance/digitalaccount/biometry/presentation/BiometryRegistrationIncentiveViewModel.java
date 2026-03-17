package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import androidx.view.ViewModelKt;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudStatusResult;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.MFAFailStatus;
import br.com.xpinc.antifraud.MFAResultStatus;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor;
import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveLogFactory;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveIntent;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveState;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountNavigation;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy;
import br.com.xpinc.finance.logger.IFinanceUILogger;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.DispatcherFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.appsamurai.storyly.j;
import com.google.android.gms.wallet.WalletConstants;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 M2\u00020\u0001:\u0001MBI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00152\u0006\u0010)\u001a\u00020\"H\u0002J\u0018\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020,H\u0002J\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u00152\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0002J \u00103\u001a\u00020(*\b\u0012\u0004\u0012\u00020,042\u0006\u00101\u001a\u000202H\u0082@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020(*\b\u0012\u0004\u0012\u00020,04H\u0082@¢\u0006\u0002\u00107J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020,0\u0015H\u0002J \u00109\u001a\u00020(*\b\u0012\u0004\u0012\u00020,042\u0006\u0010:\u001a\u00020;H\u0082@¢\u0006\u0002\u0010<J\u0018\u0010=\u001a\u00020(*\b\u0012\u0004\u0012\u00020,04H\u0082@¢\u0006\u0002\u00107J(\u0010>\u001a\u00020(*\b\u0012\u0004\u0012\u00020,042\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0082@¢\u0006\u0002\u0010CJ\u000e\u0010D\u001a\u00020EH\u0082@¢\u0006\u0002\u0010FJ\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020,0\u0015H\u0002J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020,0\u0015H\u0002J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020,0\u00152\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020(2\u0006\u0010J\u001a\u00020KH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001e\u0010\u001fR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b#\u0010\u001fR\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "uiModel", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;", "interactor", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "dispatcherFacade", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "antifraudCommand", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "logFactory", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;", "financeUILogger", "Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "uuidGenerator", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;Lbr/com/xpinc/finance/logger/IFinanceUILogger;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;)V", "stateFlow", "Lkotlinx/coroutines/flow/Flow;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;", "getStateFlow", "()Lkotlinx/coroutines/flow/Flow;", "stateFlow$delegate", "Lkotlin/Lazy;", "command", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveCommand;", "getCommand", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "command$delegate", "intentFlow", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;", "getIntentFlow", "intentFlow$delegate", "isFirstLoad", "", "onIntent", "", "intent", "handleState", "intentToResult", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "reducer", "state", "result", "load", "biometryRegistrationStatus", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;", "showFromStatusReceived", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showFromRemoteStatus", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "onMFAFailed", "status", "Lbr/com/xpinc/antifraud/MFAResultStatus$FAILED;", "(Lkotlinx/coroutines/flow/FlowCollector;Lbr/com/xpinc/antifraud/MFAResultStatus$FAILED;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAntifraudAnalysis", "onAntiFraudAnalysisReceived", "analysisResult", "Lbr/com/xpinc/antifraud/AntifraudResult;", "productAggregateId", "", "(Lkotlinx/coroutines/flow/FlowCollector;Lbr/com/xpinc/antifraud/AntifraudResult;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signTermsWithMFAEnrollment", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadTerms", "onGoToInvestmentAccount", "nonBlockingErrorFlow", "throwable", "", "logError", "Companion", "digitalaccount_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometryRegistrationIncentiveViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;
    public static final Companion ColorUtilsCompanion = new Companion(null);
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _CREATION;
    private final DispatcherFacade ColorUtils;
    private final IFinanceUILogger FlutterError;
    private final Lazy IsEnabledMessage;
    private final FinanceAntifraudCommand IsEnabledMessageCompanion;
    private final IReporter Messages_gKt;
    private final Lazy ToggleMessage;
    private final IBiometryRegistrationIncentiveLogFactory ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private final Lazy WakelockPlusApiCodec;
    private final IBiometryRegistrationIncentiveInteractor WakelockPlusApiCompanion;
    private final IUUIDGenerationStrategy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final IBiometryRegistrationIncentiveUIModel WakelockPlusApiCompanioncodec2;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i7 | i6;
        int i9 = ~(i8 | i4);
        int i10 = (~i4) | (~((~i6) | i3));
        int i11 = (~(i4 | i6)) | (~(i7 | i4)) | (~i8);
        int i12 = i3 + i6 + i + ((-953487067) * i2) + ((-1992133889) * i5);
        int i13 = i12 * i12;
        int i14 = (1737059190 * i3) + 1765277696 + (1051104396 * i6) + (i9 * (-342977397)) + (342977397 * i10) + ((-342977397) * i11) + (1394081792 * i) + ((-1703411712) * i2) + (1961361408 * i5) + (907935744 * i13);
        int i15 = ((i3 * 272661978) - 2115615402) + (i6 * 272662804) + (i9 * WalletConstants.ERROR_CODE_UNKNOWN) + (i10 * (-413)) + (i11 * WalletConstants.ERROR_CODE_UNKNOWN) + (i * 272662391) + (i2 * 2077717299) + (i5 * 1957688713) + (i13 * 166854656);
        switch (i14 + (i15 * i15 * (-213778432))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public static final /* synthetic */ DispatcherFacade ColorUtils(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacade dispatcherFacade = biometryRegistrationIncentiveViewModel.ColorUtils;
        int i5 = i2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacade;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = (BiometryRegistrationIncentiveViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 111;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        FinanceAntifraudCommand financeAntifraudCommand = biometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion;
        int i5 = i2 + 103;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return financeAntifraudCommand;
    }

    public static final /* synthetic */ Flow ColorUtils(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Flow<BiometryRegistrationIncentiveResult> flowFlutterError = biometryRegistrationIncentiveViewModel.FlutterError(th);
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
        return flowFlutterError;
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = biometryRegistrationIncentiveViewModel.ColorUtilsCompanion((Continuation<? super MFAEnrollmentResult>) continuation);
        int i4 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
        return objColorUtilsCompanion;
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, FlowCollector flowCollector, BiometryRegistrationStatus biometryRegistrationStatus, Continuation continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = biometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion(flowCollector, biometryRegistrationStatus, continuation);
        int i4 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static final /* synthetic */ MutableSharedFlow ColorUtilsCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableSharedFlow<BiometryRegistrationIncentiveIntent> mutableSharedFlowWakelockPlusApi = biometryRegistrationIncentiveViewModel.WakelockPlusApi();
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        int i5 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return mutableSharedFlowWakelockPlusApi;
    }

    public static final /* synthetic */ Object FlutterError(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, FlowCollector flowCollector, MFAResultStatus.FAILED failed, Continuation continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel, flowCollector, failed, continuation}, 582574833, j.ColorUtils(), j.ColorUtils(), -582574829);
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        throw null;
    }

    public static final /* synthetic */ Object FlutterError(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, FlowCollector flowCollector, Continuation continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel, flowCollector, continuation}, -1102981139, j.ColorUtils(), j.ColorUtils(), 1102981144);
        int i4 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    public static final /* synthetic */ Object IsEnabledMessage(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(biometryRegistrationIncentiveState, biometryRegistrationIncentiveResult);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return objIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ Object IsEnabledMessage(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation continuation) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objFlutterError = biometryRegistrationIncentiveViewModel.FlutterError((FlowCollector<? super BiometryRegistrationIncentiveResult>) null, (AntifraudResult) null, (String) null, (Continuation<? super Unit>) continuation);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return objFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        biometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion(th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ IBiometryRegistrationIncentiveInteractor IsEnabledMessageCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 13;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        IBiometryRegistrationIncentiveInteractor iBiometryRegistrationIncentiveInteractor = biometryRegistrationIncentiveViewModel.WakelockPlusApiCompanion;
        int i5 = i2 + 53;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return iBiometryRegistrationIncentiveInteractor;
        }
        throw null;
    }

    public static final /* synthetic */ Object IsEnabledMessageCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(biometryRegistrationIncentiveViewModel, biometryRegistrationIncentiveIntent);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return objColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = (BiometryRegistrationIncentiveViewModel) objArr[0];
        FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector = (FlowCollector) objArr[1];
        Continuation<? super Unit> continuation = (Continuation) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryRegistrationIncentiveViewModel.ColorUtils(flowCollector, continuation);
        }
        biometryRegistrationIncentiveViewModel.ColorUtils(flowCollector, continuation);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ boolean ToggleMessage(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        boolean z = biometryRegistrationIncentiveViewModel.WakelockPlusApi;
        int i5 = i2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public static final /* synthetic */ IBiometryRegistrationIncentiveUIModel ToggleMessageCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        IBiometryRegistrationIncentiveUIModel iBiometryRegistrationIncentiveUIModel = biometryRegistrationIncentiveViewModel.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 7;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return iBiometryRegistrationIncentiveUIModel;
    }

    @Inject
    public BiometryRegistrationIncentiveViewModel(IBiometryRegistrationIncentiveUIModel iBiometryRegistrationIncentiveUIModel, IBiometryRegistrationIncentiveInteractor iBiometryRegistrationIncentiveInteractor, IReporter iReporter, DispatcherFacade dispatcherFacade, FinanceAntifraudCommand financeAntifraudCommand, IBiometryRegistrationIncentiveLogFactory iBiometryRegistrationIncentiveLogFactory, IFinanceUILogger iFinanceUILogger, IUUIDGenerationStrategy iUUIDGenerationStrategy) {
        Intrinsics.checkNotNullParameter(iBiometryRegistrationIncentiveUIModel, "");
        Intrinsics.checkNotNullParameter(iBiometryRegistrationIncentiveInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(dispatcherFacade, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommand, "");
        Intrinsics.checkNotNullParameter(iBiometryRegistrationIncentiveLogFactory, "");
        Intrinsics.checkNotNullParameter(iFinanceUILogger, "");
        Intrinsics.checkNotNullParameter(iUUIDGenerationStrategy, "");
        this.WakelockPlusApiCompanioncodec2 = iBiometryRegistrationIncentiveUIModel;
        this.WakelockPlusApiCompanion = iBiometryRegistrationIncentiveInteractor;
        this.Messages_gKt = iReporter;
        this.ColorUtils = dispatcherFacade;
        this.IsEnabledMessageCompanion = financeAntifraudCommand;
        this.ToggleMessageCompanion = iBiometryRegistrationIncentiveLogFactory;
        this.FlutterError = iFinanceUILogger;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iUUIDGenerationStrategy;
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = this.ColorUtils;
                if (i3 != 0) {
                    return BiometryRegistrationIncentiveViewModel.IsEnabledMessage(biometryRegistrationIncentiveViewModel);
                }
                BiometryRegistrationIncentiveViewModel.IsEnabledMessage(biometryRegistrationIncentiveViewModel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableSharedFlow mutableSharedFlowIsEnabledMessage = BiometryRegistrationIncentiveViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return mutableSharedFlowIsEnabledMessage;
                }
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iColorUtils = j.ColorUtils();
                MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) BiometryRegistrationIncentiveViewModel.ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[0], -503919349, iColorUtils, j.ColorUtils(), 503919349);
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return mutableSharedFlow;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApi = true;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = (BiometryRegistrationIncentiveViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveViewModel, "");
            return biometryRegistrationIncentiveViewModel.ToggleMessageCompanion();
        }
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveViewModel, "");
        biometryRegistrationIncentiveViewModel.ToggleMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Flow<BiometryRegistrationIncentiveState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Flow<BiometryRegistrationIncentiveState> flow = (Flow) this.WakelockPlusApiCodec.getValue();
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return flow;
    }

    private static final MutableSharedFlow ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        MutableSharedFlow mutableSharedFlowFlutterError = SharedFlowKt.FlutterError(0, 0, null, 7);
        int i4 = ArtificialStackFrames + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableSharedFlowFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public final MutableSharedFlow<BiometryRegistrationIncentiveCommand> FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableSharedFlow<BiometryRegistrationIncentiveCommand> mutableSharedFlow = (MutableSharedFlow) this.IsEnabledMessage.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return mutableSharedFlow;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableSharedFlow mutableSharedFlowFlutterError = SharedFlowKt.FlutterError(0, 0, null, 7);
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return mutableSharedFlowFlutterError;
    }

    private final MutableSharedFlow<BiometryRegistrationIncentiveIntent> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        MutableSharedFlow<BiometryRegistrationIncentiveIntent> mutableSharedFlow = (MutableSharedFlow) this.ToggleMessage.getValue();
        int i4 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return mutableSharedFlow;
    }

    public final void ColorUtilsCompanion(BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveIntent, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(ViewModelKt.getViewModelScope(this), null, null, new BiometryRegistrationIncentiveViewModel$onIntent$1(this, biometryRegistrationIncentiveIntent, null), 3, null);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final /* synthetic */ Object ColorUtilsCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Flow<BiometryRegistrationIncentiveResult> flowColorUtils = biometryRegistrationIncentiveViewModel.ColorUtils(biometryRegistrationIncentiveIntent);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return flowColorUtils;
    }

    private static final /* synthetic */ Object IsEnabledMessageCompanion(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveState biometryRegistrationIncentiveStateColorUtilsCompanion = ColorUtilsCompanion(biometryRegistrationIncentiveState, biometryRegistrationIncentiveResult);
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return biometryRegistrationIncentiveStateColorUtilsCompanion;
    }

    private final Flow<BiometryRegistrationIncentiveState> ToggleMessageCompanion() {
        int i = 2 % 2;
        Flow<BiometryRegistrationIncentiveState> flowColorUtilsCompanion = FlowKt.ColorUtilsCompanion(FlowKt.ColorUtils(FlowKt.IsEnabledMessageCompanion(WakelockPlusApi(), new BiometryRegistrationIncentiveViewModel$handleState$1(this)), new BiometryRegistrationIncentiveState(null, false, false, false, null, null, null, null, null, 511, null), new BiometryRegistrationIncentiveViewModel$handleState$2(this)));
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return flowColorUtilsCompanion;
    }

    private final Flow<BiometryRegistrationIncentiveResult> ColorUtils(BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent) {
        int i = 2 % 2;
        if (biometryRegistrationIncentiveIntent instanceof BiometryRegistrationIncentiveIntent.Load) {
            return ColorUtils(((BiometryRegistrationIncentiveIntent.Load) biometryRegistrationIncentiveIntent).getStatus());
        }
        if (biometryRegistrationIncentiveIntent instanceof BiometryRegistrationIncentiveIntent.OpenTerms) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                return ToggleMessage();
            }
            int i3 = 31 / 0;
            return ToggleMessage();
        }
        if (biometryRegistrationIncentiveIntent instanceof BiometryRegistrationIncentiveIntent.GoToInvestmentAccount) {
            return (Flow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{this}, 1266655083, j.ColorUtils(), j.ColorUtils(), -1266655077);
        }
        if (!(!(biometryRegistrationIncentiveIntent instanceof BiometryRegistrationIncentiveIntent.Register))) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        if (!(biometryRegistrationIncentiveIntent instanceof BiometryRegistrationIncentiveIntent.NavigationError)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return FlutterError(((BiometryRegistrationIncentiveIntent.NavigationError) biometryRegistrationIncentiveIntent).getThrowable());
    }

    private static BiometryRegistrationIncentiveState ColorUtilsCompanion(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult) {
        int i = 2 % 2;
        if (!(!Intrinsics.areEqual(biometryRegistrationIncentiveResult, BiometryRegistrationIncentiveResult.Idle.INSTANCE))) {
            int i2 = ArtificialStackFrames + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            return BiometryRegistrationIncentiveState.copy$default(biometryRegistrationIncentiveState, null, false, false, false, null, null, null, null, null, 505, null);
        }
        if (Intrinsics.areEqual(biometryRegistrationIncentiveResult, BiometryRegistrationIncentiveResult.LoadingNavigation.INSTANCE)) {
            return BiometryRegistrationIncentiveState.copy$default(biometryRegistrationIncentiveState, null, false, true, false, null, null, null, null, null, 507, null);
        }
        if (Intrinsics.areEqual(biometryRegistrationIncentiveResult, BiometryRegistrationIncentiveResult.Loading.INSTANCE)) {
            int i4 = ArtificialStackFrames + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            return BiometryRegistrationIncentiveState.copy$default(biometryRegistrationIncentiveState, null, true, false, false, null, null, null, null, null, 509, null);
        }
        if (biometryRegistrationIncentiveResult instanceof BiometryRegistrationIncentiveResult.ShowVO) {
            return BiometryRegistrationIncentiveState.copy$default(biometryRegistrationIncentiveState, ((BiometryRegistrationIncentiveResult.ShowVO) biometryRegistrationIncentiveResult).getVo(), false, false, false, null, null, null, null, null, 504, null);
        }
        if (!(biometryRegistrationIncentiveResult instanceof BiometryRegistrationIncentiveResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return BiometryRegistrationIncentiveState.copy$default(biometryRegistrationIncentiveState, null, false, false, true, null, null, null, null, null, 503, null);
    }

    private static /* synthetic */ Flow WakelockPlusApi(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            biometryRegistrationIncentiveViewModel.ColorUtils((BiometryRegistrationStatus) null);
            throw null;
        }
        Flow<BiometryRegistrationIncentiveResult> flowColorUtils = biometryRegistrationIncentiveViewModel.ColorUtils((BiometryRegistrationStatus) null);
        int i3 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            return flowColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private final Flow<BiometryRegistrationIncentiveResult> ColorUtils(BiometryRegistrationStatus biometryRegistrationStatus) {
        int i = 2 % 2;
        Object obj = null;
        Flow<BiometryRegistrationIncentiveResult> flowColorUtils = FlowKt.ColorUtils(FlowKt.ColorUtils(FlowKt.FlutterError(new BiometryRegistrationIncentiveViewModel$load$1(this, biometryRegistrationStatus, null)), (Function3) new BiometryRegistrationIncentiveViewModel$load$2(this, null)), this.ColorUtils.ColorUtils());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return flowColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[PHI: r6
      0x002a: PHI (r6v3 int) = (r6v2 int), (r6v22 int) binds: [B:8:0x0028, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object IsEnabledMessageCompanion(kotlinx.coroutines.flow.FlowCollector<? super br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult> r5, br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ArtificialStackFrames
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1d
            r4.WakelockPlusApi = r3
            int[] r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == r3) goto L54
            goto L2a
        L1d:
            r1 = 0
            r4.WakelockPlusApi = r1
            int[] r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r1[r6]
            if (r6 == r3) goto L54
        L2a:
            if (r6 == r0) goto L4d
            r1 = 3
            if (r6 != r1) goto L47
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r6 = r6 + 15
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ArtificialStackFrames = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L41
            br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel r6 = r4.WakelockPlusApiCompanioncodec2
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO r6 = r6.FlutterError()
            goto L5a
        L41:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel r5 = r4.WakelockPlusApiCompanioncodec2
            r5.FlutterError()
            throw r2
        L47:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L4d:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel r6 = r4.WakelockPlusApiCompanioncodec2
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO r6 = r6.IsEnabledMessage()
            goto L5a
        L54:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel r6 = r4.WakelockPlusApiCompanioncodec2
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveVO r6 = r6.ToggleMessage()
        L5a:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult$ShowVO r1 = new br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult$ShowVO
            r1.<init>(r6)
            java.lang.Object r5 = r5.emit(r1, r7)
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L73
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ArtificialStackFrames
            int r6 = r6 + 75
            int r7 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7
            int r6 = r6 % r0
            return r5
        L73:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ArtificialStackFrames
            int r6 = r6 + 77
            int r7 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L81
            return r5
        L81:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion(kotlinx.coroutines.flow.FlowCollector, br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r10) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final Flow<BiometryRegistrationIncentiveResult> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        Flow<BiometryRegistrationIncentiveResult> flowColorUtils = FlowKt.ColorUtils(FlowKt.ColorUtils(FlowKt.FlutterError(new BiometryRegistrationIncentiveViewModel$register$1(this, null)), (Function3) new BiometryRegistrationIncentiveViewModel$register$2(this, null)), this.ColorUtils.ColorUtils());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return flowColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r12) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028 A[PHI: r1
      0x0028: PHI (r1v10 br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1) = 
      (r1v9 br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1)
      (r1v12 br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1)
     binds: [B:10:0x0026, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object ColorUtils(kotlinx.coroutines.flow.FlowCollector<? super br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtils(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object FlutterError(kotlinx.coroutines.flow.FlowCollector<? super br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult> r9, br.com.xpinc.antifraud.AntifraudResult r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.FlutterError(kotlinx.coroutines.flow.FlowCollector, br.com.xpinc.antifraud.AntifraudResult, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super br.com.xpinc.antifraud.MFAEnrollmentResult> r9) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Flow<BiometryRegistrationIncentiveResult> ToggleMessage() {
        int i = 2 % 2;
        Flow<BiometryRegistrationIncentiveResult> flowColorUtils = FlowKt.ColorUtils(FlowKt.ColorUtils(FlowKt.FlutterError(new BiometryRegistrationIncentiveViewModel$loadTerms$1(this, null)), (Function3) new BiometryRegistrationIncentiveViewModel$loadTerms$2(this, null)), this.ColorUtils.ColorUtils());
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return flowColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = (BiometryRegistrationIncentiveViewModel) objArr[0];
        int i = 2 % 2;
        Flow flowColorUtils = FlowKt.ColorUtils(FlowKt.FlutterError(new BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$1(biometryRegistrationIncentiveViewModel, null)), (Function3) new BiometryRegistrationIncentiveViewModel$onGoToInvestmentAccount$2(biometryRegistrationIncentiveViewModel, null));
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return flowColorUtils;
        }
        throw null;
    }

    private final Flow<BiometryRegistrationIncentiveResult> FlutterError(Throwable th) {
        int i = 2 % 2;
        Flow<BiometryRegistrationIncentiveResult> flowFlutterError = FlowKt.FlutterError(new BiometryRegistrationIncentiveViewModel$nonBlockingErrorFlow$1(this, th, null));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return flowFlutterError;
    }

    private final void IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.FlutterError(th);
        this.FlutterError.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage(th.getMessage()));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = j.ColorUtils();
        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[0], 439802990, iColorUtils, j.ColorUtils(), -439802987);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return mutableSharedFlow;
    }

    private static final Flow WakelockPlusApiCompanion(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        return (Flow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel}, 457022770, j.ColorUtils(), j.ColorUtils(), -457022763);
    }

    private final Object ColorUtilsCompanion(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        return ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{this, flowCollector, continuation}, -1102981139, j.ColorUtils(), j.ColorUtils(), 1102981144);
    }

    private final Object ColorUtilsCompanion(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, MFAResultStatus.FAILED failed, Continuation<? super Unit> continuation) {
        return ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{this, flowCollector, failed, continuation}, 582574833, j.ColorUtils(), j.ColorUtils(), -582574829);
    }

    private final Flow<BiometryRegistrationIncentiveResult> Messages_gKt() {
        return (Flow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{this}, 1266655083, j.ColorUtils(), j.ColorUtils(), -1266655077);
    }

    private static final MutableSharedFlow WakelockPlusApiCompanion() {
        int iColorUtils = j.ColorUtils();
        return (MutableSharedFlow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[0], 439802990, iColorUtils, j.ColorUtils(), -439802987);
    }

    public static final /* synthetic */ FinanceAntifraudCommand FlutterError(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        return (FinanceAntifraudCommand) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel}, 1790704444, j.ColorUtils(), j.ColorUtils(), -1790704442);
    }

    static {
        int i = _CREATION + 77;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Flow IsEnabledMessage(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Flow flow = (Flow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel}, 457022770, j.ColorUtils(), j.ColorUtils(), -457022763);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return flow;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[BiometryRegistrationStatus.values().length];
            try {
                iArr[BiometryRegistrationStatus.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometryRegistrationStatus.FlutterError.ordinal()] = 2;
                int i = ColorUtils + 47;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BiometryRegistrationStatus.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DigitalAccountNavigation.values().length];
            try {
                try {
                    iArr2[DigitalAccountNavigation.BiometricsIncentive.ordinal()] = 1;
                    int i4 = IsEnabledMessageCompanion + 1;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 2 % 2;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DigitalAccountNavigation.BiometricsPending.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DigitalAccountNavigation.DigitalAccountHome.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DigitalAccountNavigation.InvestmentAccountHome.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DigitalAccountNavigation.BiometricsIneligible.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MFAFailStatus.values().length];
            try {
                iArr3[MFAFailStatus.FlutterError.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[MFAFailStatus.ColorUtils.ordinal()] = 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[MFAFailStatus.WakelockPlusApiCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[MFAFailStatus.IsEnabledMessageCompanion.ordinal()] = 4;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[MFAFailStatus.ToggleMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[MFAFailStatus.IsEnabledMessage.ordinal()] = 6;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[MFAFailStatus.ColorUtilsCompanion.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[AntifraudStatusResult.values().length];
            try {
                iArr4[AntifraudStatusResult.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[AntifraudStatusResult.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[AntifraudStatusResult.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[AntifraudStatusResult.IsEnabledMessageCompanion.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static /* synthetic */ MutableSharedFlow IsEnabledMessageCompanion() {
        int iColorUtils = j.ColorUtils();
        return (MutableSharedFlow) ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[0], -503919349, iColorUtils, j.ColorUtils(), 503919349);
    }

    public static /* synthetic */ MutableSharedFlow IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        MutableSharedFlow mutableSharedFlowColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return mutableSharedFlowColorUtilsCompanion;
    }
}
