package androidx.compose.ui.node;

import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\fH&ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH&¢\u0006\u0004\b\u0003\u0010\u0012J\"\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\rH&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0013J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0016H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0015J1\u0010\u000e\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H&¢\u0006\u0004\b\u000e\u0010\u001aJ\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u000bJ\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J'\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u000e\u0010\u001fø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/OwnedLayer;", "", "", "ColorUtils", "()V", "Landroidx/compose/ui/graphics/Canvas;", "p0", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/Canvas;)V", "invalidate", "Landroidx/compose/ui/graphics/Matrix;", "([F)V", "Landroidx/compose/ui/geometry/Offset;", "", "IsEnabledMessage", "(J)Z", "Landroidx/compose/ui/geometry/MutableRect;", "p1", "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "(JZ)J", "Landroidx/compose/ui/unit/IntOffset;", "(J)V", "Landroidx/compose/ui/unit/IntSize;", "ColorUtilsCompanion", "Lkotlin/Function1;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "p2", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface OwnedLayer {
    void ColorUtils();

    void ColorUtils(MutableRect p0, boolean p1);

    void ColorUtils(float[] p0);

    void ColorUtilsCompanion(long p0);

    void IsEnabledMessage(ReusableGraphicsLayerScope p0, LayoutDirection p1, Density p2);

    void IsEnabledMessage(Function1<? super Canvas, Unit> p0, Function0<Unit> p1);

    boolean IsEnabledMessage(long p0);

    long IsEnabledMessageCompanion(long p0, boolean p1);

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(long p0);

    void IsEnabledMessageCompanion(Canvas p0);

    void IsEnabledMessageCompanion(float[] p0);

    void invalidate();
}
