package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.res.Resources;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingOrderItem;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.R;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010#\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010\u001e\u001a\u00020$8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewPresenter;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "p0", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "attachView", "()V", "detachView", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "WakelockPlusApiCompanion", "Landroid/content/res/Resources;", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "ToggleMessage", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderViewPresenter implements OrderViewContract.IPresenter {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OrderViewContract.IInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final OrderViewContract.IView ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i5 | i8 | i)) | (~(i7 | i2)) | (~(i10 | i7));
        int i14 = i + i2 + i4 + ((-1336646162) * i3) + (1706069763 * i6);
        int i15 = i14 * i14;
        int i16 = ((i * (-1709230891)) - 203685888) + ((-1709230891) * i2) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i4) + ((-602931200) * i3) + ((-1331167232) * i6) + ((-1604583424) * i15);
        int i17 = ((i * 112646815) - 831444653) + (i2 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i4 * 112647075) + (i3 * (-2078048118)) + (i6 * (-2015059991)) + (i15 * (-829161472));
        return i16 + ((i17 * i17) * (-1266417664)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public OrderViewPresenter(OrderViewContract.IView iView, OrderViewContract.IInteractor iInteractor, Resources resources, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtils = iView;
        this.IsEnabledMessage = iInteractor;
        this.FlutterError = resources;
        this.ColorUtilsCompanion = iReporter;
        this.IsEnabledMessageCompanion = scheduler;
        this.ToggleMessage = scheduler2;
        this.WakelockPlusApiCompanion = new CompositeDisposable();
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IPresenter
    public final void IsEnabledMessage(PendingItem p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessageCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(p0);
        int i3 = WakelockPlusApi + 19;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 76 / 0;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IPresenter
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        if (p0 != null) {
            CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanion;
            Single<Pair<Integer, PendingOrderItem>> singleSubscribeOn = this.IsEnabledMessage.IsEnabledMessage(p0).observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.ToggleMessage);
            final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 3;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$_6Nu8tEzW4ZUUdCPLAbVHD3TEt8 = OrderViewPresenter.$r8$lambda$_6Nu8tEzW4ZUUdCPLAbVHD3TEt8(this.ColorUtils, (Disposable) obj);
                    int i5 = FlutterError + 15;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        return unit$r8$lambda$_6Nu8tEzW4ZUUdCPLAbVHD3TEt8;
                    }
                    throw null;
                }
            };
            Single<Pair<Integer, PendingOrderItem>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 81;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        OrderViewPresenter.$r8$lambda$aHBjSmfKuc1uXNCsO7FFMemi1cw(function1, obj);
                        throw null;
                    }
                    OrderViewPresenter.$r8$lambda$aHBjSmfKuc1uXNCsO7FFMemi1cw(function1, obj);
                    int i4 = ColorUtils + 111;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                }
            }).doFinally(new Action() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda2
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 75;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    OrderViewPresenter.m366$r8$lambda$Hf8UppdJvaykmX0ZKjJM0dUcI4(this.ColorUtilsCompanion);
                    if (i4 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda3
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 17;
                    ColorUtils = i3 % 128;
                    Object obj2 = null;
                    if (i3 % 2 != 0) {
                        OrderViewPresenter.$r8$lambda$9liejL1hXb1Qw_YgfB5JowHGbKk(this.FlutterError, (Pair) obj);
                        obj2.hashCode();
                        throw null;
                    }
                    Unit unit$r8$lambda$9liejL1hXb1Qw_YgfB5JowHGbKk = OrderViewPresenter.$r8$lambda$9liejL1hXb1Qw_YgfB5JowHGbKk(this.FlutterError, (Pair) obj);
                    int i4 = IsEnabledMessage + 49;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 == 0) {
                        return unit$r8$lambda$9liejL1hXb1Qw_YgfB5JowHGbKk;
                    }
                    obj2.hashCode();
                    throw null;
                }
            };
            Consumer<? super Pair<Integer, PendingOrderItem>> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda4
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 23;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    OrderViewPresenter.$r8$lambda$LIrYjwhDB328RwSxS8Q3Wt13DLA(function12, obj);
                    int i5 = IsEnabledMessageCompanion + 33;
                    FlutterError = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 96 / 0;
                    }
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda5
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 109;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    OrderViewPresenter orderViewPresenter = this.IsEnabledMessageCompanion;
                    Throwable th = (Throwable) obj;
                    if (i4 != 0) {
                        return OrderViewPresenter.m365$r8$lambda$FlK0vT_HhoBvOr57_jNV1OtRM(orderViewPresenter, th);
                    }
                    OrderViewPresenter.m365$r8$lambda$FlK0vT_HhoBvOr57_jNV1OtRM(orderViewPresenter, th);
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewPresenter$$ExternalSyntheticLambda6
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 89;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 != 0) {
                        OrderViewPresenter.m367$r8$lambda$sa351KBU9a3WKjnQCD88RKt8E(function13, obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    OrderViewPresenter.m367$r8$lambda$sa351KBU9a3WKjnQCD88RKt8E(function13, obj);
                    int i4 = IsEnabledMessageCompanion + 57;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                }
            }));
            int i2 = WakelockPlusApi + 27;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ToggleMessage + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApi + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(OrderViewPresenter orderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderViewPresenter, "");
        orderViewPresenter.ColorUtils.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void FlutterError(OrderViewPresenter orderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderViewPresenter, "");
        orderViewPresenter.ColorUtils.hideLoadingNow();
        int i4 = WakelockPlusApi + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 23;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        OrderViewPresenter orderViewPresenter = (OrderViewPresenter) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderViewPresenter, "");
        if (KotlinExtensionsKt.ToggleMessageCompanion(((Number) pair.getFirst()).intValue())) {
            orderViewPresenter.ColorUtils.FlutterError((PendingOrderItem) pair.getSecond());
            int i4 = ToggleMessage + 27;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } else {
            orderViewPresenter.ColorUtils.FlutterError();
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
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

    private static final Unit IsEnabledMessageCompanion(OrderViewPresenter orderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(orderViewPresenter, "");
            orderViewPresenter.ColorUtils.FlutterError();
            IReporter iReporter = orderViewPresenter.ColorUtilsCompanion;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(orderViewPresenter, "");
        orderViewPresenter.ColorUtils.FlutterError();
        IReporter iReporter2 = orderViewPresenter.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        int i3 = 21 / 0;
        return Unit.INSTANCE;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.dispose();
        int i4 = WakelockPlusApi + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String string = this.FlutterError.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String rightButtonTitle = p0.getContent().getRightButtonTitle();
        if (rightButtonTitle == null) {
            int i4 = ToggleMessage + 67;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            rightButtonTitle = "";
        }
        String leftButtonTitle = p0.getContent().getLeftButtonTitle();
        String str = leftButtonTitle != null ? leftButtonTitle : "";
        if (!StringsKt.isBlank(rightButtonTitle)) {
            int i6 = WakelockPlusApi + 9;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            string = rightButtonTitle;
        }
        if (!StringsKt.isBlank(str)) {
            string2 = str;
        }
        this.ColorUtils.FlutterError(string, string2);
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(OrderViewPresenter orderViewPresenter, Pair pair) {
        return (Unit) IsEnabledMessageCompanion(-5525408, 5525408, R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{orderViewPresenter, pair}, R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iColorUtils = R.drawable.ColorUtils();
        IsEnabledMessageCompanion(243971076, -243971075, R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{function1, obj}, iColorUtils, R.drawable.ColorUtils());
    }

    /* JADX INFO: renamed from: $r8$lambda$sa351-KBU9a3WKjnQCD-88RKt8E, reason: not valid java name */
    public static /* synthetic */ void m367$r8$lambda$sa351KBU9a3WKjnQCD88RKt8E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApi + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$aHBjSmfKuc1uXNCsO7FFMemi1cw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = R.drawable.ColorUtils();
            IsEnabledMessageCompanion(243971076, -243971075, R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{function1, obj}, iColorUtils, R.drawable.ColorUtils());
        } else {
            int iColorUtils2 = R.drawable.ColorUtils();
            IsEnabledMessageCompanion(243971076, -243971075, R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{function1, obj}, iColorUtils2, R.drawable.ColorUtils());
            int i3 = 86 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$_6Nu8tEzW4ZUUdCPLAbVHD3TEt8(OrderViewPresenter orderViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(orderViewPresenter);
        int i4 = ToggleMessage + 57;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$LIrYjwhDB328RwSxS8Q3Wt13DLA(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Hf8UppdJvaykmX0ZKjJM0-dUcI4, reason: not valid java name */
    public static /* synthetic */ void m366$r8$lambda$Hf8UppdJvaykmX0ZKjJM0dUcI4(OrderViewPresenter orderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(orderViewPresenter);
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$FlK0vT_HhoB-vOr57_jNV1Ot-RM, reason: not valid java name */
    public static /* synthetic */ Unit m365$r8$lambda$FlK0vT_HhoBvOr57_jNV1OtRM(OrderViewPresenter orderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(orderViewPresenter, th);
        int i4 = ToggleMessage + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$9liejL1hXb1Qw_YgfB5JowHGbKk(OrderViewPresenter orderViewPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.drawable.ColorUtils();
        Unit unit = (Unit) IsEnabledMessageCompanion(-5525408, 5525408, R.drawable.ColorUtils(), R.drawable.ColorUtils(), new Object[]{orderViewPresenter, pair}, iColorUtils, R.drawable.ColorUtils());
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
