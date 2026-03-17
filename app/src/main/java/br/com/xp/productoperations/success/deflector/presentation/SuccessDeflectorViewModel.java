package br.com.xp.productoperations.success.deflector.presentation;

import androidx.view.MutableLiveData;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.success.deflector.data.model.AssetRecommendationSection;
import br.com.xp.productoperations.success.deflector.domain.SuccessDeflectorInteractor;
import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.xpinc.soma.view.StateComponent;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\u001c\u0010\"R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020$0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\u000f\u0010\"R \u0010 \u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b\u001a\u0010\""}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;", "p0", "Lio/reactivex/Scheduler;", "p1", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;", "p4", "<init>", "(Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;)V", "", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "ToggleMessageCompanion", "()V", "Messages_gKt", "", "FlutterError", "(ILjava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/success/deflector/domain/SuccessDeflectorInteractor;", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtils", "Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xp/productoperations/success/deflector/data/model/AssetRecommendationSection;", "WakelockPlusApi", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "ToggleMessage", "Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;", "Lcom/xpinc/soma/view/StateComponent$State;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessDeflectorViewModel extends BaseViewModel {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final SuccessDeflectorAnalytics ColorUtils;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;
    private final SuccessDeflectorInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<SuccessDeflectorVO> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<AssetRecommendationSection> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<StateComponent.State> WakelockPlusApi;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i4);
        int i9 = (~(i2 | i5)) | i8;
        int i10 = (~(i5 | (~i4))) | (~((~i2) | i7)) | i8;
        int i11 = i7 | i2 | i4;
        int i12 = i2 + i4 + i3 + (1050315579 * i) + (2086215248 * i6);
        int i13 = i12 * i12;
        int i14 = (i2 * (-1156115713)) + 1671168000 + ((-1156115713) * i4) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i3) + ((-1303117824) * i) + (314572800 * i6) + (431423488 * i13);
        int i15 = ((i2 * (-961373039)) - 1316831794) + (i4 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i3 * (-961372049)) + (i * 755842709) + (i6 * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public SuccessDeflectorViewModel(SuccessDeflectorInteractor successDeflectorInteractor, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter, SuccessDeflectorAnalytics successDeflectorAnalytics) {
        Intrinsics.checkNotNullParameter(successDeflectorInteractor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(successDeflectorAnalytics, "");
        this.IsEnabledMessageCompanion = successDeflectorInteractor;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessage = iReporter;
        this.ColorUtils = successDeflectorAnalytics;
        this.ToggleMessage = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        this.Messages_gKt = new MutableLiveData<>();
        this.WakelockPlusApi = new MutableLiveData<>();
        Messages_gKt();
        ToggleMessageCompanion();
        String strIsEnabledMessage = successDeflectorInteractor.IsEnabledMessage();
        FlutterError(XPValueSelectorView.FlutterError(), 1702882396, new Object[]{this, strIsEnabledMessage}, XPValueSelectorView.FlutterError(), -1702882396, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
        IsEnabledMessage(strIsEnabledMessage);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SuccessDeflectorViewModel successDeflectorViewModel = (SuccessDeflectorViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        successDeflectorViewModel.ColorUtils.IsEnabledMessageCompanion(str);
        int i4 = ToggleMessage + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessage(p0);
        int i4 = ToggleMessage + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt.setValue(this.IsEnabledMessageCompanion.FlutterError());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<AssetRecommendationSection> singleObserveOn = this.IsEnabledMessageCompanion.ColorUtils().subscribeOn(this.ColorUtilsCompanion).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SuccessDeflectorViewModel successDeflectorViewModel = this.IsEnabledMessage;
                Disposable disposable = (Disposable) obj;
                if (i4 == 0) {
                    return SuccessDeflectorViewModel.m333$r8$lambda$oSy9qe0hx2sm9e8LKMfw8rrMjc(successDeflectorViewModel, disposable);
                }
                SuccessDeflectorViewModel.m333$r8$lambda$oSy9qe0hx2sm9e8LKMfw8rrMjc(successDeflectorViewModel, disposable);
                throw null;
            }
        };
        Single<AssetRecommendationSection> singleDoFinally = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SuccessDeflectorViewModel.m331$r8$lambda$JuWk5VyfH5lU6ESASyJM9VS7c(function1, obj);
                int i5 = ColorUtils + 15;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 9 / 0;
                }
            }
        }).doFinally(new Action() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuccessDeflectorViewModel.$r8$lambda$sPQsf7RBtor1nRx9xZp6uoekCcI(this.IsEnabledMessageCompanion);
                int i5 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$l3CfWf81qMIF4z4Xxq_KuKiR_Cs = SuccessDeflectorViewModel.$r8$lambda$l3CfWf81qMIF4z4Xxq_KuKiR_Cs(this.IsEnabledMessageCompanion, (AssetRecommendationSection) obj);
                int i5 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$l3CfWf81qMIF4z4Xxq_KuKiR_Cs;
                }
                throw null;
            }
        };
        Consumer<? super AssetRecommendationSection> consumer = new Consumer() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuccessDeflectorViewModel.$r8$lambda$9cNYsAAfLsk7IKWjTSSQGdLzQ74(function12, obj);
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$GW6iWGxZ2jLw7hIKS75sKCeuQGo = SuccessDeflectorViewModel.$r8$lambda$GW6iWGxZ2jLw7hIKS75sKCeuQGo(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 65;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$GW6iWGxZ2jLw7hIKS75sKCeuQGo;
            }
        };
        Disposable disposableSubscribe = singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SuccessDeflectorViewModel.m332$r8$lambda$Xy5xKvBn_wUEIiDbcxY2IAMCO0(function13, obj);
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 72 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        plus(compositeDisposable, disposableSubscribe);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(SuccessDeflectorViewModel successDeflectorViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorViewModel, "");
        successDeflectorViewModel.WakelockPlusApi.setValue(StateComponent.State.WakelockPlusApi);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessage(SuccessDeflectorViewModel successDeflectorViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorViewModel, "");
        successDeflectorViewModel.WakelockPlusApi.setValue(StateComponent.State.ColorUtilsCompanion);
        int i4 = ToggleMessage + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 61 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(SuccessDeflectorViewModel successDeflectorViewModel, AssetRecommendationSection assetRecommendationSection) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorViewModel, "");
        successDeflectorViewModel.ToggleMessage.setValue(assetRecommendationSection);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(SuccessDeflectorViewModel successDeflectorViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(successDeflectorViewModel, "");
            IReporter iReporter = successDeflectorViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(successDeflectorViewModel, "");
        IReporter iReporter2 = successDeflectorViewModel.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    public final void FlutterError(int p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtils.ColorUtilsCompanion(p0, p1);
        this.ToggleMessageCompanion.setValue(p2);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SuccessDeflectorViewModel successDeflectorViewModel = (SuccessDeflectorViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        successDeflectorViewModel.ToggleMessageCompanion.setValue("appxpinvestimentos://order");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        ToggleMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/SuccessDeflectorViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SuccessDeflectorViewModel successDeflectorViewModel = (SuccessDeflectorViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AssetRecommendationSection> mutableLiveData = successDeflectorViewModel.ToggleMessage;
        if (i3 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage() {
        FlutterError(XPValueSelectorView.FlutterError(), 1534388038, new Object[]{this}, XPValueSelectorView.FlutterError(), -1534388037, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
    }

    public final MutableLiveData<StateComponent.State> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        MutableLiveData<StateComponent.State> mutableLiveData = this.WakelockPlusApi;
        int i5 = i3 + 9;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<SuccessDeflectorVO> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<SuccessDeflectorVO> mutableLiveData = this.Messages_gKt;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<AssetRecommendationSection> FlutterError() {
        return (MutableLiveData) FlutterError(XPValueSelectorView.FlutterError(), 903570785, new Object[]{this}, XPValueSelectorView.FlutterError(), -903570783, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
    }

    public final MutableLiveData<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i3 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        FlutterError(XPValueSelectorView.FlutterError(), 1702882396, new Object[]{this, p0}, XPValueSelectorView.FlutterError(), -1702882396, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$sPQsf7RBtor1nRx9xZp6uoekCcI(SuccessDeflectorViewModel successDeflectorViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(successDeflectorViewModel);
        int i4 = ToggleMessage + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$oSy9qe0hx2sm9e8LKMfw8rr-Mjc, reason: not valid java name */
    public static /* synthetic */ Unit m333$r8$lambda$oSy9qe0hx2sm9e8LKMfw8rrMjc(SuccessDeflectorViewModel successDeflectorViewModel, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(successDeflectorViewModel);
        int i4 = ToggleMessage + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$l3CfWf81qMIF4z4Xxq_KuKiR_Cs(SuccessDeflectorViewModel successDeflectorViewModel, AssetRecommendationSection assetRecommendationSection) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(successDeflectorViewModel, assetRecommendationSection);
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Xy5xKvBn_wUEIiDbcxY2IA-MCO0, reason: not valid java name */
    public static /* synthetic */ void m332$r8$lambda$Xy5xKvBn_wUEIiDbcxY2IAMCO0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$JuWk5Vyf-H5lU6ESASyJM-9VS7c, reason: not valid java name */
    public static /* synthetic */ void m331$r8$lambda$JuWk5VyfH5lU6ESASyJM9VS7c(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ToggleMessage + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$GW6iWGxZ2jLw7hIKS75sKCeuQGo(SuccessDeflectorViewModel successDeflectorViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(successDeflectorViewModel, th);
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$9cNYsAAfLsk7IKWjTSSQGdLzQ74(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
    }
}
