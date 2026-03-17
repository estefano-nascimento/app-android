package br.com.xpinc.plugin.open_settings;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.measurement.internal.zzga;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0007\u0010\u001cR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/plugin/open_settings/OpenSettingsPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "", "ColorUtils", "()Z", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "p0", "", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromActivity", "onDetachedFromActivityForConfigChanges", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "onReattachedToActivityForConfigChanges", "FlutterError", "", "(Ljava/lang/String;)Z", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "ColorUtilsCompanion", "Ljava/lang/ref/WeakReference;", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel;", "Landroid/content/Context;", "IsEnabledMessageCompanion", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OpenSettingsPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private WeakReference<Activity> ColorUtils;
    private MethodChannel IsEnabledMessage;
    private Context IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | (~(i7 | i5));
        int i10 = ~(i6 | i5);
        int i11 = ~i5;
        int i12 = (~(i4 | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i6 + i5 + i3 + ((-1570926368) * i2) + ((-1409401439) * i);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i6) - 657981440) + (821186744 * i5) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i3) + (1124073472 * i2) + ((-332922880) * i) + ((-1182662656) * i15);
        int i17 = (i6 * 1410161459) + 847508490 + (i5 * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i3 * 1410159841) + (i2 * 1126552800) + (i * (-1948647807)) + (i15 * (-1287520256));
        if (i16 + (i17 * i17 * (-1577189376)) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        OpenSettingsPlugin openSettingsPlugin = (OpenSettingsPlugin) objArr[0];
        ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) objArr[1];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(activityPluginBinding, "");
        openSettingsPlugin.ColorUtils = new WeakReference<>(activityPluginBinding.getActivity());
        int i19 = FlutterError + 33;
        ColorUtils = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "open_settings");
        this.IsEnabledMessage = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        this.IsEnabledMessageCompanion = applicationContext;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessage;
        Object obj = null;
        if (methodChannel == null) {
            int i4 = FlutterError + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                obj.hashCode();
                throw null;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        int i6 = ColorUtils + 125;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String str = p0.method;
        if (str != null) {
            int i4 = ColorUtils + 65;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int iHashCode = str.hashCode();
            if (iHashCode != -1502873565) {
                int i6 = ColorUtils + 55;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
                if (iHashCode != 1514045973) {
                    if (iHashCode == 1946747002 && str.equals("moveToBackground")) {
                        p1.success(Boolean.valueOf(ColorUtils()));
                        return;
                    }
                } else if (str.equals("openCurrentAppSettings")) {
                    int i7 = ColorUtils + 37;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    int iColorUtils = zzga.ColorUtils();
                    int iColorUtils2 = zzga.ColorUtils();
                    p1.success(Boolean.valueOf(((Boolean) IsEnabledMessageCompanion(zzga.ColorUtils(), zzga.ColorUtils(), iColorUtils2, iColorUtils, -1678056945, 1678056946, new Object[]{this})).booleanValue()));
                    return;
                }
            } else if (str.equals("openDateAndHour")) {
                int i9 = FlutterError + 73;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    p1.success(Boolean.valueOf(ColorUtils("android.settings.DATE_SETTINGS")));
                    return;
                } else {
                    p1.success(Boolean.valueOf(ColorUtils("android.settings.DATE_SETTINGS")));
                    int i10 = 63 / 0;
                    return;
                }
            }
        }
        p1.notImplemented();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = new WeakReference<>(p0.getActivity());
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        WeakReference<Activity> weakReference = null;
        if (i2 % 2 != 0) {
            weakReference.hashCode();
            throw null;
        }
        WeakReference<Activity> weakReference2 = this.ColorUtils;
        if (weakReference2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = FlutterError + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            weakReference = weakReference2;
        }
        weakReference.clear();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        WeakReference<Activity> weakReference = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        WeakReference<Activity> weakReference2 = this.ColorUtils;
        if (weakReference2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ColorUtils + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            weakReference = weakReference2;
        }
        weakReference.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0004, B:6:0x001a, B:11:0x002f, B:13:0x0036, B:15:0x003a, B:19:0x004f, B:28:0x0068, B:25:0x005a, B:23:0x0056), top: B:32:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[PHI: r7
      0x0067: PHI (r7v17 android.content.Context) = (r7v13 android.content.Context), (r7v18 android.content.Context) binds: [B:24:0x0058, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean ColorUtils(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> L6c
            r2.<init>(r7)     // Catch: java.lang.Exception -> L6c
            java.lang.String r7 = r2.getAction()     // Catch: java.lang.Exception -> L6c
            if (r7 == 0) goto L6c
            int r7 = br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.ColorUtils
            int r7 = r7 + 35
            int r3 = r7 % 128
            br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.FlutterError = r3
            int r7 = r7 % r0
            r7 = 268435456(0x10000000, float:2.524355E-29)
            r2.setFlags(r7)     // Catch: java.lang.Exception -> L6c
            android.content.Context r7 = r6.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L6c
            r3 = 0
            java.lang.String r4 = ""
            if (r7 != 0) goto L3a
            int r7 = br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.FlutterError
            int r7 = r7 + 47
            int r5 = r7 % 128
            br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.ColorUtils = r5
            int r7 = r7 % r0
            if (r7 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L6c
            r7 = 72
            int r7 = r7 / r1
            goto L39
        L36:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L6c
        L39:
            r7 = r3
        L3a:
            android.content.pm.PackageManager r7 = r7.getPackageManager()     // Catch: java.lang.Exception -> L6c
            android.content.ComponentName r7 = r2.resolveActivity(r7)     // Catch: java.lang.Exception -> L6c
            if (r7 == 0) goto L6c
            int r7 = br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.ColorUtils
            int r7 = r7 + 43
            int r5 = r7 % 128
            br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.FlutterError = r5
            int r7 = r7 % r0
            if (r7 == 0) goto L56
            android.content.Context r7 = r6.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L6c
            r5 = 2
            int r5 = r5 / r1
            if (r7 != 0) goto L67
            goto L5a
        L56:
            android.content.Context r7 = r6.IsEnabledMessageCompanion     // Catch: java.lang.Exception -> L6c
            if (r7 != 0) goto L67
        L5a:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: java.lang.Exception -> L6c
            int r7 = br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.ColorUtils
            int r7 = r7 + 113
            int r4 = r7 % 128
            br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.FlutterError = r4
            int r7 = r7 % r0
            goto L68
        L67:
            r3 = r7
        L68:
            r3.startActivity(r2)     // Catch: java.lang.Exception -> L6c
            r1 = 1
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.open_settings.OpenSettingsPlugin.ColorUtils(java.lang.String):boolean");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        boolean z = false;
        OpenSettingsPlugin openSettingsPlugin = (OpenSettingsPlugin) objArr[0];
        int i = 2 % 2;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            Context context = openSettingsPlugin.IsEnabledMessageCompanion;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i2 = ColorUtils + 19;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                context = null;
            }
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            Context context3 = openSettingsPlugin.IsEnabledMessageCompanion;
            if (context3 == null) {
                int i4 = ColorUtils + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    context2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                context2 = context3;
            }
            context2.startActivity(intent);
            z = true;
        } catch (Exception unused) {
        }
        return Boolean.valueOf(z);
    }

    private final boolean ColorUtils() {
        int i = 2 % 2;
        WeakReference<Activity> weakReference = this.ColorUtils;
        if (weakReference == null) {
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            weakReference = null;
        }
        Activity activity = weakReference.get();
        if (activity != null) {
            int i4 = ColorUtils + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            activity.moveTaskToBack(true);
        }
        if (activity != null) {
            return true;
        }
        int i6 = FlutterError + 21;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding p0) {
        int iColorUtils = zzga.ColorUtils();
        int iColorUtils2 = zzga.ColorUtils();
        IsEnabledMessageCompanion(zzga.ColorUtils(), zzga.ColorUtils(), iColorUtils2, iColorUtils, 1475527072, -1475527072, new Object[]{this, p0});
    }

    private final boolean FlutterError() {
        Object[] objArr = {this};
        int iColorUtils = zzga.ColorUtils();
        return ((Boolean) IsEnabledMessageCompanion(zzga.ColorUtils(), zzga.ColorUtils(), zzga.ColorUtils(), iColorUtils, -1678056945, 1678056946, objArr)).booleanValue();
    }
}
