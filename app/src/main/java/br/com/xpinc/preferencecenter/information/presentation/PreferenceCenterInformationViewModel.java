package br.com.xpinc.preferencecenter.information.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import br.com.xpinc.preferencecenter.information.domain.PreferenceCenterInformationInteractor;
import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationItemVO;
import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationVO;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u001dR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00198\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00198\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u000f\u0010\u001d"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/presentation/PreferenceCenterInformationViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;", "p0", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;)V", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/preferencecenter/information/domain/PreferenceCenterInformationInteractor;", "FlutterError", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "ColorUtils", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "", "Messages_gKt", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "ToggleMessage", "", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterInformationViewModel extends BaseViewModel {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PreferenceCenterInformationInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PreferenceCenterAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableLiveData<List<PreferenceCenterInformationItemVO>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<String> IsEnabledMessageCompanion;
    private final MutableLiveData<Integer> ToggleMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i);
        int i9 = ~i3;
        int i10 = ~i;
        int i11 = i8 | (~(i9 | i10 | i6));
        int i12 = (~(i | i9 | i6)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i3 + i6 + i4 + (563899752 * i5) + (667302295 * i2);
        int i15 = i14 * i14;
        int i16 = ((i3 * 1426164010) - 416808960) + (1426164010 * i6) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i4) + ((-1270874112) * i5) + (1914175488 * i2) + ((-1995833344) * i15);
        int i17 = (i3 * (-901935710)) + 144807674 + (i6 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i4 * (-901935539)) + (i5 * 42244168) + (i2 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? FlutterError(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    public static final /* synthetic */ void ColorUtils(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel, PreferenceCenterInformationVO preferenceCenterInformationVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        preferenceCenterInformationViewModel.IsEnabledMessageCompanion(preferenceCenterInformationVO);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        preferenceCenterInformationViewModel.IsEnabledMessage(th);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Inject
    public PreferenceCenterInformationViewModel(PreferenceCenterInformationInteractor preferenceCenterInformationInteractor, PreferenceCenterAnalytics preferenceCenterAnalytics, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(preferenceCenterInformationInteractor, "");
        Intrinsics.checkNotNullParameter(preferenceCenterAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = preferenceCenterInformationInteractor;
        this.ColorUtils = preferenceCenterAnalytics;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessageCompanion = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this}, 1019184099, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), -1019184097);
    }

    private static final Unit ColorUtils(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterInformationViewModel, "");
        preferenceCenterInformationViewModel.ToggleMessage.setValue(Integer.valueOf(PreferenceCenterInformationState.IsEnabledMessage.IsEnabledMessageCompanion()));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterInformationViewModel, "");
            preferenceCenterInformationViewModel.ToggleMessage.setValue(Integer.valueOf(PreferenceCenterInformationState.IsEnabledMessageCompanion.IsEnabledMessageCompanion()));
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterInformationViewModel, "");
        preferenceCenterInformationViewModel.ToggleMessage.setValue(Integer.valueOf(PreferenceCenterInformationState.IsEnabledMessageCompanion.IsEnabledMessageCompanion()));
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final PreferenceCenterInformationViewModel preferenceCenterInformationViewModel = (PreferenceCenterInformationViewModel) objArr[0];
        int i = 2 % 2;
        Single<PreferenceCenterInformationVO> singleSubscribeOn = preferenceCenterInformationViewModel.IsEnabledMessage.FlutterError().observeOn(preferenceCenterInformationViewModel.ColorUtilsCompanion).subscribeOn(preferenceCenterInformationViewModel.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) PreferenceCenterInformationViewModel.IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this.ColorUtilsCompanion}, 2114270115, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), -2114270115);
                int i5 = IsEnabledMessage + 27;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        Single<PreferenceCenterInformationVO> singleDoOnSubscribe = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterInformationViewModel.IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{function1, obj}, -861472967, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), 861472968);
                int i5 = FlutterError + 119;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PreferenceCenterInformationViewModel.ColorUtilsCompanion(this.FlutterError);
                int i5 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<PreferenceCenterInformationVO> singleDoOnSuccess = singleDoOnSubscribe.doOnSuccess(new Consumer() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 91;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    PreferenceCenterInformationViewModel.ColorUtilsCompanion(function12, obj);
                    int i4 = 19 / 0;
                } else {
                    PreferenceCenterInformationViewModel.ColorUtilsCompanion(function12, obj);
                }
                int i5 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 0;
                }
            }
        });
        final PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3 preferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3 = new PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3(preferenceCenterInformationViewModel);
        Consumer<? super PreferenceCenterInformationVO> consumer = new Consumer() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PreferenceCenterInformationViewModel.FlutterError(preferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        };
        final PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4 preferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4 = new PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4(preferenceCenterInformationViewModel);
        Disposable disposableSubscribe = singleDoOnSuccess.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    PreferenceCenterInformationViewModel.IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{preferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4, obj}, -991694139, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), 991694142);
                    int i4 = 75 / 0;
                } else {
                    PreferenceCenterInformationViewModel.IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{preferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4, obj}, -991694139, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), 991694142);
                }
                int i5 = IsEnabledMessageCompanion + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, preferenceCenterInformationViewModel.getCompositeDisposable());
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(PreferenceCenterInformationVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.setValue(p0.getScreenTitle());
            this.WakelockPlusApiCompanion.setValue(p0.getItems());
            this.ColorUtils.ColorUtilsCompanion(p0.getAnalyticsScreenName());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.setValue(p0.getScreenTitle());
        this.WakelockPlusApiCompanion.setValue(p0.getItems());
        this.ColorUtils.ColorUtilsCompanion(p0.getAnalyticsScreenName());
        int i3 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessage.setValue(Integer.valueOf(PreferenceCenterInformationState.ColorUtilsCompanion.IsEnabledMessageCompanion()));
            this.ColorUtils.IsEnabledMessage();
            this.ColorUtils.FlutterError(p0);
            throw null;
        }
        this.ToggleMessage.setValue(Integer.valueOf(PreferenceCenterInformationState.ColorUtilsCompanion.IsEnabledMessageCompanion()));
        this.ColorUtils.IsEnabledMessage();
        this.ColorUtils.FlutterError(p0);
        int i3 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 55 / 0;
        }
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.FlutterError();
        IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this}, 1019184099, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), -1019184097);
        int i4 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PreferenceCenterInformationViewModel preferenceCenterInformationViewModel = (PreferenceCenterInformationViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(preferenceCenterInformationViewModel);
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return unitColorUtils;
    }

    public final MutableLiveData<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 61;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<List<PreferenceCenterInformationItemVO>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 5;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<List<PreferenceCenterInformationItemVO>> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i2 + 29;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 20 / 0;
        }
        return mutableLiveData;
    }

    private final void ColorUtilsCompanion() {
        IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{this}, 1019184099, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), -1019184097);
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(preferenceCenterInformationViewModel);
        int i4 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel) {
        return (Unit) IsEnabledMessage(SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), new Object[]{preferenceCenterInformationViewModel}, 2114270115, SafeObserver.ColorUtils(), SafeObserver.ColorUtils(), -2114270115);
    }
}
