package br.com.xpinc.mobile.commons.flutter.channel;

import br.com.xpinc.mobile.facade.BaseEventChannel;
import io.flutter.plugin.common.EventChannel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.full.KClasses;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "", "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", "", "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1 implements EventChannel.StreamHandler {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 $listener;
    final /* synthetic */ BaseEventChannel $this_run;
    final /* synthetic */ FlutterChannelConfigurationManagerImpl this$0;

    FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1(BaseEventChannel baseEventChannel, FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl, FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1) {
        this.$this_run = baseEventChannel;
        this.this$0 = flutterChannelConfigurationManagerImpl;
        this.$listener = flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object arguments, final EventChannel.EventSink events) {
        Object next;
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = KClasses.getDeclaredFunctions(Reflection.getOrCreateKotlinClass(this.$this_run.getClass())).iterator();
        while (true) {
            if (!it.hasNext()) {
                int i4 = FlutterError + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                next = null;
                break;
            }
            int i6 = FlutterError + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            next = it.next();
            if (Intrinsics.areEqual(((KFunction) next).getName(), "eventListener")) {
                break;
            }
        }
        KFunction kFunction = (KFunction) next;
        if (kFunction != null) {
            FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl = this.this$0;
            BaseEventChannel baseEventChannel = this.$this_run;
            final FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 = this.$listener;
            FlutterChannelConfigurationManagerImpl.access$getListeners$p(flutterChannelConfigurationManagerImpl).put(baseEventChannel.getEventChannelName(), flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1);
            kFunction.call(baseEventChannel, new Function1() { // from class: br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i8 = 2 % 2;
                    int i9 = ColorUtils + 17;
                    ColorUtilsCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$12 = flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1;
                    if (i10 != 0) {
                        return FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1.$r8$lambda$skmduoxTh1omHU_0tcBL_5zADWs(flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$12, events, obj);
                    }
                    FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1.$r8$lambda$skmduoxTh1omHU_0tcBL_5zADWs(flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$12, events, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
        }
    }

    private static final Unit onListen$lambda$2$lambda$1(FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1, EventChannel.EventSink eventSink, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1.onEvent(obj, eventSink);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1.onEvent(obj, eventSink);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object arguments) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterChannelConfigurationManagerImpl.access$getListeners$p(this.this$0).remove(this.$this_run.getEventChannelName());
            return;
        }
        FlutterChannelConfigurationManagerImpl.access$getListeners$p(this.this$0).remove(this.$this_run.getEventChannelName());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$skmduoxTh1omHU_0tcBL_5zADWs(FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1 flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1, EventChannel.EventSink eventSink, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnListen$lambda$2$lambda$1 = onListen$lambda$2$lambda$1(flutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1, eventSink, obj);
        int i4 = IsEnabledMessageCompanion + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return unitOnListen$lambda$2$lambda$1;
    }
}
