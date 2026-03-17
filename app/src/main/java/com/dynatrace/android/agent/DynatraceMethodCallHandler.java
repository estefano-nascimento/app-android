package com.dynatrace.android.agent;

import android.location.Location;
import com.dynatrace.android.agent.conf.ConfigurationFactory;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.conf.DynatraceConfigurationBuilder;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.context.FlutterContext;
import com.dynatrace.android.agent.crash.PlatformType;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.net.URI;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class DynatraceMethodCallHandler implements MethodChannel.MethodCallHandler {
    private static final int PLATFORM_ANDROID = 0;
    private FlutterContext flutterContext;
    private Hashtable<Integer, DTXAction> actions = new Hashtable<>();
    private Hashtable<String, WebRequestTiming> webTimings = new Hashtable<>();
    private LinkedList<Integer> rootActions = new LinkedList<>();

    public DynatraceMethodCallHandler(FlutterContext flutterContext) {
        this.flutterContext = flutterContext;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.method.equals("enterAction")) {
            if (methodCall.argument("parent") != null) {
                enterActionWithParent((String) methodCall.argument("name"), ((Integer) methodCall.argument(Constants.KEY)).intValue(), ((Integer) methodCall.argument("parent")).intValue(), methodCall.argument("platform"));
                return;
            } else {
                enterAction((String) methodCall.argument("name"), ((Integer) methodCall.argument(Constants.KEY)).intValue(), methodCall.argument("platform"));
                return;
            }
        }
        if (methodCall.method.equals("leaveAction")) {
            leaveAction(((Integer) methodCall.argument(Constants.KEY)).intValue());
            return;
        }
        if (methodCall.method.equals("cancelAction")) {
            cancelAction(((Integer) methodCall.argument(Constants.KEY)).intValue());
            return;
        }
        if (methodCall.method.equals("endVisit")) {
            endVisit(methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportError")) {
            reportError((String) methodCall.argument("errorName"), ((Integer) methodCall.argument("errorCode")).intValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportErrorStacktrace")) {
            reportErrorStacktrace((String) methodCall.argument("errorName"), (String) methodCall.argument("errorValue"), (String) methodCall.argument(Constants.REASON), (String) methodCall.argument("stacktrace"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportCrash")) {
            reportCrash((String) methodCall.argument("errorValue"), (String) methodCall.argument(Constants.REASON), (String) methodCall.argument("stacktrace"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportCrashWithException")) {
            reportCrashWithException((String) methodCall.argument("crashName"), (String) methodCall.argument(Constants.REASON), (String) methodCall.argument("stacktrace"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportErrorInAction")) {
            reportErrorInAction(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("errorName"), ((Integer) methodCall.argument("errorCode")).intValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("identifyUser")) {
            identifyUser((String) methodCall.argument("user"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportEventInAction")) {
            reportEventInAction(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("name"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportStringValueInAction")) {
            reportStringValueInAction(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("name"), (String) methodCall.argument("value"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportIntValueInAction")) {
            reportIntValueInAction(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("name"), ((Integer) methodCall.argument("value")).intValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("reportDoubleValueInAction")) {
            reportDoubleValueInAction(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("name"), ((Double) methodCall.argument("value")).doubleValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("sendEvent")) {
            sendEvent((String) methodCall.argument("name"), (HashMap) methodCall.argument("attributes"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("sendBizEvent")) {
            sendBizEvent((String) methodCall.argument("type"), (HashMap) methodCall.argument("attributes"), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("setGPSLocation")) {
            setGPSLocation(((Double) methodCall.argument("latitude")).doubleValue(), ((Double) methodCall.argument("longitude")).doubleValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("flushEvents")) {
            flushEvents(methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("applyUserPrivacyOptions")) {
            applyUserPrivacyOptions(((Integer) methodCall.argument("dataCollectionLevel")).intValue(), ((Boolean) methodCall.argument("crashReportingOptedIn")).booleanValue(), methodCall.argument("platform"));
            return;
        }
        if (methodCall.method.equals("getUserPrivacyOptions")) {
            result.success(getUserPrivacyOptions(methodCall.argument("platform")));
            return;
        }
        if (methodCall.method.equals("getRequestTag")) {
            result.success(getRequestTag(((Integer) methodCall.argument(Constants.KEY)).intValue(), (String) methodCall.argument("url")));
            return;
        }
        if (methodCall.method.equals("getRequestTagForInterceptor")) {
            result.success(getRequestTagForInterceptor());
            return;
        }
        if (methodCall.method.equals("startWebRequestTiming")) {
            startWebRequestTiming((String) methodCall.argument("requestTag"));
            return;
        }
        if (methodCall.method.equals("stopWebRequestTiming")) {
            stopWebRequestTiming((String) methodCall.argument("requestTag"), (String) methodCall.argument("url"), ((Integer) methodCall.argument("responseCode")).intValue(), (String) methodCall.argument("responseMessage"));
            return;
        }
        if (methodCall.method.equals("stopWebRequestTimingWithSize")) {
            stopWebRequestTimingWithSize((String) methodCall.argument("requestTag"), (String) methodCall.argument("url"), ((Integer) methodCall.argument("responseCode")).intValue(), (String) methodCall.argument("responseMessage"), ((Integer) methodCall.argument("requestSize")).longValue(), ((Integer) methodCall.argument("responseSize")).longValue());
            return;
        }
        if (methodCall.method.equals("start")) {
            start((String) methodCall.argument("beaconUrl"), (String) methodCall.argument("applicationId"), (Boolean) methodCall.argument("userOptIn"), (Boolean) methodCall.argument("crashReporting"), (String) methodCall.argument("logLevel"), (Boolean) methodCall.argument("certificateValidation"));
            return;
        }
        if (methodCall.method.equals("getAutoStartConfiguration")) {
            HashMap map = new HashMap();
            map.put("autoStart", Boolean.valueOf(ConfigurationFactory.getConfiguration().autoStart));
            map.put("logLevel", Boolean.valueOf(ConfigurationFactory.getConfiguration().debugLogLevel));
            map.put("webRequest", Boolean.valueOf(ConfigurationFactory.getConfiguration().webRequestTiming));
            map.put("crashReporting", Boolean.valueOf(ConfigurationFactory.getConfiguration().crashReporting));
            result.success(map);
            return;
        }
        result.notImplemented();
    }

    private void start(String str, String str2, Boolean bool, Boolean bool2, String str3, Boolean bool3) {
        DynatraceConfigurationBuilder dynatraceConfigurationBuilder = new DynatraceConfigurationBuilder(str2, str);
        if (bool != null) {
            dynatraceConfigurationBuilder.withUserOptIn(bool.booleanValue());
        }
        if (bool2 != null) {
            dynatraceConfigurationBuilder.withCrashReporting(bool2.booleanValue());
        }
        if (str3 != null && str3.equals("debug")) {
            dynatraceConfigurationBuilder.withDebugLogging(true);
        }
        if (bool3 != null) {
            dynatraceConfigurationBuilder.withCertificateValidation(bool3.booleanValue());
        }
        Dynatrace.startup(this.flutterContext.getContext(), dynatraceConfigurationBuilder.buildConfiguration());
    }

    private void enterAction(String str, int i, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            this.actions.put(Integer.valueOf(i), Dynatrace.enterAction(str));
            this.rootActions.add(Integer.valueOf(i));
        }
    }

    private void enterActionWithParent(String str, int i, int i2, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            DTXAction dTXAction = this.actions.get(Integer.valueOf(i2));
            if (dTXAction != null) {
                this.actions.put(Integer.valueOf(i), Dynatrace.enterAction(str, dTXAction));
            } else {
                enterAction(str, i, obj);
            }
        }
    }

    private void leaveAction(int i) {
        DTXAction dTXAction = this.actions.get(Integer.valueOf(i));
        if (dTXAction != null) {
            if (dTXAction instanceof DTXAutoAction) {
                ((DTXAutoAction) dTXAction).startTimer();
            } else {
                dTXAction.leaveAction();
            }
            this.actions.remove(Integer.valueOf(i));
        }
        this.rootActions.remove(Integer.valueOf(i));
    }

    private void cancelAction(int i) {
        DTXAction dTXAction = this.actions.get(Integer.valueOf(i));
        if (dTXAction != null) {
            dTXAction.cancel();
            this.actions.remove(Integer.valueOf(i));
        }
        this.rootActions.remove(Integer.valueOf(i));
    }

    private void endVisit(Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.endVisit();
        }
    }

    private void reportError(String str, int i, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.reportError(str, i);
        }
    }

    private void reportErrorStacktrace(String str, String str2, String str3, String str4, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.reportError(PlatformType.CUSTOM, str, str2, str3, str4);
        }
    }

    public void reportCrash(String str, String str2, String str3, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.reportCrash(PlatformType.CUSTOM, str, str2, str3);
            Dynatrace.createNewSession();
        }
    }

    public void reportCrashWithException(String str, String str2, String str3, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.reportCrash(PlatformType.DART, str, str2, str3);
            Dynatrace.createNewSession();
        }
    }

    private void reportErrorInAction(int i, String str, int i2, Object obj) {
        DTXAction dTXAction;
        if (!shouldWorkOnAndroid(obj).booleanValue() || (dTXAction = this.actions.get(Integer.valueOf(i))) == null) {
            return;
        }
        dTXAction.reportError(str, i2);
    }

    private void sendEvent(String str, HashMap map, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.sendEvent(str, new JSONObject(map));
        }
    }

    private void sendBizEvent(String str, HashMap map, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.sendBizEvent(str, new JSONObject(map));
        }
    }

    private void identifyUser(String str, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.identifyUser(str);
        }
    }

    private void reportEventInAction(int i, String str, Object obj) {
        DTXAction dTXAction;
        if (!shouldWorkOnAndroid(obj).booleanValue() || (dTXAction = this.actions.get(Integer.valueOf(i))) == null) {
            return;
        }
        dTXAction.reportEvent(str);
    }

    private void reportStringValueInAction(int i, String str, String str2, Object obj) {
        DTXAction dTXAction;
        if (!shouldWorkOnAndroid(obj).booleanValue() || (dTXAction = this.actions.get(Integer.valueOf(i))) == null) {
            return;
        }
        dTXAction.reportValue(str, str2);
    }

    private void reportIntValueInAction(int i, String str, int i2, Object obj) {
        DTXAction dTXAction;
        if (!shouldWorkOnAndroid(obj).booleanValue() || (dTXAction = this.actions.get(Integer.valueOf(i))) == null) {
            return;
        }
        dTXAction.reportValue(str, i2);
    }

    private void reportDoubleValueInAction(int i, String str, double d, Object obj) {
        DTXAction dTXAction;
        if (!shouldWorkOnAndroid(obj).booleanValue() || (dTXAction = this.actions.get(Integer.valueOf(i))) == null) {
            return;
        }
        dTXAction.reportValue(str, d);
    }

    private void setGPSLocation(double d, double d2, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Location location = new Location("");
            location.setLatitude(d);
            location.setLongitude(d2);
            Dynatrace.setGpsLocation(location);
        }
    }

    private void flushEvents(Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            Dynatrace.flushEvents();
        }
    }

    private String getRequestTag(int i, String str) {
        DTXAction dTXAction;
        if (i != 0 && str != null && (dTXAction = this.actions.get(Integer.valueOf(i))) != null) {
            return dTXAction.getRequestTag();
        }
        return Dynatrace.getRequestTag();
    }

    private String getRequestTagForInterceptor() {
        DTXAction dTXAction;
        if (!this.rootActions.isEmpty() && (dTXAction = this.actions.get(this.rootActions.getLast())) != null) {
            return dTXAction.getRequestTag();
        }
        return Dynatrace.getRequestTag();
    }

    private void startWebRequestTiming(String str) {
        WebRequestTiming webRequestTiming;
        if (str == null || (webRequestTiming = Dynatrace.getWebRequestTiming(str)) == null) {
            return;
        }
        this.webTimings.put(str, webRequestTiming);
        webRequestTiming.startWebRequestTiming();
    }

    private void stopWebRequestTiming(String str, String str2, int i, String str3) {
        stopWebRequestTimingWithSize(str, str2, i, str3, -1L, -1L);
    }

    private void stopWebRequestTimingWithSize(String str, String str2, int i, String str3, long j, long j2) {
        WebRequestTiming webRequestTiming;
        if (str == null || (webRequestTiming = this.webTimings.get(str)) == null) {
            return;
        }
        try {
            webRequestTiming.stopWebRequestTiming(URI.create(str2), i, str3, j, j2);
            this.webTimings.remove(str);
        } catch (Exception unused) {
        }
    }

    private void applyUserPrivacyOptions(int i, boolean z, Object obj) {
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            UserPrivacyOptions.Builder builder = UserPrivacyOptions.builder();
            builder.withCrashReportingOptedIn(z);
            builder.withDataCollectionLevel(DataCollectionLevel.values()[i]);
            Dynatrace.applyUserPrivacyOptions(builder.build());
        }
    }

    private HashMap<String, Object> getUserPrivacyOptions(Object obj) {
        HashMap<String, Object> map = new HashMap<>();
        if (shouldWorkOnAndroid(obj).booleanValue()) {
            UserPrivacyOptions userPrivacyOptions = Dynatrace.getUserPrivacyOptions();
            map.put("dataCollectionLevel", Integer.valueOf(userPrivacyOptions.getDataCollectionLevel().ordinal()));
            map.put("crashReportingOptedIn", Boolean.valueOf(userPrivacyOptions.isCrashReportingOptedIn()));
        }
        return map;
    }

    private Boolean shouldWorkOnAndroid(Object obj) {
        return Boolean.valueOf(obj == null || ((Integer) obj).intValue() == 0);
    }
}
