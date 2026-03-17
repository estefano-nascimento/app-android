package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0005\u0010\b\"\u0018\u0010\u0005\u001a\u00020\u0000*\u00020\t8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontWeight;", "p0", "Landroidx/compose/ui/text/font/FontStyle;", "p1", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/FontWeight;I)I", "", "(ZZ)I", "Landroidx/compose/ui/text/font/FontWeight$Companion;", "()Landroidx/compose/ui/text/font/FontWeight;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidFontUtils_androidKt {
    public static final int ColorUtilsCompanion(boolean z, boolean z2) {
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    public static final FontWeight ColorUtilsCompanion() {
        return FontWeight.Companion.ToggleMessageCompanion();
    }

    public static final int ColorUtilsCompanion(FontWeight fontWeight, int i) {
        FontWeight.Companion companion = FontWeight.INSTANCE;
        boolean z = Intrinsics.compare(fontWeight.FlutterError, FontWeight.Companion.ToggleMessageCompanion().FlutterError) >= 0;
        FontStyle.Companion companion2 = FontStyle.INSTANCE;
        return ColorUtilsCompanion(z, FontStyle.IsEnabledMessageCompanion(i, FontStyle.Companion.FlutterError()));
    }
}
