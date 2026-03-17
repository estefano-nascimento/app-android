package androidx.core.splashscreen;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/core/splashscreen/MaskedDrawable;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Canvas;", "p0", "", "draw", "(Landroid/graphics/Canvas;)V", "", "getOpacity", "()I", "Landroid/graphics/Rect;", "onBoundsChange", "(Landroid/graphics/Rect;)V", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "IsEnabledMessage", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "Landroid/graphics/Path;", "ColorUtilsCompanion", "Landroid/graphics/Path;", "ColorUtils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MaskedDrawable extends Drawable {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Path ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Drawable IsEnabledMessageCompanion;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.clipPath(this.ColorUtils);
        this.IsEnabledMessageCompanion.draw(p0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int p0) {
        this.IsEnabledMessageCompanion.setAlpha(p0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter p0) {
        this.IsEnabledMessageCompanion.setColorFilter(p0);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.IsEnabledMessageCompanion.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onBoundsChange(p0);
        this.IsEnabledMessageCompanion.setBounds(p0);
        this.ColorUtils.offset(p0.exactCenterX(), p0.exactCenterY());
    }
}
