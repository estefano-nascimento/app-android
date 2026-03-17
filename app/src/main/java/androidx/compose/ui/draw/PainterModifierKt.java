package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PainterModifierKt {
    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            Alignment.Companion companion = Alignment.INSTANCE;
            alignment = Alignment.Companion.IsEnabledMessageCompanion();
        }
        Alignment alignment2 = alignment;
        if ((i & 8) != 0) {
            ContentScale.Companion companion2 = ContentScale.INSTANCE;
            contentScale = ContentScale.Companion.FlutterError();
        }
        ContentScale contentScale2 = contentScale;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 32) != 0) {
            colorFilter = null;
        }
        return modifier.FlutterError(new PainterElement(painter, z2, alignment2, contentScale2, f2, colorFilter));
    }
}
