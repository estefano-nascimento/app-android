package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class TintResources extends ResourcesWrapper {
    private final WeakReference<Context> ColorUtilsCompanion;

    @Override // androidx.appcompat.widget.ResourcesWrapper, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawableIsEnabledMessage = IsEnabledMessage(i);
        Context context = this.ColorUtilsCompanion.get();
        if (drawableIsEnabledMessage != null && context != null) {
            ResourceManagerInternal.ColorUtils().IsEnabledMessage(context, i, drawableIsEnabledMessage);
        }
        return drawableIsEnabledMessage;
    }
}
