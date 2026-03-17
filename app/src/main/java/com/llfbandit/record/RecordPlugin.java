package com.llfbandit.record;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
public class RecordPlugin implements FlutterPlugin, ActivityAware {
    private ActivityPluginBinding ColorUtils;
    private MethodChannel ColorUtilsCompanion;
    private MethodCallHandlerImpl FlutterError;
    private EventChannel IsEnabledMessage;
    private FlutterPlugin.FlutterPluginBinding IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.ColorUtils = activityPluginBinding;
        BinaryMessenger binaryMessenger = this.IsEnabledMessageCompanion.getBinaryMessenger();
        this.FlutterError = new MethodCallHandlerImpl(activityPluginBinding.getActivity());
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.llfbandit.record/messages");
        this.ColorUtilsCompanion = methodChannel;
        methodChannel.setMethodCallHandler(this.FlutterError);
        activityPluginBinding.addRequestPermissionsResultListener(this.FlutterError);
        EventChannel eventChannel = new EventChannel(binaryMessenger, "com.llfbandit.record/events");
        this.IsEnabledMessage = eventChannel;
        eventChannel.setStreamHandler(this.FlutterError);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.ColorUtils.removeRequestPermissionsResultListener(this.FlutterError);
        this.ColorUtils = null;
        this.ColorUtilsCompanion.setMethodCallHandler(null);
        this.IsEnabledMessage.setStreamHandler(null);
        MethodCallHandlerImpl methodCallHandlerImpl = this.FlutterError;
        RecorderBase recorderBase = methodCallHandlerImpl.FlutterError;
        if (recorderBase != null) {
            recorderBase.ColorUtils();
        }
        methodCallHandlerImpl.IsEnabledMessageCompanion = null;
        this.FlutterError = null;
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.IsEnabledMessageCompanion = flutterPluginBinding;
    }
}
