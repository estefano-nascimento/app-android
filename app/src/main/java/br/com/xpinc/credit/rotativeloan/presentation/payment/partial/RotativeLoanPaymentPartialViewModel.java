package br.com.xpinc.credit.rotativeloan.presentation.payment.partial;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xp.productoperations.suitability.presentation.SuitabilityChangePresenter;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.di.payment.partial.RotativeLoanPaymentPartialQualifier;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentPartialModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanPaymentPartialRepository;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.payment.partial.analytics.RotativeLoanPaymentPartialAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006*\u00020\u001e0\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0!8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020%0!8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\""}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;", "p1", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "ColorUtilsCompanion", "()V", "FlutterError", "(Ljava/lang/String;)V", "", "(DLjava/lang/String;)V", "ToggleMessageCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanPaymentPartialRepository;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/analytics/RotativeLoanPaymentPartialAnalytics;", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewState;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/partial/RotativeLoanPaymentPartialViewAction;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentPartialViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<RotativeLoanPaymentPartialViewState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanPaymentPartialViewAction> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RotativeLoanPaymentPartialAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RotativeLoanPaymentPartialRepository ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = (~(i2 | i3)) | i8;
        int i10 = (~(i3 | (~i6))) | (~((~i2) | i7)) | i8;
        int i11 = i7 | i2 | i6;
        int i12 = i2 + i6 + i + (1050315579 * i4) + (2086215248 * i5);
        int i13 = i12 * i12;
        int i14 = (i2 * (-1156115713)) + 1671168000 + ((-1156115713) * i6) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i) + ((-1303117824) * i4) + (314572800 * i5) + (431423488 * i13);
        int i15 = ((i2 * (-961373039)) - 1316831794) + (i6 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i * (-961372049)) + (i4 * 755842709) + (i5 * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public RotativeLoanPaymentPartialViewModel(@RotativeLoanPaymentPartialQualifier String str, RotativeLoanPaymentPartialRepository rotativeLoanPaymentPartialRepository, RotativeLoanPaymentPartialAnalytics rotativeLoanPaymentPartialAnalytics, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = rotativeLoanPaymentPartialRepository;
        this.ColorUtilsCompanion = rotativeLoanPaymentPartialAnalytics;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.WakelockPlusApiCompanion = new MutableLiveData<>(new RotativeLoanPaymentPartialViewState(false, false, false, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, 4095, null));
        this.ToggleMessage = new SingleLiveEvent<>();
        ColorUtilsCompanion();
    }

    public final LiveData<RotativeLoanPaymentPartialViewState> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        MutableLiveData<RotativeLoanPaymentPartialViewState> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 113;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel = (RotativeLoanPaymentPartialViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 89;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanPaymentPartialViewAction> singleLiveEvent = rotativeLoanPaymentPartialViewModel.ToggleMessage;
        int i5 = i2 + 17;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return singleLiveEvent;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel) {
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateWakelockPlusApiCompanionExternalSyntheticLambda0;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialViewModel, "");
        MutableLiveData<RotativeLoanPaymentPartialViewState> mutableLiveData = rotativeLoanPaymentPartialViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentPartialViewState value = mutableLiveData.getValue();
        if (value != null) {
            int i4 = WakelockPlusApi + 15;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            rotativeLoanPaymentPartialViewStateWakelockPlusApiCompanionExternalSyntheticLambda0 = value.WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else {
            rotativeLoanPaymentPartialViewStateWakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentPartialViewStateWakelockPlusApiCompanionExternalSyntheticLambda0);
        return Unit.INSTANCE;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessage + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel, RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel) {
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewState;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialViewModel, "");
        MutableLiveData<RotativeLoanPaymentPartialViewState> mutableLiveData = rotativeLoanPaymentPartialViewModel.WakelockPlusApiCompanion;
        if (mutableLiveData.getValue() != null) {
            Intrinsics.checkNotNull(rotativeLoanPaymentPartialModel);
            int iColorUtilsCompanion = SuitabilityChangePresenter.ColorUtilsCompanion();
            rotativeLoanPaymentPartialViewState = (RotativeLoanPaymentPartialViewState) RotativeLoanPaymentPartialViewState.IsEnabledMessageCompanion(SuitabilityChangePresenter.ColorUtilsCompanion(), 149120965, -149120964, SuitabilityChangePresenter.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{rotativeLoanPaymentPartialModel}, SuitabilityChangePresenter.ColorUtilsCompanion());
        } else {
            rotativeLoanPaymentPartialViewState = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentPartialViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit ColorUtils(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel, Throwable th) {
        RotativeLoanPaymentPartialViewState rotativeLoanPaymentPartialViewStateIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialViewModel, "");
        MutableLiveData<RotativeLoanPaymentPartialViewState> mutableLiveData = rotativeLoanPaymentPartialViewModel.WakelockPlusApiCompanion;
        RotativeLoanPaymentPartialViewState value = mutableLiveData.getValue();
        if (value != null) {
            Intrinsics.checkNotNull(th);
            rotativeLoanPaymentPartialViewStateIsEnabledMessage = value.IsEnabledMessage(ThrowableExtKt.ColorUtils(th));
            int i4 = WakelockPlusApi + 37;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            rotativeLoanPaymentPartialViewStateIsEnabledMessage = null;
        }
        mutableLiveData.setValue(rotativeLoanPaymentPartialViewStateIsEnabledMessage);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<RotativeLoanPaymentPartialModel> singleObserveOn = this.ColorUtils.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).subscribeOn(this.IsEnabledMessage).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return RotativeLoanPaymentPartialViewModel.ColorUtils(rotativeLoanPaymentPartialViewModel);
                }
                RotativeLoanPaymentPartialViewModel.ColorUtils(rotativeLoanPaymentPartialViewModel);
                throw null;
            }
        };
        Single<RotativeLoanPaymentPartialModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanPaymentPartialViewModel.ColorUtils(function1, obj);
                    int i4 = 12 / 0;
                } else {
                    RotativeLoanPaymentPartialViewModel.ColorUtils(function1, obj);
                }
                int i5 = FlutterError + 11;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanPaymentPartialViewModel.FlutterError(this.ColorUtilsCompanion, (RotativeLoanPaymentPartialModel) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = RotativeLoanPaymentPartialViewModel.FlutterError(this.ColorUtilsCompanion, (RotativeLoanPaymentPartialModel) obj);
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super RotativeLoanPaymentPartialModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentPartialViewModel.ColorUtilsCompanion(new Object[]{function12, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2093173691, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 2093173691);
                } else {
                    RotativeLoanPaymentPartialViewModel.ColorUtilsCompanion(new Object[]{function12, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2093173691, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 2093173691);
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = RotativeLoanPaymentPartialViewModel.ColorUtilsCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = FlutterError + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.partial.RotativeLoanPaymentPartialViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanPaymentPartialViewModel.IsEnabledMessageCompanion(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.FlutterError(p0);
        int i4 = ToggleMessage + 5;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtilsCompanion(double p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(p1);
        this.ToggleMessage.setValue(new RotativeLoanPaymentPartialViewAction.NavigateDeeplink(this.IsEnabledMessageCompanion, String.valueOf(p0)));
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            return null;
        }
        int i4 = 73 / 0;
        return null;
    }

    public final LiveData<RotativeLoanPaymentPartialViewAction> IsEnabledMessageCompanion() {
        return (LiveData) ColorUtilsCompanion(new Object[]{this}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1236329588, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1236329589);
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        ColorUtilsCompanion(new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -904773635, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 904773637);
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -904773635, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 904773637);
        } else {
            ColorUtilsCompanion(new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -904773635, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 904773637);
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel, RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanPaymentPartialViewModel, rotativeLoanPaymentPartialModel);
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        int i5 = ToggleMessage + 69;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rotativeLoanPaymentPartialViewModel, th);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        int i5 = WakelockPlusApi + 97;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanPaymentPartialViewModel rotativeLoanPaymentPartialViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanPaymentPartialViewModel);
        if (i3 != 0) {
            int i4 = 2 / 0;
        }
        int i5 = WakelockPlusApi + 47;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
