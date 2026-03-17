package androidx.compose.ui.text.font;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "p0", "Landroidx/compose/ui/text/font/AndroidFontResolveInterceptor;", "IsEnabledMessage", "(Landroid/content/Context;)Landroidx/compose/ui/text/font/AndroidFontResolveInterceptor;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontResolveInterceptor_androidKt {
    public static final AndroidFontResolveInterceptor IsEnabledMessage(Context context) {
        return new AndroidFontResolveInterceptor(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0);
    }
}
