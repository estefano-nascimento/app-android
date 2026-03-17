package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.analytics.ITransferenceSummaryAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.ITransferenceSummaryInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryIntent;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.model.TransferenceSummaryVO;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.facetec.sdk.fp;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020#0\"8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u0016\u0010%R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b\u001d\u0010%R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020'0&8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010$\u001a\u0004\b\u0018\u0010(R!\u0010*\u001a\b\u0012\u0004\u0012\u00020)0&8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b\u001a\u0010(R\u0018\u0010\u0018\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0012\u0010,"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;", "p4", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;)V", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanion", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "ToggleMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "WakelockPlusApi", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/IStepTransferenceSummaryUIModel;", "IsEnabledMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/analytics/ITransferenceSummaryAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/model/TransferenceSummaryVO;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Messages_gKt", "", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryViewModel extends BaseViewModel {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceSummaryInteractor ColorUtilsCompanion;
    private final ITransferenceSummaryAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IStepTransferenceSummaryUIModel IsEnabledMessageCompanion;
    private final Lazy WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i4);
        int i9 = ~i2;
        int i10 = ~i4;
        int i11 = i8 | (~(i9 | i10 | i));
        int i12 = (~(i4 | i9 | i)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i2 + i + i6 + (563899752 * i3) + (667302295 * i5);
        int i15 = i14 * i14;
        int i16 = ((i2 * 1426164010) - 416808960) + (1426164010 * i) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i6) + ((-1270874112) * i3) + (1914175488 * i5) + ((-1995833344) * i15);
        int i17 = (i2 * (-901935710)) + 144807674 + (i * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i6 * (-901935539)) + (i3 * 42244168) + (i5 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public StepTransferenceSummaryViewModel(ITransferenceSummaryInteractor iTransferenceSummaryInteractor, SchedulerFacade schedulerFacade, IStepTransferenceSummaryUIModel iStepTransferenceSummaryUIModel, IReporter iReporter, ITransferenceSummaryAnalytics iTransferenceSummaryAnalytics) {
        Intrinsics.checkNotNullParameter(iTransferenceSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iStepTransferenceSummaryUIModel, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iTransferenceSummaryAnalytics, "");
        this.ColorUtilsCompanion = iTransferenceSummaryInteractor;
        this.FlutterError = schedulerFacade;
        this.IsEnabledMessageCompanion = iStepTransferenceSummaryUIModel;
        this.ColorUtils = iReporter;
        this.IsEnabledMessage = iTransferenceSummaryAnalytics;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = StepTransferenceSummaryViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 45;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveDataIsEnabledMessageCompanion;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveData = (MutableLiveData) StepTransferenceSummaryViewModel.ColorUtils(-2093694648, 2093694650, new Object[0], fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                int i4 = ColorUtils + 7;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return mutableLiveData;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    StepTransferenceSummaryViewModel.ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SingleLiveEvent singleLiveEventColorUtils = StepTransferenceSummaryViewModel.ColorUtils();
                int i3 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 21 / 0;
                }
                return singleLiveEventColorUtils;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 83;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return StepTransferenceSummaryViewModel.ColorUtilsCompanion();
                }
                StepTransferenceSummaryViewModel.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final MutableLiveData Messages_gKt() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<ScreenState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<ScreenState> mutableLiveData = (MutableLiveData) this.WakelockPlusApi.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static final MutableLiveData WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Unit> ToggleMessage() {
        MutableLiveData<Unit> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            mutableLiveData = (MutableLiveData) this.ToggleMessage.getValue();
            int i3 = 56 / 0;
        } else {
            mutableLiveData = (MutableLiveData) this.ToggleMessage.getValue();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveData;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SingleLiveEvent<TransferenceSummaryVO> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<TransferenceSummaryVO> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = (SingleLiveEvent) this.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        WakelockPlusApiCompanion();
        this.IsEnabledMessage.FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(StepTransferenceSummaryIntent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (Intrinsics.areEqual(p0, StepTransferenceSummaryIntent.RetryClicked.INSTANCE)) {
            WakelockPlusApiCompanion();
            return;
        }
        if (!Intrinsics.areEqual(p0, StepTransferenceSummaryIntent.ContinueToAuthClicked.INSTANCE)) {
            if (!(p0 instanceof StepTransferenceSummaryIntent.DescriptionChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            this.ToggleMessageCompanion = ((StepTransferenceSummaryIntent.DescriptionChanged) p0).IsEnabledMessageCompanion();
            return;
        }
        int i4 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
            WakelockPlusApiCompanioncodec2();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        WakelockPlusApiCompanioncodec2();
        int i5 = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            stepTransferenceSummaryViewModel.ToggleMessage().setValue(Unit.INSTANCE);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        stepTransferenceSummaryViewModel.ToggleMessage().setValue(Unit.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 65 / 0;
        }
        return unit2;
    }

    private static final Unit FlutterError(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepTransferenceSummaryViewModel.ColorUtils.FlutterError(th);
            stepTransferenceSummaryViewModel.ToggleMessage().setValue(Unit.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepTransferenceSummaryViewModel.ColorUtils.FlutterError(th);
        stepTransferenceSummaryViewModel.ToggleMessage().setValue(Unit.INSTANCE);
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        Object[] objArr = {this.ColorUtilsCompanion.ColorUtilsCompanion(this.ToggleMessageCompanion), this.FlutterError};
        DisposableKt.addTo(SubscribersKt.subscribeBy((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StepTransferenceSummaryViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                    throw null;
                }
                Unit unitColorUtils = StepTransferenceSummaryViewModel.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                int i4 = IsEnabledMessageCompanion + 15;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtils;
                }
                obj2.hashCode();
                throw null;
            }
        }, (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StepTransferenceSummaryViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = StepTransferenceSummaryViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessageCompanion + 99;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 78 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceSummaryVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final TransferenceSummaryVO ColorUtilsCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, TransferenceSummary transferenceSummary) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            Intrinsics.checkNotNullParameter(transferenceSummary, "");
            return stepTransferenceSummaryViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(transferenceSummary);
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        Intrinsics.checkNotNullParameter(transferenceSummary, "");
        stepTransferenceSummaryViewModel.IsEnabledMessageCompanion.ColorUtilsCompanion(transferenceSummary);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, TransferenceSummaryVO transferenceSummaryVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
            transferenceSummaryVO.getOverdraftInfoSheetVO();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        if (transferenceSummaryVO.getOverdraftInfoSheetVO() != null) {
            stepTransferenceSummaryViewModel.WakelockPlusApi().setValue(Boolean.TRUE);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        }
        stepTransferenceSummaryViewModel.ToggleMessageCompanion().setValue(transferenceSummaryVO);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepTransferenceSummaryViewModel.ColorUtils.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Single<TransferenceSummary> singleIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = this.IsEnabledMessageCompanion;
                TransferenceSummary transferenceSummary = (TransferenceSummary) obj;
                if (i4 == 0) {
                    return StepTransferenceSummaryViewModel.ColorUtils(stepTransferenceSummaryViewModel, transferenceSummary);
                }
                StepTransferenceSummaryViewModel.ColorUtils(stepTransferenceSummaryViewModel, transferenceSummary);
                throw null;
            }
        };
        Single<R> map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StepTransferenceSummaryViewModel.ColorUtils(function1, obj);
                    throw null;
                }
                TransferenceSummaryVO transferenceSummaryVOColorUtils = StepTransferenceSummaryViewModel.ColorUtils(function1, obj);
                int i4 = ColorUtils + 51;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return transferenceSummaryVOColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(map, this.FlutterError), FlutterError()), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepTransferenceSummaryViewModel.ColorUtils(1131357984, -1131357983, new Object[]{this.IsEnabledMessageCompanion, (Throwable) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                int i5 = ColorUtils + 83;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepTransferenceSummaryViewModel.ColorUtils(1611193939, -1611193935, new Object[]{this.FlutterError, (TransferenceSummaryVO) obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = (StepTransferenceSummaryViewModel) objArr[0];
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepTransferenceSummaryViewModel, transferenceSummaryVO);
        int i4 = WakelockPlusApiCodec + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel = (StepTransferenceSummaryViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepTransferenceSummaryViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private static final SingleLiveEvent WakelockPlusApiCodec() {
        return (SingleLiveEvent) ColorUtils(598896521, -598896518, new Object[0], fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    private static final TransferenceSummaryVO IsEnabledMessage(Function1 function1, Object obj) {
        return (TransferenceSummaryVO) ColorUtils(-556351978, 556351978, new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(stepTransferenceSummaryViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stepTransferenceSummaryViewModel);
        int i3 = WakelockPlusApiCodec + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ TransferenceSummaryVO ColorUtils(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, TransferenceSummary transferenceSummary) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        TransferenceSummaryVO transferenceSummaryVOColorUtilsCompanion = ColorUtilsCompanion(stepTransferenceSummaryViewModel, transferenceSummary);
        int i4 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return transferenceSummaryVOColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) ColorUtils(598896521, -598896518, new Object[0], fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataMessages_gKt = Messages_gKt();
        int i4 = WakelockPlusApiCodec + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataMessages_gKt;
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessage() {
        return (MutableLiveData) ColorUtils(-2093694648, 2093694650, new Object[0], fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        SingleLiveEvent singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ TransferenceSummaryVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        TransferenceSummaryVO transferenceSummaryVO = (TransferenceSummaryVO) ColorUtils(-556351978, 556351978, new Object[]{function1, obj}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return transferenceSummaryVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        return (Unit) ColorUtils(1131357984, -1131357983, new Object[]{stepTransferenceSummaryViewModel, th}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, TransferenceSummaryVO transferenceSummaryVO) {
        return (Unit) ColorUtils(1611193939, -1611193935, new Object[]{stepTransferenceSummaryViewModel, transferenceSummaryVO}, fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils(), fp.AnonymousClass4.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(stepTransferenceSummaryViewModel, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(stepTransferenceSummaryViewModel, th);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }
}
