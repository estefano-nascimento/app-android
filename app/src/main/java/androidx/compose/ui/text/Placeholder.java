package androidx.compose.ui.text;

import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\u00020\u00118\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u0015\u001a\u00020\f8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/Placeholder;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/TextUnit;", "ColorUtils", "J", "IsEnabledMessageCompanion", "()J", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "FlutterError", "I", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Placeholder {
    private final long ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private final long IsEnabledMessage;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Placeholder)) {
            return false;
        }
        Placeholder placeholder = (Placeholder) p0;
        return TextUnit.FlutterError(this.IsEnabledMessage, placeholder.IsEnabledMessage) && TextUnit.FlutterError(this.ColorUtils, placeholder.ColorUtils) && PlaceholderVerticalAlign.FlutterError(this.ColorUtilsCompanion, placeholder.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iToggleMessageCompanion = TextUnit.ToggleMessageCompanion(this.IsEnabledMessage);
        return (((iToggleMessageCompanion * 31) + TextUnit.ToggleMessageCompanion(this.ColorUtils)) * 31) + PlaceholderVerticalAlign.ColorUtilsCompanion(this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Placeholder(width=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.IsEnabledMessage));
        sb.append(", height=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.ColorUtils));
        sb.append(", placeholderVerticalAlign=");
        sb.append((Object) PlaceholderVerticalAlign.FlutterError(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }
}
