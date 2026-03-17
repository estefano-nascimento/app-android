package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteConnectionSettings;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\"#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0014\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0018\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "", "", "p2", "ColorUtils", "(ILjava/util/List;Lio/flutter/plugin/common/MethodChannel$Result;)V", "(ILio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Lio/flutter/plugin/common/MethodChannel;", "I", "FlutterError", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin$PendingSubscription;", "IsEnabledMessage", "Ljava/util/List;", "Companion", "PendingSubscription"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuotePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private MethodChannel ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, QuotePlugin> ColorUtilsCompanion = new LinkedHashMap();
    private final List<PendingSubscription> IsEnabledMessage = new ArrayList();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean(false);

    public static final /* synthetic */ void FlutterError(QuotePlugin quotePlugin) {
        synchronized (quotePlugin.IsEnabledMessage) {
            for (PendingSubscription pendingSubscription : quotePlugin.IsEnabledMessage) {
                try {
                    if (pendingSubscription.IsEnabledMessageCompanion) {
                        quotePlugin.ColorUtils(pendingSubscription.FlutterError, pendingSubscription.IsEnabledMessage);
                    } else {
                        quotePlugin.ColorUtils(pendingSubscription.FlutterError, pendingSubscription.ColorUtilsCompanion, pendingSubscription.IsEnabledMessage);
                    }
                } catch (Exception e) {
                    MethodChannel.Result result = pendingSubscription.IsEnabledMessage;
                    if (result != null) {
                        result.error("SUBSCRIPTION_ERROR", e.getMessage(), null);
                    }
                }
            }
            quotePlugin.IsEnabledMessage.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(QuotePlugin quotePlugin, String str) {
        synchronized (quotePlugin.IsEnabledMessage) {
            Iterator<T> it = quotePlugin.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                MethodChannel.Result result = ((PendingSubscription) it.next()).IsEnabledMessage;
                if (result != null) {
                    result.error("CONNECTION_SETTINGS_ERROR", str, null);
                }
            }
            quotePlugin.IsEnabledMessage.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin$PendingSubscription;", "", "", "p0", "", "", "p1", "Lio/flutter/plugin/common/MethodChannel$Result;", "p2", "", "p3", "<init>", "(ILjava/util/List;Lio/flutter/plugin/common/MethodChannel$Result;Z)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "IsEnabledMessageCompanion", "FlutterError", "Lio/flutter/plugin/common/MethodChannel$Result;", "IsEnabledMessage", "I", "Ljava/util/List;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final /* data */ class PendingSubscription {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final boolean IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final MethodChannel.Result IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final List<String> ColorUtilsCompanion;

        public PendingSubscription(int i, List<String> list, MethodChannel.Result result, boolean z) {
            Intrinsics.checkNotNullParameter(list, "");
            this.FlutterError = i;
            this.ColorUtilsCompanion = list;
            this.IsEnabledMessage = result;
            this.IsEnabledMessageCompanion = z;
        }

        public /* synthetic */ PendingSubscription(int i, List list, MethodChannel.Result result, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, list, result, (i2 & 8) != 0 ? false : z);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PendingSubscription(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3 */
        public final int hashCode() {
            int i = this.FlutterError;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            MethodChannel.Result result = this.IsEnabledMessage;
            int iHashCode2 = result == null ? 0 : result.hashCode();
            boolean z = this.IsEnabledMessageCompanion;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return (((((i * 31) + iHashCode) * 31) + iHashCode2) * 31) + r3;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof PendingSubscription)) {
                return false;
            }
            PendingSubscription pendingSubscription = (PendingSubscription) p0;
            return this.FlutterError == pendingSubscription.FlutterError && Intrinsics.areEqual(this.ColorUtilsCompanion, pendingSubscription.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, pendingSubscription.IsEnabledMessage) && this.IsEnabledMessageCompanion == pendingSubscription.IsEnabledMessageCompanion;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin$Companion;", "", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin;", "IsEnabledMessage", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuotePlugin;", "", "", "ColorUtilsCompanion", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static QuotePlugin IsEnabledMessage(FlutterPlugin.FlutterPluginBinding p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int iHashCode = p0.hashCode();
            Map map = QuotePlugin.ColorUtilsCompanion;
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object quotePlugin = map.get(numValueOf);
            if (quotePlugin == null) {
                quotePlugin = new QuotePlugin();
                map.put(numValueOf, quotePlugin);
            }
            return (QuotePlugin) quotePlugin;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0.hashCode();
        this.ColorUtils = new MethodChannel(p0.getBinaryMessenger(), "market_data_signal_r");
        QuoteDataSourceNative.Companion companion = QuoteDataSourceNative.INSTANCE;
        QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage = QuoteDataSourceNative.Companion.IsEnabledMessage();
        int i = this.FlutterError;
        MethodChannel methodChannel = this.ColorUtils;
        MethodChannel methodChannel2 = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        Intrinsics.checkNotNullParameter(methodChannel, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(quoteDataSourceNativeIsEnabledMessage.ColorUtils, null, null, new QuoteDataSourceNative$registerChannel$1(quoteDataSourceNativeIsEnabledMessage, methodChannel, i, null), 3, null);
        QuoteDataSourceNative.Companion companion2 = QuoteDataSourceNative.INSTANCE;
        QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage2 = QuoteDataSourceNative.Companion.IsEnabledMessage();
        int i2 = this.FlutterError;
        MethodChannel methodChannel3 = this.ColorUtils;
        if (methodChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel3 = null;
        }
        Intrinsics.checkNotNullParameter(methodChannel3, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(quoteDataSourceNativeIsEnabledMessage2.ColorUtils, null, null, new QuoteDataSourceNative$registerStatusChannel$1(quoteDataSourceNativeIsEnabledMessage2, methodChannel3, i2, null), 3, null);
        QuoteDataSourceNative.Companion companion3 = QuoteDataSourceNative.INSTANCE;
        QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage3 = QuoteDataSourceNative.Companion.IsEnabledMessage();
        int i3 = this.FlutterError;
        quoteDataSourceNativeIsEnabledMessage3.FlutterError = i3;
        quoteDataSourceNativeIsEnabledMessage3.WakelockPlusApiCompanion.FlutterError = i3;
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        NativeRealtimeLogger.LogContext logContext = NativeRealtimeLogger.LogContext.QUOTE;
        int i4 = this.FlutterError;
        MethodChannel methodChannel4 = this.ColorUtils;
        if (methodChannel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel4 = null;
        }
        nativeRealtimeLogger.IsEnabledMessage(logContext, i4, methodChannel4);
        MethodChannel methodChannel5 = this.ColorUtils;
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
            QuoteDataSourceNative.Companion companion = QuoteDataSourceNative.INSTANCE;
            QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage = QuoteDataSourceNative.Companion.IsEnabledMessage();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(quoteDataSourceNativeIsEnabledMessage.ColorUtils, null, null, new QuoteDataSourceNative$unregisterChannel$1(quoteDataSourceNativeIsEnabledMessage, this.FlutterError, null), 3, null);
            QuoteDataSourceNative.Companion companion2 = QuoteDataSourceNative.INSTANCE;
            QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage2 = QuoteDataSourceNative.Companion.IsEnabledMessage();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(quoteDataSourceNativeIsEnabledMessage2.ColorUtils, null, null, new QuoteDataSourceNative$unregisterStatusChannel$1(quoteDataSourceNativeIsEnabledMessage2, this.FlutterError, null), 3, null);
            NativeRealtimeLogger.ColorUtilsCompanion.ColorUtils(NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
            QuoteDataSourceNative.Companion companion3 = QuoteDataSourceNative.INSTANCE;
            QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage3 = QuoteDataSourceNative.Companion.IsEnabledMessage();
            quoteDataSourceNativeIsEnabledMessage3.FlutterError = 0;
            quoteDataSourceNativeIsEnabledMessage3.WakelockPlusApiCompanion.FlutterError = 0;
            MethodChannel methodChannel = this.ColorUtils;
            if (methodChannel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                methodChannel = null;
            }
            methodChannel.setMethodCallHandler(null);
            ColorUtilsCompanion.remove(Integer.valueOf(this.FlutterError));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
    
        if (r0.equals("subscribeToQuoteChannel") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0112, code lost:
    
        if (r0.equals("updateQuoteChannel") != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0114, code lost:
    
        r0 = (java.lang.Integer) r13.argument("sessionId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011c, code lost:
    
        if (r0 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011e, code lost:
    
        r14.error("INVALID_ARGUMENTS", "Invalid session ID", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0128, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0129, code lost:
    
        r6 = r0.intValue();
        r7 = (java.util.List) r13.argument("symbols");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0138, code lost:
    
        if (r7 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013a, code lost:
    
        r14.error("INVALID_ARGUMENTS", "Invalid symbols", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0144, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0145, code lost:
    
        r13 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0151, code lost:
    
        if (br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative.Companion.IsEnabledMessage().WakelockPlusApiCompanion.ColorUtilsCompanion() == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0153, code lost:
    
        ColorUtils(r6, r7, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0156, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0157, code lost:
    
        r13 = r12.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0159, code lost:
    
        monitor-enter(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015a, code lost:
    
        r12.IsEnabledMessage.add(new br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuotePlugin.PendingSubscription(r6, r7, r14, false, 8, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016a, code lost:
    
        monitor-exit(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0171, code lost:
    
        if (r12.IsEnabledMessageCompanion.compareAndSet(false, true) == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0173, code lost:
    
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuotePlugin$$ExternalSyntheticLambda0(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0184, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return;
     */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r13, io.flutter.plugin.common.MethodChannel.Result r14) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuotePlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private final void ColorUtils(int p0, MethodChannel.Result p1) {
        try {
            QuoteDataSourceNative.Companion companion = QuoteDataSourceNative.INSTANCE;
            QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage = QuoteDataSourceNative.Companion.IsEnabledMessage();
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(quoteDataSourceNativeIsEnabledMessage.ColorUtils, null, null, new QuoteDataSourceNative$activateStatusSession$1(quoteDataSourceNativeIsEnabledMessage, this.FlutterError, p0, null), 3, null);
            if (p1 != null) {
                p1.success(Boolean.TRUE);
            }
        } catch (Exception e) {
            if (p1 != null) {
                p1.error("CONNECTION_ERROR", e.getMessage(), null);
            }
        }
    }

    private final void ColorUtils(int p0, List<String> p1, MethodChannel.Result p2) {
        try {
            QuoteDataSourceNative.Companion companion = QuoteDataSourceNative.INSTANCE;
            QuoteDataSourceNative.Companion.IsEnabledMessage().ColorUtils(this.FlutterError, p0, p1);
            if (p2 != null) {
                p2.success(Boolean.TRUE);
            }
        } catch (Exception e) {
            if (p2 != null) {
                p2.error("CONNECTION_ERROR", e.getMessage(), null);
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(final QuotePlugin quotePlugin) {
        Intrinsics.checkNotNullParameter(quotePlugin, "");
        MethodChannel methodChannel = quotePlugin.ColorUtils;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.invokeMethod("setupQuotesConnectionSettings", null, new MethodChannel.Result() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuotePlugin$requestConnectionSettings$1$1
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void success(Object p0) {
                Map map;
                QuotePlugin quotePlugin2;
                try {
                    if (p0 instanceof Map) {
                        try {
                            map = (Map) p0;
                        } catch (Exception e) {
                            QuotePlugin quotePlugin3 = this.IsEnabledMessage;
                            StringBuilder sb = new StringBuilder("Error processing settings: ");
                            sb.append(e.getMessage());
                            QuotePlugin.IsEnabledMessageCompanion(quotePlugin3, sb.toString());
                            Exception exc = e;
                        }
                    } else {
                        map = null;
                    }
                    if (map == null) {
                        QuotePlugin$requestConnectionSettings$1$1 quotePlugin$requestConnectionSettings$1$1 = this;
                        QuotePlugin.IsEnabledMessageCompanion(this.IsEnabledMessage, "Invalid settings format");
                        quotePlugin2 = this.IsEnabledMessage;
                        quotePlugin2.IsEnabledMessageCompanion.set(false);
                    }
                    Object obj = map.get("url");
                    String str = obj instanceof String ? (String) obj : null;
                    if (str == null) {
                        str = "";
                    }
                    Object obj2 = map.get("token");
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    QuoteConnectionSettings quoteConnectionSettings = new QuoteConnectionSettings(str, str2);
                    QuoteDataSourceNative.Companion companion = QuoteDataSourceNative.INSTANCE;
                    QuoteDataSourceNative quoteDataSourceNativeIsEnabledMessage = QuoteDataSourceNative.Companion.IsEnabledMessage();
                    Intrinsics.checkNotNullParameter(quoteConnectionSettings, "");
                    QuoteSignalRConnection quoteSignalRConnection = quoteDataSourceNativeIsEnabledMessage.WakelockPlusApiCompanion;
                    Intrinsics.checkNotNullParameter(quoteConnectionSettings, "");
                    quoteSignalRConnection.ColorUtilsCompanion = quoteConnectionSettings;
                    QuotePlugin.FlutterError(this.IsEnabledMessage);
                    quotePlugin2 = this.IsEnabledMessage;
                    quotePlugin2.IsEnabledMessageCompanion.set(false);
                } catch (Throwable th) {
                    this.IsEnabledMessage.IsEnabledMessageCompanion.set(false);
                    throw th;
                }
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void error(String p0, String p1, Object p2) {
                Intrinsics.checkNotNullParameter(p0, "");
                QuotePlugin quotePlugin2 = this.IsEnabledMessage;
                if (p1 == null) {
                    p1 = "Failed to obtain connection settings";
                }
                QuotePlugin.IsEnabledMessageCompanion(quotePlugin2, p1);
                this.IsEnabledMessage.IsEnabledMessageCompanion.set(false);
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public final void notImplemented() {
                QuotePlugin.IsEnabledMessageCompanion(this.IsEnabledMessage, "Connection settings method not implemented");
                this.IsEnabledMessage.IsEnabledMessageCompanion.set(false);
            }
        });
    }
}
