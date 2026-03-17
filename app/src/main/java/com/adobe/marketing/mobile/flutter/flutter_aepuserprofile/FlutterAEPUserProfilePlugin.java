package com.adobe.marketing.mobile.flutter.flutter_aepuserprofile;

import android.os.Handler;
import android.os.Looper;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.UserProfile;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class FlutterAEPUserProfilePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private final String TAG = "FlutterAEPUserProfilePlugin";
    private MethodChannel channel;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepuserprofile");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if ("extensionVersion".equals(methodCall.method)) {
            result.success(UserProfile.extensionVersion());
            return;
        }
        if ("getUserAttributes".equals(methodCall.method)) {
            handleGetUserAttributes(methodCall.arguments, result);
            return;
        }
        if ("removeUserAttributes".equals(methodCall.method)) {
            handleRemoveUserAttributes(methodCall.arguments);
            result.success(null);
        } else if ("updateUserAttributes".equals(methodCall.method)) {
            handleUpdateUserAttributes(methodCall.arguments);
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    private void handleGetUserAttributes(Object obj, MethodChannel.Result result) {
        if (obj instanceof List) {
            UserProfile.getUserAttributes((List) obj, new AnonymousClass1(result));
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepuserprofile.FlutterAEPUserProfilePlugin$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<Map<String, Object>> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass1(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            FlutterAEPUserProfilePlugin flutterAEPUserProfilePlugin = FlutterAEPUserProfilePlugin.this;
            final MethodChannel.Result result = this.val$result;
            flutterAEPUserProfilePlugin.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepuserprofile.FlutterAEPUserProfilePlugin$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(String.valueOf(adobeError2.getErrorCode()), adobeError2.getErrorName(), null);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(Map<String, Object> map) {
            if (map == null) {
                fail(AdobeError.UNEXPECTED_ERROR);
                return;
            }
            final JSONObject jSONObject = new JSONObject(map);
            FlutterAEPUserProfilePlugin flutterAEPUserProfilePlugin = FlutterAEPUserProfilePlugin.this;
            final MethodChannel.Result result = this.val$result;
            flutterAEPUserProfilePlugin.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepuserprofile.FlutterAEPUserProfilePlugin$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(jSONObject.toString());
                }
            });
        }
    }

    private void handleRemoveUserAttributes(Object obj) {
        if (obj instanceof List) {
            UserProfile.removeUserAttributes((List) obj);
        }
    }

    private void handleUpdateUserAttributes(Object obj) {
        if (obj instanceof Map) {
            UserProfile.updateUserAttributes((Map) obj);
        }
    }

    void runOnUIThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }
}
