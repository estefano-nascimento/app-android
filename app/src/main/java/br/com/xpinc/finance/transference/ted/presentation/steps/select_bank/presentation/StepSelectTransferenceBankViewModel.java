package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.analytics.IStepSelectTransferenceBankAnalytics;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model.StepSelectTransferenceBankIntent;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model.StepSelectTransferenceBankNavigation;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import com.google.android.play.core.integrity.f;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.Completable;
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
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u0012\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u0010R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010*R!\u0010 \u001a\b\u0012\u0004\u0012\u00020,0+8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b \u0010.R!\u00101\u001a\b\u0012\u0004\u0012\u00020/0+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b'\u0010-\u001a\u0004\b0\u0010.R!\u00104\u001a\b\u0012\u0004\u0012\u0002020+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b3\u0010.R'\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0019058GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b(\u00106R!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010.R!\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b7\u0010.R \u00103\u001a\b\u0012\u0004\u0012\u00020:098\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b1\u0010<R!\u00108\u001a\b\u0012\u0004\u0012\u00020=0+8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b8\u0010-\u001a\u0004\b>\u0010."}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;", "p4", "<init>", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;)V", "", "onCreate", "()V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankIntent;)V", "_CREATION", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)V", "ICustomTabsCallbackStub", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "(Ljava/util/List;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;)V", "ICustomTabsCallbackDefault", "Messages_gKt", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "FlutterError", "WakelockPlusApiCodec", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/IStepSelectTransferenceBankUIModel;", "ToggleMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtils", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/analytics/IStepSelectTransferenceBankAnalytics;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/financecomponenents/ScreenState;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "ICustomTabsService", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "Landroidx/lifecycle/LiveData;", "", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final Lazy ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IStepSelectTransferenceBankAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LiveData<Integer> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IStepSelectTransferenceBankInteractor FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final IStepSelectTransferenceBankUIModel ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~(i7 | i);
        int i9 = ~(i6 | i);
        int i10 = ~i6;
        int i11 = ~i;
        int i12 = i8 | i9 | (~(i10 | i11 | i4));
        int i13 = i8 | (~(i7 | i6)) | i9;
        int i14 = (~(i | i4)) | (~(i10 | i)) | (~(i7 | i11 | i6));
        int i15 = i4 + i6 + i3 + (1880080305 * i2) + (458392769 * i5);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i4) - Integer.MIN_VALUE) + (1582236324 * i6) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i3) + (1711276032 * i2) + ((-973078528) * i5) + (68288512 * i16);
        int i18 = ((i4 * 319678698) - 2002258816) + (i6 * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i3 * 319678491) + (i2 * (-161570901)) + (i5 * (-1160779685)) + (i16 * (-1109000192));
        switch (i17 + (i18 * i18 * (-1432485888))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) objArr[0];
                int i19 = 2 % 2;
                int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i20 % 128;
                int i21 = i20 % 2;
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepSelectTransferenceBankViewModel.ArtificialStackFrames.getValue();
                int i22 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i22 % 128;
                int i23 = i22 % 2;
                return singleLiveEvent;
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        stepSelectTransferenceBankViewModel.IsEnabledMessage((List<? extends BankListable>) list);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Inject
    public StepSelectTransferenceBankViewModel(IStepSelectTransferenceBankInteractor iStepSelectTransferenceBankInteractor, IStepSelectTransferenceBankUIModel iStepSelectTransferenceBankUIModel, SchedulerFacade schedulerFacade, IReporter iReporter, IStepSelectTransferenceBankAnalytics iStepSelectTransferenceBankAnalytics) {
        Intrinsics.checkNotNullParameter(iStepSelectTransferenceBankInteractor, "");
        Intrinsics.checkNotNullParameter(iStepSelectTransferenceBankUIModel, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(iStepSelectTransferenceBankAnalytics, "");
        this.FlutterError = iStepSelectTransferenceBankInteractor;
        this.ColorUtilsCompanion = iStepSelectTransferenceBankUIModel;
        this.ColorUtils = schedulerFacade;
        this.IsEnabledMessageCompanion = iReporter;
        this.IsEnabledMessage = iStepSelectTransferenceBankAnalytics;
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 71;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int iFlutterError = f.FlutterError();
                int iFlutterError2 = f.FlutterError();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepSelectTransferenceBankViewModel.IsEnabledMessageCompanion(iFlutterError, f.FlutterError(), iFlutterError2, 564084415, f.FlutterError(), -564084412, new Object[0]);
                int i4 = ColorUtils + 75;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleLiveEvent;
                }
                throw null;
            }
        });
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessage = StepSelectTransferenceBankViewModel.IsEnabledMessage();
                int i4 = ColorUtils + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventIsEnabledMessage;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 37;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventToggleMessageCompanion = StepSelectTransferenceBankViewModel.ToggleMessageCompanion();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventToggleMessageCompanion;
            }
        });
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                MutableLiveData mutableLiveDataIsEnabledMessageCompanion = StepSelectTransferenceBankViewModel.IsEnabledMessageCompanion();
                int i4 = FlutterError + 11;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 35 / 0;
                }
                return mutableLiveDataIsEnabledMessageCompanion;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 59;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return StepSelectTransferenceBankViewModel.ToggleMessage();
                }
                StepSelectTransferenceBankViewModel.ToggleMessage();
                throw null;
            }
        });
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return StepSelectTransferenceBankViewModel.FlutterError();
                }
                StepSelectTransferenceBankViewModel.FlutterError();
                throw null;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Transformations.map(WakelockPlusApi(), new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Integer numValueOf = Integer.valueOf(StepSelectTransferenceBankViewModel.ColorUtilsCompanion((List) obj));
                int i4 = ColorUtilsCompanion + 41;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return numValueOf;
            }
        });
        this.ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventColorUtilsCompanion = StepSelectTransferenceBankViewModel.ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleLiveEventColorUtilsCompanion;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) stepSelectTransferenceBankViewModel.Messages_gKt.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private SingleLiveEvent<FinanceButtonState> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.WakelockPlusApiCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final SingleLiveEvent<StepSelectTransferenceBankNavigation> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) this.ToggleMessage.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final MutableLiveData WakelockPlusApiCodec() {
        int i = 2 % 2;
        MutableLiveData mutableLiveData = new MutableLiveData();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<List<BankListable>> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<List<BankListable>> mutableLiveData = (MutableLiveData) this.WakelockPlusApi.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return mutableLiveData;
    }

    private static final SingleLiveEvent ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.ToggleMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Unit> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        SingleLiveEvent<Unit> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanioncodec2.getValue();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEvent;
    }

    private static final int ColorUtils(List list) {
        int i = 2 % 2;
        boolean zIsEmpty = list.isEmpty();
        if (zIsEmpty) {
            return 8;
        }
        if (zIsEmpty) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2 != 0 ? 0 : 1;
        int i5 = i2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    private static final SingleLiveEvent ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        stepSelectTransferenceBankViewModel.IsEnabledMessage.ColorUtilsCompanion();
        stepSelectTransferenceBankViewModel._CREATION();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final void IsEnabledMessage(StepSelectTransferenceBankIntent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof StepSelectTransferenceBankIntent.RetryClicked) {
            _CREATION();
            return;
        }
        if (p0 instanceof StepSelectTransferenceBankIntent.FilterResultSelected) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 330439580, f.FlutterError(), -330439574, new Object[]{this, ((StepSelectTransferenceBankIntent.FilterResultSelected) p0).getFilterResult()});
            return;
        }
        if (p0 instanceof StepSelectTransferenceBankIntent.BankSelected) {
            ColorUtilsCompanion(((StepSelectTransferenceBankIntent.BankSelected) p0).getBankOption());
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (p0 instanceof StepSelectTransferenceBankIntent.BottomSheetContinueClicked) {
            ICustomTabsCallbackDefault();
            return;
        }
        if (!(p0 instanceof StepSelectTransferenceBankIntent.BottomSheetCancelClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        this.IsEnabledMessage.ColorUtils();
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    private final void _CREATION() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.IsEnabledMessage(RXExtKt.FlutterError(this.FlutterError.IsEnabledMessageCompanion(), this.ColorUtils), (SingleLiveEvent) IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 768945947, f.FlutterError(), -768945946, new Object[]{this})), new StepSelectTransferenceBankViewModel$getBankList$1(this.IsEnabledMessageCompanion), new StepSelectTransferenceBankViewModel$getBankList$2(this)), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepSelectTransferenceBankViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            stepSelectTransferenceBankViewModel.IsEnabledMessageCompanion.FlutterError(th);
            stepSelectTransferenceBankViewModel.ICustomTabsCallbackStub();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        stepSelectTransferenceBankViewModel.IsEnabledMessageCompanion.FlutterError(th);
        stepSelectTransferenceBankViewModel.ICustomTabsCallbackStub();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        final StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) objArr[0];
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(stepSelectTransferenceBankViewModel.FlutterError.ColorUtils((SomaXpSimpleFilterResultVO) objArr[1]), stepSelectTransferenceBankViewModel.ColorUtils), (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel2 = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return StepSelectTransferenceBankViewModel.IsEnabledMessage(stepSelectTransferenceBankViewModel2, th);
                }
                StepSelectTransferenceBankViewModel.IsEnabledMessage(stepSelectTransferenceBankViewModel2, th);
                throw null;
            }
        }, new StepSelectTransferenceBankViewModel$onFilterChanged$2(stepSelectTransferenceBankViewModel)), stepSelectTransferenceBankViewModel.getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        DisposableKt.addTo(SubscribersKt.subscribeBy(RXExtKt.FlutterError(this.FlutterError.ColorUtilsCompanion(), this.ColorUtils), new StepSelectTransferenceBankViewModel$useOriginalListAsFallback$1(this.IsEnabledMessageCompanion), new StepSelectTransferenceBankViewModel$useOriginalListAsFallback$2(this)), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void IsEnabledMessage(List<? extends BankListable> p0) {
        boolean zIsEmpty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0 ? (zIsEmpty = p0.isEmpty()) : (zIsEmpty = p0.isEmpty())) {
            ArtificialStackFrames().setValue(Unit.INSTANCE);
        } else {
            if (!(!zIsEmpty)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            if (i3 % 2 != 0) {
                WakelockPlusApiCompanioncodec2().setValue(Unit.INSTANCE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            WakelockPlusApiCompanioncodec2().setValue(Unit.INSTANCE);
        }
        WakelockPlusApi().setValue(p0);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
    }

    private static final Unit IsEnabledMessage(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel, BankOption bankOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepSelectTransferenceBankViewModel, "");
            Intrinsics.checkNotNullParameter(bankOption, "");
            stepSelectTransferenceBankViewModel.IsEnabledMessage.IsEnabledMessage();
            bankOption.isXp();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankViewModel, "");
        Intrinsics.checkNotNullParameter(bankOption, "");
        stepSelectTransferenceBankViewModel.IsEnabledMessage.IsEnabledMessage();
        if (bankOption.isXp()) {
            ((SingleLiveEvent) IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 1412598039, f.FlutterError(), -1412598037, new Object[]{stepSelectTransferenceBankViewModel})).setValue(stepSelectTransferenceBankViewModel.ColorUtilsCompanion.ColorUtilsCompanion());
            stepSelectTransferenceBankViewModel.IsEnabledMessage.IsEnabledMessageCompanion();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            stepSelectTransferenceBankViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(StepSelectTransferenceBankNavigation.GoToValueStep.INSTANCE);
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion(final BankOption p0) {
        int i = 2 % 2;
        Object[] objArr = {this.FlutterError.IsEnabledMessageCompanion(p0), this.ColorUtils};
        Object[] objArr2 = {(Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1438456690, -1438456681, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion()), ICustomTabsService(), Integer.valueOf(R.string.IsEnabledMessage)};
        DisposableKt.addTo(SubscribersKt.subscribeBy((Completable) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -792385214, 792385224, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion()), new StepSelectTransferenceBankViewModel$onBankSelected$1(this.IsEnabledMessageCompanion), (Function0<Unit>) new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) StepSelectTransferenceBankViewModel.IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), -1574809548, f.FlutterError(), 1574809552, new Object[]{this.IsEnabledMessageCompanion, p0});
                int i4 = FlutterError + 31;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 87 / 0;
                }
                return unit;
            }
        }), getCompositeDisposable());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0().setValue(StepSelectTransferenceBankNavigation.GoToTransferBetweenXpAccounts.INSTANCE);
        this.IsEnabledMessage.FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) objArr[0];
        BankOption bankOption = (BankOption) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(stepSelectTransferenceBankViewModel, bankOption);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(stepSelectTransferenceBankViewModel, bankOption);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 7 / 0;
        }
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallback = ICustomTabsCallback();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallback;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 2106105029, f.FlutterError(), -2106105024, new Object[]{this});
    }

    public final SingleLiveEvent<WarningBottomSheetVO> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (SingleLiveEvent) IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 1412598039, f.FlutterError(), -1412598037, new Object[]{this});
    }

    public final SingleLiveEvent<ScreenState> Messages_gKt() {
        return (SingleLiveEvent) IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 768945947, f.FlutterError(), -768945946, new Object[]{this});
    }

    public final LiveData<Integer> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(SomaXpSimpleFilterResultVO p0) {
        IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 330439580, f.FlutterError(), -330439574, new Object[]{this, p0});
    }

    private static final SingleLiveEvent _BOUNDARY() {
        int iFlutterError = f.FlutterError();
        int iFlutterError2 = f.FlutterError();
        return (SingleLiveEvent) IsEnabledMessageCompanion(iFlutterError, f.FlutterError(), iFlutterError2, 1462977476, f.FlutterError(), -1462977476, new Object[0]);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel, BankOption bankOption) {
        return (Unit) IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), -1574809548, f.FlutterError(), 1574809552, new Object[]{stepSelectTransferenceBankViewModel, bankOption});
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return CoroutineDebuggingKt();
        }
        CoroutineDebuggingKt();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallbackStubProxy;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int iFlutterError = f.FlutterError();
        int iFlutterError2 = f.FlutterError();
        return (SingleLiveEvent) IsEnabledMessageCompanion(iFlutterError, f.FlutterError(), iFlutterError2, 564084415, f.FlutterError(), -564084412, new Object[0]);
    }

    public static /* synthetic */ MutableLiveData IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData mutableLiveDataWakelockPlusApiCodec = WakelockPlusApiCodec();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ int ColorUtilsCompanion(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ColorUtils(list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return iColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepSelectTransferenceBankViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = f.FlutterError();
        int iFlutterError2 = f.FlutterError();
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) IsEnabledMessageCompanion(iFlutterError, f.FlutterError(), iFlutterError2, 1462977476, f.FlutterError(), -1462977476, new Object[0]);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    public static /* synthetic */ SingleLiveEvent ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEventICustomTabsCallback_Parcel;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventICustomTabsServiceDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
