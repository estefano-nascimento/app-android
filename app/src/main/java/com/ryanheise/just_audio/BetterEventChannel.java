package com.ryanheise.just_audio;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: classes10.dex */
public class BetterEventChannel implements EventChannel.EventSink {
    private EventChannel.EventSink IsEnabledMessageCompanion;

    public BetterEventChannel(BinaryMessenger binaryMessenger, String str) {
        new EventChannel(binaryMessenger, str).setStreamHandler(new EventChannel.StreamHandler() { // from class: com.ryanheise.just_audio.BetterEventChannel.1
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                BetterEventChannel.this.IsEnabledMessageCompanion = eventSink;
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                BetterEventChannel.this.IsEnabledMessageCompanion = null;
            }
        });
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void success(Object obj) {
        EventChannel.EventSink eventSink = this.IsEnabledMessageCompanion;
        if (eventSink != null) {
            eventSink.success(obj);
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void error(String str, String str2, Object obj) {
        EventChannel.EventSink eventSink = this.IsEnabledMessageCompanion;
        if (eventSink != null) {
            eventSink.error(str, str2, obj);
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void endOfStream() {
        EventChannel.EventSink eventSink = this.IsEnabledMessageCompanion;
        if (eventSink != null) {
            eventSink.endOfStream();
        }
    }
}
