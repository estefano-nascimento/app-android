package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/RenderEffectVerificationHelper;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/RenderEffect;", "p0", "", "p1", "p2", "Landroidx/compose/ui/graphics/TileMode;", "p3", "Landroid/graphics/RenderEffect;", "eV_", "(Landroidx/compose/ui/graphics/RenderEffect;FFI)Landroid/graphics/RenderEffect;", "Landroidx/compose/ui/geometry/Offset;", "eW_", "(Landroidx/compose/ui/graphics/RenderEffect;J)Landroid/graphics/RenderEffect;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RenderEffectVerificationHelper {
    public static final RenderEffectVerificationHelper INSTANCE = new RenderEffectVerificationHelper();

    private RenderEffectVerificationHelper() {
    }

    public static android.graphics.RenderEffect eV_(RenderEffect p0, float p1, float p2, int p3) {
        if (p0 == null) {
            return android.graphics.RenderEffect.createBlurEffect(p1, p2, AndroidTileMode_androidKt.FlutterError(p3));
        }
        return android.graphics.RenderEffect.createBlurEffect(p1, p2, p0.eT_(), AndroidTileMode_androidKt.FlutterError(p3));
    }

    public static android.graphics.RenderEffect eW_(RenderEffect p0, long p1) {
        if (p0 != null) {
            return android.graphics.RenderEffect.createOffsetEffect(Offset.ToggleMessage(p1), Offset.Messages_gKt(p1), p0.eT_());
        }
        return android.graphics.RenderEffect.createOffsetEffect(Offset.ToggleMessage(p1), Offset.Messages_gKt(p1));
    }
}
