package br.com.xpinc.mobile.commons.session.eventbus;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class EventbusImpl_Factory implements Factory<EventbusImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final EventbusImpl_Factory IsEnabledMessage = new EventbusImpl_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        EventbusImpl eventbusImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 115;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 96 / 0;
        }
        return eventbusImplIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static EventbusImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        EventbusImpl eventbusImpl = new EventbusImpl();
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return eventbusImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EventbusImpl_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EventbusImpl_Factory eventbusImpl_Factory = IsEnabledMessage;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return eventbusImpl_Factory;
        }
        throw null;
    }
}
