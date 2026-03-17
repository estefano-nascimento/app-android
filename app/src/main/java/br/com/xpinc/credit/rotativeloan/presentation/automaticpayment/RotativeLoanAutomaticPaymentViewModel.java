package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import androidx.view.LiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanAutomaticPaymentRepository;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentEnablementState;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.analytics.RotativeLoanAutomaticPaymentAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d8G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001d8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001eR\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010#"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "p0", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "FlutterError", "()V", "", "(Z)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "WakelockPlusApi", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanAutomaticPaymentRepository;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/analytics/RotativeLoanAutomaticPaymentAnalytics;", "ColorUtilsCompanion", "ColorUtils", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "Messages_gKt", "ToggleMessageCompanion", "Ljava/lang/String;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanAutomaticPaymentEnablementState> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanAutomaticPaymentAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanAutomaticPaymentViewState> FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RotativeLoanAutomaticPaymentRepository IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~i4;
        int i10 = (~(i7 | i8 | i9)) | (~(i | i3));
        int i11 = ~(i4 | i3);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i3);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i + i3 + i2 + (1349231875 * i6) + (1735201104 * i5);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i) + 1558183936 + (237349861 * i3) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i2) + ((-1337982976) * i6) + (469762048 * i5) + (1272971264 * i16);
        int i18 = ((i * 236314795) - 374860141) + (i3 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i2 * 236313959) + (i6 * (-66979019)) + (i5 * (-1872492752)) + (i16 * (-417333248));
        int i19 = i17 + (i18 * i18 * 639631360);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RotativeLoanAutomaticPaymentViewModel(RotativeLoanAutomaticPaymentRepository rotativeLoanAutomaticPaymentRepository, RotativeLoanAutomaticPaymentAnalytics rotativeLoanAutomaticPaymentAnalytics, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = rotativeLoanAutomaticPaymentRepository;
        this.ColorUtilsCompanion = rotativeLoanAutomaticPaymentAnalytics;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtils = scheduler2;
        this.FlutterError = new SingleLiveEvent<>();
        this.Messages_gKt = new SingleLiveEvent<>();
        this.ToggleMessage = "";
        FlutterError();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = (RotativeLoanAutomaticPaymentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanAutomaticPaymentViewModel.FlutterError;
        }
        int i3 = 98 / 0;
        return rotativeLoanAutomaticPaymentViewModel.FlutterError;
    }

    public final LiveData<RotativeLoanAutomaticPaymentEnablementState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 39;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            SingleLiveEvent<RotativeLoanAutomaticPaymentEnablementState> singleLiveEvent = this.Messages_gKt;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<RotativeLoanAutomaticPaymentEnablementState> singleLiveEvent2 = this.Messages_gKt;
        int i4 = i2 + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent2;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
            rotativeLoanAutomaticPaymentViewModel.FlutterError.setValue(RotativeLoanAutomaticPaymentViewState.Loading.INSTANCE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        rotativeLoanAutomaticPaymentViewModel.FlutterError.setValue(RotativeLoanAutomaticPaymentViewState.Loading.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 9;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
    }

    private static final Unit IsEnabledMessage(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        SingleLiveEvent<RotativeLoanAutomaticPaymentViewState> singleLiveEvent = rotativeLoanAutomaticPaymentViewModel.FlutterError;
        Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentModel);
        singleLiveEvent.setValue(new RotativeLoanAutomaticPaymentViewState.Success(rotativeLoanAutomaticPaymentModel));
        rotativeLoanAutomaticPaymentViewModel.ToggleMessage = rotativeLoanAutomaticPaymentModel.getTitle();
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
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

    private static final Unit IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        SingleLiveEvent<RotativeLoanAutomaticPaymentViewState> singleLiveEvent = rotativeLoanAutomaticPaymentViewModel.FlutterError;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanAutomaticPaymentViewState.Error(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        Single<RotativeLoanAutomaticPaymentModel> singleObserveOn = this.IsEnabledMessage.ColorUtils().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) RotativeLoanAutomaticPaymentViewModel.FlutterError(-226584266, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage}, 226584270, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i4 = IsEnabledMessageCompanion + 3;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 48 / 0;
                }
                return unit;
            }
        };
        Single<RotativeLoanAutomaticPaymentModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel.FlutterError(-1099633831, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1099633831, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = this.IsEnabledMessage;
                RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = (RotativeLoanAutomaticPaymentModel) obj;
                if (i4 != 0) {
                    return RotativeLoanAutomaticPaymentViewModel.ColorUtils(rotativeLoanAutomaticPaymentViewModel, rotativeLoanAutomaticPaymentModel);
                }
                RotativeLoanAutomaticPaymentViewModel.ColorUtils(rotativeLoanAutomaticPaymentViewModel, rotativeLoanAutomaticPaymentModel);
                throw null;
            }
        };
        Consumer<? super RotativeLoanAutomaticPaymentModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel.IsEnabledMessage(function12, obj);
                int i5 = ColorUtils + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = this.IsEnabledMessageCompanion;
                Throwable th = (Throwable) obj;
                if (i4 != 0) {
                    return RotativeLoanAutomaticPaymentViewModel.ColorUtils(rotativeLoanAutomaticPaymentViewModel, th);
                }
                Unit unitColorUtils = RotativeLoanAutomaticPaymentViewModel.ColorUtils(rotativeLoanAutomaticPaymentViewModel, th);
                int i5 = 17 / 0;
                return unitColorUtils;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 77;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel.WakelockPlusApiCompanion(function13, obj);
                int i5 = ColorUtilsCompanion + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        rotativeLoanAutomaticPaymentViewModel.Messages_gKt.setValue(RotativeLoanAutomaticPaymentEnablementState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return unit;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        SingleLiveEvent<RotativeLoanAutomaticPaymentEnablementState> singleLiveEvent = rotativeLoanAutomaticPaymentViewModel.Messages_gKt;
        Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentEnablementModel);
        singleLiveEvent.setValue(new RotativeLoanAutomaticPaymentEnablementState.Success(rotativeLoanAutomaticPaymentEnablementModel, rotativeLoanAutomaticPaymentViewModel.ToggleMessage));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 21 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentViewModel, "");
        rotativeLoanAutomaticPaymentViewModel.Messages_gKt.setValue(RotativeLoanAutomaticPaymentEnablementState.Error.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        Single<RotativeLoanAutomaticPaymentEnablementModel> singleObserveOn = this.IsEnabledMessage.IsEnabledMessage(!p0).subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanAutomaticPaymentViewModel.ColorUtils(this.IsEnabledMessage);
                int i5 = ColorUtilsCompanion + 17;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 47 / 0;
                }
                return unitColorUtils;
            }
        };
        Single<RotativeLoanAutomaticPaymentEnablementModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanAutomaticPaymentViewModel.FlutterError(function1, obj);
                    int i4 = 4 / 0;
                } else {
                    RotativeLoanAutomaticPaymentViewModel.FlutterError(function1, obj);
                }
                int i5 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 81 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanAutomaticPaymentViewModel.FlutterError(-556982344, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (RotativeLoanAutomaticPaymentEnablementModel) obj}, 556982346, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 5;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Consumer<? super RotativeLoanAutomaticPaymentEnablementModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel.ColorUtilsCompanion(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    unitIsEnabledMessageCompanion = RotativeLoanAutomaticPaymentViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                    int i4 = 43 / 0;
                } else {
                    unitIsEnabledMessageCompanion = RotativeLoanAutomaticPaymentViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                }
                int i5 = FlutterError + 43;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 53 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanAutomaticPaymentViewModel.ColorUtils(function13, obj);
                int i5 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessage(p0);
        int i4 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = (RotativeLoanAutomaticPaymentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanAutomaticPaymentViewModel);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = (RotativeLoanAutomaticPaymentViewModel) objArr[0];
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel = (RotativeLoanAutomaticPaymentEnablementModel) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentViewModel, rotativeLoanAutomaticPaymentEnablementModel);
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final LiveData<RotativeLoanAutomaticPaymentViewState> IsEnabledMessageCompanion() {
        return (LiveData) FlutterError(-1895144472, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1895144473, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        FlutterError(665713116, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{function1, obj}, -665713113, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentViewModel, th);
        int i4 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel) {
        return (Unit) FlutterError(-556982344, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{rotativeLoanAutomaticPaymentViewModel, rotativeLoanAutomaticPaymentEnablementModel}, 556982346, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = WakelockPlusApiCompanion + 19;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(665713116, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{function1, obj}, -665713113, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        } else {
            int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
            FlutterError(665713116, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{function1, obj}, -665713113, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
            int i3 = 27 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        FlutterError(-1099633831, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{function1, obj}, 1099633831, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanion + 27;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        int i4 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(rotativeLoanAutomaticPaymentViewModel);
        int i4 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel, RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanAutomaticPaymentViewModel, rotativeLoanAutomaticPaymentModel);
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(rotativeLoanAutomaticPaymentViewModel);
        }
        IsEnabledMessage(rotativeLoanAutomaticPaymentViewModel);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel) {
        return (Unit) FlutterError(-226584266, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{rotativeLoanAutomaticPaymentViewModel}, 226584270, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }
}
