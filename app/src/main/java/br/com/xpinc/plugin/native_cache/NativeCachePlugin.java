package br.com.xpinc.plugin.native_cache;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00178C@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/plugin/native_cache/NativeCachePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroid/app/Application;", "ColorUtilsCompanion", "Landroid/app/Application;", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtils", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessage", "Landroid/content/SharedPreferences;", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "FlutterError", "()Landroid/content/SharedPreferences;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeCachePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessage;
    private Application ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SharedPreferences ColorUtils;

    private final SharedPreferences FlutterError() {
        int i = 2 % 2;
        if (this.ColorUtils == null) {
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            Application application = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            Application application2 = this.ColorUtilsCompanion;
            if (application2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = FlutterError + 75;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            } else {
                application = application2;
            }
            this.ColorUtils = application.getSharedPreferences("DEFAULT_SHARED_PREFS", 0);
        }
        return this.ColorUtils;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = new MethodChannel(p0.getBinaryMessenger(), "native_cache");
        Context applicationContext = p0.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "");
        this.ColorUtilsCompanion = (Application) applicationContext;
        MethodChannel methodChannel = this.IsEnabledMessage;
        Object obj = null;
        if (methodChannel == null) {
            int i2 = FlutterError + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                throw null;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
        int i4 = IsEnabledMessage + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r10, io.flutter.plugin.common.MethodChannel.Result r11) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            java.lang.String r2 = r10.method
            java.lang.String r3 = "set"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            java.lang.String r4 = "argument 'key' must be not null"
            java.lang.String r5 = "INVALID_ARGS"
            java.lang.String r6 = "key"
            r7 = 0
            if (r3 == 0) goto L7f
            android.content.SharedPreferences r2 = r9.FlutterError()
            if (r2 == 0) goto L30
            int r3 = br.com.xpinc.plugin.native_cache.NativeCachePlugin.FlutterError
            int r3 = r3 + 21
            int r8 = r3 % 128
            br.com.xpinc.plugin.native_cache.NativeCachePlugin.IsEnabledMessage = r8
            int r3 = r3 % r0
            android.content.SharedPreferences$Editor r2 = r2.edit()
            goto L31
        L30:
            r2 = r7
        L31:
            java.lang.Object r3 = r10.argument(r6)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r6 = "value"
            java.lang.Object r10 = r10.argument(r6)
            java.lang.String r10 = (java.lang.String) r10
            r6 = r3
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            if (r6 == 0) goto L7b
            int r6 = r6.length()
            if (r6 == 0) goto L7b
            int r1 = br.com.xpinc.plugin.native_cache.NativeCachePlugin.FlutterError
            int r1 = r1 + 125
            int r4 = r1 % 128
            br.com.xpinc.plugin.native_cache.NativeCachePlugin.IsEnabledMessage = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L5c
            r1 = 14
            int r1 = r1 / 0
            if (r2 == 0) goto L72
            goto L5e
        L5c:
            if (r2 == 0) goto L72
        L5e:
            int r4 = r4 + 95
            int r1 = r4 % 128
            br.com.xpinc.plugin.native_cache.NativeCachePlugin.FlutterError = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L6f
            r2.putString(r3, r10)
            r10 = 37
            int r10 = r10 / 0
            goto L72
        L6f:
            r2.putString(r3, r10)
        L72:
            if (r2 == 0) goto L77
            r2.apply()
        L77:
            r11.success(r7)
            return
        L7b:
            r11.error(r5, r4, r1)
            return
        L7f:
            java.lang.String r3 = "get"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto Laa
            android.content.SharedPreferences r0 = r9.FlutterError()
            if (r0 == 0) goto La9
            java.lang.Object r10 = r10.argument(r6)
            java.lang.String r10 = (java.lang.String) r10
            r2 = r10
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto La6
            int r2 = r2.length()
            if (r2 == 0) goto La6
            java.lang.String r10 = r0.getString(r10, r7)
            r11.success(r10)
            return
        La6:
            r11.error(r5, r4, r1)
        La9:
            return
        Laa:
            r11.notImplemented()
            int r10 = br.com.xpinc.plugin.native_cache.NativeCachePlugin.IsEnabledMessage
            int r10 = r10 + 99
            int r11 = r10 % 128
            br.com.xpinc.plugin.native_cache.NativeCachePlugin.FlutterError = r11
            int r10 = r10 % r0
            if (r10 == 0) goto Lb9
            return
        Lb9:
            r7.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.native_cache.NativeCachePlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.IsEnabledMessage;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = FlutterError + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }
}
