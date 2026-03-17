package androidx.appcompat.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes.dex */
public final class AppCompatResources {
    private AppCompatResources() {
    }

    public static ColorStateList IsEnabledMessage(Context context, int i) {
        return ContextCompat.getColorStateList(context, i);
    }

    public static Drawable ColorUtilsCompanion(Context context, int i) {
        return ResourceManagerInternal.ColorUtils().IsEnabledMessageCompanion(context, i);
    }
}
