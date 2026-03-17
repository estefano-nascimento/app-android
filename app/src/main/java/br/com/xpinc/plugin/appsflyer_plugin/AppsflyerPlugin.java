package br.com.xpinc.plugin.appsflyer_plugin;

import android.content.Context;
import br.com.xpinc.plugin.appsflyer_plugin.link_generator.DeeplinkGenerator;
import br.com.xpinc.plugin.appsflyer_plugin.link_generator.DeeplinkGeneratorImpl;
import com.appsflyer.AppsFlyerLib;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\rR\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b"}, d2 = {"Lbr/com/xpinc/plugin/appsflyer_plugin/AppsflyerPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/plugin/common/MethodChannel$Result;", "p0", "", "FlutterError", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodCall;", "p1", "ColorUtils", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtilsCompanion", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "onMethodCall", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessage", "Lio/flutter/plugin/common/MethodChannel;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/content/Context;", "Lbr/com/xpinc/plugin/appsflyer_plugin/link_generator/DeeplinkGenerator;", "Lbr/com/xpinc/plugin/appsflyer_plugin/link_generator/DeeplinkGenerator;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AppsflyerPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final Companion Companion;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private DeeplinkGenerator FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private MethodChannel IsEnabledMessageCompanion;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = new MethodChannel(p0.getBinaryMessenger(), "appsflyer_plugin");
        this.FlutterError = new DeeplinkGeneratorImpl();
        this.ColorUtilsCompanion = p0.getApplicationContext();
        MethodChannel methodChannel = this.IsEnabledMessageCompanion;
        if (methodChannel == null) {
            int i2 = Messages_gKt + 109;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 7;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 / 4;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[PHI: r1 r2
      0x0036: PHI (r1v6 com.appsflyer.AppsFlyerLib) = (r1v4 com.appsflyer.AppsFlyerLib), (r1v7 com.appsflyer.AppsFlyerLib) binds: [B:8:0x0033, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r2v6 java.lang.String) = (r2v3 java.lang.String), (r2v8 java.lang.String) binds: [B:8:0x0033, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(io.flutter.plugin.common.MethodCall r6, io.flutter.plugin.common.MethodChannel.Result r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "event"
            java.lang.String r3 = ""
            if (r1 != 0) goto L26
            com.appsflyer.AppsFlyerLib r1 = com.appsflyer.AppsFlyerLib.getInstance()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.Object r2 = r6.argument(r2)
            java.lang.String r2 = (java.lang.String) r2
            r4 = 45
            int r4 = r4 / 0
            if (r2 != 0) goto L36
            goto L37
        L26:
            com.appsflyer.AppsFlyerLib r1 = com.appsflyer.AppsFlyerLib.getInstance()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.Object r2 = r6.argument(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L36
            goto L37
        L36:
            r3 = r2
        L37:
            java.lang.String r2 = "parameters"
            java.lang.Object r6 = r6.argument(r2)
            java.util.Map r6 = (java.util.Map) r6
            android.content.Context r2 = r5.ColorUtilsCompanion
            r1.logEvent(r2, r3, r6)
            r6 = 0
            r7.success(r6)
            int r6 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt
            int r6 = r6 + 91
            int r7 = r6 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L57
            r6 = 33
            int r6 = r6 / 0
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ColorUtilsCompanion(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private final void FlutterError(MethodChannel.Result p0) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.ColorUtilsCompanion;
        if (context != null) {
            p0.success(AppsFlyerLib.getInstance().getAppsFlyerUID(context));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            int i4 = Messages_gKt + 47;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            p0.error("INVALID_CONTEXT_ACCESS", "Context is required in getAppsFlyerUID Actual is: null.", null);
            int i6 = Messages_gKt + 1;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void ColorUtils(MethodCall p0, final MethodChannel.Result p1) {
        Unit unit;
        Unit unit2;
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.ColorUtilsCompanion;
        Object obj = null;
        if (context != null) {
            final Map<String, ? extends Object> map = (Map) p0.argument("parameters");
            if (map != null) {
                int i4 = Messages_gKt;
                int i5 = i4 + 55;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                DeeplinkGenerator deeplinkGenerator = this.FlutterError;
                if (deeplinkGenerator == null) {
                    int i6 = i4 + 103;
                    ToggleMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    deeplinkGenerator = null;
                }
                deeplinkGenerator.IsEnabledMessageCompanion(context, map, new Function1<String, Unit>() { // from class: br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin$getShortLink$1$1$1
                    private static int $ColorUtilsCompanion = 0;
                    private static int $IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(String str) {
                        int i8 = 2 % 2;
                        int i9 = $ColorUtilsCompanion + 43;
                        $IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        ColorUtils(str);
                        Unit unit3 = Unit.INSTANCE;
                        int i11 = $ColorUtilsCompanion + 21;
                        $IsEnabledMessageCompanion = i11 % 128;
                        if (i11 % 2 == 0) {
                            int i12 = 76 / 0;
                        }
                        return unit3;
                    }

                    public final void ColorUtils(String str) {
                        int i8 = 2 % 2;
                        int i9 = $ColorUtilsCompanion + 23;
                        $IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        Intrinsics.checkNotNullParameter(str, "");
                        p1.success(str);
                        int i11 = $ColorUtilsCompanion + 19;
                        $IsEnabledMessageCompanion = i11 % 128;
                        int i12 = i11 % 2;
                    }

                    {
                        super(1);
                    }
                }, new Function1<String, Unit>() { // from class: br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin$getShortLink$1$1$2
                    private static int $IsEnabledMessage = 1;
                    private static int $IsEnabledMessageCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(String str) {
                        int i8 = 2 % 2;
                        int i9 = $IsEnabledMessage + 123;
                        $IsEnabledMessageCompanion = i9 % 128;
                        int i10 = i9 % 2;
                        ColorUtilsCompanion(str);
                        Unit unit3 = Unit.INSTANCE;
                        int i11 = $IsEnabledMessageCompanion + 35;
                        $IsEnabledMessage = i11 % 128;
                        if (i11 % 2 != 0) {
                            return unit3;
                        }
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }

                    public final void ColorUtilsCompanion(String str) {
                        int i8 = 2 % 2;
                        Intrinsics.checkNotNullParameter(str, "");
                        MethodChannel.Result result = p1;
                        Map<String, Object> map2 = map;
                        StringBuilder sb = new StringBuilder("Failed to create a share link: ");
                        sb.append(str);
                        sb.append("\n. Params used are: ");
                        sb.append(map2);
                        sb.append(".");
                        result.error("ERROR_SHORT_LINK", sb.toString(), null);
                        int i9 = $IsEnabledMessage + 89;
                        $IsEnabledMessageCompanion = i9 % 128;
                        if (i9 % 2 != 0) {
                            throw null;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                int i8 = ToggleMessageCompanion + 31;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
                p1.error("ERROR_SHORT_LINK", "Missing required parameter: one_link_template_id", null);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            p1.error("INVALID_CONTEXT_ACCESS", "Context is required. Actual is: null.", null);
        }
        int i10 = ToggleMessageCompanion + 5;
        Messages_gKt = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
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
            int r1 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.String r1 = r5.method
            r2 = 80
            int r2 = r2 / 0
            if (r1 == 0) goto L88
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.lang.String r1 = r5.method
            if (r1 == 0) goto L88
        L29:
            int r2 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion = r3
            int r2 = r2 % r0
            int r2 = r1.hashCode()
            r3 = -2037875744(0xffffffff86887be0, float:-5.133953E-35)
            if (r2 == r3) goto L5d
            r0 = 1989757366(0x769949b6, float:1.5545243E33)
            if (r2 == r0) goto L51
            r5 = 1998705368(0x7721d2d8, float:3.2821727E33)
            if (r2 != r5) goto L88
            java.lang.String r5 = "getAppsFlyerUID"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L88
            r4.FlutterError(r6)
            return
        L51:
            java.lang.String r0 = "logEvent"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L88
            r4.ColorUtilsCompanion(r5, r6)
            return
        L5d:
            java.lang.String r2 = "getShortLink"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L88
            int r1 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L81
            r4.ColorUtils(r5, r6)
            int r5 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion
            int r5 = r5 + 65
            int r6 = r5 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L80
            return
        L80:
            throw r2
        L81:
            r4.ColorUtils(r5, r6)
            r2.hashCode()
            throw r2
        L88:
            r6.notImplemented()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin.FlutterPluginBinding r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.ColorUtilsCompanion = r3
            io.flutter.plugin.common.MethodChannel r5 = r4.IsEnabledMessageCompanion
            r1 = 45
            int r1 = r1 / 0
            if (r5 != 0) goto L39
            goto L28
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r4.ColorUtilsCompanion = r3
            io.flutter.plugin.common.MethodChannel r5 = r4.IsEnabledMessageCompanion
            if (r5 != 0) goto L39
        L28:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r5 = br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.ToggleMessageCompanion
            int r5 = r5 + 35
            int r1 = r5 % 128
            br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.Messages_gKt = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L38
            r5 = 4
            int r5 = r5 / r0
        L38:
            r5 = r3
        L39:
            r5.setMethodCallHandler(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.appsflyer_plugin.AppsflyerPlugin.onDetachedFromEngine(io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/appsflyer_plugin/AppsflyerPlugin$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 77;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
