package br.com.xp.carteira.eventbus;

import android.content.Context;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.router.NotificationRouter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.rxkotlin.DisposableKt;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0017\u0010 \u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u0012\u0004\b\u001f\u0010\u0011"}, d2 = {"Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbusImpl;", "Lbr/com/xp/carteira/eventbus/CustomApplicationFlutterEventbus;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xp/notificationdata/data/NotificationCache;", "p2", "Lbr/com/xp/push/router/NotificationRouter;", "p3", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "p4", "Landroid/content/Context;", "p5", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xp/notificationdata/data/NotificationCache;Lbr/com/xp/push/router/NotificationRouter;Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;Landroid/content/Context;)V", "", "FlutterError", "()V", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "ColorUtils", "IsEnabledMessageCompanion", "WakelockPlusApi", "Lbr/com/xp/notificationdata/data/NotificationCache;", "ToggleMessage", "Lbr/com/xp/push/router/NotificationRouter;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "Landroid/content/Context;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable$annotations", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomApplicationFlutterEventbusImpl implements CustomApplicationFlutterEventbus {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Eventbus ColorUtils;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final NotificationRouter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final NotificationCache IsEnabledMessage;

    @Inject
    public CustomApplicationFlutterEventbusImpl(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, NotificationCache notificationCache, NotificationRouter notificationRouter, Eventbus eventbus, Context context) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(notificationCache, "");
        Intrinsics.checkNotNullParameter(notificationRouter, "");
        Intrinsics.checkNotNullParameter(eventbus, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.IsEnabledMessage = notificationCache;
        this.ColorUtilsCompanion = notificationRouter;
        this.ColorUtils = eventbus;
        this.ToggleMessage = context;
        this.WakelockPlusApiCompanion = new CompositeDisposable();
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(CustomApplicationFlutterEventbusImpl customApplicationFlutterEventbusImpl) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(customApplicationFlutterEventbusImpl, "");
            customApplicationFlutterEventbusImpl.IsEnabledMessage.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(customApplicationFlutterEventbusImpl, "");
        XPNotification xPNotificationColorUtils = customApplicationFlutterEventbusImpl.IsEnabledMessage.ColorUtils();
        if (xPNotificationColorUtils != null) {
            int i3 = Messages_gKt + 87;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            customApplicationFlutterEventbusImpl.ColorUtilsCompanion.ColorUtilsCompanion(xPNotificationColorUtils, customApplicationFlutterEventbusImpl.ToggleMessage, 268435456);
            customApplicationFlutterEventbusImpl.IsEnabledMessage.IsEnabledMessageCompanion();
        }
        Unit unit = Unit.INSTANCE;
        int i5 = Messages_gKt + 11;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 74 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = Messages_gKt + 89;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return unit;
    }

    @Override // br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbus
    public final void FlutterError() {
        int i = 2 % 2;
        Observable<EventbusData> observableObserveOn = this.ColorUtils.IsEnabledMessage("CHECK_NOTIFICATION_CENTER").subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbusImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplicationFlutterEventbusImpl customApplicationFlutterEventbusImpl = this.IsEnabledMessageCompanion;
                EventbusData eventbusData = (EventbusData) obj;
                if (i4 == 0) {
                    return CustomApplicationFlutterEventbusImpl.m84$r8$lambda$MhmlLxxnxjjm8CbcaisgQg1HJI(customApplicationFlutterEventbusImpl, eventbusData);
                }
                CustomApplicationFlutterEventbusImpl.m84$r8$lambda$MhmlLxxnxjjm8CbcaisgQg1HJI(customApplicationFlutterEventbusImpl, eventbusData);
                throw null;
            }
        };
        Consumer<? super EventbusData> consumer = new Consumer() { // from class: br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbusImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CustomApplicationFlutterEventbusImpl.m82$r8$lambda$HCKrIwJJt0Kii2PMGLUIrFr2us(function1, obj);
                int i5 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbusImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i3 % 128;
                Throwable th = (Throwable) obj;
                if (i3 % 2 == 0) {
                    return CustomApplicationFlutterEventbusImpl.m85$r8$lambda$q3TnkFuAKpjLpuCn31rILa5jYg(th);
                }
                CustomApplicationFlutterEventbusImpl.m85$r8$lambda$q3TnkFuAKpjLpuCn31rILa5jYg(th);
                throw null;
            }
        };
        Disposable disposableSubscribe = observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbusImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CustomApplicationFlutterEventbusImpl.m83$r8$lambda$KP9jMwI8qAfljy1WZvl9bfjSsw(function12, obj);
                if (i4 != 0) {
                    int i5 = 4 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        DisposableKt.addTo(disposableSubscribe, this.WakelockPlusApiCompanion);
        int i2 = ToggleMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.carteira.eventbus.CustomApplicationFlutterEventbus
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.ColorUtilsCompanion();
        } else {
            this.WakelockPlusApiCompanion.ColorUtilsCompanion();
            int i3 = 1 / 0;
        }
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$q3TnkF-uAKpjLpuCn31rILa5jYg, reason: not valid java name */
    public static /* synthetic */ Unit m85$r8$lambda$q3TnkFuAKpjLpuCn31rILa5jYg(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils();
        int i4 = ToggleMessageCompanion + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$MhmlLxxnxj-jm8CbcaisgQg1HJI, reason: not valid java name */
    public static /* synthetic */ Unit m84$r8$lambda$MhmlLxxnxjjm8CbcaisgQg1HJI(CustomApplicationFlutterEventbusImpl customApplicationFlutterEventbusImpl, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(customApplicationFlutterEventbusImpl);
        int i4 = ToggleMessageCompanion + 53;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$KP9-jMwI8qAfljy1WZvl9bfjSsw, reason: not valid java name */
    public static /* synthetic */ void m83$r8$lambda$KP9jMwI8qAfljy1WZvl9bfjSsw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$HCKrIwJJt0Kii2PMGLUIr-Fr2us, reason: not valid java name */
    public static /* synthetic */ void m82$r8$lambda$HCKrIwJJt0Kii2PMGLUIrFr2us(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = Messages_gKt + 117;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
