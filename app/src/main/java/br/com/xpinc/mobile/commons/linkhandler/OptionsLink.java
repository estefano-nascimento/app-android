package br.com.xpinc.mobile.commons.linkhandler;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;", "", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion", "", "()Z", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OptionsLink {
    Intent ColorUtils(Context p0, Uri p1);

    boolean ColorUtils();

    boolean ColorUtilsCompanion();

    String IsEnabledMessage();
}
