package com.mr.flutter.plugin.filepicker;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.embedding.engine.plugins.lifecycle.FlutterLifecycleAdapter;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
public class FilePickerPlugin implements MethodChannel.MethodCallHandler, FlutterPlugin, ActivityAware {
    private static boolean ColorUtils = false;
    private static boolean ColorUtilsCompanion = false;
    private static String IsEnabledMessage;
    private ActivityPluginBinding FlutterError;
    private Activity IsEnabledMessageCompanion;
    private FilePickerDelegate Messages_gKt;
    private Lifecycle ToggleMessage;
    private MethodChannel ToggleMessageCompanion;
    private Application WakelockPlusApi;
    private LifeCycleObserver WakelockPlusApiCompanion;
    private FlutterPlugin.FlutterPluginBinding WakelockPlusApiCompanionExternalSyntheticLambda0;

    class LifeCycleObserver implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
        private final Activity ColorUtilsCompanion;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
        }

        LifeCycleObserver(Activity activity) {
            this.ColorUtilsCompanion = activity;
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            onActivityStopped(this.ColorUtilsCompanion);
        }

        @Override // androidx.view.DefaultLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            onActivityDestroyed(this.ColorUtilsCompanion);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.ColorUtilsCompanion != activity || activity.getApplicationContext() == null) {
                return;
            }
            ((Application) activity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0100  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r7, io.flutter.plugin.common.MethodChannel.Result r8) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mr.flutter.plugin.filepicker.FilePickerPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    static class MethodResultWrapper implements MethodChannel.Result {
        private final Handler ColorUtilsCompanion = new Handler(Looper.getMainLooper());
        private final MethodChannel.Result IsEnabledMessage;

        MethodResultWrapper(MethodChannel.Result result) {
            this.IsEnabledMessage = result;
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void success(final Object obj) {
            this.ColorUtilsCompanion.post(new Runnable() { // from class: com.mr.flutter.plugin.filepicker.FilePickerPlugin.MethodResultWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    MethodResultWrapper.this.IsEnabledMessage.success(obj);
                }
            });
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void error(final String str, final String str2, final Object obj) {
            this.ColorUtilsCompanion.post(new Runnable() { // from class: com.mr.flutter.plugin.filepicker.FilePickerPlugin.MethodResultWrapper.2
                @Override // java.lang.Runnable
                public void run() {
                    MethodResultWrapper.this.IsEnabledMessage.error(str, str2, obj);
                }
            });
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public void notImplemented() {
            this.ColorUtilsCompanion.post(new Runnable() { // from class: com.mr.flutter.plugin.filepicker.FilePickerPlugin.MethodResultWrapper.3
                @Override // java.lang.Runnable
                public void run() {
                    MethodResultWrapper.this.IsEnabledMessage.notImplemented();
                }
            });
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.FlutterError = activityPluginBinding;
        BinaryMessenger binaryMessenger = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getBinaryMessenger();
        Application application = (Application) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getApplicationContext();
        Activity activity = this.FlutterError.getActivity();
        ActivityPluginBinding activityPluginBinding2 = this.FlutterError;
        this.IsEnabledMessageCompanion = activity;
        this.WakelockPlusApi = application;
        this.Messages_gKt = new FilePickerDelegate(activity);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepicker");
        this.ToggleMessageCompanion = methodChannel;
        methodChannel.setMethodCallHandler(this);
        new EventChannel(binaryMessenger, "miguelruivo.flutter.plugins.filepickerevent").setStreamHandler(new EventChannel.StreamHandler() { // from class: com.mr.flutter.plugin.filepicker.FilePickerPlugin.1
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                FilePickerPlugin.this.Messages_gKt.IsEnabledMessage = eventSink;
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                FilePickerPlugin.this.Messages_gKt.IsEnabledMessage = null;
            }
        });
        this.WakelockPlusApiCompanion = new LifeCycleObserver(activity);
        activityPluginBinding2.addActivityResultListener(this.Messages_gKt);
        activityPluginBinding2.addRequestPermissionsResultListener(this.Messages_gKt);
        Lifecycle activityLifecycle = FlutterLifecycleAdapter.getActivityLifecycle(activityPluginBinding2);
        this.ToggleMessage = activityLifecycle;
        activityLifecycle.addObserver(this.WakelockPlusApiCompanion);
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
        this.FlutterError.removeActivityResultListener(this.Messages_gKt);
        this.FlutterError.removeRequestPermissionsResultListener(this.Messages_gKt);
        this.FlutterError = null;
        LifeCycleObserver lifeCycleObserver = this.WakelockPlusApiCompanion;
        if (lifeCycleObserver != null) {
            this.ToggleMessage.removeObserver(lifeCycleObserver);
            this.WakelockPlusApi.unregisterActivityLifecycleCallbacks(this.WakelockPlusApiCompanion);
        }
        this.ToggleMessage = null;
        this.Messages_gKt.IsEnabledMessage = null;
        this.Messages_gKt = null;
        this.ToggleMessageCompanion.setMethodCallHandler(null);
        this.ToggleMessageCompanion = null;
        this.WakelockPlusApi = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = flutterPluginBinding;
    }
}
