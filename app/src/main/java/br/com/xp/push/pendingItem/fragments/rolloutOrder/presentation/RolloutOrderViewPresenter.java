package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.res.Resources;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.android.gms.measurement.internal.zzga;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010\u001d\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewPresenter;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;", "p0", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "attachView", "()V", "", "FlutterError", "(Ljava/lang/String;Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "detachView", "IsEnabledMessage", "Messages_gKt", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;", "WakelockPlusApiCompanion", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewPresenter implements RolloutOrderViewContract.IPresenter {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RolloutOrderViewContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final RolloutOrderViewContract.IView FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i4) | i | i6);
        int i8 = ~((~i) | i4);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i4));
        int i11 = ~(i9 | i);
        int i12 = i4 + i + i3 + ((-1568348280) * i5) + (1617068012 * i2);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i4) - 739508224) + (1544986862 * i) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i3) + ((-1885339648) * i5) + (1743781888 * i2) + (858456064 * i13);
        int i15 = (i4 * (-973781596)) + 539565670 + (i * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i3 * (-973780651)) + (i5 * 424585256) + (i2 * 537576796) + (i13 * 1078394880);
        return i14 + ((i15 * i15) * 192741376) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    @Inject
    public RolloutOrderViewPresenter(RolloutOrderViewContract.IView iView, RolloutOrderViewContract.IInteractor iInteractor, Resources resources, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = iView;
        this.IsEnabledMessage = iInteractor;
        this.IsEnabledMessageCompanion = resources;
        this.ColorUtils = iReporter;
        this.ColorUtilsCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.WakelockPlusApiCompanion = new CompositeDisposable();
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IPresenter
    public final void ColorUtilsCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
            int i3 = 62 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage(p0);
        }
        int i4 = ToggleMessage + 113;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final RolloutOrderViewPresenter rolloutOrderViewPresenter = (RolloutOrderViewPresenter) objArr[0];
        String str = (String) objArr[1];
        PendingItem pendingItem = (PendingItem) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pendingItem, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pendingItem, "");
        if (str != null) {
            CompositeDisposable compositeDisposable = rolloutOrderViewPresenter.WakelockPlusApiCompanion;
            Single<Pair<Integer, PendingRolloutOrderItem>> singleSubscribeOn = rolloutOrderViewPresenter.IsEnabledMessage.IsEnabledMessageCompanion(str).observeOn(rolloutOrderViewPresenter.ColorUtilsCompanion).subscribeOn(rolloutOrderViewPresenter.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit unit$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak;
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 19;
                    IsEnabledMessage = i4 % 128;
                    if (i4 % 2 != 0) {
                        unit$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak = RolloutOrderViewPresenter.$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak(this.ColorUtilsCompanion, (Disposable) obj2);
                        int i5 = 55 / 0;
                    } else {
                        unit$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak = RolloutOrderViewPresenter.$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak(this.ColorUtilsCompanion, (Disposable) obj2);
                    }
                    int i6 = IsEnabledMessageCompanion + 29;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        return unit$r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak;
                    }
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
            };
            Single<Pair<Integer, PendingRolloutOrderItem>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 27;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    RolloutOrderViewPresenter.$r8$lambda$ak5C5feY1gzuts4UCDfUtsxT68c(function1, obj2);
                    if (i5 == 0) {
                        int i6 = 77 / 0;
                    }
                }
            }).doFinally(new Action() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 7;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        RolloutOrderViewPresenter.$r8$lambda$5G5DVxIRLyW8mBXA_bCK9BxBNgU(this.IsEnabledMessage);
                        int i5 = 6 / 0;
                    } else {
                        RolloutOrderViewPresenter.$r8$lambda$5G5DVxIRLyW8mBXA_bCK9BxBNgU(this.IsEnabledMessage);
                    }
                    int i6 = IsEnabledMessageCompanion + 47;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 0 / 0;
                    }
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 53;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    RolloutOrderViewPresenter rolloutOrderViewPresenter2 = this.ColorUtils;
                    Pair pair = (Pair) obj2;
                    if (i5 == 0) {
                        return RolloutOrderViewPresenter.m373$r8$lambda$Q0poCxY1Su7mwCQQ5gY0mQR8K8(rolloutOrderViewPresenter2, pair);
                    }
                    RolloutOrderViewPresenter.m373$r8$lambda$Q0poCxY1Su7mwCQQ5gY0mQR8K8(rolloutOrderViewPresenter2, pair);
                    throw null;
                }
            };
            Consumer<? super Pair<Integer, PendingRolloutOrderItem>> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda4
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 35;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    RolloutOrderViewPresenter.$r8$lambda$z_6SCR7kzTEMocUMSjgM16NBoec(function12, obj2);
                    if (i5 == 0) {
                        return;
                    }
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda5
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 25;
                    ColorUtils = i4 % 128;
                    Object obj3 = null;
                    if (i4 % 2 == 0) {
                        RolloutOrderViewPresenter.$r8$lambda$L5WOqIxQFpyFa34dmu0DzvBGD1Y(this.IsEnabledMessage, (Throwable) obj2);
                        obj3.hashCode();
                        throw null;
                    }
                    Unit unit$r8$lambda$L5WOqIxQFpyFa34dmu0DzvBGD1Y = RolloutOrderViewPresenter.$r8$lambda$L5WOqIxQFpyFa34dmu0DzvBGD1Y(this.IsEnabledMessage, (Throwable) obj2);
                    int i5 = IsEnabledMessageCompanion + 93;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 != 0) {
                        return unit$r8$lambda$L5WOqIxQFpyFa34dmu0DzvBGD1Y;
                    }
                    obj3.hashCode();
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewPresenter$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 47;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    RolloutOrderViewPresenter.$r8$lambda$znrO0Ql1upbQFSAGjH2h44zGTA0(function13, obj2);
                    int i6 = ColorUtilsCompanion + 45;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                }
            }));
            int i3 = ToggleMessageCompanion + 45;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 5;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtils(RolloutOrderViewPresenter rolloutOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rolloutOrderViewPresenter, "");
        rolloutOrderViewPresenter.FlutterError.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 17;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(RolloutOrderViewPresenter rolloutOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rolloutOrderViewPresenter, "");
        rolloutOrderViewPresenter.FlutterError.hideLoadingNow();
        int i4 = ToggleMessageCompanion + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 10 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessage + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(RolloutOrderViewPresenter rolloutOrderViewPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rolloutOrderViewPresenter, "");
            KotlinExtensionsKt.ToggleMessageCompanion(((Number) pair.getFirst()).intValue());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rolloutOrderViewPresenter, "");
        if (!KotlinExtensionsKt.ToggleMessageCompanion(((Number) pair.getFirst()).intValue())) {
            rolloutOrderViewPresenter.FlutterError.IsEnabledMessage();
        } else {
            rolloutOrderViewPresenter.FlutterError.ColorUtilsCompanion((PendingRolloutOrderItem) pair.getSecond());
            int i3 = ToggleMessage + 115;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i5 = ToggleMessageCompanion + 65;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 77;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(RolloutOrderViewPresenter rolloutOrderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rolloutOrderViewPresenter, "");
        rolloutOrderViewPresenter.FlutterError.IsEnabledMessage();
        IReporter iReporter = rolloutOrderViewPresenter.ColorUtils;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 43;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return unit;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.dispose();
        int i4 = ToggleMessageCompanion + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(PendingItem p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String string = this.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String rightButtonTitle = p0.getContent().getRightButtonTitle();
        if (rightButtonTitle == null) {
            rightButtonTitle = "";
        }
        String leftButtonTitle = p0.getContent().getLeftButtonTitle();
        String str = leftButtonTitle != null ? leftButtonTitle : "";
        if (!StringsKt.isBlank(rightButtonTitle)) {
            string = rightButtonTitle;
        }
        if (!StringsKt.isBlank(str)) {
            int i4 = ToggleMessageCompanion + 103;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 51 / 0;
            }
            string2 = str;
        }
        this.FlutterError.FlutterError(string, string2);
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IPresenter
    public final void FlutterError(String p0, PendingItem p1) {
        int iColorUtils = zzga.ColorUtils();
        IsEnabledMessageCompanion(351567956, zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{this, p0, p1}, -351567956, zzga.ColorUtils(), iColorUtils);
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int iColorUtils = zzga.ColorUtils();
        IsEnabledMessageCompanion(-1635151500, zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{function1, obj}, 1635151501, zzga.ColorUtils(), iColorUtils);
    }

    public static /* synthetic */ void $r8$lambda$znrO0Ql1upbQFSAGjH2h44zGTA0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$z_6SCR7kzTEMocUMSjgM16NBoec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 5;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$jScsOqVcfHF32vtnYIfqtAcmrak(RolloutOrderViewPresenter rolloutOrderViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(rolloutOrderViewPresenter);
        int i4 = ToggleMessage + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$ak5C5feY1gzuts4UCDfUtsxT68c(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = zzga.ColorUtils();
        IsEnabledMessageCompanion(-1635151500, zzga.ColorUtils(), zzga.ColorUtils(), new Object[]{function1, obj}, 1635151501, zzga.ColorUtils(), iColorUtils);
        int i4 = ToggleMessage + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$Q0poCxY1Su7mwCQQ5gY0mQ-R8K8, reason: not valid java name */
    public static /* synthetic */ Unit m373$r8$lambda$Q0poCxY1Su7mwCQQ5gY0mQR8K8(RolloutOrderViewPresenter rolloutOrderViewPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(rolloutOrderViewPresenter, pair);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(rolloutOrderViewPresenter, pair);
        int i3 = ToggleMessageCompanion + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$L5WOqIxQFpyFa34dmu0DzvBGD1Y(RolloutOrderViewPresenter rolloutOrderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rolloutOrderViewPresenter, th);
        int i4 = ToggleMessageCompanion + 33;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$5G5DVxIRLyW8mBXA_bCK9BxBNgU(RolloutOrderViewPresenter rolloutOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(rolloutOrderViewPresenter);
        int i4 = ToggleMessage + 21;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
