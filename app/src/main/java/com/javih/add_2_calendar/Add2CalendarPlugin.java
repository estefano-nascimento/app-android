package com.javih.add_2_calendar;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.CalendarContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010 "}, d2 = {"Lcom/javih/add_2_calendar/Add2CalendarPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "Landroid/app/Activity;", "ColorUtilsCompanion", "Landroid/app/Activity;", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Add2CalendarPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Activity IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Context FlutterError;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "add_2_calendar");
        this.IsEnabledMessageCompanion = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        Context applicationContext;
        String string;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (Intrinsics.areEqual(p0.method, "add2Cal")) {
            Object objArgument = p0.argument("title");
            Intrinsics.checkNotNull(objArgument);
            String str = (String) objArgument;
            String str2 = (String) p0.argument("desc");
            String str3 = (String) p0.argument(FirebaseAnalytics.Param.LOCATION);
            Object objArgument2 = p0.argument("startDate");
            Intrinsics.checkNotNull(objArgument2);
            long jLongValue = ((Number) objArgument2).longValue();
            Object objArgument3 = p0.argument("endDate");
            Intrinsics.checkNotNull(objArgument3);
            long jLongValue2 = ((Number) objArgument3).longValue();
            String str4 = (String) p0.argument(RemoteConfigConstants.RequestFieldKey.TIME_ZONE);
            Object objArgument4 = p0.argument("allDay");
            Intrinsics.checkNotNull(objArgument4);
            boolean zBooleanValue = ((Boolean) objArgument4).booleanValue();
            HashMap map = (HashMap) p0.argument("recurrence");
            String str5 = (String) p0.argument("invites");
            Activity activity = this.IsEnabledMessage;
            if (activity != null) {
                Intrinsics.checkNotNull(activity);
                applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            } else {
                applicationContext = this.FlutterError;
                Intrinsics.checkNotNull(applicationContext);
            }
            Context context = applicationContext;
            Intent intent = new Intent("android.intent.action.INSERT");
            intent.setData(CalendarContract.Events.CONTENT_URI);
            intent.putExtra("title", str);
            if (str2 != null) {
                intent.putExtra("description", str2);
            }
            if (str3 != null) {
                intent.putExtra("eventLocation", str3);
            }
            intent.putExtra("eventTimezone", str4);
            intent.putExtra("eventEndTimezone", str4);
            intent.putExtra("beginTime", jLongValue);
            intent.putExtra("endTime", jLongValue2);
            intent.putExtra("allDay", zBooleanValue);
            boolean z = true;
            if (map != null) {
                String string2 = (String) map.get("rRule");
                if (string2 == null) {
                    Integer num = (Integer) map.get("frequency");
                    if (num != null) {
                        int iIntValue = num.intValue();
                        String str6 = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "FREQ=" : "FREQ=YEARLY" : "FREQ=MONTHLY" : "FREQ=WEEKLY" : "FREQ=DAILY";
                        StringBuilder sb = new StringBuilder();
                        sb.append(str6);
                        sb.append(';');
                        string = sb.toString();
                    } else {
                        string = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append("INTERVAL=");
                    Object obj = map.get("interval");
                    Intrinsics.checkNotNull(obj, "");
                    sb2.append(((Integer) obj).intValue());
                    sb2.append(';');
                    String string3 = sb2.toString();
                    Integer num2 = (Integer) map.get("ocurrences");
                    if (num2 != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(string3);
                        sb3.append("COUNT=");
                        sb3.append(num2.intValue());
                        sb3.append(';');
                        string3 = sb3.toString();
                    }
                    string2 = string3;
                    Long l = (Long) map.get("endDate");
                    if (l != null) {
                        Date date = new Date(l.longValue());
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss");
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(string2);
                        sb4.append("UNTIL=");
                        sb4.append(simpleDateFormat.format(date));
                        sb4.append(';');
                        string2 = sb4.toString();
                    }
                }
                intent.putExtra("rrule", string2);
            }
            if (str5 != null) {
                intent.putExtra("android.intent.extra.EMAIL", str5);
            }
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                z = false;
            }
            p1.success(Boolean.valueOf(z));
            return;
        }
        p1.notImplemented();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessageCompanion;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        this.IsEnabledMessage = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        this.IsEnabledMessage = null;
    }
}
