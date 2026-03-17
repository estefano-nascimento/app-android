package br.com.xp.push.approvals.presentation;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xp.push.approvals.domain.ApprovalsInteractor;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u000e\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001d0\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u001d0 8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010!R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020#0\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0 8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010!"}, d2 = {"Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;", "p0", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "Lio/reactivex/Scheduler;", "ToggleMessageCompanion", "IsEnabledMessage", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "FlutterError", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApi", "", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsViewModel extends BaseViewModel {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ApprovalsAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<List<PendingItem>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ApprovalsInteractor ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~(i | i2);
        int i8 = (~i6) | (~i2);
        int i9 = (~i8) | i;
        int i10 = (~(i2 | i6)) | (~((~i) | i6)) | (~(i8 | i));
        int i11 = i6 + i + i5 + ((-101282902) * i4) + ((-829309908) * i3);
        int i12 = i11 * i11;
        int i13 = ((i6 * 42798203) - 224002048) + (42798203 * i) + ((-1233194106) * i7) + (1828579084 * i9) + (1233194106 * i10) + ((-1190395904) * i5) + (1710751744 * i4) + ((-1643118592) * i3) + ((-1134166016) * i12);
        int i14 = (i6 * 1745018779) + 1790267665 + (i * 1745018779) + (i7 * (-58)) + (i9 * PaymentManager.ERROR_SPAY_RESET) + (i10 * 58) + (i5 * 1745018721) + (i4 * (-1587019414)) + (i3 * (-1871011668)) + (i12 * 1017511936);
        return i13 + ((i14 * i14) * (-1139146752)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public ApprovalsViewModel(ApprovalsInteractor approvalsInteractor, ApprovalsAnalytics approvalsAnalytics, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(approvalsInteractor, "");
        Intrinsics.checkNotNullParameter(approvalsAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = approvalsInteractor;
        this.ColorUtilsCompanion = approvalsAnalytics;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.FlutterError = new CompositeDisposable();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
    }

    public final LiveData<List<PendingItem>> FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        MutableLiveData<List<PendingItem>> mutableLiveData = this.WakelockPlusApiCompanion;
        throw null;
    }

    public final LiveData<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessageCompanion;
        }
        MutableLiveData<Boolean> mutableLiveData = this.ToggleMessageCompanion;
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        FlutterError(-802651872, iIsEnabledMessageCompanion, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this}, iIsEnabledMessageCompanion2, 802651873);
        int i4 = ToggleMessage + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final ApprovalsViewModel approvalsViewModel = (ApprovalsViewModel) objArr[0];
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = approvalsViewModel.FlutterError;
        Single<Pair<Integer, List<PendingItem>>> singleSubscribeOn = approvalsViewModel.ColorUtils.ColorUtils().observeOn(approvalsViewModel.IsEnabledMessage).subscribeOn(approvalsViewModel.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.approvals.presentation.ApprovalsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ApprovalsViewModel approvalsViewModel2 = this.ColorUtilsCompanion;
                Pair pair = (Pair) obj;
                if (i4 == 0) {
                    return ApprovalsViewModel.$r8$lambda$v6yfvqilOTthzWF4nfPiaA6YTgc(approvalsViewModel2, pair);
                }
                Unit unit$r8$lambda$v6yfvqilOTthzWF4nfPiaA6YTgc = ApprovalsViewModel.$r8$lambda$v6yfvqilOTthzWF4nfPiaA6YTgc(approvalsViewModel2, pair);
                int i5 = 73 / 0;
                return unit$r8$lambda$v6yfvqilOTthzWF4nfPiaA6YTgc;
            }
        };
        Consumer<? super Pair<Integer, List<PendingItem>>> consumer = new Consumer() { // from class: br.com.xp.push.approvals.presentation.ApprovalsViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApprovalsViewModel.m349$r8$lambda$38PG6WPCT4tCOeV4JnPKIxMarQ(function1, obj);
                int i5 = IsEnabledMessageCompanion + 97;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.approvals.presentation.ApprovalsViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$4Y3C0VuVR5tlLxKkQELFnZH6ff8 = ApprovalsViewModel.$r8$lambda$4Y3C0VuVR5tlLxKkQELFnZH6ff8(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 125;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$4Y3C0VuVR5tlLxKkQELFnZH6ff8;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.approvals.presentation.ApprovalsViewModel$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApprovalsViewModel.$r8$lambda$tuj3x3tkuSj4XL277oPNEqF5t8w(function12, obj);
                int i5 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 73 / 0;
        }
        return null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(ApprovalsViewModel approvalsViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(approvalsViewModel, "");
        approvalsViewModel.WakelockPlusApiCompanion.setValue((List<PendingItem>) pair.getSecond());
        approvalsViewModel.ToggleMessageCompanion.setValue(Boolean.FALSE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 69;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 23;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(ApprovalsViewModel approvalsViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(approvalsViewModel, "");
            approvalsViewModel.WakelockPlusApiCompanion.setValue(null);
            approvalsViewModel.ToggleMessageCompanion.setValue(Boolean.FALSE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(approvalsViewModel, "");
        approvalsViewModel.WakelockPlusApiCompanion.setValue(null);
        approvalsViewModel.ToggleMessageCompanion.setValue(Boolean.FALSE);
        int i3 = 65 / 0;
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i3 = ToggleMessage + 39;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 21 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ApprovalsViewModel approvalsViewModel = (ApprovalsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            approvalsViewModel.ColorUtilsCompanion.IsEnabledMessage();
            return null;
        }
        approvalsViewModel.ColorUtilsCompanion.IsEnabledMessage();
        int i3 = 43 / 0;
        return null;
    }

    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.ColorUtilsCompanion.ColorUtils();
        int i3 = WakelockPlusApi + 103;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 29 / 0;
        }
    }

    public final void ColorUtils(PendingItem p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ApprovalsAnalytics.ColorUtilsCompanion(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ApprovalsAnalytics.ColorUtilsCompanion(p0);
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        FlutterError(-134902639, iIsEnabledMessageCompanion, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this}, iIsEnabledMessageCompanion2, 134902639);
    }

    public final void ColorUtils() {
        int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
        FlutterError(-802651872, iIsEnabledMessageCompanion, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{this}, iIsEnabledMessageCompanion2, 802651873);
    }

    public static /* synthetic */ Unit $r8$lambda$v6yfvqilOTthzWF4nfPiaA6YTgc(ApprovalsViewModel approvalsViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(approvalsViewModel, pair);
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$tuj3x3tkuSj4XL277oPNEqF5t8w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApi + 75;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$4Y3C0VuVR5tlLxKkQELFnZH6ff8(ApprovalsViewModel approvalsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(approvalsViewModel);
        }
        ColorUtils(approvalsViewModel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$38PG6WPCT4tCOeV4JnPKI-xMarQ, reason: not valid java name */
    public static /* synthetic */ void m349$r8$lambda$38PG6WPCT4tCOeV4JnPKIxMarQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        int i5 = ToggleMessage + 11;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
