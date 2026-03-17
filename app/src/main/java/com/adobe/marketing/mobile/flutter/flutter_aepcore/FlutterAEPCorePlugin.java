package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import android.app.Application;
import android.content.Context;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.InitOptions;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class FlutterAEPCorePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String INITIALIZATION_ERROR = "INITIALIZATION_ERROR";
    private static final String INVALID_ARGUMENT = "INVALID_ARGUMENT";
    private static final String TAG = "FlutterAEPCorePlugin";
    private Application application;
    private MethodChannel channel;
    private final FlutterAEPIdentityPlugin flutterAEPIdentityPlugin = new FlutterAEPIdentityPlugin();
    private final FlutterAEPLifecyclePlugin flutterAEPLifecyclePlugin = new FlutterAEPLifecyclePlugin();
    private final FlutterAEPSignalPlugin flutterAEPSignalPlugin = new FlutterAEPSignalPlugin();

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepcore");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        if (applicationContext instanceof Application) {
            this.application = (Application) applicationContext;
        }
        MobileCore.setWrapperType(WrapperType.FLUTTER);
        this.flutterAEPIdentityPlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterAEPLifecyclePlugin.onAttachedToEngine(flutterPluginBinding);
        this.flutterAEPSignalPlugin.onAttachedToEngine(flutterPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.application = null;
        this.flutterAEPIdentityPlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterAEPLifecyclePlugin.onDetachedFromEngine(flutterPluginBinding);
        this.flutterAEPSignalPlugin.onDetachedFromEngine(flutterPluginBinding);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("extensionVersion".equals(methodCall.method)) {
            result.success(MobileCore.extensionVersion());
            return;
        }
        if ("initialize".equals(methodCall.method)) {
            handleInitialize(result, methodCall.arguments);
            return;
        }
        if ("track".equals(methodCall.method)) {
            handleTrackCall(methodCall.arguments);
            result.success(null);
            return;
        }
        if ("setAdvertisingIdentifier".equals(methodCall.method)) {
            handleSetAdvertisingIdentifier(methodCall.arguments);
            result.success(null);
            return;
        }
        if ("dispatchEvent".equals(methodCall.method)) {
            handleDispatchEvent(result, methodCall.arguments);
            return;
        }
        if ("dispatchEventWithResponseCallback".equals(methodCall.method)) {
            handleDispatchEventWithResponseCallback(result, methodCall.arguments);
            return;
        }
        if ("getSdkIdentities".equals(methodCall.method)) {
            getSdkIdentities(result);
            return;
        }
        if ("resetIdentities".equals(methodCall.method)) {
            handleResetIdentities();
            result.success(null);
            return;
        }
        if ("getPrivacyStatus".equals(methodCall.method)) {
            getPrivacyStatus(result);
            return;
        }
        if ("setAppGroup".equals(methodCall.method)) {
            Log.debug(TAG, "AEPCORE", "setAppGroup() cannot be invoked on Android", new Object[0]);
            result.success(null);
            return;
        }
        if ("setLogLevel".equals(methodCall.method)) {
            handleSetLogLevel(methodCall.arguments);
            result.success(null);
            return;
        }
        if ("setPrivacyStatus".equals(methodCall.method)) {
            handleSetPrivacyStatus(methodCall.arguments);
            result.success(null);
            return;
        }
        if ("updateConfiguration".equals(methodCall.method)) {
            handleUpdateConfiguration(methodCall.arguments);
            result.success(null);
        } else if ("clearUpdatedConfiguration".equals(methodCall.method)) {
            handleClearUpdatedConfiguration();
            result.success(null);
        } else if ("collectPii".equals(methodCall.method)) {
            handleCollectPii(methodCall.arguments);
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    private void handleInitialize(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            result.error(INVALID_ARGUMENT, "Initialize failed because arguments is not a Map", null);
            return;
        }
        if (this.application == null) {
            result.error(INITIALIZATION_ERROR, "Initialize failed because application is null", null);
            return;
        }
        InitOptions initOptionsInitOptionsFromMap = FlutterAEPCoreDataBridge.initOptionsFromMap(obj);
        if (initOptionsInitOptionsFromMap == null) {
            result.error(INITIALIZATION_ERROR, "Initialize failed because initOptions is null", null);
        } else {
            MobileCore.initialize(this.application, initOptionsInitOptionsFromMap, (AdobeCallback<?>) new AdobeCallback() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Object obj2) {
                    result.success(null);
                }
            });
        }
    }

    private void handleTrackCall(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.containsKey("type") && map.containsKey("name") && (map.get("type") instanceof String) && (map.get("name") instanceof String)) {
                String str = (String) map.get("type");
                String str2 = (String) map.get("name");
                Map map2 = new HashMap();
                if (map.containsKey("data") && (map.get("data") instanceof Map)) {
                    map2 = (Map) map.get("data");
                }
                if ("state".equals(str)) {
                    MobileCore.trackState(str2, map2);
                } else if ("action".equals(str)) {
                    MobileCore.trackAction(str2, map2);
                }
            }
        }
    }

    private void handleSetAdvertisingIdentifier(Object obj) {
        if (obj == null) {
            MobileCore.setAdvertisingIdentifier(null);
        }
        if (obj instanceof String) {
            MobileCore.setAdvertisingIdentifier((String) obj);
        }
    }

    private void handleDispatchEvent(MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
            return;
        }
        Event eventEventFromMap = FlutterAEPCoreDataBridge.eventFromMap((Map) obj);
        if (eventEventFromMap == null) {
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
        } else {
            MobileCore.dispatchEvent(eventEventFromMap);
            result.success(null);
        }
    }

    private void handleDispatchEventWithResponseCallback(MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
            return;
        }
        Map map = (Map) obj;
        try {
            long j = Long.parseLong(map.get(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT).toString());
            if (!(map.get(FlutterAEPCoreDataBridge.EVENT_DATA_KEY) instanceof Map)) {
                result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
                return;
            }
            Event eventEventFromMap = FlutterAEPCoreDataBridge.eventFromMap((Map) map.get(FlutterAEPCoreDataBridge.EVENT_DATA_KEY));
            if (eventEventFromMap == null) {
                result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
            } else {
                MobileCore.dispatchEventWithResponseCallback(eventEventFromMap, j, new AnonymousClass2(result));
            }
        } catch (Exception e) {
            e.getMessage();
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass2(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(String.valueOf(adobeError2.getErrorCode()), adobeError2.getErrorName(), null);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final Event event) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(FlutterAEPCoreDataBridge.mapFromEvent(event));
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallback<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass3(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }
    }

    private void getSdkIdentities(MethodChannel.Result result) {
        MobileCore.getSdkIdentities(new AnonymousClass3(result));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$4, reason: invalid class name */
    class AnonymousClass4 implements AdobeCallback<MobilePrivacyStatus> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass4(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final MobilePrivacyStatus mobilePrivacyStatus) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCorePlugin$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(FlutterAEPCoreDataBridge.stringFromPrivacyStatus(mobilePrivacyStatus));
                }
            });
        }
    }

    private void getPrivacyStatus(MethodChannel.Result result) {
        MobileCore.getPrivacyStatus(new AnonymousClass4(result));
    }

    private void handleSetLogLevel(Object obj) {
        if (obj instanceof String) {
            MobileCore.setLogLevel(FlutterAEPCoreDataBridge.loggingModeFromString((String) obj));
        }
    }

    private void handleSetPrivacyStatus(Object obj) {
        if (obj instanceof String) {
            MobileCore.setPrivacyStatus(FlutterAEPCoreDataBridge.privacyStatusFromString((String) obj));
        }
    }

    private void handleUpdateConfiguration(Object obj) {
        if (obj instanceof Map) {
            MobileCore.updateConfiguration((Map) obj);
        }
    }

    private void handleClearUpdatedConfiguration() {
        MobileCore.clearUpdatedConfiguration();
    }

    private void handleResetIdentities() {
        MobileCore.resetIdentities();
    }

    private void handleCollectPii(Object obj) {
        if (obj instanceof Map) {
            MobileCore.collectPii((Map) obj);
        }
    }
}
