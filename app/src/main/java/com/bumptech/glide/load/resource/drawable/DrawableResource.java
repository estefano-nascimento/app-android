package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DrawableResource<T extends Drawable> implements Resource<T>, Initializable {
    protected final T IsEnabledMessage;

    @Override // com.bumptech.glide.load.engine.Resource
    public final /* synthetic */ Object FlutterError() {
        Drawable.ConstantState constantState = this.IsEnabledMessage.getConstantState();
        return constantState == null ? this.IsEnabledMessage : constantState.newDrawable();
    }

    public DrawableResource(T t) {
        this.IsEnabledMessage = (T) Preconditions.IsEnabledMessage(t);
    }

    public void ColorUtils() {
        T t = this.IsEnabledMessage;
        if (t instanceof BitmapDrawable) {
            ((BitmapDrawable) t).getBitmap().prepareToDraw();
        } else if (t instanceof GifDrawable) {
            ((GifDrawable) t).IsEnabledMessage.FlutterError.FlutterError.prepareToDraw();
        }
    }
}
