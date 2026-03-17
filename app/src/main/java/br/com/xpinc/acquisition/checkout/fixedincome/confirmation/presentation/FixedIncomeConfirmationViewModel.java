package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.acquisition.base.domain.model.AcquisitionHttpCode;
import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import br.com.xpinc.acquisition.base.model.events.AcquisitionEvent;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.base.presentation.AcquisitionBaseViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeOrderErrorMapper;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.main.domain.FixedIncomeErrorMapper;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionOrderResultVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionScreenVO;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.jakewharton.retrofit2.adapter.rxjava2.HttpException;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0010\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010#"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;", "Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseViewModel;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionScreenVO;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "p3", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeOrderErrorMapper;", "p4", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeOrderErrorMapper;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "ToggleMessage", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/domain/FixedIncomeErrorMapper;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeOrderErrorMapper;", "Z", "Messages_gKt", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeConfirmationViewModel extends AcquisitionBaseViewModel<AcquisitionScreenVO> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FixedIncomeErrorMapper FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public AcquisitionOrderRequest WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IFixedIncomeBuyConfirmationInteractor ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final FixedIncomeOrderErrorMapper IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = i7 | i4;
        int i11 = (~i10) | i9;
        int i12 = ~i4;
        int i13 = (~(i | i10)) | (~(i8 | i12)) | (~(i12 | i2));
        int i14 = i2 + i4 + i5 + ((-1017789379) * i6) + (461141949 * i3);
        int i15 = i14 * i14;
        int i16 = ((-551480932) * i2) + 431816704 + ((-1613042074) * i4) + ((-1061561142) * i11) + (i13 * (-1616703077)) + ((-1616703077) * i9) + (1065222144 * i5) + ((-1727660032) * i6) + (1912995840 * i3) + ((-1005256704) * i15);
        int i17 = ((i2 * (-1063000396)) - 360994079) + (i4 * (-1063001374)) + (i11 * (-978)) + (i13 * 489) + (i9 * 489) + (i5 * (-1063000885)) + (i6 * (-90181537)) + (i3 * (-1548859681)) + (i15 * 816250880);
        int i18 = i16 + (i17 * i17 * 1493368832);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? i18 != 4 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public FixedIncomeConfirmationViewModel(IFixedIncomeBuyConfirmationInteractor iFixedIncomeBuyConfirmationInteractor, Scheduler scheduler, Scheduler scheduler2, FixedIncomeErrorMapper fixedIncomeErrorMapper, FixedIncomeOrderErrorMapper fixedIncomeOrderErrorMapper) {
        Intrinsics.checkNotNullParameter(iFixedIncomeBuyConfirmationInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(fixedIncomeErrorMapper, "");
        Intrinsics.checkNotNullParameter(fixedIncomeOrderErrorMapper, "");
        this.ColorUtilsCompanion = iFixedIncomeBuyConfirmationInteractor;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.FlutterError = fixedIncomeErrorMapper;
        this.IsEnabledMessageCompanion = fixedIncomeOrderErrorMapper;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AcquisitionScreenVO> singleObserveOn = this.ColorUtilsCompanion.ColorUtils(p0).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = this.ColorUtils;
                if (i4 == 0) {
                    return FixedIncomeConfirmationViewModel.FlutterError(fixedIncomeConfirmationViewModel);
                }
                FixedIncomeConfirmationViewModel.FlutterError(fixedIncomeConfirmationViewModel);
                throw null;
            }
        };
        Single<AcquisitionScreenVO> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeConfirmationViewModel.ColorUtils(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                FixedIncomeConfirmationViewModel.ColorUtils(function1, obj);
                int i4 = IsEnabledMessageCompanion + 27;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    FixedIncomeConfirmationViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                    throw null;
                }
                SingleSource singleSourceFlutterError = FixedIncomeConfirmationViewModel.FlutterError(this.ColorUtilsCompanion, (Throwable) obj);
                int i4 = IsEnabledMessage + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceFlutterError;
            }
        };
        Single<AcquisitionScreenVO> singleOnErrorResumeNext = singleDoOnSubscribe.onErrorResumeNext(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = FixedIncomeConfirmationViewModel.ColorUtilsCompanion(function12, obj);
                int i5 = IsEnabledMessage + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleOnErrorResumeNext, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FixedIncomeConfirmationViewModel.ColorUtils(this.ColorUtils, (Throwable) obj);
                int i5 = FlutterError + 49;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 23 / 0;
                }
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = this.IsEnabledMessage;
                AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) obj;
                if (i4 == 0) {
                    return FixedIncomeConfirmationViewModel.FlutterError(fixedIncomeConfirmationViewModel, acquisitionScreenVO);
                }
                FixedIncomeConfirmationViewModel.FlutterError(fixedIncomeConfirmationViewModel, acquisitionScreenVO);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        fixedIncomeConfirmationViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessage(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        Single<AcquisitionScreenVO> singleIsEnabledMessage = fixedIncomeConfirmationViewModel.FlutterError.IsEnabledMessage(th);
        int i4 = Messages_gKt + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = (FixedIncomeConfirmationViewModel) objArr[0];
        AcquisitionScreenVO acquisitionScreenVO = (AcquisitionScreenVO) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        MutableLiveData<AcquisitionState<AcquisitionScreenVO, AcquisitionErrorVO>> mutableLiveDataFlutterError = fixedIncomeConfirmationViewModel.FlutterError();
        Intrinsics.checkNotNull(acquisitionScreenVO);
        mutableLiveDataFlutterError.setValue(new AcquisitionState.Success(acquisitionScreenVO));
        fixedIncomeConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.ScreenView(acquisitionScreenVO.getAnalytics().getScreenView()));
        fixedIncomeConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Ecommerce(acquisitionScreenVO.getAnalytics().getEcommerce()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = (FixedIncomeConfirmationViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        fixedIncomeConfirmationViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 81;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(AcquisitionActionVO p0) {
        AcquisitionComponentActionType type;
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = Messages_gKt + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            type = p0.getType();
        } else {
            type = null;
        }
        if (type != AcquisitionComponentActionType.TRY_AGAIN || !this.Messages_gKt) {
            ColorUtilsCompanion(p0);
            return;
        }
        int i4 = ToggleMessageCompanion + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        AcquisitionOrderRequest acquisitionOrderRequest = this.WakelockPlusApi;
        if (acquisitionOrderRequest != null) {
            IsEnabledMessage().setValue(new AcquisitionEvent.TryAgainOrder(acquisitionOrderRequest));
        }
    }

    public final void FlutterError(AcquisitionOrderRequest p0, Boolean p1, Boolean p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApi = p0;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        IFixedIncomeBuyConfirmationInteractor iFixedIncomeBuyConfirmationInteractor = this.ColorUtilsCompanion;
        Single<AcquisitionOrderResultVO> singleObserveOn = iFixedIncomeBuyConfirmationInteractor.ColorUtils(p0, iFixedIncomeBuyConfirmationInteractor.IsEnabledMessageCompanion(p1, p2)).subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = FixedIncomeConfirmationViewModel.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single<AcquisitionOrderResultVO> singleOnErrorResumeNext = singleObserveOn.onErrorResumeNext(new Function() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) FixedIncomeConfirmationViewModel.IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1209043343, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1209043341, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
                int i5 = IsEnabledMessage + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        });
        final FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10 fixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10 = new FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10(this);
        Single<AcquisitionOrderResultVO> singleDoOnSubscribe = singleOnErrorResumeNext.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeConfirmationViewModel.IsEnabledMessage(fixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                FixedIncomeConfirmationViewModel.IsEnabledMessage(fixedIncomeConfirmationViewModel$$ExternalSyntheticLambda10, obj);
                int i4 = FlutterError + 37;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 81 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSubscribe, "");
        plus(compositeDisposable, SubscribersKt.subscribeBy(singleDoOnSubscribe, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FixedIncomeConfirmationViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = FixedIncomeConfirmationViewModel.IsEnabledMessageCompanion(this.ColorUtils, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }, new Function1() { // from class: br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    FixedIncomeConfirmationViewModel.IsEnabledMessage(this.FlutterError, (AcquisitionOrderResultVO) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = FixedIncomeConfirmationViewModel.IsEnabledMessage(this.FlutterError, (AcquisitionOrderResultVO) obj);
                int i4 = ColorUtilsCompanion + 91;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    private static final SingleSource Messages_gKt(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof HttpException) {
            int i2 = ToggleMessageCompanion + 121;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = ((HttpException) th).ColorUtils;
                AcquisitionHttpCode.UNAUTHORIZED.getCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (((HttpException) th).ColorUtils == AcquisitionHttpCode.UNAUTHORIZED.getCode()) {
                fixedIncomeConfirmationViewModel.FlutterError().setValue(AcquisitionState.NotAuthorized.INSTANCE);
            }
        }
        Single<AcquisitionOrderResultVO> singleIsEnabledMessageCompanion = fixedIncomeConfirmationViewModel.IsEnabledMessageCompanion.IsEnabledMessageCompanion(th);
        int i4 = Messages_gKt + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return singleIsEnabledMessageCompanion;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel = (FixedIncomeConfirmationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        fixedIncomeConfirmationViewModel.FlutterError().setValue(AcquisitionState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 13;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, AcquisitionOrderResultVO acquisitionOrderResultVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
        fixedIncomeConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.Analytics.Purchase(acquisitionOrderResultVO.getAnalytics().getEcommerce()));
        fixedIncomeConfirmationViewModel.IsEnabledMessage().setValue(new AcquisitionEvent.ActionEvent(acquisitionOrderResultVO.getActions().getAndroid()));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ToggleMessage(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
        } else {
            Intrinsics.checkNotNullParameter(fixedIncomeConfirmationViewModel, "");
            Intrinsics.checkNotNullParameter(th, "");
        }
        fixedIncomeConfirmationViewModel.Messages_gKt = true;
        fixedIncomeConfirmationViewModel.IsEnabledMessage(th);
        Unit unit = Unit.INSTANCE;
        int i3 = Messages_gKt + 71;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return singleSourceWakelockPlusApiCompanion;
    }

    private static final Unit ColorUtils(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel) {
        return (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 180986846, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -180986843, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final Unit ColorUtilsCompanion(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        return (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1265756522, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1265756521, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel, acquisitionScreenVO}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final Unit WakelockPlusApi(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 416436448, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -416436444, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel, th}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2145805153, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 2145805153, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(fixedIncomeConfirmationViewModel, th);
        int i4 = ToggleMessageCompanion + 95;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ SingleSource FlutterError(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(fixedIncomeConfirmationViewModel, th);
        }
        IsEnabledMessage(fixedIncomeConfirmationViewModel, th);
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 416436448, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -416436444, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel, th}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = Messages_gKt + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 180986846, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -180986843, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
            int i3 = 82 / 0;
        } else {
            unit = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 180986846, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -180986843, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        }
        int i4 = ToggleMessageCompanion + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, AcquisitionOrderResultVO acquisitionOrderResultVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(fixedIncomeConfirmationViewModel, acquisitionOrderResultVO);
        int i4 = Messages_gKt + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ToggleMessageCompanion + 43;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -2145805153, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 2145805153, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = Messages_gKt + 125;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, AcquisitionScreenVO acquisitionScreenVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1265756522, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1265756521, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{fixedIncomeConfirmationViewModel, acquisitionScreenVO}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
        int i4 = ToggleMessageCompanion + 83;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ToggleMessageCompanion + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(fixedIncomeConfirmationViewModel);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        int i5 = Messages_gKt + 43;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(FixedIncomeConfirmationViewModel fixedIncomeConfirmationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(fixedIncomeConfirmationViewModel, th);
        int i4 = ToggleMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 1209043343, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1209043341, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{function1, obj}, CrashlyticsController.AnonymousClass5.IsEnabledMessage());
    }
}
