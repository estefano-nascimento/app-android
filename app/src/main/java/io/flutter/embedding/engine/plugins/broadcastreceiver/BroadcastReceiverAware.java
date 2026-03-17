package io.flutter.embedding.engine.plugins.broadcastreceiver;

/* JADX INFO: loaded from: classes5.dex */
public interface BroadcastReceiverAware {
    void onAttachedToBroadcastReceiver(BroadcastReceiverPluginBinding broadcastReceiverPluginBinding);

    void onDetachedFromBroadcastReceiver();
}
