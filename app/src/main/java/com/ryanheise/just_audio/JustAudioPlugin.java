package com.ryanheise.just_audio;

import android.content.Context;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
public class JustAudioPlugin implements FlutterPlugin {
    private MethodChannel FlutterError;
    private MainMethodCallHandler IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.IsEnabledMessageCompanion = new MainMethodCallHandler(applicationContext, binaryMessenger);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.ryanheise.just_audio.methods");
        this.FlutterError = methodChannel;
        methodChannel.setMethodCallHandler(this.IsEnabledMessageCompanion);
        flutterPluginBinding.getFlutterEngine().addEngineLifecycleListener(new FlutterEngine.EngineLifecycleListener() { // from class: com.ryanheise.just_audio.JustAudioPlugin.1
            @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onEngineWillDestroy() {
            }

            @Override // io.flutter.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onPreEngineRestart() {
                JustAudioPlugin.this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = null;
        this.FlutterError.setMethodCallHandler(null);
    }
}
