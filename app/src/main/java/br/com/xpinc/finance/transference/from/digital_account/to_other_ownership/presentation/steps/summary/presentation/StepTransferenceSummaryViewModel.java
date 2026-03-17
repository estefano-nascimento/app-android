package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.analytics.IStepTransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.interactor.IStepTransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b\u0019\u0010!R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\"0\u001f8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u0018\u0010!R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020$0#8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b\u001d\u0010&"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;", "p1", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "p4", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;)V", "", "onCreate", "()V", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "WakelockPlusApi", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/interactor/IStepTransferenceSummaryInteractor;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/analytics/IStepTransferenceSummaryAnalytics;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Messages_gKt", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "ToggleMessage", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IStepTransferenceSummaryAnalytics IsEnabledMessageCompanion;
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IStepTransferenceSummaryInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IStepTransferenceSummaryUIModel ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;

    @Inject
    public StepTransferenceSummaryViewModel(SchedulerFacade schedulerFacade, IStepTransferenceSummaryInteractor iStepTransferenceSummaryInteractor, IStepTransferenceSummaryAnalytics iStepTransferenceSummaryAnalytics, IReporter iReporter, IStepTransferenceSummaryUIModel iStepTransferenceSummaryUIModel) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iStepTransferenceSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(iStepTransferenceSummaryAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iStepTransferenceSummaryUIModel, "");
        this.FlutterError = schedulerFacade;
        this.IsEnabledMessage = iStepTransferenceSummaryInteractor;
        this.IsEnabledMessageCompanion = iStepTransferenceSummaryAnalytics;
        this.ColorUtilsCompanion = iReporter;
        this.ColorUtils = iStepTransferenceSummaryUIModel;
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataFlutterError = StepTransferenceSummaryViewModel.FlutterError();
                int i4 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataFlutterError;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MutableLiveData mutableLiveData;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 17;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
                    int iIsEnabledMessage2 = JsonToStringWriter.IsEnabledMessage();
                    int iIsEnabledMessage3 = JsonToStringWriter.IsEnabledMessage();
                    mutableLiveData = (MutableLiveData) StepTransferenceSummaryViewModel.ColorUtils(-1450538955, 1450538955, iIsEnabledMessage2, JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage3, new Object[0], iIsEnabledMessage);
                    int i3 = 25 / 0;
                } else {
                    int iIsEnabledMessage4 = JsonToStringWriter.IsEnabledMessage();
                    int iIsEnabledMessage5 = JsonToStringWriter.IsEnabledMessage();
                    int iIsEnabledMessage6 = JsonToStringWriter.IsEnabledMessage();
                    mutableLiveData = (MutableLiveData) StepTransferenceSummaryViewModel.ColorUtils(-1450538955, 1450538955, iIsEnabledMessage5, JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage6, new Object[0], iIsEnabledMessage4);
                }
                int i4 = FlutterError + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveData;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 105;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return StepTransferenceSummaryViewModel.IsEnabledMessageCompanion();
                }
                StepTransferenceSummaryViewModel.IsEnabledMessageCompanion();
                throw null;
            }
        });
    }

    private static final MutableLiveData ToggleMessage() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<Unit> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Unit> mutableLiveData = (MutableLiveData) this.ToggleMessageCompanion.getValue();
        int i4 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final MutableLiveData WakelockPlusApi() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<ScreenState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<ScreenState> mutableLiveData = (MutableLiveData) this.WakelockPlusApi.getValue();
        int i3 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return mutableLiveData;
        }
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ToggleMessageCompanion + 53;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        WakelockPlusApiCompanion();
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final TransferenceSummaryVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return transferenceSummaryVO;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Single<TransferenceSummary> singleDelay = this.IsEnabledMessage.ColorUtilsCompanion().delay(2L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        Single singleIsEnabledMessage = RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(singleDelay, this.FlutterError), IsEnabledMessage());
        final StepTransferenceSummaryViewModel$buildUI$1 stepTransferenceSummaryViewModel$buildUI$1 = new StepTransferenceSummaryViewModel$buildUI$1(this.ColorUtils);
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                TransferenceSummaryVO transferenceSummaryVOColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    transferenceSummaryVOColorUtils = StepTransferenceSummaryViewModel.ColorUtils(stepTransferenceSummaryViewModel$buildUI$1, obj);
                    int i4 = 86 / 0;
                } else {
                    transferenceSummaryVOColorUtils = StepTransferenceSummaryViewModel.ColorUtils(stepTransferenceSummaryViewModel$buildUI$1, obj);
                }
                int i5 = IsEnabledMessageCompanion + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return transferenceSummaryVOColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        DisposableKt.addTo(SubscribersKt.subscribeBy(map, new StepTransferenceSummaryViewModel$buildUI$3(this.ColorUtilsCompanion), new StepTransferenceSummaryViewModel$buildUI$2((SingleLiveEvent) ColorUtils(-1493967028, 1493967031, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this}, iIsEnabledMessage))), getCompositeDisposable());
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        ColorUtils().setValue(Unit.INSTANCE);
        int i4 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            IStepTransferenceSummaryInteractor iStepTransferenceSummaryInteractor = stepTransferenceSummaryViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(str);
            iStepTransferenceSummaryInteractor.IsEnabledMessage(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        IStepTransferenceSummaryInteractor iStepTransferenceSummaryInteractor2 = stepTransferenceSummaryViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(str);
        iStepTransferenceSummaryInteractor2.IsEnabledMessage(str);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = (StepTransferenceSummaryViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            IReporter iReporter = stepTransferenceSummaryViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        IReporter iReporter2 = stepTransferenceSummaryViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i6);
        int i9 = ~(i | i6);
        int i10 = ~i;
        int i11 = ~i6;
        int i12 = i8 | i9 | (~(i10 | i11 | i2));
        int i13 = i8 | (~(i7 | i)) | i9;
        int i14 = (~(i6 | i2)) | (~(i10 | i6)) | (~(i7 | i11 | i));
        int i15 = i2 + i + i3 + (1880080305 * i5) + (458392769 * i4);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i2) - Integer.MIN_VALUE) + (1582236324 * i) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i3) + (1711276032 * i5) + ((-973078528) * i4) + (68288512 * i16);
        int i18 = ((i2 * 319678698) - 2002258816) + (i * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i3 * 319678491) + (i5 * (-161570901)) + (i4 * (-1160779685)) + (i16 * (-1109000192));
        int i19 = i17 + (i18 * i18 * (-1432485888));
        if (i19 == 1) {
            return FlutterError(objArr);
        }
        if (i19 == 2) {
            return ColorUtils(objArr);
        }
        if (i19 != 3) {
            int i20 = 2 % 2;
            int i21 = WakelockPlusApiCompanion + 17;
            ToggleMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            MutableLiveData mutableLiveDataWakelockPlusApi = WakelockPlusApi();
            int i23 = WakelockPlusApiCompanion + 69;
            ToggleMessageCompanion = i23 % 128;
            int i24 = i23 % 2;
            return mutableLiveDataWakelockPlusApi;
        }
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = (StepTransferenceSummaryViewModel) objArr[0];
        int i25 = 2 % 2;
        int i26 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i26 % 128;
        int i27 = i26 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepTransferenceSummaryViewModel.Messages_gKt.getValue();
        int i28 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i28 % 128;
        int i29 = i28 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<TransferenceSummaryVO> Messages_gKt() {
        return (SingleLiveEvent) ColorUtils(-1493967028, 1493967031, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{this}, JsonToStringWriter.IsEnabledMessage());
    }

    private static final Unit ColorUtils(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        return (Unit) ColorUtils(146588388, -146588387, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{stepTransferenceSummaryViewModel, th}, JsonToStringWriter.IsEnabledMessage());
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        ColorUtils(203276802, -203276800, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage);
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
            throw null;
        }
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i3 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
            ColorUtils(203276802, -203276800, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage);
            int i3 = 14 / 0;
        } else {
            int iIsEnabledMessage2 = JsonToStringWriter.IsEnabledMessage();
            ColorUtils(203276802, -203276800, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{function1, obj}, iIsEnabledMessage2);
        }
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ MutableLiveData ColorUtilsCompanion() {
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        int iIsEnabledMessage2 = JsonToStringWriter.IsEnabledMessage();
        int iIsEnabledMessage3 = JsonToStringWriter.IsEnabledMessage();
        return (MutableLiveData) ColorUtils(-1450538955, 1450538955, iIsEnabledMessage2, JsonToStringWriter.IsEnabledMessage(), iIsEnabledMessage3, new Object[0], iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = JsonToStringWriter.IsEnabledMessage();
        Unit unit = (Unit) ColorUtils(146588388, -146588387, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), new Object[]{stepTransferenceSummaryViewModel, th}, iIsEnabledMessage);
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepTransferenceSummaryViewModel, str);
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ MutableLiveData FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataToggleMessage = ToggleMessage();
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataToggleMessage;
    }

    public static /* synthetic */ TransferenceSummaryVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, obj);
            throw null;
        }
        TransferenceSummaryVO transferenceSummaryVOColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 52 / 0;
        }
        return transferenceSummaryVOColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        Messages_gKt(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
