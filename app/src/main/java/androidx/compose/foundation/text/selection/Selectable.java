package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\fJ\"\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0019J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u0011\u0010\u001aJ\u000f\u0010\u0005\u001a\u00020\u001bH&¢\u0006\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0016\u001a\u00020\u001d8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u001eø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/Selectable;", "", "Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text/selection/SelectionLayoutBuilder;)V", "", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "(I)Landroidx/compose/ui/geometry/Rect;", "", "(I)F", "Landroidx/compose/foundation/text/selection/Selection;", "", "p1", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(Landroidx/compose/foundation/text/selection/Selection;Z)J", "FlutterError", "()I", "Landroidx/compose/ui/layout/LayoutCoordinates;", "ColorUtilsCompanion", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/text/TextRange;", "(I)J", "()Landroidx/compose/foundation/text/selection/Selection;", "Landroidx/compose/ui/text/AnnotatedString;", "()Landroidx/compose/ui/text/AnnotatedString;", "", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Selectable {
    float ColorUtils(int p0);

    long ColorUtils(Selection p0, boolean p1);

    Selection ColorUtils();

    float ColorUtilsCompanion(int p0);

    LayoutCoordinates ColorUtilsCompanion();

    int FlutterError();

    long FlutterError(int p0);

    long IsEnabledMessage();

    Rect IsEnabledMessage(int p0);

    float IsEnabledMessageCompanion(int p0);

    AnnotatedString IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(SelectionLayoutBuilder p0);
}
