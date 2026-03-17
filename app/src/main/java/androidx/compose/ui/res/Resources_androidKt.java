package androidx.compose.ui.res;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/res/Resources;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroid/content/res/Resources;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Resources_androidKt {
    public static final Resources ColorUtils(Composer composer) {
        composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError());
        return ((Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion())).getResources();
    }
}
