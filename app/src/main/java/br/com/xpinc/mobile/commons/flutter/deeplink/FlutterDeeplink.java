package br.com.xpinc.mobile.commons.flutter.deeplink;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;", "", "Landroid/content/Context;", "context", "", SearchIntents.EXTRA_QUERY, "Landroid/content/Intent;", "resolveIntent", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "", "getRequireLogin", "()Z", "requireLogin", "getRequireMainActivity", "requireMainActivity", "getPath", "()Ljava/lang/String;", "path"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FlutterDeeplink {
    String getPath();

    boolean getRequireLogin();

    boolean getRequireMainActivity();

    Intent resolveIntent(Context context, String str);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        public static Intent resolveIntent(FlutterDeeplink flutterDeeplink, Context context, String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            CommonsFlutterActivity.Companion companion = CommonsFlutterActivity.INSTANCE;
            String path = flutterDeeplink.getPath();
            StringBuilder sb = new StringBuilder();
            sb.append(path);
            sb.append(Global.QUESTION);
            sb.append(str);
            Intent intentNewInstance$default = CommonsFlutterActivity.Companion.newInstance$default(companion, context, sb.toString(), null, 4, null);
            int i2 = IsEnabledMessage + 63;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return intentNewInstance$default;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
