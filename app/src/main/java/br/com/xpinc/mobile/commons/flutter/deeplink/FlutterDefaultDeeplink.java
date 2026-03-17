package br.com.xpinc.mobile.commons.flutter.deeplink;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0017X\u0097D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0017X\u0097D¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDefaultDeeplink;", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;", "<init>", "()V", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "", "requireLogin", "Z", "getRequireLogin", "()Z", "requireMainActivity", "getRequireMainActivity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterDefaultDeeplink implements FlutterDeeplink {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String path = "";
    private final boolean requireLogin;
    private final boolean requireMainActivity;

    @Inject
    public FlutterDefaultDeeplink() {
    }

    @Override // br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink
    public final Intent resolveIntent(Context context, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterDeeplink.DefaultImpls.resolveIntent(this, context, str);
        }
        FlutterDeeplink.DefaultImpls.resolveIntent(this, context, str);
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink
    public final boolean getRequireMainActivity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.requireMainActivity;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink
    public final boolean getRequireLogin() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requireLogin;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink
    public final String getPath() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.path;
        int i4 = i2 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
