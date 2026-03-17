package br.com.xpinc.mobile.commons.linkhandler.domain;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.mobile.commons.linkhandler.OptionsLink;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\u00020\u000b8\u0017X\u0097D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\t\u0010\u0012R\u001a\u0010\u000e\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/domain/AppLinkOptionsLinkDefault;", "Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "", "Z", "()Z", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppLinkOptionsLinkDefault implements OptionsLink {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String ColorUtilsCompanion = "";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    @Inject
    public AppLinkOptionsLinkDefault() {
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.OptionsLink
    public final Intent ColorUtils(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.OptionsLink
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.IsEnabledMessage;
        int i4 = i3 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.OptionsLink
    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.OptionsLink
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
