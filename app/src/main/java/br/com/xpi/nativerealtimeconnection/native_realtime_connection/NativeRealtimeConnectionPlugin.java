package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import androidx.view.Lifecycle;
import androidx.view.ProcessLifecycleOwner;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuotePlugin;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderPlugin;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/NativeRealtimeConnectionPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeRealtimeConnectionPlugin implements FlutterPlugin {
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        QuotePlugin.Companion companion = QuotePlugin.INSTANCE;
        QuotePlugin.Companion.IsEnabledMessage(p0).onAttachedToEngine(p0);
        OrderPlugin.Companion companion2 = OrderPlugin.INSTANCE;
        OrderPlugin.Companion.IsEnabledMessage(p0).onAttachedToEngine(p0);
        Lifecycle lifecycle = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
        OrderDataSourceNative.Companion companion3 = OrderDataSourceNative.INSTANCE;
        lifecycle.addObserver(OrderDataSourceNative.Companion.FlutterError());
        Lifecycle lifecycle2 = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
        QuoteDataSourceNative.Companion companion4 = QuoteDataSourceNative.INSTANCE;
        lifecycle2.addObserver(QuoteDataSourceNative.Companion.IsEnabledMessage());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        QuotePlugin.Companion companion = QuotePlugin.INSTANCE;
        QuotePlugin.Companion.IsEnabledMessage(p0).onDetachedFromEngine(p0);
        OrderPlugin.Companion companion2 = OrderPlugin.INSTANCE;
        OrderPlugin.Companion.IsEnabledMessage(p0).onDetachedFromEngine(p0);
        Lifecycle lifecycle = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
        OrderDataSourceNative.Companion companion3 = OrderDataSourceNative.INSTANCE;
        lifecycle.removeObserver(OrderDataSourceNative.Companion.FlutterError());
        Lifecycle lifecycle2 = ProcessLifecycleOwner.INSTANCE.get().getLifecycle();
        QuoteDataSourceNative.Companion companion4 = QuoteDataSourceNative.INSTANCE;
        lifecycle2.removeObserver(QuoteDataSourceNative.Companion.IsEnabledMessage());
    }
}
