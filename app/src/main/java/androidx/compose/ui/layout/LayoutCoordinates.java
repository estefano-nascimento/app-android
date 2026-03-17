package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000bJ\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ\"\u0010\t\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\rH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00168'X¦\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "", "p0", "", "p1", "Landroidx/compose/ui/geometry/Rect;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "(J)J", "FlutterError", "Landroidx/compose/ui/graphics/Matrix;", "", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "IsEnabledMessageCompanion", "Messages_gKt", "()Z", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "p_", "ColorUtils", "Landroidx/compose/ui/unit/IntSize;", "ToggleMessageCompanion", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface LayoutCoordinates {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Rect ColorUtilsCompanion(LayoutCoordinates p0, boolean p1);

    long FlutterError(long p0);

    long IsEnabledMessage(long p0);

    long IsEnabledMessage(LayoutCoordinates p0, long p1);

    LayoutCoordinates IsEnabledMessage();

    void IsEnabledMessage(LayoutCoordinates p0, float[] p1);

    long IsEnabledMessageCompanion(long p0);

    boolean Messages_gKt();

    long ToggleMessageCompanion();

    LayoutCoordinates p_();

    /* JADX INFO: renamed from: androidx.compose.ui.layout.LayoutCoordinates$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
    }
}
