package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage;

import androidx.view.LiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationLandingPageModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanActivationLandingPageRepository;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewState;
import br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics.RotativeLoanActivationLandingPageAnalytics;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.mvp.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020%0\"8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010#"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;", "p0", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;", "p1", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessageCompanion", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationLandingPageModel$Action;Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "WakelockPlusApi", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanActivationLandingPageRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/analytics/RotativeLoanActivationLandingPageAnalytics;", "Messages_gKt", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessage", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/activation/landingpage/RotativeLoanActivationLandingPageViewAction;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationLandingPageViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanActivationLandingPageAnalytics ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanActivationLandingPageViewState> ToggleMessage;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanActivationLandingPageViewAction> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RotativeLoanActivationLandingPageRepository ColorUtilsCompanion;

    @Inject
    public RotativeLoanActivationLandingPageViewModel(RotativeLoanActivationLandingPageRepository rotativeLoanActivationLandingPageRepository, RotativeLoanActivationLandingPageAnalytics rotativeLoanActivationLandingPageAnalytics, FirebaseRemoteConfig firebaseRemoteConfig, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageAnalytics, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = rotativeLoanActivationLandingPageRepository;
        this.ColorUtils = rotativeLoanActivationLandingPageAnalytics;
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.ToggleMessage = new SingleLiveEvent<>();
        this.WakelockPlusApiCompanion = new SingleLiveEvent<>();
        IsEnabledMessageCompanion();
    }

    public final LiveData<RotativeLoanActivationLandingPageViewState> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 79;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanActivationLandingPageViewState> singleLiveEvent = this.ToggleMessage;
        int i5 = i2 + 73;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return singleLiveEvent;
    }

    public final LiveData<RotativeLoanActivationLandingPageViewAction> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            SingleLiveEvent<RotativeLoanActivationLandingPageViewAction> singleLiveEvent = this.WakelockPlusApiCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleLiveEvent<RotativeLoanActivationLandingPageViewAction> singleLiveEvent2 = this.WakelockPlusApiCompanion;
        int i4 = i3 + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return singleLiveEvent2;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageViewModel, "");
        rotativeLoanActivationLandingPageViewModel.ToggleMessage.setValue(RotativeLoanActivationLandingPageViewState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 115;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 121;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel, RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageViewModel, "");
        SingleLiveEvent<RotativeLoanActivationLandingPageViewState> singleLiveEvent = rotativeLoanActivationLandingPageViewModel.ToggleMessage;
        Intrinsics.checkNotNull(rotativeLoanActivationLandingPageModel);
        singleLiveEvent.setValue(new RotativeLoanActivationLandingPageViewState.Success(rotativeLoanActivationLandingPageModel));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 66 / 0;
        }
    }

    private static final Unit FlutterError(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationLandingPageViewModel, "");
        SingleLiveEvent<RotativeLoanActivationLandingPageViewState> singleLiveEvent = rotativeLoanActivationLandingPageViewModel.ToggleMessage;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanActivationLandingPageViewState.Error(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<RotativeLoanActivationLandingPageModel> singleObserveOn = this.ColorUtilsCompanion.FlutterError().subscribeOn(this.IsEnabledMessage).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel = this.FlutterError;
                if (i4 != 0) {
                    return RotativeLoanActivationLandingPageViewModel.FlutterError(rotativeLoanActivationLandingPageViewModel);
                }
                RotativeLoanActivationLandingPageViewModel.FlutterError(rotativeLoanActivationLandingPageViewModel);
                throw null;
            }
        };
        Single<RotativeLoanActivationLandingPageModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationLandingPageViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanActivationLandingPageViewModel.ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -263309758, 263309758, new Object[]{this.IsEnabledMessage, (RotativeLoanActivationLandingPageModel) obj});
                int i5 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        };
        Consumer<? super RotativeLoanActivationLandingPageModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationLandingPageViewModel.ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), 2086650114, -2086650113, new Object[]{function12, obj});
                int i5 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 39 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = RotativeLoanActivationLandingPageViewModel.IsEnabledMessage(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.RotativeLoanActivationLandingPageViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanActivationLandingPageViewModel.ColorUtilsCompanion(function13, obj);
                int i5 = IsEnabledMessageCompanion + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 40 / 0;
                }
            }
        }));
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtilsCompanion(p0);
            int i3 = 30 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.ColorUtilsCompanion(p0);
        }
        int i4 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.FlutterError(p0);
            this.WakelockPlusApiCompanion.setValue(RotativeLoanActivationLandingPageViewAction.NavigateToActivationTerms.INSTANCE);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError(p0);
        this.WakelockPlusApiCompanion.setValue(RotativeLoanActivationLandingPageViewAction.NavigateToActivationTerms.INSTANCE);
        int i3 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(RotativeLoanActivationLandingPageModel.Action p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtils.FlutterError(p1, p2);
        if (StringsKt.contains((CharSequence) p0.getType(), (CharSequence) "Deeplink", true)) {
            this.WakelockPlusApiCompanion.setValue(new RotativeLoanActivationLandingPageViewAction.NavigateDeeplink(p0.getValue()));
            int i2 = WakelockPlusApiCompanion + 113;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage();
        this.WakelockPlusApiCompanion.setValue(new RotativeLoanActivationLandingPageViewAction.NavigateDeeplink(p0));
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i5 | i3);
        int i8 = i6 | i7;
        int i9 = (~(i3 | (~i6))) | i5;
        int i10 = i5 + i6 + i4 + ((-1932811043) * i) + (1521317780 * i2);
        int i11 = i10 * i10;
        int i12 = ((i5 * (-919556932)) - 154402816) + ((-919556932) * i6) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i4) + ((-2098724864) * i) + ((-1398800384) * i2) + ((-1444151296) * i11);
        int i13 = (i5 * 1794637580) + 2133191799 + (i6 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i4 * 1794637741) + (i * (-1844343719)) + (i2 * (-1188939004)) + (i11 * (-394526720));
        int i14 = i12 + (i13 * i13 * 821297152);
        if (i14 == 1) {
            return FlutterError(objArr);
        }
        if (i14 != 2) {
            RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel = (RotativeLoanActivationLandingPageViewModel) objArr[0];
            RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel = (RotativeLoanActivationLandingPageModel) objArr[1];
            int i15 = 2 % 2;
            int i16 = WakelockPlusApiCompanion + 85;
            ToggleMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            Unit unitFlutterError = FlutterError(rotativeLoanActivationLandingPageViewModel, rotativeLoanActivationLandingPageModel);
            int i18 = ToggleMessageCompanion + 123;
            WakelockPlusApiCompanion = i18 % 128;
            int i19 = i18 % 2;
            return unitFlutterError;
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i20 = 2 % 2;
        int i21 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i23 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i23 % 128;
        int i24 = i23 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -317708439, 317708441, new Object[]{function1, obj});
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -317708439, 317708441, new Object[]{function1, obj});
        } else {
            ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -317708439, 317708441, new Object[]{function1, obj});
            int i3 = 53 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(rotativeLoanActivationLandingPageViewModel, th);
        }
        FlutterError(rotativeLoanActivationLandingPageViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanActivationLandingPageViewModel);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanActivationLandingPageViewModel rotativeLoanActivationLandingPageViewModel, RotativeLoanActivationLandingPageModel rotativeLoanActivationLandingPageModel) {
        return (Unit) ColorUtils(R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), R.id.ColorUtils(), -263309758, 263309758, new Object[]{rotativeLoanActivationLandingPageViewModel, rotativeLoanActivationLandingPageModel});
    }
}
