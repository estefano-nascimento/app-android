package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.analytics.IInputTransferenceDataAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.interactor.IInputTransferenceDataInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.DocumentException;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceData;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceDataFieldType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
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
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R!\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\u001f\u0010%R!\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b(\u0010%R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b\u0018\u0010+R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020,0)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\u001b\u0010+R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020-0)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b*\u0010+R\u0016\u0010\u001f\u001a\u00020.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010/"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataIntent;)V", "_CREATION", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;", "", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceDataFieldType;Ljava/lang/String;)V", "_BOUNDARY", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/interactor/IInputTransferenceDataInteractor;", "FlutterError", "ToggleMessage", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/analytics/IInputTransferenceDataAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Messages_gKt", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputTransferenceData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceDataStepViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IInputTransferenceDataAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private InputTransferenceData WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final IInputTransferenceDataInteractor FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = i4 | i9;
        int i11 = ~i4;
        int i12 = i9 | (~(i11 | i6));
        int i13 = (~(i2 | i7 | i4)) | (~(i8 | i11 | i7));
        int i14 = i6 + i4 + i + ((-619979367) * i3) + (68302741 * i5);
        int i15 = i14 * i14;
        int i16 = (i6 * 561304900) + 382271488 + (561304900 * i4) + ((-1585293958) * i10) + (792646979 * i12) + ((-792646979) * i13) + ((-231342080) * i) + (1615200256 * i3) + ((-1821507584) * i5) + (428933120 * i15);
        int i17 = ((i6 * (-96142684)) - 56799437) + (i4 * (-96142684)) + (i10 * 1642) + (i12 * (-821)) + (i13 * 821) + (i * (-96141863)) + (i3 * (-1380774991)) + (i5 * (-1175232947)) + (i15 * (-118947840));
        int i18 = i16 + (i17 * i17 * (-1369505792));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? i18 != 5 ? ColorUtilsCompanion(objArr) : Messages_gKt(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public StepInputTransferenceDataStepViewModel(IInputTransferenceDataInteractor iInputTransferenceDataInteractor, SchedulerFacade schedulerFacade, IInputTransferenceDataAnalytics iInputTransferenceDataAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iInputTransferenceDataInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iInputTransferenceDataAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.FlutterError = iInputTransferenceDataInteractor;
        this.ColorUtils = schedulerFacade;
        this.ColorUtilsCompanion = iInputTransferenceDataAnalytics;
        this.IsEnabledMessageCompanion = iReporter;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessage = StepInputTransferenceDataStepViewModel.IsEnabledMessage();
                int i4 = IsEnabledMessage + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataIsEnabledMessage;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
                MutableLiveData mutableLiveData = (MutableLiveData) StepInputTransferenceDataStepViewModel.ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[0], iIsEnabledMessage, FinanceStringExtKt.IsEnabledMessage(), 1444038975, FinanceStringExtKt.IsEnabledMessage(), -1444038971);
                int i4 = IsEnabledMessageCompanion + 99;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 91 / 0;
                }
                return mutableLiveData;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 75;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = StepInputTransferenceDataStepViewModel.IsEnabledMessageCompanion();
                if (i3 == 0) {
                    int i4 = 27 / 0;
                }
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventFlutterError = StepInputTransferenceDataStepViewModel.FlutterError();
                int i4 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEventFlutterError;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepInputTransferenceDataStepViewModel.ColorUtils();
                }
                StepInputTransferenceDataStepViewModel.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.WakelockPlusApi = new InputTransferenceData(null, null, null, null, null, null, false, 127, null);
    }

    private static final MutableLiveData ArtificialStackFrames() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MutableLiveData mutableLiveData;
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel = (StepInputTransferenceDataStepViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) stepInputTransferenceDataStepViewModel.IsEnabledMessage.getValue();
            int i3 = 64 / 0;
        } else {
            mutableLiveData = (MutableLiveData) stepInputTransferenceDataStepViewModel.IsEnabledMessage.getValue();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<FinanceButtonState> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<FinanceButtonState> mutableLiveData = (MutableLiveData) this.ToggleMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final SingleLiveEvent WakelockPlusApiCodec() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 12 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.ToggleMessage.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<InputBeneficiaryDataForm> Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<InputBeneficiaryDataForm> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel = (StepInputTransferenceDataStepViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        stepInputTransferenceDataStepViewModel.ColorUtilsCompanion.IsEnabledMessageCompanion();
        stepInputTransferenceDataStepViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return null;
    }

    public final void ColorUtilsCompanion(StepInputTransferenceDataIntent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof StepInputTransferenceDataIntent.RetryClicked) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            return;
        }
        if (p0 instanceof StepInputTransferenceDataIntent.QueryChanged) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 != 0) {
                StepInputTransferenceDataIntent.QueryChanged queryChanged = (StepInputTransferenceDataIntent.QueryChanged) p0;
                ColorUtilsCompanion(queryChanged.ColorUtilsCompanion(), queryChanged.IsEnabledMessage());
                int i3 = 91 / 0;
            } else {
                StepInputTransferenceDataIntent.QueryChanged queryChanged2 = (StepInputTransferenceDataIntent.QueryChanged) p0;
                ColorUtilsCompanion(queryChanged2.ColorUtilsCompanion(), queryChanged2.IsEnabledMessage());
            }
        } else {
            if (!(!(p0 instanceof StepInputTransferenceDataIntent.GoToValueStepClicked))) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                if (i4 % 2 == 0) {
                    _CREATION();
                    WakelockPlusApiCompanion().setValue(Unit.INSTANCE);
                    return;
                } else {
                    _CREATION();
                    WakelockPlusApiCompanion().setValue(Unit.INSTANCE);
                    int i5 = 9 / 0;
                    return;
                }
            }
            if (p0 instanceof StepInputTransferenceDataIntent.AccountTypeSelected) {
                this.WakelockPlusApi = InputTransferenceData.copy$default(this.WakelockPlusApi, null, null, ((StepInputTransferenceDataIntent.AccountTypeSelected) p0).IsEnabledMessageCompanion(), null, null, null, false, 123, null);
            } else {
                if (!(p0 instanceof StepInputTransferenceDataIntent.SaveContactToggleClicked)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                int i7 = i6 % 2;
                this.WakelockPlusApi = InputTransferenceData.copy$default(this.WakelockPlusApi, null, null, null, null, null, null, ((StepInputTransferenceDataIntent.SaveContactToggleClicked) p0).IsEnabledMessage(), 63, null);
                if (!(!r14.IsEnabledMessage())) {
                    this.ColorUtilsCompanion.ColorUtils();
                }
            }
        }
        _BOUNDARY();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        IReporter iReporter = (IReporter) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IReporter.DefaultImpls.IsEnabledMessage(iReporter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void _CREATION() {
        int i = 2 % 2;
        Object[] objArr = {this.FlutterError.IsEnabledMessageCompanion(), this.ColorUtils};
        Completable completable = (Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        final IReporter iReporter = this.IsEnabledMessageCompanion;
        Disposable disposableSubscribe = completable.subscribe(new Action() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceDataStepViewModel.IsEnabledMessage(iReporter);
                if (i4 == 0) {
                    int i5 = 27 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(InputTransferenceDataFieldType p0, String p1) {
        int i;
        InputTransferenceData inputTransferenceDataCopy$default;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0 ? (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()]) == 1) {
            inputTransferenceDataCopy$default = InputTransferenceData.copy$default(this.WakelockPlusApi, null, p1, null, null, null, null, false, 125, null);
        } else if (i != 2) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i5 = i4 + 77;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 == 0 ? i == 3 : i == 2) {
                inputTransferenceDataCopy$default = InputTransferenceData.copy$default(this.WakelockPlusApi, null, null, null, null, p1, null, false, 111, null);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = i4 + 57;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                int i7 = i6 % 2;
                inputTransferenceDataCopy$default = InputTransferenceData.copy$default(this.WakelockPlusApi, null, null, null, null, null, p1, false, 95, null);
                int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                int i9 = i8 % 2;
            }
        } else {
            inputTransferenceDataCopy$default = InputTransferenceData.copy$default(this.WakelockPlusApi, null, null, null, p1, null, null, false, 119, null);
        }
        this.WakelockPlusApi = inputTransferenceDataCopy$default;
    }

    private static final Unit FlutterError(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataStepViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepInputTransferenceDataStepViewModel.IsEnabledMessageCompanion.FlutterError(th);
        stepInputTransferenceDataStepViewModel.ToggleMessage().setValue(Boolean.valueOf(th instanceof DocumentException.Invalid));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceDataStepViewModel, "");
            stepInputTransferenceDataStepViewModel.ToggleMessage().setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataStepViewModel, "");
        stepInputTransferenceDataStepViewModel.ToggleMessage().setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void _BOUNDARY() {
        int i = 2 % 2;
        Object[] objArr = {this.FlutterError.IsEnabledMessage(this.WakelockPlusApi), this.ColorUtils};
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.ColorUtilsCompanion((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), ToggleMessageCompanion(), R.string.IsEnabledMessage), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StepInputTransferenceDataStepViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unit = (Unit) StepInputTransferenceDataStepViewModel.ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{this.FlutterError}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1309829768, FinanceStringExtKt.IsEnabledMessage(), -1309829765);
                    int i4 = 99 / 0;
                } else {
                    unit = (Unit) StepInputTransferenceDataStepViewModel.ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{this.FlutterError}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1309829768, FinanceStringExtKt.IsEnabledMessage(), -1309829765);
                }
                int i5 = ColorUtils + 1;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        Single singleIsEnabledMessage = RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(this.FlutterError.ColorUtilsCompanion(), this.ColorUtils), (MutableLiveData<ScreenState>) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1046491626, FinanceStringExtKt.IsEnabledMessage(), -1046491626));
        final StepInputTransferenceDataStepViewModel$buildForm$1 stepInputTransferenceDataStepViewModel$buildForm$1 = new StepInputTransferenceDataStepViewModel$buildForm$1(Messages_gKt());
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceDataStepViewModel.IsEnabledMessageCompanion(stepInputTransferenceDataStepViewModel$buildForm$1, obj);
                int i5 = ColorUtilsCompanion + 45;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final StepInputTransferenceDataStepViewModel$buildForm$2 stepInputTransferenceDataStepViewModel$buildForm$2 = new StepInputTransferenceDataStepViewModel$buildForm$2(this.IsEnabledMessageCompanion);
        Disposable disposableSubscribe = singleIsEnabledMessage.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StepInputTransferenceDataStepViewModel.ColorUtilsCompanion(stepInputTransferenceDataStepViewModel$buildForm$2, obj);
                    obj2.hashCode();
                    throw null;
                }
                StepInputTransferenceDataStepViewModel.ColorUtilsCompanion(stepInputTransferenceDataStepViewModel$buildForm$2, obj);
                int i4 = FlutterError + 89;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
            return (MutableLiveData) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[0], iIsEnabledMessage, FinanceStringExtKt.IsEnabledMessage(), 2121198648, FinanceStringExtKt.IsEnabledMessage(), -2121198643);
        }
        int iIsEnabledMessage2 = FinanceStringExtKt.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel = (StepInputTransferenceDataStepViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stepInputTransferenceDataStepViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1840563026, FinanceStringExtKt.IsEnabledMessage(), -1840563025);
    }

    public final MutableLiveData<ScreenState> WakelockPlusApi() {
        return (MutableLiveData) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{this}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1046491626, FinanceStringExtKt.IsEnabledMessage(), -1046491626);
    }

    private static final MutableLiveData WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        return (MutableLiveData) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[0], iIsEnabledMessage, FinanceStringExtKt.IsEnabledMessage(), 2121198648, FinanceStringExtKt.IsEnabledMessage(), -2121198643);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepInputTransferenceDataStepViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel) {
        return (Unit) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{stepInputTransferenceDataStepViewModel}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 1309829768, FinanceStringExtKt.IsEnabledMessage(), -1309829765);
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallback = ICustomTabsCallback();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallback;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanioncodec2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEventWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            int i3 = 3 / 0;
        } else {
            singleLiveEventWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[]{iReporter}, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 768806684, FinanceStringExtKt.IsEnabledMessage(), -768806682);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent singleLiveEventWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventWakelockPlusApiCodec;
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        return (MutableLiveData) ColorUtils(FinanceStringExtKt.IsEnabledMessage(), new Object[0], iIsEnabledMessage, FinanceStringExtKt.IsEnabledMessage(), 1444038975, FinanceStringExtKt.IsEnabledMessage(), -1444038971);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[InputTransferenceDataFieldType.values().length];
            try {
                iArr[InputTransferenceDataFieldType.BRANCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InputTransferenceDataFieldType.ACCOUNT_AND_DAC.ordinal()] = 2;
                int i = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InputTransferenceDataFieldType.CORPORATE_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InputTransferenceDataFieldType.DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ArtificialStackFrames();
            obj.hashCode();
            throw null;
        }
        MutableLiveData mutableLiveDataArtificialStackFrames = ArtificialStackFrames();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return mutableLiveDataArtificialStackFrames;
        }
        throw null;
    }
}
