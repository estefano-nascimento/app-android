package com.baseflow.geolocator;

import android.content.Context;
import android.content.IntentFilter;
import com.baseflow.geolocator.location.LocationServiceStatusReceiver;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: classes9.dex */
public class LocationServiceHandlerImpl implements EventChannel.StreamHandler {
    LocationServiceStatusReceiver ColorUtilsCompanion;
    Context IsEnabledMessage;
    EventChannel IsEnabledMessageCompanion;

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        if (this.IsEnabledMessage == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        LocationServiceStatusReceiver locationServiceStatusReceiver = new LocationServiceStatusReceiver(eventSink);
        this.ColorUtilsCompanion = locationServiceStatusReceiver;
        this.IsEnabledMessage.registerReceiver(locationServiceStatusReceiver, intentFilter);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        LocationServiceStatusReceiver locationServiceStatusReceiver;
        Context context = this.IsEnabledMessage;
        if (context == null || (locationServiceStatusReceiver = this.ColorUtilsCompanion) == null) {
            return;
        }
        context.unregisterReceiver(locationServiceStatusReceiver);
    }
}
