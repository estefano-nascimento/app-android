package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u0088\u0001\u0007\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/ui/graphics/StampedPathEffectStyle;", "", "", "ColorUtils", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class StampedPathEffectStyle {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private static final int ColorUtilsCompanion = 0;
    private static final int FlutterError = 1;
    private static final int IsEnabledMessageCompanion = 2;

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final String toString() {
        int i = this.IsEnabledMessage;
        if (i == ColorUtilsCompanion) {
            return "Translate";
        }
        if (i == FlutterError) {
            return "Rotate";
        }
        return i == IsEnabledMessageCompanion ? "Morph" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StampedPathEffectStyle) && this.IsEnabledMessage == ((StampedPathEffectStyle) obj).IsEnabledMessage;
    }
}
