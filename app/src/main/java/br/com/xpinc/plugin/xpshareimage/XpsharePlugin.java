package br.com.xpinc.plugin.xpshareimage;

import android.content.Context;
import br.com.xpinc.plugin.xpshareimage.ShareResult;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000bR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/plugin/xpshareimage/XpsharePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "p0", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "", "IsEnabledMessage", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "onMethodCall", "Landroid/content/Context;", "Landroid/content/Context;", "ColorUtilsCompanion", "Lio/flutter/plugin/common/MethodChannel;", "FlutterError", "Lio/flutter/plugin/common/MethodChannel;", "Lbr/com/xpinc/plugin/xpshareimage/ShareImageUseCase;", "Lbr/com/xpinc/plugin/xpshareimage/ShareImageUseCase;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XpsharePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ShareImageUseCase IsEnabledMessage = new ShareImageUseCaseImpl();
    private MethodChannel FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Context ColorUtilsCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "xpshare");
        this.FlutterError = methodChannel;
        methodChannel.setMethodCallHandler(this);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        r6.notImplemented();
        r5 = br.com.xpinc.plugin.xpshareimage.XpsharePlugin.ColorUtils + 125;
        br.com.xpinc.plugin.xpshareimage.XpsharePlugin.IsEnabledMessageCompanion = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if ((r5 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.method, "shareImage") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.method, "shareImage") != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        IsEnabledMessage(r5, r6);
     */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r5, io.flutter.plugin.common.MethodChannel.Result r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.xpshareimage.XpsharePlugin.ColorUtils
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.plugin.xpshareimage.XpsharePlugin.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "shareImage"
            java.lang.String r3 = ""
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.lang.String r1 = r5.method
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 71
            int r2 = r2 / 0
            if (r1 == 0) goto L37
            goto L33
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            java.lang.String r1 = r5.method
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L37
        L33:
            r4.IsEnabledMessage(r5, r6)
            return
        L37:
            r6.notImplemented()
            int r5 = br.com.xpinc.plugin.xpshareimage.XpsharePlugin.ColorUtils
            int r5 = r5 + 125
            int r6 = r5 % 128
            br.com.xpinc.plugin.xpshareimage.XpsharePlugin.IsEnabledMessageCompanion = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L46
            return
        L46:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpshareimage.XpsharePlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.FlutterError;
        if (methodChannel == null) {
            int i4 = IsEnabledMessageCompanion + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessageCompanion + 95;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        this.ColorUtilsCompanion = null;
    }

    private final void IsEnabledMessage(MethodCall p0, MethodChannel.Result p1) {
        int i = 2 % 2;
        ShareImageUseCase shareImageUseCase = this.IsEnabledMessage;
        Context context = this.ColorUtilsCompanion;
        String str = (String) p0.argument("path");
        if (str == null) {
            int i2 = ColorUtils + 75;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            str = "";
        }
        ShareResult shareResultIsEnabledMessageCompanion = shareImageUseCase.IsEnabledMessageCompanion(context, str);
        if (!(shareResultIsEnabledMessageCompanion instanceof ShareResult.Failure)) {
            if (Intrinsics.areEqual(shareResultIsEnabledMessageCompanion, ShareResult.Success.INSTANCE)) {
                p1.success("shared");
                return;
            } else {
                p1.error("Unknown result", null, null);
                return;
            }
        }
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            ShareResult.Failure failure = (ShareResult.Failure) shareResultIsEnabledMessageCompanion;
            p1.error(failure.ColorUtilsCompanion(), failure.IsEnabledMessageCompanion(), failure.ColorUtils());
        } else {
            ShareResult.Failure failure2 = (ShareResult.Failure) shareResultIsEnabledMessageCompanion;
            p1.error(failure2.ColorUtilsCompanion(), failure2.IsEnabledMessageCompanion(), failure2.ColorUtils());
            int i4 = 33 / 0;
        }
    }
}
