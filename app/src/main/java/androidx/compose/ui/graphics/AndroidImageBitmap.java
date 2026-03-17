package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000b\u001a\u00020\r8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/AndroidImageBitmap;", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroid/graphics/Bitmap;", "p0", "<init>", "(Landroid/graphics/Bitmap;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "Landroid/graphics/Bitmap;", "ColorUtils", "()Landroid/graphics/Bitmap;", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "ColorUtilsCompanion", "()I", "", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidImageBitmap implements ImageBitmap {
    private final Bitmap IsEnabledMessageCompanion;

    public AndroidImageBitmap(Bitmap bitmap) {
        this.IsEnabledMessageCompanion = bitmap;
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion.getWidth();
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public final int IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.getHeight();
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public final int ColorUtilsCompanion() {
        return AndroidImageBitmap_androidKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getConfig());
    }

    @Override // androidx.compose.ui.graphics.ImageBitmap
    public final void FlutterError() {
        this.IsEnabledMessageCompanion.prepareToDraw();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Bitmap getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
