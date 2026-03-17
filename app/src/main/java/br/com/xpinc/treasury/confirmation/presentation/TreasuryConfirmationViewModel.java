package br.com.xpinc.treasury.confirmation.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerResult;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import br.com.xpinc.mobile.soma.toggle.BuildConfig;
import br.com.xpinc.treasury.confirmation.domain.ITreasuryConfirmationInteractor;
import br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper;
import br.com.xpinc.treasury.main.domain.TreasuryErrorMapper;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "p3", "Lbr/com/xpinc/treasury/confirmation/domain/TreasuryOrderErrorMapper;", "p4", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "p5", "<init>", "(Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;Lbr/com/xpinc/treasury/confirmation/domain/TreasuryOrderErrorMapper;Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;)V", "", "", "", "FlutterError", "(Ljava/lang/String;DLjava/lang/String;)V", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;", "ColorUtilsCompanion", "ColorUtils", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/treasury/main/domain/TreasuryErrorMapper;", "ToggleMessage", "Lbr/com/xpinc/treasury/confirmation/domain/TreasuryOrderErrorMapper;", "IsEnabledMessageCompanion", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryConfirmationViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TreasuryErrorMapper IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITreasuryConfirmationInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ApprovalsAnswerObserver WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TreasuryOrderErrorMapper IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~i6) | i7;
        int i9 = ~i8;
        int i10 = (~(i7 | i3)) | i9;
        int i11 = (~(i7 | (~i3) | i6)) | (~(i8 | i3)) | (~(i2 | i3 | i6));
        int i12 = (~(i6 | i2)) | i3 | i9;
        int i13 = i2 + i3 + i + (5090439 * i5) + ((-1076018391) * i4);
        int i14 = i13 * i13;
        int i15 = ((1425068070 * i2) - 1475346432) + (1088368604 * i3) + (i10 * (-168349733)) + ((-168349733) * i11) + (168349733 * i12) + (1256718336 * i) + (1616379904 * i5) + ((-1222115328) * i4) + (1028194304 * i14);
        int i16 = (i2 * (-1092730454)) + 799718796 + (i3 * (-1092731068)) + (i10 * (-307)) + (i11 * (-307)) + (i12 * StatusLine.HTTP_TEMP_REDIRECT) + (i * (-1092730761)) + (i5 * 1582232257) + (i4 * 741505039) + (i14 * (-1125187584));
        int i17 = i15 + (i16 * i16 * (-410583040));
        if (i17 != 1) {
            return i17 != 2 ? i17 != 3 ? i17 != 4 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i18 = 2 % 2;
        int i19 = Messages_gKt + 111;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i21 = Messages_gKt + 11;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    @Inject
    public TreasuryConfirmationViewModel(ITreasuryConfirmationInteractor iTreasuryConfirmationInteractor, Scheduler scheduler, Scheduler scheduler2, TreasuryErrorMapper treasuryErrorMapper, TreasuryOrderErrorMapper treasuryOrderErrorMapper, ApprovalsAnswerObserver approvalsAnswerObserver) {
        Intrinsics.checkNotNullParameter(iTreasuryConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(treasuryErrorMapper, "");
        Intrinsics.checkNotNullParameter(treasuryOrderErrorMapper, "");
        Intrinsics.checkNotNullParameter(approvalsAnswerObserver, "");
        this.ColorUtilsCompanion = iTreasuryConfirmationInteractor;
        this.ColorUtils = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessage = treasuryErrorMapper;
        this.IsEnabledMessageCompanion = treasuryOrderErrorMapper;
        this.WakelockPlusApi = approvalsAnswerObserver;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final TreasuryConfirmationViewModel treasuryConfirmationViewModel = (TreasuryConfirmationViewModel) objArr[0];
        String str = (String) objArr[1];
        double dDoubleValue = ((Number) objArr[2]).doubleValue();
        String str2 = (String) objArr[3];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        CompositeDisposable compositeDisposable = treasuryConfirmationViewModel.getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = treasuryConfirmationViewModel.ColorUtilsCompanion.IsEnabledMessage(str, dDoubleValue, str2).subscribeOn(treasuryConfirmationViewModel.ColorUtils).observeOn(treasuryConfirmationViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TreasuryConfirmationViewModel.IsEnabledMessage(this.IsEnabledMessage);
                int i5 = ColorUtils + 93;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationViewModel.IsEnabledMessageCompanion(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = TreasuryConfirmationViewModel.ColorUtils(this.FlutterError, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtils;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) TreasuryConfirmationViewModel.ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 2003966241, new Object[]{function12, obj}, -2003966238, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                int i5 = ColorUtils + 115;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSource;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        treasuryConfirmationViewModel.plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = TreasuryConfirmationViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationViewModel treasuryConfirmationViewModel2 = this.ColorUtilsCompanion;
                AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) obj;
                if (i4 == 0) {
                    return TreasuryConfirmationViewModel.ColorUtilsCompanion(treasuryConfirmationViewModel2, acquisitionScreenVO);
                }
                TreasuryConfirmationViewModel.ColorUtilsCompanion(treasuryConfirmationViewModel2, acquisitionScreenVO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = Messages_gKt + 43;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        treasuryConfirmationViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 81;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final SingleSource FlutterError(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            treasuryConfirmationViewModel.IsEnabledMessage.IsEnabledMessageCompanion(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessageCompanion = treasuryConfirmationViewModel.IsEnabledMessage.IsEnabledMessageCompanion(th);
        int i3 = ToggleMessageCompanion + 15;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessageCompanion;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    private static final Unit ColorUtils(TreasuryConfirmationViewModel treasuryConfirmationViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = treasuryConfirmationViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        treasuryConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        treasuryConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TreasuryConfirmationViewModel treasuryConfirmationViewModel = (TreasuryConfirmationViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
            treasuryConfirmationViewModel.IsEnabledMessage(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasuryConfirmationViewModel.IsEnabledMessage(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public final void IsEnabledMessage(final AcquisitionOrderRequest p0, Boolean p1, Boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        ITreasuryConfirmationInteractor iTreasuryConfirmationInteractor = this.ColorUtilsCompanion;
        Single<AcquisitionOrderResultVO> singleObserveOn = iTreasuryConfirmationInteractor.ColorUtilsCompanion(p0, iTreasuryConfirmationInteractor.IsEnabledMessageCompanion(p1, p2)).subscribeOn(this.ColorUtils).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = TreasuryConfirmationViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                if (i4 != 0) {
                    int i5 = 62 / 0;
                }
                return singleSourceColorUtilsCompanion;
            }
        };
        Single<AcquisitionOrderResultVO> singleOnErrorResumeNext = singleObserveOn.onErrorResumeNext(new Function() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = TreasuryConfirmationViewModel.ColorUtils(function1, obj);
                int i5 = ColorUtils + 95;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = TreasuryConfirmationViewModel.FlutterError(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 87;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 56 / 0;
                }
                return unitFlutterError;
            }
        };
        Single<AcquisitionOrderResultVO> singleDoOnSubscribe = singleOnErrorResumeNext.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationViewModel.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TreasuryConfirmationViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = TreasuryConfirmationViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = IsEnabledMessageCompanion + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }, new Function1() { // from class: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TreasuryConfirmationViewModel treasuryConfirmationViewModel = this.IsEnabledMessage;
                if (i4 != 0) {
                    return TreasuryConfirmationViewModel.FlutterError(treasuryConfirmationViewModel, p0, (AcquisitionOrderResultVO) obj);
                }
                TreasuryConfirmationViewModel.FlutterError(treasuryConfirmationViewModel, p0, (AcquisitionOrderResultVO) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = Messages_gKt + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SingleSource singleSource;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 8 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = Messages_gKt + 89;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource WakelockPlusApi(br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel.Messages_gKt
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            boolean r1 = r4 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException
            if (r1 == 0) goto L49
            int r1 = br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel.ToggleMessageCompanion
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L33
            r0 = r4
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r0 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r0
            int r0 = r0.ColorUtils
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.UNAUTHORIZED
            int r1 = r1.getCode()
            r2 = 0
            int r2 = r2 / r2
            if (r0 != r1) goto L49
            goto L40
        L33:
            r0 = r4
            com.jakewharton.retrofit2.adapter.rxjava2.HttpException r0 = (com.jakewharton.retrofit2.adapter.rxjava2.HttpException) r0
            int r0 = r0.ColorUtils
            br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode r1 = br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode.UNAUTHORIZED
            int r1 = r1.getCode()
            if (r0 != r1) goto L49
        L40:
            androidx.lifecycle.MutableLiveData r0 = r3.FlutterError()
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$NotAuthorized r1 = br.com.xpinc.acquisition.commons.layout.AcquisitionState.NotAuthorized.INSTANCE
            r0.setValue(r1)
        L49:
            br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver r0 = r3.WakelockPlusApi
            br.com.xp.notificationcenter.observer.ApprovalsAnswerResult$Error r1 = new br.com.xp.notificationcenter.observer.ApprovalsAnswerResult$Error
            r1.<init>(r4)
            br.com.xp.notificationcenter.observer.ApprovalsAnswerResult r1 = (br.com.xp.notificationcenter.observer.ApprovalsAnswerResult) r1
            r0.FlutterError(r1)
            br.com.xpinc.treasury.confirmation.domain.TreasuryOrderErrorMapper r3 = r3.IsEnabledMessageCompanion
            io.reactivex.Single r3 = r3.ColorUtils(r4)
            io.reactivex.SingleSource r3 = (io.reactivex.SingleSource) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel.WakelockPlusApi(br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel, java.lang.Throwable):io.reactivex.SingleSource");
    }

    private static final Unit ColorUtilsCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        treasuryConfirmationViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(TreasuryConfirmationViewModel treasuryConfirmationViewModel, AcquisitionOrderRequest acquisitionOrderRequest, AcquisitionOrderResultVO acquisitionOrderResultVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(acquisitionOrderRequest, "");
        treasuryConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Purchase(acquisitionOrderResultVO.getAnalytics().getEcommerce()));
        treasuryConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(AcquisitionActionVO.copy$default(acquisitionOrderResultVO.getActions().getAndroid(), null, null, null, null, new AcquisitionRequestBodyVO(null, null, acquisitionOrderRequest.getBody().getQuantityOrdered(), null, null, acquisitionOrderRequest.getBody().getOrderDate(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435419, null), false, null, 111, null)));
        treasuryConfirmationViewModel.WakelockPlusApi.FlutterError(new ApprovalsAnswerResult.Success(acquisitionOrderRequest.getKeys()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit ToggleMessageCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(treasuryConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        treasuryConfirmationViewModel.WakelockPlusApi.FlutterError(new ApprovalsAnswerResult.Error(th));
        treasuryConfirmationViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        int i5 = ToggleMessageCompanion + 99;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceWakelockPlusApi;
    }

    public final void FlutterError(String p0, double p1, String p2) {
        ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), -1855683008, new Object[]{this, p0, Double.valueOf(p1), p2}, 1855683008, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 932399101, new Object[]{function1, obj}, -932399100, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), -1405032349, new Object[]{function1, obj}, 1405032353, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final Unit ToggleMessage(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) {
        return (Unit) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 339852147, new Object[]{treasuryConfirmationViewModel, th}, -339852145, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        SingleSource singleSource = (SingleSource) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), -1405032349, new Object[]{function1, obj}, 1405032353, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = ToggleMessageCompanion + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(treasuryConfirmationViewModel, th);
        int i4 = Messages_gKt + 89;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        return (SingleSource) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 2003966241, new Object[]{function1, obj}, -2003966238, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(treasuryConfirmationViewModel, acquisitionScreenVO);
        }
        ColorUtils(treasuryConfirmationViewModel, acquisitionScreenVO);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TreasuryConfirmationViewModel treasuryConfirmationViewModel, AcquisitionOrderRequest acquisitionOrderRequest, AcquisitionOrderResultVO acquisitionOrderResultVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(treasuryConfirmationViewModel, acquisitionOrderRequest, acquisitionOrderResultVO);
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 339852147, new Object[]{treasuryConfirmationViewModel, th}, -339852145, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = Messages_gKt + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TreasuryConfirmationViewModel treasuryConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(treasuryConfirmationViewModel);
        }
        IsEnabledMessageCompanion(treasuryConfirmationViewModel);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) throws Exception {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(treasuryConfirmationViewModel, th);
        int i4 = Messages_gKt + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = BuildConfig.ColorUtilsCompanion();
        ColorUtilsCompanion(BuildConfig.ColorUtilsCompanion(), 932399101, new Object[]{function1, obj}, -932399100, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), iColorUtilsCompanion);
        int i4 = ToggleMessageCompanion + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TreasuryConfirmationViewModel treasuryConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(treasuryConfirmationViewModel, th);
        int i4 = ToggleMessageCompanion + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TreasuryConfirmationViewModel treasuryConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(treasuryConfirmationViewModel);
        int i4 = Messages_gKt + 77;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
