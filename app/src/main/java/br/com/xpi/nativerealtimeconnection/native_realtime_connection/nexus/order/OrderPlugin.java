package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import android.os.Handler;
import android.os.Looper;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderSession;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0002!\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "FlutterError", "", "IsEnabledMessage", "(ILio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtilsCompanion", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtils", "ToggleMessageCompanion", "", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin$PendingSubscription;", "ToggleMessage", "Ljava/util/List;", "Companion", "PendingSubscription"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, OrderPlugin> ColorUtils = new LinkedHashMap();

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final List<PendingSubscription> ToggleMessageCompanion = new ArrayList();
    private final AtomicBoolean ColorUtilsCompanion = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final AtomicBoolean IsEnabledMessage = new AtomicBoolean(false);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AtomicBoolean ColorUtils = new AtomicBoolean(false);

    public static final /* synthetic */ void IsEnabledMessageCompanion(OrderPlugin orderPlugin, String str, String str2, Object obj) {
        synchronized (orderPlugin.ToggleMessageCompanion) {
            Iterator<T> it = orderPlugin.ToggleMessageCompanion.iterator();
            while (it.hasNext()) {
                MethodChannel.Result result = ((PendingSubscription) it.next()).IsEnabledMessage;
                if (result != null) {
                    result.error(str, str2, obj);
                }
            }
            orderPlugin.ToggleMessageCompanion.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ void WakelockPlusApiCompanion(OrderPlugin orderPlugin) {
        List<PendingSubscription> list;
        synchronized (orderPlugin.ToggleMessageCompanion) {
            list = CollectionsKt.toList(orderPlugin.ToggleMessageCompanion);
            orderPlugin.ToggleMessageCompanion.clear();
            Unit unit = Unit.INSTANCE;
        }
        for (PendingSubscription pendingSubscription : list) {
            if (pendingSubscription.ColorUtils) {
                orderPlugin.ColorUtilsCompanion(pendingSubscription.ColorUtilsCompanion, pendingSubscription.IsEnabledMessage);
            } else {
                orderPlugin.IsEnabledMessage(pendingSubscription.ColorUtilsCompanion, pendingSubscription.IsEnabledMessage);
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00068\u0007¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin$PendingSubscription;", "", "", "p0", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "p2", "<init>", "(ILio/flutter/plugin/common/MethodChannel$Result;Z)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "ColorUtilsCompanion", "Lio/flutter/plugin/common/MethodChannel$Result;", "IsEnabledMessage", "I"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final /* data */ class PendingSubscription {
        final boolean ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final MethodChannel.Result IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final int ColorUtilsCompanion;

        public PendingSubscription(int i, MethodChannel.Result result, boolean z) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = result;
            this.ColorUtils = z;
        }

        public /* synthetic */ PendingSubscription(int i, MethodChannel.Result result, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, result, (i2 & 4) != 0 ? false : z);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PendingSubscription(ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        public final int hashCode() {
            int i = this.ColorUtilsCompanion;
            MethodChannel.Result result = this.IsEnabledMessage;
            int iHashCode = result == null ? 0 : result.hashCode();
            boolean z = this.ColorUtils;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return (((i * 31) + iHashCode) * 31) + r2;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof PendingSubscription)) {
                return false;
            }
            PendingSubscription pendingSubscription = (PendingSubscription) p0;
            return this.ColorUtilsCompanion == pendingSubscription.ColorUtilsCompanion && Intrinsics.areEqual(this.IsEnabledMessage, pendingSubscription.IsEnabledMessage) && this.ColorUtils == pendingSubscription.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin$Companion;", "", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin;", "IsEnabledMessage", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderPlugin;", "", "", "ColorUtils", "Ljava/util/Map;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static OrderPlugin IsEnabledMessage(FlutterPlugin.FlutterPluginBinding p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int iHashCode = p0.hashCode();
            Map map = OrderPlugin.ColorUtils;
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object orderPlugin = map.get(numValueOf);
            if (orderPlugin == null) {
                orderPlugin = new OrderPlugin();
                map.put(numValueOf, orderPlugin);
            }
            return (OrderPlugin) orderPlugin;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0.hashCode();
        this.IsEnabledMessageCompanion = new MethodChannel(p0.getBinaryMessenger(), "nexus_order_signal_r");
        OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
        OrderDataSourceNative orderDataSourceNativeFlutterError = OrderDataSourceNative.Companion.FlutterError();
        int i = this.FlutterError;
        MethodChannel methodChannel = this.IsEnabledMessageCompanion;
        MethodChannel methodChannel2 = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        Intrinsics.checkNotNullParameter(methodChannel, "");
        orderDataSourceNativeFlutterError.Messages_gKt.put(Integer.valueOf(i), new OrderSession(methodChannel));
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Registered channel for engine: ");
        sb.append(i);
        nativeRealtimeLogger.ColorUtils(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i);
        OrderDataSourceNative.Companion companion2 = OrderDataSourceNative.INSTANCE;
        OrderDataSourceNative orderDataSourceNativeFlutterError2 = OrderDataSourceNative.Companion.FlutterError();
        int i2 = this.FlutterError;
        MethodChannel methodChannel3 = this.IsEnabledMessageCompanion;
        if (methodChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel3 = null;
        }
        Intrinsics.checkNotNullParameter(methodChannel3, "");
        orderDataSourceNativeFlutterError2.WakelockPlusApiCompanion.put(Integer.valueOf(i2), new OrderSession(methodChannel3));
        NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb2 = new StringBuilder("Registered status channel for engine: ");
        sb2.append(i2);
        nativeRealtimeLogger2.ColorUtils(sb2.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i2);
        NativeRealtimeLogger nativeRealtimeLogger3 = NativeRealtimeLogger.ColorUtilsCompanion;
        NativeRealtimeLogger.LogContext logContext = NativeRealtimeLogger.LogContext.ORDER;
        int i3 = this.FlutterError;
        MethodChannel methodChannel4 = this.IsEnabledMessageCompanion;
        if (methodChannel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel4 = null;
        }
        nativeRealtimeLogger3.IsEnabledMessage(logContext, i3, methodChannel4);
        final NativeRealtimeLogger.LogContext logContext2 = NativeRealtimeLogger.LogContext.ORDER;
        NativeRealtimeLogger nativeRealtimeLogger4 = NativeRealtimeLogger.ColorUtilsCompanion;
        if (!NativeRealtimeLogger.ColorUtils(logContext2)) {
            if (this.IsEnabledMessage.compareAndSet(false, true)) {
                NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessage(NativeRealtimeLogger.LogContext.ORDER, false, false, true);
                this.IsEnabledMessage.set(false);
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        OrderPlugin.IsEnabledMessage(logContext2, this);
                    }
                }, 1000L);
            }
        }
        MethodChannel methodChannel5 = this.IsEnabledMessageCompanion;
        if (methodChannel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            methodChannel2 = methodChannel5;
        }
        methodChannel2.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.hashCode() == this.FlutterError) {
            NativeRealtimeLogger.ColorUtilsCompanion.ColorUtils("OrderPlugin detached from engine", "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.FlutterError);
            OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
            OrderDataSourceNative orderDataSourceNativeFlutterError = OrderDataSourceNative.Companion.FlutterError();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNativeFlutterError.ColorUtils, null, null, new OrderDataSourceNative$unregisterChannel$1(orderDataSourceNativeFlutterError, this.FlutterError, null), 3, null);
            OrderDataSourceNative.Companion companion2 = OrderDataSourceNative.INSTANCE;
            OrderDataSourceNative orderDataSourceNativeFlutterError2 = OrderDataSourceNative.Companion.FlutterError();
            int i = this.FlutterError;
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Unregistering status channel for engine: ");
            sb.append(i);
            nativeRealtimeLogger.ColorUtils(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNativeFlutterError2.ColorUtils, null, null, new OrderDataSourceNative$unregisterStatusChannel$1(orderDataSourceNativeFlutterError2, i, null), 3, null);
            NativeRealtimeLogger.ColorUtilsCompanion.ColorUtils(NativeRealtimeLogger.LogContext.ORDER, this.FlutterError);
            MethodChannel methodChannel = this.IsEnabledMessageCompanion;
            if (methodChannel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                methodChannel = null;
            }
            methodChannel.setMethodCallHandler(null);
            ColorUtils.remove(Integer.valueOf(this.FlutterError));
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String str = p0.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1760592934:
                    if (str.equals("subscribeToOrderChannel")) {
                        FlutterError();
                        Integer num = (Integer) p0.argument("sessionId");
                        if (num == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session ID", null);
                            return;
                        }
                        int iIntValue = num.intValue();
                        String str2 = (String) p0.argument("sessionAccount");
                        if (str2 == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session account", null);
                            return;
                        }
                        OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
                        OrderDataSourceNative.Companion.FlutterError().ColorUtilsCompanion(str2);
                        OrderDataSourceNative.Companion companion2 = OrderDataSourceNative.INSTANCE;
                        if (OrderDataSourceNative.Companion.FlutterError().ToggleMessage.ColorUtilsCompanion()) {
                            IsEnabledMessage(iIntValue, p1);
                            return;
                        }
                        synchronized (this.ToggleMessageCompanion) {
                            this.ToggleMessageCompanion.add(new PendingSubscription(iIntValue, p1, false, 4, null));
                        }
                        if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    OrderPlugin.IsEnabledMessageCompanion(this.FlutterError);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    break;
                case -366736795:
                    if (str.equals("disposeStatusSession")) {
                        Integer num2 = (Integer) p0.argument("sessionId");
                        if (num2 == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session ID", null);
                            return;
                        }
                        int iIntValue2 = num2.intValue();
                        OrderDataSourceNative.Companion companion3 = OrderDataSourceNative.INSTANCE;
                        OrderDataSourceNative orderDataSourceNativeFlutterError = OrderDataSourceNative.Companion.FlutterError();
                        int i = this.FlutterError;
                        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                        StringBuilder sb = new StringBuilder("Disposing status session: ");
                        sb.append(iIntValue2);
                        sb.append(" for engine: ");
                        sb.append(i);
                        nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i);
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNativeFlutterError.ColorUtils, null, null, new OrderDataSourceNative$disposeStatusSession$1(orderDataSourceNativeFlutterError, i, iIntValue2, null), 3, null);
                        p1.success(Boolean.TRUE);
                        return;
                    }
                    break;
                case 505586471:
                    if (str.equals("disposeOrderSession")) {
                        Integer num3 = (Integer) p0.argument("sessionId");
                        if (num3 == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session ID", null);
                            return;
                        }
                        int iIntValue3 = num3.intValue();
                        NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
                        StringBuilder sb2 = new StringBuilder("Disposing order session: ");
                        sb2.append(iIntValue3);
                        nativeRealtimeLogger2.FlutterError(sb2.toString(), "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.FlutterError);
                        OrderDataSourceNative.Companion companion4 = OrderDataSourceNative.INSTANCE;
                        OrderDataSourceNative orderDataSourceNativeFlutterError2 = OrderDataSourceNative.Companion.FlutterError();
                        int i2 = this.FlutterError;
                        NativeRealtimeLogger nativeRealtimeLogger3 = NativeRealtimeLogger.ColorUtilsCompanion;
                        StringBuilder sb3 = new StringBuilder("Disposing order session: ");
                        sb3.append(iIntValue3);
                        sb3.append(" for engine: ");
                        sb3.append(i2);
                        nativeRealtimeLogger3.ColorUtils(sb3.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i2);
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNativeFlutterError2.ColorUtils, null, null, new OrderDataSourceNative$disposeSession$1(orderDataSourceNativeFlutterError2, i2, iIntValue3, null), 3, null);
                        p1.success(Boolean.TRUE);
                        return;
                    }
                    break;
                case 1927615048:
                    if (str.equals("subscribeToOrderStatusChannel")) {
                        FlutterError();
                        Integer num4 = (Integer) p0.argument("sessionId");
                        if (num4 == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session ID", null);
                            return;
                        }
                        int iIntValue4 = num4.intValue();
                        String str3 = (String) p0.argument("sessionAccount");
                        if (str3 == null) {
                            p1.error("INVALID_ARGUMENTS", "Invalid session account", null);
                            return;
                        }
                        NativeRealtimeLogger nativeRealtimeLogger4 = NativeRealtimeLogger.ColorUtilsCompanion;
                        StringBuilder sb4 = new StringBuilder("Subscribing to order status channel: ");
                        sb4.append(iIntValue4);
                        nativeRealtimeLogger4.FlutterError(sb4.toString(), "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.FlutterError);
                        OrderDataSourceNative.Companion companion5 = OrderDataSourceNative.INSTANCE;
                        OrderDataSourceNative.Companion.FlutterError().ColorUtilsCompanion(str3);
                        OrderDataSourceNative.Companion companion6 = OrderDataSourceNative.INSTANCE;
                        if (OrderDataSourceNative.Companion.FlutterError().ToggleMessage.ColorUtilsCompanion()) {
                            ColorUtilsCompanion(iIntValue4, p1);
                            return;
                        }
                        synchronized (this.ToggleMessageCompanion) {
                            this.ToggleMessageCompanion.add(new PendingSubscription(iIntValue4, p1, true));
                        }
                        if (this.ColorUtilsCompanion.compareAndSet(false, true)) {
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    OrderPlugin.IsEnabledMessageCompanion(this.FlutterError);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        p1.notImplemented();
    }

    private final void ColorUtilsCompanion(int p0, MethodChannel.Result p1) {
        try {
            OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
            OrderDataSourceNative.Companion.FlutterError().IsEnabledMessage(this.FlutterError, p0);
            if (p1 != null) {
                p1.success(Boolean.TRUE);
            }
        } catch (Exception e) {
            if (p1 != null) {
                p1.error("CONNECTION_ERROR", e.getMessage(), null);
            }
        }
    }

    private final void IsEnabledMessage(int p0, MethodChannel.Result p1) {
        try {
            OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
            OrderDataSourceNative.Companion.FlutterError().IsEnabledMessageCompanion(this.FlutterError, p0);
            OrderDataSourceNative.Companion companion2 = OrderDataSourceNative.INSTANCE;
            OrderDataSourceNative.Companion.FlutterError().ToggleMessage.IsEnabledMessage();
            if (p1 != null) {
                p1.success(Boolean.TRUE);
            }
        } catch (Exception e) {
            if (p1 != null) {
                p1.error("CONNECTION_ERROR", e.getMessage(), null);
            }
        }
    }

    private final void FlutterError() {
        if (this.ColorUtils.get()) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                OrderPlugin.IsEnabledMessage(this.ColorUtils);
            }
        });
    }

    public static /* synthetic */ void IsEnabledMessage(NativeRealtimeLogger.LogContext logContext, OrderPlugin orderPlugin) {
        Intrinsics.checkNotNullParameter(logContext, "");
        Intrinsics.checkNotNullParameter(orderPlugin, "");
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        if (NativeRealtimeLogger.ColorUtils(logContext)) {
            return;
        }
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessage(NativeRealtimeLogger.LogContext.ORDER, false, false, true);
        orderPlugin.IsEnabledMessage.set(false);
    }

    public static /* synthetic */ void IsEnabledMessage(final OrderPlugin orderPlugin) {
        Intrinsics.checkNotNullParameter(orderPlugin, "");
        MethodChannel methodChannel = orderPlugin.IsEnabledMessageCompanion;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.invokeMethod("setupOrdersLogsConfig", null, new MethodChannel.Result() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$requestLogsConfiguration$1$1
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void notImplemented() {
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void success(Object p0) {
                Map map;
                OrderPlugin orderPlugin2;
                try {
                    if (p0 instanceof Map) {
                        try {
                            map = (Map) p0;
                        } catch (Exception e) {
                            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                            NativeRealtimeLogger.ColorUtilsCompanion("Error processing logs configuration", ExceptionsKt.stackTraceToString(e), "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.IsEnabledMessage.FlutterError);
                            OrderPlugin.ColorUtilsCompanion(this.IsEnabledMessage);
                        }
                    } else {
                        map = null;
                    }
                    if (map == null) {
                        OrderPlugin$requestLogsConfiguration$1$1 orderPlugin$requestLogsConfiguration$1$1 = this;
                        OrderPlugin.ColorUtilsCompanion(this.IsEnabledMessage);
                        orderPlugin2 = this.IsEnabledMessage;
                        orderPlugin2.IsEnabledMessage.set(false);
                        this.IsEnabledMessage.ColorUtils.set(true);
                    }
                    Object obj = map.get("debugLogsEnabled");
                    boolean zAreEqual = Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE);
                    Object obj2 = map.get("infoLogsEnabled");
                    boolean zAreEqual2 = Intrinsics.areEqual(obj2 instanceof Boolean ? (Boolean) obj2 : null, Boolean.TRUE);
                    Object obj3 = map.get("connectionLogsEnabled");
                    NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessage(NativeRealtimeLogger.LogContext.ORDER, zAreEqual, zAreEqual2, Intrinsics.areEqual(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boolean.TRUE));
                    NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
                    StringBuilder sb = new StringBuilder("Logs configuration applied: debugEnabled=");
                    sb.append(zAreEqual);
                    nativeRealtimeLogger2.FlutterError(sb.toString(), "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.IsEnabledMessage.FlutterError);
                    orderPlugin2 = this.IsEnabledMessage;
                    orderPlugin2.IsEnabledMessage.set(false);
                    this.IsEnabledMessage.ColorUtils.set(true);
                } catch (Throwable th) {
                    this.IsEnabledMessage.IsEnabledMessage.set(false);
                    this.IsEnabledMessage.ColorUtils.set(true);
                    throw th;
                }
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void error(String p0, String p1, Object p2) {
                Intrinsics.checkNotNullParameter(p0, "");
                NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Failed to get logs configuration: ");
                sb.append(p1);
                NativeRealtimeLogger.ColorUtilsCompanion(sb.toString(), p0, "OrderPlugin", NativeRealtimeLogger.LogContext.ORDER, this.IsEnabledMessage.FlutterError);
                OrderPlugin.ColorUtilsCompanion(this.IsEnabledMessage);
                this.IsEnabledMessage.IsEnabledMessage.set(false);
                this.IsEnabledMessage.ColorUtils.set(true);
            }
        });
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(final OrderPlugin orderPlugin) {
        Intrinsics.checkNotNullParameter(orderPlugin, "");
        MethodChannel methodChannel = orderPlugin.IsEnabledMessageCompanion;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.invokeMethod("setupOrdersConnectionSettings", null, new MethodChannel.Result() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin$requestConnectionSettings$1$1
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void success(Object p0) {
                try {
                    Map map = p0 instanceof Map ? (Map) p0 : null;
                    if (map == null) {
                        OrderPlugin orderPlugin2 = this.FlutterError;
                        OrderPlugin$requestConnectionSettings$1$1 orderPlugin$requestConnectionSettings$1$1 = this;
                        OrderPlugin.IsEnabledMessageCompanion(orderPlugin2, "INVALID_SETTINGS", "Invalid settings format returned", null);
                        orderPlugin2.ColorUtilsCompanion.set(false);
                        return;
                    }
                    Object obj = map.get("url");
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "";
                    }
                    Object obj2 = map.get("token");
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    String str3 = str2 != null ? str2 : "";
                    Object obj3 = map.get("headers");
                    Map mapEmptyMap = obj3 instanceof Map ? (Map) obj3 : null;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    OrderConnectionSettings orderConnectionSettings = new OrderConnectionSettings(str, mapEmptyMap, str3);
                    OrderDataSourceNative.Companion companion = OrderDataSourceNative.INSTANCE;
                    OrderDataSourceNative.Companion.FlutterError().ToggleMessage.IsEnabledMessageCompanion = orderConnectionSettings;
                    OrderPlugin.WakelockPlusApiCompanion(this.FlutterError);
                    this.FlutterError.ColorUtilsCompanion.set(false);
                } catch (Exception e) {
                    OrderPlugin orderPlugin3 = this.FlutterError;
                    StringBuilder sb = new StringBuilder("Error processing settings: ");
                    sb.append(e.getMessage());
                    OrderPlugin.IsEnabledMessageCompanion(orderPlugin3, "SETTINGS_ERROR", sb.toString(), null);
                    this.FlutterError.ColorUtilsCompanion.set(false);
                }
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void error(String p0, String p1, Object p2) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.FlutterError.ColorUtilsCompanion.set(false);
                OrderPlugin.IsEnabledMessageCompanion(this.FlutterError, p0, p1, p2);
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void notImplemented() {
                this.FlutterError.ColorUtilsCompanion.set(false);
                OrderPlugin.IsEnabledMessageCompanion(this.FlutterError, "NOT_IMPLEMENTED", "setupOrdersConnectionSettings not implemented", null);
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(OrderPlugin orderPlugin) {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessage(NativeRealtimeLogger.LogContext.ORDER, false, false, true);
        orderPlugin.IsEnabledMessage.set(false);
    }
}
