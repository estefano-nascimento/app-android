package br.com.xpinc.credit.rotativeloan.presentation.home;

import androidx.view.LiveData;
import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel;
import br.com.xpinc.credit.rotativeloan.domain.repository.RotativeLoanHomeRepository;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewState;
import br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalytics;
import br.com.xpinc.credit.rotativeloan.presentation.home.analytics.RotativeLoanHomeAnalyticsImpl;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0014J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0016J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0017¢\u0006\u0004\b\u000e\u0010\u0018J)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u000e\u0010\u0019J\u0017\u0010\u000e\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u000e\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020%0(8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010)R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020+0$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020+0(8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010)"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;", "p0", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;", "p1", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessageCompanion", "()V", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "(Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;)V", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/domain/repository/RotativeLoanHomeRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/analytics/RotativeLoanHomeAnalytics;", "WakelockPlusApi", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "FlutterError", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewState;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/RotativeLoanHomeViewAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeViewModel extends BaseViewModel {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanHomeViewAction> Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanHomeAnalytics ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SingleLiveEvent<RotativeLoanHomeViewState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RotativeLoanHomeRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = i7 | i4;
        int i9 = ~i8;
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i4));
        int i12 = i8 | i10;
        int i13 = (~(i | i4)) | (~(i7 | (~i4)));
        int i14 = i4 + i5 + i2 + ((-1311665080) * i3) + (1761575915 * i6);
        int i15 = i14 * i14;
        int i16 = ((-2073022045) * i4) + 412680192 + (1917570655 * i5) + (i11 * (-1995296350)) + (1995296350 * i12) + ((-1995296350) * i13) + ((-77725696) * i2) + (175112192 * i3) + ((-649461760) * i6) + (1783169024 * i15);
        int i17 = ((i4 * 1226044109) - 1701849991) + (i5 * 1226043089) + (i11 * 510) + (i12 * AppToAppConstants.ERROR_AUTHENTICATION_CLOSED) + (i13 * 510) + (i2 * 1226043599) + (i3 * (-858626504)) + (i6 * 1069087493) + (i15 * 1627848704);
        int i18 = i16 + (i17 * i17 * 739704832);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public RotativeLoanHomeViewModel(RotativeLoanHomeRepository rotativeLoanHomeRepository, RotativeLoanHomeAnalytics rotativeLoanHomeAnalytics, FirebaseRemoteConfig firebaseRemoteConfig, Scheduler scheduler, Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(rotativeLoanHomeRepository, "");
        Intrinsics.checkNotNullParameter(rotativeLoanHomeAnalytics, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = rotativeLoanHomeRepository;
        this.ColorUtils = rotativeLoanHomeAnalytics;
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ToggleMessageCompanion = new SingleLiveEvent<>();
        this.Messages_gKt = new SingleLiveEvent<>();
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), 1105962456, -1105962455, ErrorTypeConstructor.ColorUtils());
    }

    public final LiveData<RotativeLoanHomeViewState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<RotativeLoanHomeViewState> singleLiveEvent = this.ToggleMessageCompanion;
        int i5 = i3 + 73;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleLiveEvent;
    }

    public final LiveData<RotativeLoanHomeViewAction> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 49;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SingleLiveEvent<RotativeLoanHomeViewAction> singleLiveEvent = this.Messages_gKt;
        int i5 = i2 + 119;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
        return singleLiveEvent;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(RotativeLoanHomeViewModel rotativeLoanHomeViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeViewModel, "");
        rotativeLoanHomeViewModel.ToggleMessageCompanion.setValue(RotativeLoanHomeViewState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return unit;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanHomeViewModel rotativeLoanHomeViewModel = (RotativeLoanHomeViewModel) objArr[0];
        RotativeLoanHomeModel rotativeLoanHomeModel = (RotativeLoanHomeModel) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeViewModel, "");
        SingleLiveEvent<RotativeLoanHomeViewState> singleLiveEvent = rotativeLoanHomeViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(rotativeLoanHomeModel);
        singleLiveEvent.setValue(new RotativeLoanHomeViewState.Success(rotativeLoanHomeModel));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(RotativeLoanHomeViewModel rotativeLoanHomeViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeViewModel, "");
        SingleLiveEvent<RotativeLoanHomeViewState> singleLiveEvent = rotativeLoanHomeViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(th);
        singleLiveEvent.setValue(new RotativeLoanHomeViewState.Error(ThrowableExtKt.ColorUtils(th)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 20 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final RotativeLoanHomeViewModel rotativeLoanHomeViewModel = (RotativeLoanHomeViewModel) objArr[0];
        int i = 2 % 2;
        Single<RotativeLoanHomeModel> singleObserveOn = rotativeLoanHomeViewModel.ColorUtilsCompanion.FlutterError().subscribeOn(rotativeLoanHomeViewModel.IsEnabledMessageCompanion).observeOn(rotativeLoanHomeViewModel.IsEnabledMessage);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanHomeViewModel.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessage}, ErrorTypeConstructor.ColorUtils(), -1057312883, 1057312886, ErrorTypeConstructor.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        };
        Single<RotativeLoanHomeModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    RotativeLoanHomeViewModel.ColorUtilsCompanion(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                RotativeLoanHomeViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 31 / 0;
                }
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = RotativeLoanHomeViewModel.IsEnabledMessageCompanion(this.ColorUtils, (RotativeLoanHomeModel) obj);
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 56 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        Consumer<? super RotativeLoanHomeModel> consumer = new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanHomeViewModel.IsEnabledMessageCompanion(function12, obj);
                int i5 = IsEnabledMessageCompanion + 49;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanHomeViewModel rotativeLoanHomeViewModel2 = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return RotativeLoanHomeViewModel.ColorUtilsCompanion(rotativeLoanHomeViewModel2, th);
                }
                Unit unitColorUtilsCompanion = RotativeLoanHomeViewModel.ColorUtilsCompanion(rotativeLoanHomeViewModel2, th);
                int i5 = 23 / 0;
                return unitColorUtilsCompanion;
            }
        };
        rotativeLoanHomeViewModel.getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.RotativeLoanHomeViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                RotativeLoanHomeViewModel.FlutterError(function13, obj);
                if (i4 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanHomeViewModel rotativeLoanHomeViewModel = (RotativeLoanHomeViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        rotativeLoanHomeViewModel.ColorUtils.FlutterError(str);
        int i4 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.ColorUtilsCompanion();
        this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateWithDeeplink(p0));
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.IsEnabledMessage(p1);
        this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateWithDeeplink(p0));
        int i2 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(RotativeLoanHomeModel.MenuItemAction p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtils.IsEnabledMessageCompanion(p1, p2);
        if (StringsKt.contains((CharSequence) p0.getType(), (CharSequence) "Deeplink", true)) {
            this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateWithDeeplink(p0.getValue()));
            int i4 = ToggleMessage + 113;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void IsEnabledMessageCompanion(String p0, RotativeLoanHomeModel.Info p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils.ColorUtils(p0);
        this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateToDetail(IsEnabledMessageCompanion(p1)));
        int i2 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 42 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(String p0, String p1, RotativeLoanHomeModel.Info p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p2 != null) {
            this.ColorUtils.IsEnabledMessageCompanion(RotativeLoanHomeAnalyticsImpl.ResumeClick.IsEnabledMessage, p0);
            this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateToDetail(IsEnabledMessageCompanion(p2)));
            int i4 = ToggleMessage + 29;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        if (p1 != null) {
            this.ColorUtils.IsEnabledMessageCompanion(RotativeLoanHomeAnalyticsImpl.ResumeClick.ColorUtilsCompanion, p0);
            this.Messages_gKt.setValue(new RotativeLoanHomeViewAction.NavigateWithDeeplink(p1));
        }
        int i6 = WakelockPlusApiCompanion + 99;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 59 / 0;
        }
    }

    private static RotativeLoanHomeInfoVO IsEnabledMessageCompanion(RotativeLoanHomeModel.Info p0) {
        int i = 2 % 2;
        String navigationTitle = p0.getNavigationTitle();
        String title = p0.getTitle();
        List<RotativeLoanHomeModel.InfoDescriptionItem> description = p0.getDescription();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(description, 10));
        for (RotativeLoanHomeModel.InfoDescriptionItem infoDescriptionItem : description) {
            arrayList.add(new RotativeLoanHomeInfoVO.InfoDescriptionItem(infoDescriptionItem.getLabel(), infoDescriptionItem.getAccessibilityLabel()));
            int i2 = WakelockPlusApiCompanion + 97;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = new RotativeLoanHomeInfoVO(navigationTitle, title, arrayList);
        int i4 = ToggleMessage + 31;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return rotativeLoanHomeInfoVO;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanHomeViewModel rotativeLoanHomeViewModel = (RotativeLoanHomeViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(rotativeLoanHomeViewModel);
        }
        FlutterError(rotativeLoanHomeViewModel);
        throw null;
    }

    public final void ColorUtils(String p0) {
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, p0}, ErrorTypeConstructor.ColorUtils(), -52286118, 52286120, ErrorTypeConstructor.ColorUtils());
    }

    public final void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), 1105962456, -1105962455, ErrorTypeConstructor.ColorUtils());
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanHomeViewModel rotativeLoanHomeViewModel, RotativeLoanHomeModel rotativeLoanHomeModel) {
        return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanHomeViewModel, rotativeLoanHomeModel}, ErrorTypeConstructor.ColorUtils(), 864543348, -864543348, ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanHomeViewModel rotativeLoanHomeViewModel) {
        return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanHomeViewModel}, ErrorTypeConstructor.ColorUtils(), -1057312883, 1057312886, ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanHomeViewModel rotativeLoanHomeViewModel, RotativeLoanHomeModel rotativeLoanHomeModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{rotativeLoanHomeViewModel, rotativeLoanHomeModel}, ErrorTypeConstructor.ColorUtils(), 864543348, -864543348, ErrorTypeConstructor.ColorUtils());
        }
        Object[] objArr = {rotativeLoanHomeViewModel, rotativeLoanHomeModel};
        int i3 = 80 / 0;
        return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), 864543348, -864543348, ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanHomeViewModel rotativeLoanHomeViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(rotativeLoanHomeViewModel, th);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(rotativeLoanHomeViewModel, th);
        int i3 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }
}
