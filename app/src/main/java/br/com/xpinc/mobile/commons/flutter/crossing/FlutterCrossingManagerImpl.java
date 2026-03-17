package br.com.xpinc.mobile.commons.flutter.crossing;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManagerImpl;", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialRoute", "", "useFragmentActivityInstead", "", "crossToFlutter", "(Landroid/content/Context;Ljava/lang/String;Z)V", "engineId", "Landroid/content/Intent;", "buildIntent", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterCrossingManagerImpl implements FlutterCrossingManager {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public FlutterCrossingManagerImpl() {
    }

    @Override // br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager
    public final void crossToFlutter(Context context, String initialRoute, boolean useFragmentActivityInstead) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(initialRoute, "");
        DeeplinkExtensionsKt.IsEnabledMessage(FlutterCrossingManager.DefaultImpls.buildIntent$default(this, context, initialRoute, null, useFragmentActivityInstead, 4, null), context);
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager
    public final Intent buildIntent(Context context, String initialRoute, String engineId, boolean useFragmentActivityInstead) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(initialRoute, "");
        Intent intentNewInstance = CommonsFlutterFragmentActivity.INSTANCE.newInstance(context, initialRoute, engineId);
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentNewInstance;
    }
}
