package com.adobe.marketing.mobile.flutter.flutter_aepedge;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.EdgeCallback;
import com.adobe.marketing.mobile.EdgeEventHandle;
import com.adobe.marketing.mobile.ExperienceEvent;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class FlutterAEPEdgePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String TAG = "FlutterAEPEdgePlugin";
    private MethodChannel channel;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "flutter_aepedge");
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
            result.success(Edge.extensionVersion());
            return;
        }
        if ("sendEvent".equals(methodCall.method)) {
            handleSentEvent(result, methodCall.arguments);
            return;
        }
        if ("getLocationHint".equals(methodCall.method)) {
            handleGetLocationHint(result);
        } else if ("setLocationHint".equals(methodCall.method)) {
            handleSetLocationHint(methodCall.arguments);
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    private void handleSentEvent(final MethodChannel.Result result, Object obj) {
        if (!(obj instanceof Map)) {
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
            return;
        }
        ExperienceEvent experienceEventEventFromMap = FlutterAEPEdgeDataBridge.eventFromMap((Map) obj);
        if (experienceEventEventFromMap == null) {
            result.error(String.valueOf(AdobeError.UNEXPECTED_ERROR.getErrorCode()), AdobeError.UNEXPECTED_ERROR.getErrorName(), null);
        } else {
            Edge.sendEvent(experienceEventEventFromMap, new EdgeCallback() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin$$ExternalSyntheticLambda0
                @Override // com.adobe.marketing.mobile.EdgeCallback
                public final void onComplete(List list) {
                    FlutterAEPEdgePlugin.lambda$handleSentEvent$1(result, list);
                }
            });
        }
    }

    static /* synthetic */ void lambda$handleSentEvent$1(final MethodChannel.Result result, List list) {
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(FlutterAEPEdgeDataBridge.mapFromEdgeEventHandle((EdgeEventHandle) it.next()));
            }
        }
        AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                result.success(arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<String> {
        final /* synthetic */ MethodChannel.Result val$result;

        AnonymousClass1(MethodChannel.Result result) {
            this.val$result = result;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public void call(final String str) {
            final MethodChannel.Result result = this.val$result;
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin$1$$ExternalSyntheticLambda0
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
            AndroidUtil.runOnUIThread(new Runnable() { // from class: com.adobe.marketing.mobile.flutter.flutter_aepedge.FlutterAEPEdgePlugin$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MethodChannel.Result result2 = result;
                    AdobeError adobeError2 = adobeError;
                    result2.error(Integer.toString(adobeError2.getErrorCode()), "getLocationHint - Failed to retrieve location hint", adobeError2.getErrorName());
                }
            });
        }
    }

    private void handleGetLocationHint(MethodChannel.Result result) {
        Edge.getLocationHint(new AnonymousClass1(result));
    }

    private void handleSetLocationHint(Object obj) {
        if (obj == null) {
            Edge.setLocationHint(null);
        }
        if (obj instanceof String) {
            Edge.setLocationHint((String) obj);
        }
    }
}
