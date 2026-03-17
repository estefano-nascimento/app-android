package br.com.xpinc.financecomponenents.feedback;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.MFAFailStatus;
import br.com.xpinc.antifraud.MFAResultStatus;
import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListener;
import br.com.xpinc.finance.financecomponents.resultlistener.model.FeedbackCallbackResult;
import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0010J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00160 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\"8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020%0\"8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010#"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/FeedbackActivityViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "p2", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;", "p3", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;", "p4", "<init>", "(Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;)V", "", "onCreate", "()V", "FlutterError", "ToggleMessageCompanion", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/antifraud/MFAEnrollmentResult;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Lbr/com/xpinc/financecomponenents/feedback/IFeedbackActivityAnalytics;", "IsEnabledMessageCompanion", "WakelockPlusApi", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "Lbr/com/xpinc/financecomponenents/feedback/FeedbackUIModel;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage", "", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackActivityViewModel extends BaseViewModel {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final FinanceAntifraudCommand ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IFeedbackActivityAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityResultListener FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<FeedbackVO> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final FeedbackUIModel IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = i4 | i9;
        int i11 = ~i4;
        int i12 = i9 | (~(i11 | i3));
        int i13 = (~(i | i7 | i4)) | (~(i8 | i11 | i7));
        int i14 = i3 + i4 + i6 + ((-619979367) * i2) + (68302741 * i5);
        int i15 = i14 * i14;
        int i16 = (i3 * 561304900) + 382271488 + (561304900 * i4) + ((-1585293958) * i10) + (792646979 * i12) + ((-792646979) * i13) + ((-231342080) * i6) + (1615200256 * i2) + ((-1821507584) * i5) + (428933120 * i15);
        int i17 = ((i3 * (-96142684)) - 56799437) + (i4 * (-96142684)) + (i10 * 1642) + (i12 * (-821)) + (i13 * 821) + (i6 * (-96141863)) + (i2 * (-1380774991)) + (i5 * (-1175232947)) + (i15 * (-118947840));
        int i18 = i16 + (i17 * i17 * (-1369505792));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public FeedbackActivityViewModel(IFeedbackActivityAnalytics iFeedbackActivityAnalytics, SchedulerFacade schedulerFacade, FinanceAntifraudCommand financeAntifraudCommand, FeedbackUIModel feedbackUIModel, ActivityResultListener activityResultListener) {
        Intrinsics.checkNotNullParameter(iFeedbackActivityAnalytics, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(financeAntifraudCommand, "");
        Intrinsics.checkNotNullParameter(feedbackUIModel, "");
        Intrinsics.checkNotNullParameter(activityResultListener, "");
        this.IsEnabledMessageCompanion = iFeedbackActivityAnalytics;
        this.ColorUtilsCompanion = schedulerFacade;
        this.ColorUtils = financeAntifraudCommand;
        this.IsEnabledMessage = feedbackUIModel;
        this.FlutterError = activityResultListener;
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
    }

    public final LiveData<FeedbackVO> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<FeedbackVO> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LiveData<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.IsEnabledMessageCompanion.FlutterError();
        int i4 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.FlutterError(FeedbackCallbackResult.BackPressed.INSTANCE);
        } else {
            this.FlutterError.FlutterError(FeedbackCallbackResult.BackPressed.INSTANCE);
            int i3 = 78 / 0;
        }
    }

    private void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.FlutterError(FeedbackCallbackResult.PrimaryButtonClick.INSTANCE);
        int i4 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            ToggleMessageCompanion();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        ToggleMessageCompanion();
        int i3 = WakelockPlusApiCompanion + 43;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(FeedbackActivityViewModel feedbackActivityViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
            feedbackActivityViewModel.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
        feedbackActivityViewModel.WakelockPlusApiCompanion.setValue(Boolean.TRUE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FeedbackActivityViewModel feedbackActivityViewModel = (FeedbackActivityViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
            feedbackActivityViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
        feedbackActivityViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        int i3 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FeedbackActivityViewModel feedbackActivityViewModel = (FeedbackActivityViewModel) objArr[0];
        MFAEnrollmentResult mFAEnrollmentResult = (MFAEnrollmentResult) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
            Intrinsics.checkNotNull(mFAEnrollmentResult);
            feedbackActivityViewModel.ColorUtilsCompanion(mFAEnrollmentResult);
            throw null;
        }
        Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
        Intrinsics.checkNotNull(mFAEnrollmentResult);
        FeedbackVO feedbackVOColorUtilsCompanion = feedbackActivityViewModel.ColorUtilsCompanion(mFAEnrollmentResult);
        if (feedbackVOColorUtilsCompanion != null) {
            feedbackActivityViewModel.ToggleMessageCompanion.setValue(feedbackVOColorUtilsCompanion);
            int i3 = Messages_gKt + 47;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit WakelockPlusApi(FeedbackActivityViewModel feedbackActivityViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
            feedbackActivityViewModel.ToggleMessageCompanion.setValue(feedbackActivityViewModel.IsEnabledMessage.IsEnabledMessage());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(feedbackActivityViewModel, "");
        feedbackActivityViewModel.ToggleMessageCompanion.setValue(feedbackActivityViewModel.IsEnabledMessage.IsEnabledMessage());
        int i3 = 55 / 0;
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        Single singleFlutterError = RXExtKt.FlutterError(this.ColorUtils.IsEnabledMessageCompanion(), this.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FeedbackActivityViewModel feedbackActivityViewModel = this.IsEnabledMessage;
                if (i4 == 0) {
                    return FeedbackActivityViewModel.IsEnabledMessageCompanion(feedbackActivityViewModel);
                }
                FeedbackActivityViewModel.IsEnabledMessageCompanion(feedbackActivityViewModel);
                throw null;
            }
        };
        Single singleDoAfterTerminate = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FeedbackActivityViewModel.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                FeedbackActivityViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = ColorUtils + 73;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FeedbackActivityViewModel.FlutterError(this.IsEnabledMessageCompanion);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = FeedbackActivityViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (MFAEnrollmentResult) obj);
                int i5 = ColorUtilsCompanion + 55;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 25 / 0;
                }
                return unitColorUtilsCompanion;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FeedbackActivityViewModel.FlutterError(function12, obj);
                int i5 = FlutterError + 69;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) FeedbackActivityViewModel.IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{this.ColorUtilsCompanion}, JsonToStringWriter.IsEnabledMessage(), 1241340533, -1241340530, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Disposable disposableSubscribe = singleDoAfterTerminate.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FeedbackActivityViewModel.IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{function13, obj}, JsonToStringWriter.IsEnabledMessage(), 2007708794, -2007708794, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
                int i5 = FlutterError + 67;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, getCompositeDisposable());
        int i2 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FeedbackVO ColorUtilsCompanion(MFAEnrollmentResult p0) {
        FeedbackVO feedbackVOFlutterError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MFAResultStatus status = p0.getStatus();
        if (status instanceof MFAResultStatus.SUCCESS) {
            int i2 = Messages_gKt + 43;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            feedbackVOFlutterError = this.IsEnabledMessage.IsEnabledMessageCompanion();
        } else {
            if (!(status instanceof MFAResultStatus.FAILED)) {
                throw new NoWhenBranchMatchedException();
            }
            MFAResultStatus status2 = p0.getStatus();
            Intrinsics.checkNotNull(status2, "");
            int i4 = WhenMappings.$EnumSwitchMapping$0[((MFAResultStatus.FAILED) status2).getFailStatus().ordinal()];
            if (i4 == 1) {
                feedbackVOFlutterError = this.IsEnabledMessage.FlutterError();
            } else if (i4 != 2) {
                int i5 = Messages_gKt + 113;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                feedbackVOFlutterError = this.IsEnabledMessage.IsEnabledMessage();
            } else {
                feedbackVOFlutterError = null;
            }
        }
        int i7 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return feedbackVOFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FeedbackActivityViewModel feedbackActivityViewModel = (FeedbackActivityViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(feedbackActivityViewModel);
        int i4 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ColorUtils(FeedbackActivityViewModel feedbackActivityViewModel, MFAEnrollmentResult mFAEnrollmentResult) {
        return (Unit) IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{feedbackActivityViewModel, mFAEnrollmentResult}, JsonToStringWriter.IsEnabledMessage(), -1192587371, 1192587373, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    private static final void IsEnabledMessage(FeedbackActivityViewModel feedbackActivityViewModel) {
        IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{feedbackActivityViewModel}, JsonToStringWriter.IsEnabledMessage(), 867440311, -867440310, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FeedbackActivityViewModel feedbackActivityViewModel, MFAEnrollmentResult mFAEnrollmentResult) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{feedbackActivityViewModel, mFAEnrollmentResult}, JsonToStringWriter.IsEnabledMessage(), -1192587371, 1192587373, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
        }
        Object[] objArr = {feedbackActivityViewModel, mFAEnrollmentResult};
        int i3 = 37 / 0;
        return (Unit) IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), objArr, JsonToStringWriter.IsEnabledMessage(), -1192587371, 1192587373, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FeedbackActivityViewModel feedbackActivityViewModel) {
        return (Unit) IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{feedbackActivityViewModel}, JsonToStringWriter.IsEnabledMessage(), 1241340533, -1241340530, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ void FlutterError(FeedbackActivityViewModel feedbackActivityViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(JsonToStringWriter.IsEnabledMessage(), new Object[]{feedbackActivityViewModel}, JsonToStringWriter.IsEnabledMessage(), 867440311, -867440310, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanion + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FeedbackActivityViewModel feedbackActivityViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(feedbackActivityViewModel);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(feedbackActivityViewModel);
        int i3 = Messages_gKt + 123;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[MFAFailStatus.values().length];
            try {
                iArr[MFAFailStatus.ToggleMessage.ordinal()] = 1;
                int i = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 4 / 4;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MFAFailStatus.WakelockPlusApiCompanion.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
