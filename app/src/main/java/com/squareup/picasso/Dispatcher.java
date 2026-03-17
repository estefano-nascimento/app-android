package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
class Dispatcher {
    final ExecutorService ArtificialStackFrames;
    boolean ColorUtils;
    final Cache ColorUtilsCompanion;
    final DispatcherThread FlutterError;
    final Context IsEnabledMessage;
    final List<BitmapHunter> IsEnabledMessageCompanion;
    final Map<String, BitmapHunter> Messages_gKt;
    final Downloader ToggleMessage;
    final Handler ToggleMessageCompanion;
    final Map<Object, Action> WakelockPlusApi;
    final Set<Object> WakelockPlusApiCodec;
    final Handler WakelockPlusApiCompanion;
    final Map<Object, Action> WakelockPlusApiCompanionExternalSyntheticLambda0;
    final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    final NetworkBroadcastReceiver WakelockPlusApiCompanioncodec2;
    final Stats _CREATION;

    Dispatcher(Context context, ExecutorService executorService, Handler handler, Downloader downloader, Cache cache, Stats stats) {
        DispatcherThread dispatcherThread = new DispatcherThread();
        this.FlutterError = dispatcherThread;
        dispatcherThread.start();
        Utils.IsEnabledMessage(dispatcherThread.getLooper());
        this.IsEnabledMessage = context;
        this.ArtificialStackFrames = executorService;
        this.Messages_gKt = new LinkedHashMap();
        this.WakelockPlusApi = new WeakHashMap();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new WeakHashMap();
        this.WakelockPlusApiCodec = new LinkedHashSet();
        this.ToggleMessageCompanion = new DispatcherHandler(dispatcherThread.getLooper(), this);
        this.ToggleMessage = downloader;
        this.WakelockPlusApiCompanion = handler;
        this.ColorUtilsCompanion = cache;
        this._CREATION = stats;
        this.IsEnabledMessageCompanion = new ArrayList(4);
        this.ColorUtils = Utils.IsEnabledMessage(context);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Utils.IsEnabledMessageCompanion(context, "android.permission.ACCESS_NETWORK_STATE");
        NetworkBroadcastReceiver networkBroadcastReceiver = new NetworkBroadcastReceiver(this);
        this.WakelockPlusApiCompanioncodec2 = networkBroadcastReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        if (networkBroadcastReceiver.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
        networkBroadcastReceiver.IsEnabledMessage.IsEnabledMessage.registerReceiver(networkBroadcastReceiver, intentFilter);
    }

    /* JADX INFO: renamed from: com.squareup.picasso.Dispatcher$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Dispatcher IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            NetworkBroadcastReceiver networkBroadcastReceiver = this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2;
            networkBroadcastReceiver.IsEnabledMessage.IsEnabledMessage.unregisterReceiver(networkBroadcastReceiver);
        }
    }

    final void ColorUtilsCompanion(BitmapHunter bitmapHunter) {
        Future<?> future = bitmapHunter.ToggleMessageCompanion;
        if (future == null || !future.isCancelled()) {
            if (bitmapHunter._CREATION != null) {
                bitmapHunter._CREATION.prepareToDraw();
            }
            this.IsEnabledMessageCompanion.add(bitmapHunter);
            if (this.ToggleMessageCompanion.hasMessages(7)) {
                return;
            }
            this.ToggleMessageCompanion.sendEmptyMessageDelayed(7, 200L);
        }
    }

    static class DispatcherHandler extends Handler {
        private final Dispatcher ColorUtilsCompanion;

        DispatcherHandler(Looper looper, Dispatcher dispatcher) {
            super(looper);
            this.ColorUtilsCompanion = dispatcher;
        }

        /* JADX WARN: Removed duplicated region for block: B:308:0x018a  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void handleMessage(android.os.Message r17) {
            /*
                Method dump skipped, instruction units count: 982
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.Dispatcher.DispatcherHandler.handleMessage(android.os.Message):void");
        }

        /* JADX INFO: renamed from: com.squareup.picasso.Dispatcher$DispatcherHandler$1 */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Message ColorUtilsCompanion;

            AnonymousClass1(Message message) {
                message = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = new StringBuilder("Unknown handler message received: ");
                sb.append(message.what);
                throw new AssertionError(sb.toString());
            }
        }
    }

    static class DispatcherThread extends HandlerThread {
        DispatcherThread() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class NetworkBroadcastReceiver extends BroadcastReceiver {
        final Dispatcher IsEnabledMessage;

        NetworkBroadcastReceiver(Dispatcher dispatcher) {
            this.IsEnabledMessage = dispatcher;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    Dispatcher dispatcher = this.IsEnabledMessage;
                    boolean booleanExtra = intent.getBooleanExtra("state", false);
                    Handler handler = dispatcher.ToggleMessageCompanion;
                    handler.sendMessage(handler.obtainMessage(10, booleanExtra ? 1 : 0, 0));
                    return;
                }
                return;
            }
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                ConnectivityManager connectivityManager = (ConnectivityManager) Utils.FlutterError(context, "connectivity");
                Dispatcher dispatcher2 = this.IsEnabledMessage;
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                Handler handler2 = dispatcher2.ToggleMessageCompanion;
                handler2.sendMessage(handler2.obtainMessage(9, activeNetworkInfo));
            }
        }
    }

    final void IsEnabledMessage(BitmapHunter bitmapHunter, boolean z) {
        if (bitmapHunter.WakelockPlusApiCompanioncodec2.WakelockPlusApi) {
            Utils.IsEnabledMessageCompanion("Dispatcher", "batched", Utils.IsEnabledMessageCompanion(bitmapHunter), "for error".concat(z ? " (will replay)" : ""));
        }
        this.Messages_gKt.remove(bitmapHunter.WakelockPlusApiCompanion);
        ColorUtilsCompanion(bitmapHunter);
    }

    final void ColorUtils(Action action, boolean z) {
        if (this.WakelockPlusApiCodec.contains(action.ToggleMessageCompanion)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.put(action.ColorUtils(), action);
            if (action.Messages_gKt.WakelockPlusApi) {
                String strIsEnabledMessage = action.WakelockPlusApiCompanion.IsEnabledMessage();
                StringBuilder sb = new StringBuilder("because tag '");
                sb.append(action.ToggleMessageCompanion);
                sb.append("' is paused");
                Utils.IsEnabledMessageCompanion("Dispatcher", "paused", strIsEnabledMessage, sb.toString());
                return;
            }
            return;
        }
        BitmapHunter bitmapHunter = this.Messages_gKt.get(action.IsEnabledMessage);
        if (bitmapHunter != null) {
            bitmapHunter.FlutterError(action);
            return;
        }
        if (this.ArtificialStackFrames.isShutdown()) {
            if (action.Messages_gKt.WakelockPlusApi) {
                Utils.IsEnabledMessageCompanion("Dispatcher", "ignored", action.WakelockPlusApiCompanion.IsEnabledMessage(), "because shut down");
                return;
            }
            return;
        }
        BitmapHunter bitmapHunterColorUtils = BitmapHunter.ColorUtils(action.Messages_gKt, this, this.ColorUtilsCompanion, this._CREATION, action);
        bitmapHunterColorUtils.ToggleMessageCompanion = this.ArtificialStackFrames.submit(bitmapHunterColorUtils);
        this.Messages_gKt.put(action.IsEnabledMessage, bitmapHunterColorUtils);
        if (z) {
            this.WakelockPlusApi.remove(action.ColorUtils());
        }
        if (action.Messages_gKt.WakelockPlusApi) {
            Utils.ColorUtils("Dispatcher", "enqueued", action.WakelockPlusApiCompanion.IsEnabledMessage());
        }
    }
}
