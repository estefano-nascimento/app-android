package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/OffsetEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroid/graphics/RenderEffect;", "eU_", "()Landroid/graphics/RenderEffect;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/geometry/Offset;", "FlutterError", "J", "ColorUtils", "Landroidx/compose/ui/graphics/RenderEffect;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OffsetEffect extends RenderEffect {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RenderEffect ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtils;

    @Override // androidx.compose.ui.graphics.RenderEffect
    /* JADX INFO: renamed from: eU_ */
    protected final android.graphics.RenderEffect getColorUtilsCompanion() {
        RenderEffectVerificationHelper renderEffectVerificationHelper = RenderEffectVerificationHelper.INSTANCE;
        return RenderEffectVerificationHelper.eW_(this.ColorUtilsCompanion, this.ColorUtils);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof OffsetEffect)) {
            return false;
        }
        OffsetEffect offsetEffect = (OffsetEffect) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, offsetEffect.ColorUtilsCompanion) && Offset.FlutterError(this.ColorUtils, offsetEffect.ColorUtils);
    }

    public final int hashCode() {
        RenderEffect renderEffect = this.ColorUtilsCompanion;
        return ((renderEffect != null ? renderEffect.hashCode() : 0) * 31) + Offset.WakelockPlusApi(this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OffsetEffect(renderEffect=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", offset=");
        sb.append((Object) Offset.ArtificialStackFrames(this.ColorUtils));
        sb.append(')');
        return sb.toString();
    }
}
