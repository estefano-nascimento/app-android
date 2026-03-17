package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\b\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/layout/ModifierInfo;", "", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/LayoutCoordinates;", "FlutterError", "IsEnabledMessage", "Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "ColorUtilsCompanion", "Landroidx/compose/ui/Modifier;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ModifierInfo {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Modifier ColorUtils;
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LayoutCoordinates FlutterError;

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModifierInfo(");
        sb.append(this.ColorUtils);
        sb.append(", ");
        sb.append(this.FlutterError);
        sb.append(", ");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }
}
