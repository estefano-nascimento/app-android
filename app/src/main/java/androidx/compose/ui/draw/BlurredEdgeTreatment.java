package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u0004\u0018\u00010\u0002"}, d2 = {"Landroidx/compose/ui/draw/BlurredEdgeTreatment;", "", "Landroidx/compose/ui/graphics/Shape;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Shape;", "IsEnabledMessage", "Companion", "shape"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class BlurredEdgeTreatment {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Shape IsEnabledMessage;
    private static final Shape ColorUtils = RectangleShapeKt.ColorUtilsCompanion();
    private static final Shape IsEnabledMessageCompanion = null;

    public final boolean equals(Object obj) {
        return (obj instanceof BlurredEdgeTreatment) && Intrinsics.areEqual(this.IsEnabledMessage, ((BlurredEdgeTreatment) obj).IsEnabledMessage);
    }

    public final int hashCode() {
        Shape shape = this.IsEnabledMessage;
        if (shape == null) {
            return 0;
        }
        return shape.hashCode();
    }

    public final String toString() {
        Shape shape = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("BlurredEdgeTreatment(shape=");
        sb.append(shape);
        sb.append(')');
        return sb.toString();
    }
}
