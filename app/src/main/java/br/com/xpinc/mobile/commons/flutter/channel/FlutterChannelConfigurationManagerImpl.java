package br.com.xpinc.mobile.commons.flutter.channel;

import br.com.xpinc.mobile.facade.BaseChannel;
import br.com.xpinc.mobile.facade.BaseEventChannel;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001!BW\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002\u0012%\u0010\t\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J3\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0012\u001a\u00020\u00042\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR3\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR3\u0010\t\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl;", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "", "Ljava/lang/Class;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "channelsMap", "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "eventChannelsMap", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "", "registerMethodChannels", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "registerEventChannels", "baseChannel", "Lkotlin/reflect/KFunction;", "function", "Lio/flutter/plugin/common/MethodCall;", "call", "", "", "normalizeParameters", "(Lbr/com/xpinc/mobile/facade/BaseChannel;Lkotlin/reflect/KFunction;Lio/flutter/plugin/common/MethodCall;)[Ljava/lang/Object;", "Ljava/util/Map;", "Ljava/util/HashMap;", "", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl$EventListener;", "listeners", "Ljava/util/HashMap;", "EventListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterChannelConfigurationManagerImpl implements FlutterChannelConfigurationManager {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Map<Class<? extends BaseChannel>, Provider<BaseChannel>> channelsMap;
    private final Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>> eventChannelsMap;
    private final HashMap<String, EventListener> listeners;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bb\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManagerImpl$EventListener;", "", "event", "Lio/flutter/plugin/common/EventChannel$EventSink;", "sink", "", "onEvent", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    interface EventListener {
        void onEvent(Object event, EventChannel.EventSink sink);
    }

    @Inject
    public FlutterChannelConfigurationManagerImpl(Map<Class<? extends BaseChannel>, Provider<BaseChannel>> map, Map<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>> map2) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(map2, "");
        this.channelsMap = map;
        this.eventChannelsMap = map2;
        this.listeners = new HashMap<>();
    }

    public static final /* synthetic */ HashMap access$getListeners$p(FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        HashMap<String, EventListener> map = flutterChannelConfigurationManagerImpl.listeners;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return map;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager
    public final void registerMethodChannels(FlutterEngine flutterEngine) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterEngine, "");
        Iterator<Map.Entry<Class<? extends BaseChannel>, Provider<BaseChannel>>> it = this.channelsMap.entrySet().iterator();
        while (it.hasNext()) {
            final BaseChannel baseChannel = it.next().getValue().get();
            new MethodChannel(flutterEngine.getDartExecutor(), baseChannel.getChannelName()).setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
                public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 11;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    BaseChannel baseChannel2 = baseChannel;
                    if (i6 != 0) {
                        FlutterChannelConfigurationManagerImpl.$r8$lambda$zldeWmNtuUUXUe1n3axzafbGKJQ(baseChannel2, this, methodCall, result);
                        return;
                    }
                    FlutterChannelConfigurationManagerImpl.$r8$lambda$zldeWmNtuUUXUe1n3axzafbGKJQ(baseChannel2, this, methodCall, result);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0063, code lost:
    
        r2 = (kotlin.reflect.KFunction) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0065, code lost:
    
        if (r2 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006b, code lost:
    
        if (r9.arguments == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006d, code lost:
    
        r1 = br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.IsEnabledMessage + 35;
        br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.ColorUtilsCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0076, code lost:
    
        if ((r1 % 2) != 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0078, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r7);
        r7 = r8.normalizeParameters(r7, r2, r9);
        r7 = r2.call(java.util.Arrays.copyOf(r7, r7.length));
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0089, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r7);
        r7 = r8.normalizeParameters(r7, r2, r9);
        r2.call(java.util.Arrays.copyOf(r7, r7.length));
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x009b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x009c, code lost:
    
        r7 = r2.call(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a7, code lost:
    
        if ((!(r7 instanceof kotlin.Unit)) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a9, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00aa, code lost:
    
        if (r7 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ac, code lost:
    
        r8 = br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.ColorUtilsCompanion + 9;
        br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.IsEnabledMessage = r8 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00b5, code lost:
    
        if ((r8 % 2) != 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b7, code lost:
    
        r10.success(r7);
        r7 = 93 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00be, code lost:
    
        r10.success(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c2, code lost:
    
        r10.success(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c6, code lost:
    
        r10.notImplemented();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00c9, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void registerMethodChannels$lambda$6$lambda$5$lambda$4(br.com.xpinc.mobile.facade.BaseChannel r7, br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl r8, io.flutter.plugin.common.MethodCall r9, io.flutter.plugin.common.MethodChannel.Result r10) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl.registerMethodChannels$lambda$6$lambda$5$lambda$4(br.com.xpinc.mobile.facade.BaseChannel, br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManagerImpl, io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager
    public final void registerEventChannels(FlutterEngine flutterEngine) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(flutterEngine, "");
        Iterator<Map.Entry<Class<? extends BaseEventChannel>, Provider<BaseEventChannel>>> it = this.eventChannelsMap.entrySet().iterator();
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            BaseEventChannel baseEventChannel = it.next().getValue().get();
            new EventChannel(flutterEngine.getDartExecutor(), baseEventChannel.getEventChannelName()).setStreamHandler(new FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$1(baseEventChannel, this, new FlutterChannelConfigurationManagerImpl$registerEventChannels$1$1$listener$1()));
        }
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final Object[] normalizeParameters(BaseChannel baseChannel, KFunction<?> function, MethodCall call) {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(baseChannel);
        Object obj = call.arguments;
        Intrinsics.checkNotNull(obj, "");
        HashMap map = (HashMap) obj;
        for (KParameter kParameter : function.getParameters()) {
            Object obj2 = map.get(kParameter.getName());
            if ((!StringsKt.isBlank(String.valueOf(obj2))) || obj2 == null) {
                String name = kParameter.getName();
                if (name != null) {
                    int i2 = ColorUtilsCompanion + 35;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    if (!StringsKt.isBlank(name)) {
                        int i4 = IsEnabledMessage + 1;
                        ColorUtilsCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            arrayList.add(obj2);
                            throw null;
                        }
                        arrayList.add(obj2);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    public static /* synthetic */ void $r8$lambda$zldeWmNtuUUXUe1n3axzafbGKJQ(BaseChannel baseChannel, FlutterChannelConfigurationManagerImpl flutterChannelConfigurationManagerImpl, MethodCall methodCall, MethodChannel.Result result) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        registerMethodChannels$lambda$6$lambda$5$lambda$4(baseChannel, flutterChannelConfigurationManagerImpl, methodCall, result);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
    }
}
