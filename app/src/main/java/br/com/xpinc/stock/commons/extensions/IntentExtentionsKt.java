package br.com.xpinc.stock.commons.extensions;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Intent;", "", "p0", "FlutterError", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IntentExtentionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final String FlutterError(Intent intent, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            Intrinsics.checkNotNullParameter(str, "");
            String stringExtra = intent.getStringExtra(str);
            Intrinsics.checkNotNull(stringExtra);
            return stringExtra;
        }
        Intrinsics.checkNotNullParameter(intent, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNull(intent.getStringExtra(str));
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
