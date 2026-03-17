package com.qualtrics.flutter.qualtrics_digital_flutter_plugin;

import android.content.Context;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.messaging.Constants;
import com.qualtrics.digital.CreativeType;
import com.qualtrics.digital.IQualtricsCallback;
import com.qualtrics.digital.IQualtricsProjectEvaluationCallback;
import com.qualtrics.digital.IQualtricsProjectInitializationCallback;
import com.qualtrics.digital.InitializationResult;
import com.qualtrics.digital.Qualtrics;
import com.qualtrics.digital.QualtricsLogLevel;
import com.qualtrics.digital.TargetingResult;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\fJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010\u001bR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010."}, d2 = {"Lcom/qualtrics/flutter/qualtrics_digital_flutter_plugin/QualtricsDigitalFlutterPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "", "handleDisplay", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "handleDisplayIntercept", "handleDisplayTarget", "handleEvaluateIntercept", "handleEvaluateProject", "handleInitializeProject", "handleInitializeProjectWithExtRefId", "handleRegisterViewVisit", "handleSetDateTime", "handleSetLogLevel", "handleSetNumber", "handleSetString", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "binding", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "onMethodCall", "onReattachedToActivityForConfigChanges", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "Lio/flutter/plugin/common/MethodChannel;", AppsFlyerProperties.CHANNEL, "Lio/flutter/plugin/common/MethodChannel;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "", "flutterSDKProperty", "Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QualtricsDigitalFlutterPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private ActivityPluginBinding binding;
    private MethodChannel channel;
    private Context context;
    private String flutterSDKProperty = "Qualtrics_IS_FLUTTER";

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "qualtrics_digital_flutter_plugin");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        this.context = applicationContext;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "");
        Intrinsics.checkNotNullParameter(result, "");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1891183928:
                    if (str.equals("resetViewCounter")) {
                        Qualtrics.instance().resetViewCounter();
                        return;
                    }
                    break;
                case -1798349581:
                    if (str.equals("displayTarget")) {
                        handleDisplayTarget(call, result);
                        return;
                    }
                    break;
                case -1766523300:
                    if (str.equals("initializeProjectWithExtRefId")) {
                        handleInitializeProjectWithExtRefId(call, result);
                        return;
                    }
                    break;
                case -1686899914:
                    if (str.equals("resetTimer")) {
                        Qualtrics.instance().resetTimer();
                        return;
                    }
                    break;
                case -512897507:
                    if (str.equals("setDateTime")) {
                        handleSetDateTime(call, result);
                        return;
                    }
                    break;
                case -340003479:
                    if (str.equals("initializeProject")) {
                        handleInitializeProject(call, result);
                        return;
                    }
                    break;
                case -309915358:
                    if (str.equals("setLogLevel")) {
                        handleSetLogLevel(call, result);
                        return;
                    }
                    break;
                case -152651197:
                    if (str.equals("registerViewVisit")) {
                        handleRegisterViewVisit(call, result);
                        return;
                    }
                    break;
                case 447033931:
                    if (str.equals("setNumber")) {
                        handleSetNumber(call, result);
                        return;
                    }
                    break;
                case 589412115:
                    if (str.equals("setString")) {
                        handleSetString(call, result);
                        return;
                    }
                    break;
                case 1180600384:
                    if (str.equals("evaluateProject")) {
                        handleEvaluateProject(call, result);
                        return;
                    }
                    break;
                case 1671764162:
                    if (str.equals(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)) {
                        handleDisplay(call, result);
                        return;
                    }
                    break;
                case 2082975785:
                    if (str.equals("evaluateIntercept")) {
                        handleEvaluateIntercept(call, result);
                        return;
                    }
                    break;
                case 2107892256:
                    if (str.equals("displayIntercept")) {
                        handleDisplayIntercept(call, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.Map] */
    private final void handleInitializeProject(MethodCall call, final MethodChannel.Result result) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        Qualtrics qualtricsInstance = Qualtrics.instance();
        String str = (String) call.argument("brandId");
        String str2 = (String) call.argument("projectId");
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        qualtricsInstance.initializeProject(str, str2, context, new IQualtricsProjectInitializationCallback() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda5
            @Override // com.qualtrics.digital.IQualtricsProjectInitializationCallback
            public final void run(Map map) {
                QualtricsDigitalFlutterPlugin.m1257handleInitializeProject$lambda2(this.f$0, result, objectRef, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleInitializeProject$lambda-2, reason: not valid java name */
    public static final void m1257handleInitializeProject$lambda2(QualtricsDigitalFlutterPlugin qualtricsDigitalFlutterPlugin, MethodChannel.Result result, final Ref.ObjectRef objectRef, Map map) {
        Intrinsics.checkNotNullParameter(qualtricsDigitalFlutterPlugin, "");
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(objectRef, "");
        map.forEach(new BiConsumer() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                QualtricsDigitalFlutterPlugin.m1258handleInitializeProject$lambda2$lambda1$lambda0(objectRef, (String) obj, (InitializationResult) obj2);
            }
        });
        Qualtrics.instance().properties.setString(qualtricsDigitalFlutterPlugin.flutterSDKProperty, "true");
        result.success(objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleInitializeProject$lambda-2$lambda-1$lambda-0, reason: not valid java name */
    public static final void m1258handleInitializeProject$lambda2$lambda1$lambda0(Ref.ObjectRef objectRef, String str, InitializationResult initializationResult) {
        Intrinsics.checkNotNullParameter(objectRef, "");
        Map map = (Map) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(str, "");
        map.put(str, String.valueOf(initializationResult.passed()));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.Map] */
    private final void handleInitializeProjectWithExtRefId(MethodCall call, final MethodChannel.Result result) {
        Qualtrics.instance().setLogLevel(QualtricsLogLevel.INFO);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        Qualtrics qualtricsInstance = Qualtrics.instance();
        String str = (String) call.argument("brandId");
        String str2 = (String) call.argument("projectId");
        String str3 = (String) call.argument("extRefId");
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            context = null;
        }
        qualtricsInstance.initializeProject(str, str2, str3, context, new IQualtricsProjectInitializationCallback() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda6
            @Override // com.qualtrics.digital.IQualtricsProjectInitializationCallback
            public final void run(Map map) {
                QualtricsDigitalFlutterPlugin.m1259handleInitializeProjectWithExtRefId$lambda5(this.f$0, result, objectRef, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleInitializeProjectWithExtRefId$lambda-5, reason: not valid java name */
    public static final void m1259handleInitializeProjectWithExtRefId$lambda5(QualtricsDigitalFlutterPlugin qualtricsDigitalFlutterPlugin, MethodChannel.Result result, final Ref.ObjectRef objectRef, Map map) {
        Intrinsics.checkNotNullParameter(qualtricsDigitalFlutterPlugin, "");
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(objectRef, "");
        map.forEach(new BiConsumer() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda7
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                QualtricsDigitalFlutterPlugin.m1260handleInitializeProjectWithExtRefId$lambda5$lambda4$lambda3(objectRef, (String) obj, (InitializationResult) obj2);
            }
        });
        Qualtrics.instance().properties.setString(qualtricsDigitalFlutterPlugin.flutterSDKProperty, "true");
        result.success(objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleInitializeProjectWithExtRefId$lambda-5$lambda-4$lambda-3, reason: not valid java name */
    public static final void m1260handleInitializeProjectWithExtRefId$lambda5$lambda4$lambda3(Ref.ObjectRef objectRef, String str, InitializationResult initializationResult) {
        Intrinsics.checkNotNullParameter(objectRef, "");
        Map map = (Map) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(str, "");
        map.put(str, String.valueOf(initializationResult.passed()));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.Map] */
    private final void handleEvaluateProject(MethodCall call, final MethodChannel.Result result) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        Qualtrics.instance().evaluateProject(new IQualtricsProjectEvaluationCallback() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda4
            @Override // com.qualtrics.digital.IQualtricsProjectEvaluationCallback
            public final void run(Map map) {
                QualtricsDigitalFlutterPlugin.m1255handleEvaluateProject$lambda8(this.f$0, result, objectRef, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleEvaluateProject$lambda-8, reason: not valid java name */
    public static final void m1255handleEvaluateProject$lambda8(QualtricsDigitalFlutterPlugin qualtricsDigitalFlutterPlugin, MethodChannel.Result result, final Ref.ObjectRef objectRef, Map map) {
        Intrinsics.checkNotNullParameter(qualtricsDigitalFlutterPlugin, "");
        Intrinsics.checkNotNullParameter(result, "");
        Intrinsics.checkNotNullParameter(objectRef, "");
        map.forEach(new BiConsumer() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                QualtricsDigitalFlutterPlugin.m1256handleEvaluateProject$lambda8$lambda7$lambda6(objectRef, (String) obj, (TargetingResult) obj2);
            }
        });
        result.success(objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleEvaluateProject$lambda-8$lambda-7$lambda-6, reason: not valid java name */
    public static final void m1256handleEvaluateProject$lambda8$lambda7$lambda6(Ref.ObjectRef objectRef, String str, TargetingResult targetingResult) {
        Intrinsics.checkNotNullParameter(objectRef, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("passed", String.valueOf(targetingResult.passed()));
        CreativeType creativeType = targetingResult.getCreativeType();
        String string = com.google.maps.android.BuildConfig.TRAVIS;
        linkedHashMap.put("creativeType", creativeType == null ? com.google.maps.android.BuildConfig.TRAVIS : targetingResult.getCreativeType().name());
        String surveyUrl = targetingResult.getSurveyUrl() == null ? com.google.maps.android.BuildConfig.TRAVIS : targetingResult.getSurveyUrl();
        Intrinsics.checkNotNullExpressionValue(surveyUrl, "");
        linkedHashMap.put("surveyUrl", surveyUrl);
        if (targetingResult.getError() != null) {
            string = targetingResult.getError().toString();
        }
        linkedHashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, string);
        Map map = (Map) objectRef.element;
        Intrinsics.checkNotNullExpressionValue(str, "");
        map.put(str, linkedHashMap);
    }

    private final void handleDisplay(MethodCall call, MethodChannel.Result result) {
        Qualtrics qualtricsInstance = Qualtrics.instance();
        ActivityPluginBinding activityPluginBinding = this.binding;
        result.success(Boolean.valueOf(qualtricsInstance.display(activityPluginBinding != null ? activityPluginBinding.getActivity() : null)));
    }

    private final void handleDisplayTarget(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("targetUrl");
        Qualtrics qualtricsInstance = Qualtrics.instance();
        ActivityPluginBinding activityPluginBinding = this.binding;
        result.success(Boolean.valueOf(qualtricsInstance.displayTarget(activityPluginBinding != null ? activityPluginBinding.getActivity() : null, str)));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.Map] */
    private final void handleEvaluateIntercept(MethodCall call, final MethodChannel.Result result) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        Qualtrics.instance().evaluateIntercept((String) call.argument("interceptId"), new IQualtricsCallback() { // from class: com.qualtrics.flutter.qualtrics_digital_flutter_plugin.QualtricsDigitalFlutterPlugin$$ExternalSyntheticLambda3
            @Override // com.qualtrics.digital.IQualtricsCallback
            public final void run(TargetingResult targetingResult) {
                QualtricsDigitalFlutterPlugin.m1254handleEvaluateIntercept$lambda10(this.f$0, objectRef, result, targetingResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleEvaluateIntercept$lambda-10, reason: not valid java name */
    public static final void m1254handleEvaluateIntercept$lambda10(QualtricsDigitalFlutterPlugin qualtricsDigitalFlutterPlugin, Ref.ObjectRef objectRef, MethodChannel.Result result, TargetingResult targetingResult) {
        Intrinsics.checkNotNullParameter(qualtricsDigitalFlutterPlugin, "");
        Intrinsics.checkNotNullParameter(objectRef, "");
        Intrinsics.checkNotNullParameter(result, "");
        Map map = (Map) objectRef.element;
        String interceptID = targetingResult.getInterceptID();
        Intrinsics.checkNotNullExpressionValue(interceptID, "");
        map.put("interceptId", interceptID);
        Map map2 = (Map) objectRef.element;
        String surveyUrl = targetingResult.getSurveyUrl();
        String string = com.google.maps.android.BuildConfig.TRAVIS;
        String surveyUrl2 = surveyUrl == null ? com.google.maps.android.BuildConfig.TRAVIS : targetingResult.getSurveyUrl();
        Intrinsics.checkNotNullExpressionValue(surveyUrl2, "");
        map2.put("surveyUrl", surveyUrl2);
        ((Map) objectRef.element).put("passed", String.valueOf(targetingResult.passed()));
        ((Map) objectRef.element).put("creativeType", targetingResult.getCreativeType() == null ? com.google.maps.android.BuildConfig.TRAVIS : targetingResult.getCreativeType().name());
        Map map3 = (Map) objectRef.element;
        if (targetingResult.getError() != null) {
            string = targetingResult.getError().toString();
        }
        map3.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, string);
        result.success(objectRef.element);
    }

    private final void handleDisplayIntercept(MethodCall call, MethodChannel.Result result) {
        Qualtrics qualtricsInstance = Qualtrics.instance();
        ActivityPluginBinding activityPluginBinding = this.binding;
        result.success(Boolean.valueOf(qualtricsInstance.displayIntercept(activityPluginBinding != null ? activityPluginBinding.getActivity() : null, (String) call.argument("interceptId"))));
    }

    private final void handleSetLogLevel(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("logLevel");
        if (Intrinsics.areEqual(str, "info")) {
            Qualtrics.instance().setLogLevel(QualtricsLogLevel.INFO);
        } else if (Intrinsics.areEqual(str, "none")) {
            Qualtrics.instance().setLogLevel(QualtricsLogLevel.NONE);
        } else {
            result.notImplemented();
        }
        result.success("Log level set successfully");
    }

    private final void handleRegisterViewVisit(MethodCall call, MethodChannel.Result result) {
        Qualtrics.instance().registerViewVisit((String) call.argument("viewName"));
        result.success(Boolean.TRUE);
    }

    private final void handleSetString(MethodCall call, MethodChannel.Result result) {
        Qualtrics.instance().properties.setString((String) call.argument(io.flutter.plugins.firebase.crashlytics.Constants.KEY), (String) call.argument("value"));
        result.success(Boolean.TRUE);
    }

    private final void handleSetNumber(MethodCall call, MethodChannel.Result result) {
        boolean z;
        String str = (String) call.argument(io.flutter.plugins.firebase.crashlytics.Constants.KEY);
        Double d = (Double) call.argument("value");
        if (d != null) {
            Qualtrics.instance().properties.setNumber(str, d.doubleValue());
            z = true;
        } else {
            z = false;
        }
        result.success(Boolean.valueOf(z));
    }

    private final void handleSetDateTime(MethodCall call, MethodChannel.Result result) {
        Qualtrics.instance().properties.setDateTime((String) call.argument(io.flutter.plugins.firebase.crashlytics.Constants.KEY));
        result.success(Boolean.TRUE);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
        this.binding = binding;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        this.binding = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        this.binding = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "");
        this.binding = binding;
    }
}
