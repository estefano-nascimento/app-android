package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "p0", "Landroid/graphics/Rect;", "p1", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroid/graphics/Rect;)V", "FlutterError", "Landroid/graphics/Rect;", "ColorUtils", "()Landroid/graphics/Rect;", "ColorUtilsCompanion", "IsEnabledMessage", "Landroidx/compose/ui/semantics/SemanticsNode;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/semantics/SemanticsNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SemanticsNodeWithAdjustedBounds {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Rect ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SemanticsNode FlutterError;

    public SemanticsNodeWithAdjustedBounds(SemanticsNode semanticsNode, Rect rect) {
        this.FlutterError = semanticsNode;
        this.ColorUtilsCompanion = rect;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final SemanticsNode getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Rect getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
