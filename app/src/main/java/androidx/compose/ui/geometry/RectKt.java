package androidx.compose.ui.geometry;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a \u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "p1", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "(JJ)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Size;", "ColorUtilsCompanion", "", "ColorUtils", "(JF)Landroidx/compose/ui/geometry/Rect;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RectKt {
    public static final Rect ColorUtilsCompanion(long j, long j2) {
        return new Rect(Offset.ToggleMessage(j), Offset.Messages_gKt(j), Offset.ToggleMessage(j) + Size.IsEnabledMessage(j2), Offset.Messages_gKt(j) + Size.FlutterError(j2));
    }

    public static final Rect IsEnabledMessageCompanion(long j, long j2) {
        return new Rect(Offset.ToggleMessage(j), Offset.Messages_gKt(j), Offset.ToggleMessage(j2), Offset.Messages_gKt(j2));
    }

    public static final Rect ColorUtils(long j, float f) {
        return new Rect(Offset.ToggleMessage(j) - f, Offset.Messages_gKt(j) - f, Offset.ToggleMessage(j) + f, Offset.Messages_gKt(j) + f);
    }
}
