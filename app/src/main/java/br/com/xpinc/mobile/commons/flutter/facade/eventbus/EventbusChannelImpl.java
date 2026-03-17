package br.com.xpinc.mobile.commons.flutter.facade.eventbus;

import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelFacade;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelImpl;", "Lbr/com/xpinc/mobile/commons/flutter/facade/eventbus/EventbusChannelFacade;", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "eventbus", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lio/reactivex/Scheduler;", "mainScheduler", "<init>", "(Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;)V", "", "onDestroy$facade_release", "()V", "Lkotlin/Function1;", "", "callback", "eventListener", "(Lkotlin/jvm/functions/Function1;)V", "", "event", "", "value", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "getMainScheduler", "()Lio/reactivex/Scheduler;", "Lio/reactivex/disposables/Disposable;", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable$facade_release", "()Lio/reactivex/disposables/Disposable;", "setDisposable$facade_release", "(Lio/reactivex/disposables/Disposable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventbusChannelImpl implements EventbusChannelFacade {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private Disposable disposable;
    private final Eventbus eventbus;
    private final Scheduler mainScheduler;
    private final IReporter reporter;

    @Inject
    public EventbusChannelImpl(Eventbus eventbus, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(eventbus, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        this.eventbus = eventbus;
        this.reporter = iReporter;
        this.mainScheduler = scheduler;
    }

    @Override // br.com.xpinc.mobile.facade.EventbusChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String channelName = EventbusChannelFacade.DefaultImpls.getChannelName(this);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return channelName;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.EventbusChannel, br.com.xpinc.mobile.facade.BaseEventChannel
    public final String getEventChannelName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return EventbusChannelFacade.DefaultImpls.getEventChannelName(this);
        }
        EventbusChannelFacade.DefaultImpls.getEventChannelName(this);
        throw null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy$facade_release() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Disposable disposable = this.disposable;
        if (disposable != null) {
            int i5 = i2 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            disposable.dispose();
        }
        this.disposable = null;
    }

    private static final void eventListener$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 4 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.facade.event.FacadeEventChannel
    public final void eventListener(final Function1<Object, Unit> callback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(callback, "");
        Flowable<EventbusData> flowableObserveOn = this.eventbus.ColorUtils().observeOn(this.mainScheduler);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$UC_iFggkgPYilVIFe3OhOX3gsjY = EventbusChannelImpl.$r8$lambda$UC_iFggkgPYilVIFe3OhOX3gsjY(callback, (EventbusData) obj);
                int i5 = IsEnabledMessageCompanion + 123;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit$r8$lambda$UC_iFggkgPYilVIFe3OhOX3gsjY;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super EventbusData> consumer = new Consumer() { // from class: br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                EventbusChannelImpl.m469$r8$lambda$jwLWYKdpOjDIptVHQbc0bx5GM0(function1, obj);
                if (i4 == 0) {
                    int i5 = 41 / 0;
                }
            }
        };
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.reporter);
        this.disposable = flowableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                EventbusChannelImpl.m468$r8$lambda$3FGMK2RQSBdccWWAqwcuZ6Hzw(anonymousClass2, obj);
                int i5 = FlutterError + 5;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.flutter.facade.eventbus.EventbusChannelImpl$eventListener$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            invoke2(th);
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return unit;
            }
            throw null;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(th, "");
                ((IReporter) this.receiver).FlutterError(th);
            } else {
                Intrinsics.checkNotNullParameter(th, "");
                ((IReporter) this.receiver).FlutterError(th);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        AnonymousClass2(Object obj) {
            super(1, obj, IReporter.class, "logErrorEvent", "logErrorEvent(Ljava/lang/Throwable;)V", 0);
        }
    }

    private static final Unit eventListener$lambda$0(Function1 function1, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(eventbusData.toMap());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void eventListener$lambda$2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtils + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.facade.EventbusChannel
    public final void sendEvent(String event, Map<String, ? extends Object> value) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(event, "");
        this.eventbus.ColorUtilsCompanion(event, value);
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDisposable$facade_release(Disposable disposable) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.disposable = disposable;
        if (i4 == 0) {
            int i5 = 58 / 0;
        }
        int i6 = i3 + 121;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final Scheduler getMainScheduler() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Scheduler scheduler = this.mainScheduler;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }

    public final Disposable getDisposable$facade_release() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Disposable disposable = this.disposable;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return disposable;
    }

    /* JADX INFO: renamed from: $r8$lambda$jwLWYKdpOjDIptVHQbc-0bx5GM0, reason: not valid java name */
    public static /* synthetic */ void m469$r8$lambda$jwLWYKdpOjDIptVHQbc0bx5GM0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        eventListener$lambda$1(function1, obj);
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$UC_iFggkgPYilVIFe3OhOX3gsjY(Function1 function1, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return eventListener$lambda$0(function1, eventbusData);
        }
        eventListener$lambda$0(function1, eventbusData);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$-3FGMK2RQSBdccWWAqw-cuZ6Hzw, reason: not valid java name */
    public static /* synthetic */ void m468$r8$lambda$3FGMK2RQSBdccWWAqwcuZ6Hzw(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        eventListener$lambda$2(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
