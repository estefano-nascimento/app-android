package androidx.compose.foundation.relocation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0001\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "ColorUtils", "()Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "Landroidx/compose/ui/Modifier;", "p0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/relocation/BringIntoViewRequester;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewRequesterKt {
    public static final BringIntoViewRequester ColorUtils() {
        return new BringIntoViewRequesterImpl();
    }

    public static final Modifier ColorUtils(Modifier modifier, BringIntoViewRequester bringIntoViewRequester) {
        return modifier.FlutterError(new BringIntoViewRequesterElement(bringIntoViewRequester));
    }
}
