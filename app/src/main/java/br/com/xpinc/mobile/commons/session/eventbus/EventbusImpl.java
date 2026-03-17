package br.com.xpinc.mobile.commons.session.eventbus;

import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0002\u0010\u0007J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\b2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/eventbus/EventbusImpl;", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "<init>", "()V", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/mobile/commons/session/eventbus/model/EventbusData;", "p0", "(Lio/reactivex/subjects/BehaviorSubject;)V", "", "", "", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/util/Map;)V", "Lio/reactivex/Observable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "ColorUtils", "()Lio/reactivex/Flowable;", "Lio/reactivex/subjects/BehaviorSubject;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventbusImpl implements Eventbus {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private BehaviorSubject<EventbusData> FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    @Inject
    public EventbusImpl() {
        BehaviorSubject behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this(behaviorSubjectFlutterError);
    }

    private EventbusImpl(BehaviorSubject<EventbusData> behaviorSubject) {
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        this.FlutterError = behaviorSubject;
    }

    @Override // br.com.xpinc.mobile.commons.session.eventbus.Eventbus
    public final void ColorUtilsCompanion(String p0, Map<String, ? extends Object> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.onNext(new EventbusData(p0, p1));
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean FlutterError(String str, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(eventbusData, "");
        boolean zAreEqual = Intrinsics.areEqual(eventbusData.getEvent(), str);
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    private static final boolean FlutterError(Function1 function1, Object obj) {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
            int i3 = 16 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        }
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.mobile.commons.session.eventbus.Eventbus
    public final Observable<EventbusData> IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BehaviorSubject<EventbusData> behaviorSubject = this.FlutterError;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.eventbus.EventbusImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(EventbusImpl.IsEnabledMessageCompanion(p0, (EventbusData) obj));
                int i5 = IsEnabledMessageCompanion + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolValueOf;
            }
        };
        Observable<EventbusData> observableDistinctUntilChanged = behaviorSubject.filter(new Predicate() { // from class: br.com.xpinc.mobile.commons.session.eventbus.EventbusImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 101;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                boolean zIsEnabledMessage = EventbusImpl.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 63;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 99 / 0;
                }
                return zIsEnabledMessage;
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "");
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return observableDistinctUntilChanged;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.eventbus.Eventbus
    public final Flowable<EventbusData> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Flowable<EventbusData> flowableDistinctUntilChanged = this.FlutterError.toFlowable(BackpressureStrategy.LATEST).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(flowableDistinctUntilChanged, "");
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return flowableDistinctUntilChanged;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(String str, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(str, eventbusData);
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return zFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(function1, obj);
        }
        FlutterError(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
