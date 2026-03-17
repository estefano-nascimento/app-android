package androidx.compose.ui.graphics;

import android.graphics.RectF;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntRect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0000*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\b"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "Landroid/graphics/RectF;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/RectF;", "Landroid/graphics/Rect;", "Landroidx/compose/ui/unit/IntRect;", "IsEnabledMessage", "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/IntRect;", "(Landroid/graphics/Rect;)Landroidx/compose/ui/geometry/Rect;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RectHelper_androidKt {
    public static final RectF IsEnabledMessageCompanion(Rect rect) {
        return new RectF(rect.getColorUtils(), rect.getFlutterError(), rect.getIsEnabledMessageCompanion(), rect.getIsEnabledMessage());
    }

    public static final Rect IsEnabledMessageCompanion(android.graphics.Rect rect) {
        return new Rect(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final IntRect IsEnabledMessage(android.graphics.Rect rect) {
        return new IntRect(rect.left, rect.top, rect.right, rect.bottom);
    }
}
