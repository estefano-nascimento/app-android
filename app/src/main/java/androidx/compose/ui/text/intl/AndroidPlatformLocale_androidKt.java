package androidx.compose.ui.text.intl;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidPlatformLocale_androidKt {
    public static final PlatformLocaleDelegate ColorUtilsCompanion() {
        if (Build.VERSION.SDK_INT >= 24) {
            return new AndroidLocaleDelegateAPI24();
        }
        return new AndroidLocaleDelegateAPI23();
    }
}
