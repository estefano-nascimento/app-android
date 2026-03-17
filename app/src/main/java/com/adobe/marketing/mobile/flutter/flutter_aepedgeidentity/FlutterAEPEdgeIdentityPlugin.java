package com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.edge.identity.Identity;
import com.adobe.marketing.mobile.edge.identity.IdentityMap;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class FlutterAEPEdgeIdentityPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String TAG = "FlutterAEPEdgeIdentityPlugin";
    private MethodChannel channel;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepedgeidentity");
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
            result.success(Identity.extensionVersion());
            return;
        }
        if ("getExperienceCloudId".equals(methodCall.method)) {
            handleGetExperienceCloudId(result);
            return;
        }
        if ("getUrlVariables".equals(methodCall.method)) {
            handleGetUrlVariables(result);
            return;
        }
        if ("getIdentities".equals(methodCall.method)) {
            handleGetIdentities(result);
            return;
        }
        if ("updateIdentities".equals(methodCall.method)) {
            handleUpdateIdentities(methodCall.arguments);
            result.success(null);
        } else if ("removeIdentity".equals(methodCall.method)) {
            handleRemoveIdentity((Map) methodCall.argument("item"), (String) methodCall.argument("namespace"));
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass1(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getExperienceCloudId - Failed to retrieve Experience Cloud Id", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetExperienceCloudId(MethodChannel.Result result) {
        Identity.getExperienceCloudId(new AnonymousClass1(result));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass2(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(str);
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getUrlVariables - failed to retrieve the URL variables", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetUrlVariables(MethodChannel.Result result) {
        Identity.getUrlVariables(new AnonymousClass2(result));
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<IdentityMap> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass3(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final IdentityMap identityMap) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    result.success(FlutterAEPEdgeIdentityDataBridge.mapFromIdentityMap(identityMap));
                }
            });
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void fail(final AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.UNEXPECTED_ERROR;
            }
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedgeidentity.FlutterAEPEdgeIdentityPlugin$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getIdentity - Failed to retrieve identities", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetIdentities(MethodChannel.Result result) {
        Identity.getIdentities(new AnonymousClass3(result));
    }

    private void handleUpdateIdentities(Object obj) {
        if (obj instanceof Map) {
            Identity.updateIdentities(FlutterAEPEdgeIdentityDataBridge.mapToIdentityMap((Map) obj));
        }
    }

    private void handleRemoveIdentity(Map map, String str) {
        Identity.removeIdentity(FlutterAEPEdgeIdentityDataBridge.mapToIdentityItem(map), str);
    }
}
