package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPathMeasure;", "Landroidx/compose/ui/graphics/PathMeasure;", "Landroid/graphics/PathMeasure;", "p0", "<init>", "(Landroid/graphics/PathMeasure;)V", "", "p1", "Landroidx/compose/ui/graphics/Path;", "p2", "", "p3", "IsEnabledMessageCompanion", "(FFLandroidx/compose/ui/graphics/Path;)Z", "", "FlutterError", "(Landroidx/compose/ui/graphics/Path;)V", "ColorUtils", "Landroid/graphics/PathMeasure;", "()F", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidPathMeasure implements PathMeasure {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final android.graphics.PathMeasure FlutterError;

    public AndroidPathMeasure(android.graphics.PathMeasure pathMeasure) {
        this.FlutterError = pathMeasure;
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public final float ColorUtils() {
        return this.FlutterError.getLength();
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public final boolean IsEnabledMessageCompanion(float f, float f2, Path path) {
        android.graphics.PathMeasure pathMeasure = this.FlutterError;
        if (path instanceof AndroidPath) {
            return pathMeasure.getSegment(f, f2, ((AndroidPath) path).getIsEnabledMessageCompanion(), true);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public final void FlutterError(Path path) {
        android.graphics.Path isEnabledMessageCompanion;
        android.graphics.PathMeasure pathMeasure = this.FlutterError;
        if (path == null) {
            isEnabledMessageCompanion = null;
        } else if (path instanceof AndroidPath) {
            isEnabledMessageCompanion = ((AndroidPath) path).getIsEnabledMessageCompanion();
        } else {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        pathMeasure.setPath(isEnabledMessageCompanion, false);
    }
}
