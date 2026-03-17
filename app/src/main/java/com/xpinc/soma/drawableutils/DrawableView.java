package com.xpinc.soma.drawableutils;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nR.\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R*\u0010\u001d\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019"}, d2 = {"Lcom/xpinc/soma/drawableutils/DrawableView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "p0", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/drawable/Drawable;", "value", "drawable", "Landroid/graphics/drawable/Drawable;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "setDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "drawableWidth", "I", "getDrawableWidth", "()I", "setDrawableWidth", "(I)V", "drawableHeight", "getDrawableHeight", "setDrawableHeight", TtmlNode.ATTR_TTS_COLOR, "getColor", "setColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DrawableView extends View {
    private int color;
    private Drawable drawable;
    private int drawableHeight;
    private int drawableWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawableView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        setLayoutParams(new ViewGroup.LayoutParams(this.drawableWidth, this.drawableHeight));
    }

    public final void setDrawable(Drawable drawable) {
        this.drawable = drawable;
        invalidate();
    }

    public final void setDrawableWidth(int i) {
        this.drawableWidth = i;
        invalidate();
    }

    public final void setDrawableHeight(int i) {
        this.drawableHeight = i;
        invalidate();
    }

    public final void setColor(int i) {
        this.color = i;
        if (Build.VERSION.SDK_INT >= 29) {
            Drawable drawable = this.drawable;
            if (drawable != null) {
                Api26Bitmap$$ExternalSyntheticApiModelOutline0.ToggleMessage();
                drawable.setColorFilter(Api26Bitmap$$ExternalSyntheticApiModelOutline0.dq_(this.color, BlendMode.SRC_IN));
            }
        } else {
            Drawable drawable2 = this.drawable;
            if (drawable2 != null) {
                drawable2.setColorFilter(this.color, PorterDuff.Mode.SRC_IN);
            }
        }
        invalidate();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, this.drawableWidth, this.drawableHeight);
        }
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            drawable2.draw(p0);
        }
    }

    public final int getDrawableWidth() {
        return this.drawableWidth;
    }

    public final int getDrawableHeight() {
        return this.drawableHeight;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final int getColor() {
        return this.color;
    }
}
