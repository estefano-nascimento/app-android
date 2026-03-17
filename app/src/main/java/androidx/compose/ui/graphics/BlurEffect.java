package androidx.compose.ui.graphics;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/BlurEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "p0", "", "p1", "p2", "Landroidx/compose/ui/graphics/TileMode;", "p3", "<init>", "(Landroidx/compose/ui/graphics/RenderEffect;FFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/RenderEffect;", "eU_", "()Landroid/graphics/RenderEffect;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/RenderEffect;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BlurEffect extends RenderEffect {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RenderEffect ColorUtils;

    private BlurEffect(RenderEffect renderEffect, float f, float f2, int i) {
        super(null);
        this.ColorUtils = renderEffect;
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = f2;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // androidx.compose.ui.graphics.RenderEffect
    /* JADX INFO: renamed from: eU_ */
    protected final android.graphics.RenderEffect getColorUtilsCompanion() {
        RenderEffectVerificationHelper renderEffectVerificationHelper = RenderEffectVerificationHelper.INSTANCE;
        return RenderEffectVerificationHelper.eV_(this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BlurEffect)) {
            return false;
        }
        BlurEffect blurEffect = (BlurEffect) p0;
        return this.IsEnabledMessage == blurEffect.IsEnabledMessage && this.ColorUtilsCompanion == blurEffect.ColorUtilsCompanion && TileMode.FlutterError(this.IsEnabledMessageCompanion, blurEffect.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, blurEffect.ColorUtils);
    }

    public final int hashCode() {
        RenderEffect renderEffect = this.ColorUtils;
        int iHashCode = renderEffect != null ? renderEffect.hashCode() : 0;
        return (((((iHashCode * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + TileMode.FlutterError(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurEffect(renderEffect=");
        sb.append(this.ColorUtils);
        sb.append(", radiusX=");
        sb.append(this.IsEnabledMessage);
        sb.append(", radiusY=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", edgeTreatment=");
        sb.append((Object) TileMode.IsEnabledMessage(this.IsEnabledMessageCompanion));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ BlurEffect(RenderEffect renderEffect, float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(renderEffect, f, f2, i);
    }
}
