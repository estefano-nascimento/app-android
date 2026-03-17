package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.pattern.strategy.model.ValueException;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.analytics.IInputTransferenceValueAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001c\u0010\u001fJ\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0014\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010-R!\u0010'\u001a\b\u0012\u0004\u0012\u00020/0.8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b\"\u00102R!\u00100\u001a\b\u0012\u0004\u0012\u0002030.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b)\u00102R!\u00106\u001a\b\u0012\u0004\u0012\u0002040.8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b5\u00102R!\u0010;\u001a\b\u0012\u0004\u0012\u000208078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b9\u0010:R!\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u0010078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010:R!\u00105\u001a\b\u0012\u0004\u0012\u00020=078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b>\u0010:R!\u00109\u001a\b\u0012\u0004\u0012\u00020?078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010:R!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u0010078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b<\u00101\u001a\u0004\b@\u0010:R!\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0010078GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\bB\u0010:R\u0016\u0010B\u001a\u00020C8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0019\u0010D"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "p3", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p4", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "p5", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/StepInputTransferenceValueIntent;)V", "IEngagementSignalsCallbackStub", "IPostMessageServiceDefault", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;)V", "", "IsEnabledMessage", "(Z)V", "Ljava/util/Date;", "(Ljava/util/Date;)V", "ICustomTabsService", "_BOUNDARY", "ArtificialStackFrames", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ToggleMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/analytics/IInputTransferenceValueAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Messages_gKt", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApi", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "_CREATION", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "CoroutineDebuggingKt", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueViewModel extends BaseViewModel {
    private static int CoroutineDebuggingKt = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public InputTransferenceValue CoroutineDebuggingKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDateHelper ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IInputTransferenceValueAnalytics ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IInputTransferenceValueInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final IStepInputTransferenceValueUIModel IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i6 | i3)) | (~(i4 | i3));
        int i10 = ~i4;
        int i11 = (~(i10 | i3)) | i6;
        int i12 = (~(i3 | i6 | i4)) | (~(i8 | i10));
        int i13 = i6 + i4 + i + ((-373584967) * i2) + ((-1711780345) * i5);
        int i14 = i13 * i13;
        int i15 = (i6 * 1075882953) + 1902575616 + (1075882953 * i4) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i) + ((-375259136) * i2) + ((-1109524480) * i5) + (585564160 * i14);
        int i16 = ((i6 * 235012993) - 778813113) + (i4 * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i * 235013625) + (i2 * 915899377) + (i5 * (-1709701169)) + (i14 * 1974403072);
        switch (i15 + (i16 * i16 * (-848756736))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
                int i17 = 2 % 2;
                int i18 = CoroutineDebuggingKt + 49;
                _BOUNDARY = i18 % 128;
                int i19 = i18 % 2;
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputTransferenceValueViewModel.WakelockPlusApiCompanioncodec2.getValue();
                int i20 = _BOUNDARY + 107;
                CoroutineDebuggingKt = i20 % 128;
                int i21 = i20 % 2;
                return singleLiveEvent;
            case 4:
                return FlutterError(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                int i22 = 2 % 2;
                int i23 = CoroutineDebuggingKt + 63;
                _BOUNDARY = i23 % 128;
                int i24 = i23 % 2;
                SingleLiveEvent singleLiveEventICustomTabsService_Parcel = ICustomTabsService_Parcel();
                int i25 = _BOUNDARY + 123;
                CoroutineDebuggingKt = i25 % 128;
                int i26 = i25 % 2;
                return singleLiveEventICustomTabsService_Parcel;
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return ToggleMessage(objArr);
            case 11:
                return ToggleMessageCompanion(objArr);
            case 12:
                return WakelockPlusApi(objArr);
            default:
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel2 = (StepInputTransferenceValueViewModel) objArr[0];
                int i27 = 2 % 2;
                int i28 = _BOUNDARY + 3;
                CoroutineDebuggingKt = i28 % 128;
                int i29 = i28 % 2;
                SingleLiveEvent singleLiveEvent2 = (SingleLiveEvent) stepInputTransferenceValueViewModel2.WakelockPlusApi.getValue();
                int i30 = CoroutineDebuggingKt + 99;
                _BOUNDARY = i30 % 128;
                int i31 = i30 % 2;
                return singleLiveEvent2;
        }
    }

    @Inject
    public StepInputTransferenceValueViewModel(SchedulerFacade schedulerFacade, IInputTransferenceValueInteractor iInputTransferenceValueInteractor, IReporter iReporter, IStepInputTransferenceValueUIModel iStepInputTransferenceValueUIModel, IDateHelper iDateHelper, IInputTransferenceValueAnalytics iInputTransferenceValueAnalytics) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iInputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iStepInputTransferenceValueUIModel, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        Intrinsics.checkNotNullParameter(iInputTransferenceValueAnalytics, "");
        this.FlutterError = schedulerFacade;
        this.IsEnabledMessageCompanion = iInputTransferenceValueInteractor;
        this.ColorUtilsCompanion = iReporter;
        this.IsEnabledMessage = iStepInputTransferenceValueUIModel;
        this.ColorUtils = iDateHelper;
        this.ToggleMessage = iInputTransferenceValueAnalytics;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtilsCompanion = StepInputTransferenceValueViewModel.ColorUtilsCompanion();
                int i4 = ColorUtilsCompanion + 75;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataColorUtilsCompanion;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel.ToggleMessageCompanion();
                }
                StepInputTransferenceValueViewModel.ToggleMessageCompanion();
                throw null;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda18
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 27;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataColorUtils = StepInputTransferenceValueViewModel.ColorUtils();
                if (i3 != 0) {
                    int i4 = 59 / 0;
                }
                return mutableLiveDataColorUtils;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda19
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 119;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventWakelockPlusApi = StepInputTransferenceValueViewModel.WakelockPlusApi();
                if (i3 != 0) {
                    int i4 = 64 / 0;
                }
                return singleLiveEventWakelockPlusApi;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda20
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessage();
                }
                StepInputTransferenceValueViewModel.IsEnabledMessage();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda21
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 57;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, -127795777, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], 127795779);
                int i4 = IsEnabledMessageCompanion + 5;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 49 / 0;
                }
                return singleLiveEvent;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 103;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessageCompanion();
                }
                StepInputTransferenceValueViewModel.IsEnabledMessageCompanion();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = StepInputTransferenceValueViewModel.FlutterError();
                int i4 = ColorUtilsCompanion + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventFlutterError;
            }
        });
        this.WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SingleLiveEvent singleLiveEvent;
                int i = 2 % 2;
                int i2 = FlutterError + 1;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
                    singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, -1448418387, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], 1448418395);
                    int i3 = 50 / 0;
                } else {
                    int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
                    singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion2, -1448418387, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], 1448418395);
                }
                int i4 = FlutterError + 69;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEvent;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.CoroutineDebuggingKt = new InputTransferenceValue(null, null, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 127, null);
    }

    private static final MutableLiveData ICustomTabsCallbackStub() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = CoroutineDebuggingKt + 33;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<ScreenState> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 65;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<ScreenState> mutableLiveData = (MutableLiveData) this.WakelockPlusApiCompanion.getValue();
        int i4 = CoroutineDebuggingKt + 109;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<BusinessDayValidationVO> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 105;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<BusinessDayValidationVO> mutableLiveData = (MutableLiveData) this.Messages_gKt.getValue();
        int i4 = _BOUNDARY + 93;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = _BOUNDARY + 5;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<FinanceButtonState> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 91;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<FinanceButtonState> mutableLiveData = (MutableLiveData) this.ToggleMessageCompanion.getValue();
        int i4 = _BOUNDARY + 39;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 59;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 79;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.ArtificialStackFrames.getValue();
        int i4 = CoroutineDebuggingKt + 95;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<InputValueVO> _CREATION() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 19;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InputValueVO> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        int i4 = CoroutineDebuggingKt + 5;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent IPostMessageService() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 101;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 17;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = CoroutineDebuggingKt + 27;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceStub() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 85;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent ICustomTabsService_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = _BOUNDARY + 111;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<Unit> CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCodec.getValue();
        int i4 = CoroutineDebuggingKt + 49;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 111;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            this.ToggleMessage.IsEnabledMessageCompanion();
            _BOUNDARY();
            int i3 = 36 / 0;
            return;
        }
        super.onCreate();
        this.ToggleMessage.IsEnabledMessageCompanion();
        _BOUNDARY();
    }

    public final void FlutterError(StepInputTransferenceValueIntent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof StepInputTransferenceValueIntent.DateToggleChecked) {
            FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 18876749, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Boolean.valueOf(((StepInputTransferenceValueIntent.DateToggleChecked) p0).isEnabled())}, -18876738);
            return;
        }
        if (p0 instanceof StepInputTransferenceValueIntent.GoToSummary) {
            this.ToggleMessage.IsEnabledMessage();
            IEngagementSignalsCallbackStub();
            return;
        }
        if (p0 instanceof StepInputTransferenceValueIntent.RetryClicked) {
            int i2 = CoroutineDebuggingKt + 123;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            _BOUNDARY();
            return;
        }
        if (p0 instanceof StepInputTransferenceValueIntent.OpenDatePicker) {
            int i4 = _BOUNDARY + 21;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            ICustomTabsService();
            int i6 = _BOUNDARY + 117;
            CoroutineDebuggingKt = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (p0 instanceof StepInputTransferenceValueIntent.DateSelected) {
            IsEnabledMessage(((StepInputTransferenceValueIntent.DateSelected) p0).getDate());
            return;
        }
        if (p0 instanceof StepInputTransferenceValueIntent.DuplicityBottomSheet.CancelClicked) {
            this.ToggleMessage.ColorUtils();
            return;
        }
        if (!(p0 instanceof StepInputTransferenceValueIntent.DuplicityBottomSheet.ContinueAnywayClicked)) {
            if (!(p0 instanceof StepInputTransferenceValueIntent.ValueChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            this.CoroutineDebuggingKt = InputTransferenceValue.copy$default(this.CoroutineDebuggingKt, Double.valueOf(((StepInputTransferenceValueIntent.ValueChanged) p0).getTypedValue()), null, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 126, null);
            IPostMessageServiceDefault();
            return;
        }
        int i7 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i7 % 128;
        int i8 = i7 % 2;
        this.ToggleMessage.ColorUtilsCompanion();
        WakelockPlusApiCodec().setValue(Unit.INSTANCE);
    }

    private static final Unit Messages_gKt(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            ((SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1034596563, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel}, 1034596566)).setValue(stepInputTransferenceValueViewModel.IsEnabledMessage.ColorUtils(stepInputTransferenceValueViewModel.CoroutineDebuggingKt.getSchedulingDate()));
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        ((SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1034596563, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel}, 1034596566)).setValue(stepInputTransferenceValueViewModel.IsEnabledMessage.ColorUtils(stepInputTransferenceValueViewModel.CoroutineDebuggingKt.getSchedulingDate()));
        Unit unit2 = Unit.INSTANCE;
        int i3 = CoroutineDebuggingKt + 57;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 27;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(th);
            stepInputTransferenceValueViewModel.WakelockPlusApiCodec().setValue(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(th);
        stepInputTransferenceValueViewModel.WakelockPlusApiCodec().setValue(Unit.INSTANCE);
        int i3 = 49 / 0;
        return Unit.INSTANCE;
    }

    private final void IEngagementSignalsCallbackStub() {
        int i = 2 % 2;
        Object[] objArr = {this.IsEnabledMessageCompanion.IsEnabledMessage(this.CoroutineDebuggingKt.getAmount(), this.CoroutineDebuggingKt.getSchedulingDate()), this.FlutterError};
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtils((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), WakelockPlusApiCompanionExternalSyntheticLambda1(), R.string.ColorUtils), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2024181975, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (Throwable) obj}, -2024181965);
                int i4 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    StepInputTransferenceValueViewModel.FlutterError(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitFlutterError = StepInputTransferenceValueViewModel.FlutterError(this.ColorUtilsCompanion);
                int i4 = FlutterError + 51;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitFlutterError;
                }
                obj.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 37;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 97;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        OperationType operationType = (OperationType) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            stepInputTransferenceValueViewModel.CoroutineDebuggingKt().setValue(Unit.INSTANCE);
            Intrinsics.checkNotNull(operationType);
            stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        stepInputTransferenceValueViewModel.CoroutineDebuggingKt().setValue(Unit.INSTANCE);
        Intrinsics.checkNotNull(operationType);
        stepInputTransferenceValueViewModel.ColorUtilsCompanion(operationType);
        int i3 = 3 / 0;
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleLiveEvent<Unit> singleLiveEventCoroutineDebuggingKt;
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (!(!(th instanceof ValueException))) {
            int i2 = _BOUNDARY + 25;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            singleLiveEventCoroutineDebuggingKt = (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1428773029, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel}, 1428773033);
        } else {
            singleLiveEventCoroutineDebuggingKt = stepInputTransferenceValueViewModel.CoroutineDebuggingKt();
        }
        singleLiveEventCoroutineDebuggingKt.setValue(Unit.INSTANCE);
        stepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new FinanceButtonState.Disabled(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i3 = _BOUNDARY + 111;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private final void IPostMessageServiceDefault() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.CoroutineDebuggingKt), this.FlutterError);
        final StepInputTransferenceValueViewModel$validateForm$1 stepInputTransferenceValueViewModel$validateForm$1 = new StepInputTransferenceValueViewModel$validateForm$1(this.ColorUtilsCompanion);
        Single singleDoOnError = singleFlutterError.doOnError(new Consumer() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel.IsEnabledMessageCompanion(stepInputTransferenceValueViewModel$validateForm$1, obj);
                int i5 = ColorUtilsCompanion + 61;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 87 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoOnError, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StepInputTransferenceValueViewModel.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessage + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.ColorUtilsCompanion;
                OperationType operationType = (OperationType) obj;
                if (i4 != 0) {
                    return StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel, operationType);
                }
                StepInputTransferenceValueViewModel.FlutterError(stepInputTransferenceValueViewModel, operationType);
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 123;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IEngagementSignalsCallback() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 41;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(OperationType p0) {
        int i = 2 % 2;
        Object[] objArr = {this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0), this.FlutterError};
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtilsCompanion((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), WakelockPlusApiCompanionExternalSyntheticLambda1(), R.string.ColorUtils), new StepInputTransferenceValueViewModel$updateBuilder$1(this.ColorUtilsCompanion), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessage = StepInputTransferenceValueViewModel.ToggleMessage();
                int i5 = ColorUtils + 85;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessage;
            }
        }), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 47;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r17) {
        /*
            r0 = 0
            r1 = r17[r0]
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel r1 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel) r1
            r2 = 1
            r3 = r17[r2]
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 2
            int r5 = r4 % r4
            r5 = 0
            if (r3 != r2) goto L71
            int r3 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.CoroutineDebuggingKt
            int r3 = r3 + 7
            int r6 = r3 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel._BOUNDARY = r6
            int r3 = r3 % r4
            if (r3 != 0) goto L2b
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r3 = r1.CoroutineDebuggingKt
            java.lang.String r3 = r3.getSchedulingDate()
            r6 = 82
            int r6 = r6 / r0
            if (r3 == 0) goto L40
            goto L33
        L2b:
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r3 = r1.CoroutineDebuggingKt
            java.lang.String r3 = r3.getSchedulingDate()
            if (r3 == 0) goto L40
        L33:
            int r3 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel._BOUNDARY
            int r3 = r3 + 125
            int r6 = r3 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.CoroutineDebuggingKt = r6
            int r3 = r3 % r4
            if (r3 == 0) goto L3f
            goto L40
        L3f:
            r0 = r2
        L40:
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r2 = r1.CoroutineDebuggingKt
            boolean r2 = r2.isDateToggleEnabled()
            if (r0 == 0) goto L63
            if (r2 == 0) goto L63
            int r0 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel._BOUNDARY
            int r0 = r0 + 87
            int r2 = r0 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.CoroutineDebuggingKt = r2
            int r0 = r0 % r4
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r0 = r1.CoroutineDebuggingKt
            java.lang.String r0 = r0.getSchedulingDate()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = "dd/MM/yyyy"
            java.util.Date r0 = br.com.xpinc.finance.extensions.FinanceDateExtKt.ColorUtilsCompanion(r0, r2)
            goto L6d
        L63:
            br.com.xpinc.financecomponenents.patterns.IDateHelper r0 = r1.ColorUtils
            java.util.Date r2 = r0.ColorUtilsCompanion()
            java.util.Date r0 = r0.IsEnabledMessage(r2)
        L6d:
            r1.IsEnabledMessage(r0)
            return r5
        L71:
            if (r3 != 0) goto L8b
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r6 = r1.CoroutineDebuggingKt
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 121(0x79, float:1.7E-43)
            r16 = 0
            br.com.xpinc.finance.transference.commons.model.InputTransferenceValue r0 = br.com.xpinc.finance.transference.commons.model.InputTransferenceValue.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r15, r16)
            r1.CoroutineDebuggingKt = r0
            r1.IPostMessageServiceDefault()
            return r5
        L8b:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = _BOUNDARY + 13;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        stepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1().setValue(new FinanceButtonState.Loading(R.string.ColorUtils));
        Unit unit = Unit.INSTANCE;
        int i2 = CoroutineDebuggingKt + 73;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final BusinessDayValidationVO ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 29;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 103;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVO;
    }

    private static final void IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            stepInputTransferenceValueViewModel.IPostMessageServiceDefault();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        stepInputTransferenceValueViewModel.IPostMessageServiceDefault();
        int i3 = _BOUNDARY + 19;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
    }

    private static final Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 91;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        stepInputTransferenceValueViewModel.CoroutineDebuggingKt = InputTransferenceValue.copy$default(stepInputTransferenceValueViewModel.CoroutineDebuggingKt, null, businessDayValidationVO.getDate(), true, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 121, null);
        stepInputTransferenceValueViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(businessDayValidationVO);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 27;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Date date, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 125;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
            Intrinsics.checkNotNullParameter(date, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(th);
            stepInputTransferenceValueViewModel.FlutterError(date);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueViewModel, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceValueViewModel.ColorUtilsCompanion.FlutterError(th);
        stepInputTransferenceValueViewModel.FlutterError(date);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(final Date p0) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.IsEnabledMessageCompanion.FlutterError(p0), this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.IsEnabledMessage;
                if (i4 == 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel);
                }
                StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 69;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 85;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final StepInputTransferenceValueViewModel$onDateSelected$2 stepInputTransferenceValueViewModel$onDateSelected$2 = new StepInputTransferenceValueViewModel$onDateSelected$2(this.IsEnabledMessage);
        Single singleDoAfterTerminate = singleDoOnSubscribe.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1510130680, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel$onDateSelected$2, obj}, 1510130689);
                int i4 = IsEnabledMessage + 57;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return businessDayValidationVO;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2133446627, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion}, -2133446626);
                int i5 = IsEnabledMessage + 27;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StepInputTransferenceValueViewModel.ColorUtils(this.IsEnabledMessageCompanion, p0, (Throwable) obj);
                int i5 = IsEnabledMessage + 13;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = this.ColorUtils;
                BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) obj;
                if (i4 == 0) {
                    return StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel, businessDayValidationVO);
                }
                StepInputTransferenceValueViewModel.IsEnabledMessage(stepInputTransferenceValueViewModel, businessDayValidationVO);
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = _BOUNDARY + 69;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final BusinessDayValidationVO ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 115;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVO;
    }

    private final void FlutterError(Date p0) {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0), this.FlutterError);
        final StepInputTransferenceValueViewModel$useTodayAsFallback$1 stepInputTransferenceValueViewModel$useTodayAsFallback$1 = new StepInputTransferenceValueViewModel$useTodayAsFallback$1(this.IsEnabledMessage);
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidationVO businessDayValidationVOColorUtilsCompanion = StepInputTransferenceValueViewModel.ColorUtilsCompanion(stepInputTransferenceValueViewModel$useTodayAsFallback$1, obj);
                int i5 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return businessDayValidationVOColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new StepInputTransferenceValueViewModel$useTodayAsFallback$3(this.ColorUtilsCompanion), new StepInputTransferenceValueViewModel$useTodayAsFallback$2(WakelockPlusApiCompanionExternalSyntheticLambda0())), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 13;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ICustomTabsService() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.IsEnabledMessageCompanion.ColorUtilsCompanion(), this.FlutterError), new StepInputTransferenceValueViewModel$getCalendar$2(this.ColorUtilsCompanion), new StepInputTransferenceValueViewModel$getCalendar$1((SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -83126350, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 83126350))), getCompositeDisposable());
        int i2 = CoroutineDebuggingKt + 43;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final InputValueVO WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 11;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InputValueVO inputValueVO = (InputValueVO) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 123;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueVO;
        }
        throw null;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        Single singleIsEnabledMessage = RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(this.IsEnabledMessageCompanion.IsEnabledMessage(), this.FlutterError), ArtificialStackFrames());
        final StepInputTransferenceValueViewModel$buildUI$1 stepInputTransferenceValueViewModel$buildUI$1 = new StepInputTransferenceValueViewModel$buildUI$1(this.IsEnabledMessage);
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                InputValueVO inputValueVOColorUtils = StepInputTransferenceValueViewModel.ColorUtils(stepInputTransferenceValueViewModel$buildUI$1, obj);
                int i5 = ColorUtilsCompanion + 105;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 67 / 0;
                }
                return inputValueVOColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new StepInputTransferenceValueViewModel$buildUI$2(this.ColorUtilsCompanion), new StepInputTransferenceValueViewModel$buildUI$3(_CREATION())), getCompositeDisposable());
        int i2 = _BOUNDARY + 123;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 17;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 941471788, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, th}, -941471783);
        int i3 = CoroutineDebuggingKt + 75;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 119;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationVO businessDayValidationVOToggleMessage = ToggleMessage(function1, obj);
        int i4 = CoroutineDebuggingKt + 81;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return businessDayValidationVOToggleMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, 1569402787, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], -1569402781);
        }
        int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 1;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stepInputTransferenceValueViewModel);
        int i4 = _BOUNDARY + 1;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return null;
    }

    public final SingleLiveEvent<WarningBottomSheetVO> ICustomTabsCallbackDefault() {
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1034596563, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1034596566);
    }

    public final SingleLiveEvent<Unit> ICustomTabsCallback() {
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1428773029, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 1428773033);
    }

    public final SingleLiveEvent<Calendar> WakelockPlusApiCompanioncodec2() {
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -83126350, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this}, 83126350);
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 941471788, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, th}, -941471783);
    }

    private static final Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, OperationType operationType) {
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 997457798, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, operationType}, -997457791);
    }

    private static final Unit ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -914158195, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, th}, 914158207);
    }

    private static final SingleLiveEvent IEngagementSignalsCallbackDefault() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, 1569402787, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], -1569402781);
    }

    private final void IsEnabledMessage(boolean p0) {
        FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 18876749, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{this, Boolean.valueOf(p0)}, -18876738);
    }

    public static /* synthetic */ MutableLiveData ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsCallbackStubProxy();
        }
        ICustomTabsCallbackStubProxy();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Date date, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 97;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueViewModel, date, th);
        int i4 = _BOUNDARY + 19;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent Messages_gKt() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, -127795777, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], 127795779);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 2024181975, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, th}, -2024181965);
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApiCompanion() {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        return (SingleLiveEvent) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), iColorUtilsCompanion, -1448418387, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[0], 1448418395);
    }

    public static /* synthetic */ Unit ToggleMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 31;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIEngagementSignalsCallback = IEngagementSignalsCallback();
        int i4 = _BOUNDARY + 43;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIEngagementSignalsCallback;
    }

    public static /* synthetic */ InputValueVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 111;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        InputValueVO inputValueVOWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        int i4 = CoroutineDebuggingKt + 125;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return inputValueVOWakelockPlusApiCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ BusinessDayValidationVO FlutterError(Function1 function1, Object obj) {
        return (BusinessDayValidationVO) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1510130680, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{function1, obj}, 1510130689);
    }

    public static /* synthetic */ SingleLiveEvent WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = _BOUNDARY + 103;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventICustomTabsServiceDefault;
        }
        throw null;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataICustomTabsCallbackStub = ICustomTabsCallbackStub();
        int i4 = _BOUNDARY + 51;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataICustomTabsCallbackStub;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventIPostMessageService = IPostMessageService();
        int i4 = CoroutineDebuggingKt + 85;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventIPostMessageService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 17;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -914158195, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, th}, 914158207);
        }
        Object[] objArr = {stepInputTransferenceValueViewModel, th};
        int i3 = 73 / 0;
        return (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -914158195, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), objArr, 914158207);
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 65;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stepInputTransferenceValueViewModel);
        int i4 = CoroutineDebuggingKt + 77;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return unitMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 3;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = CoroutineDebuggingKt + 7;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 107;
        CoroutineDebuggingKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsServiceStubProxy();
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy();
        int i3 = CoroutineDebuggingKt + 51;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return singleLiveEventICustomTabsServiceStubProxy;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputTransferenceValueViewModel);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ BusinessDayValidationVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidationVO businessDayValidationVOToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i4 = CoroutineDebuggingKt + 119;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
        return businessDayValidationVOToggleMessageCompanion;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        SingleLiveEvent singleLiveEventICustomTabsServiceStub;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            singleLiveEventICustomTabsServiceStub = ICustomTabsServiceStub();
            int i3 = 18 / 0;
        } else {
            singleLiveEventICustomTabsServiceStub = ICustomTabsServiceStub();
        }
        int i4 = CoroutineDebuggingKt + 117;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsServiceStub;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputTransferenceValueViewModel, businessDayValidationVO);
        int i4 = _BOUNDARY + 45;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel, OperationType operationType) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 63;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 997457798, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{stepInputTransferenceValueViewModel, operationType}, -997457791);
        int i4 = _BOUNDARY + 37;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ MutableLiveData ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 53;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        int i4 = _BOUNDARY + 81;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataICustomTabsCallback_Parcel;
    }
}
