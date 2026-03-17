package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ImageBitmapKt {
    public static /* synthetic */ ImageBitmap ColorUtils(int i, int i2, int i3) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        return AndroidImageBitmap_androidKt.ColorUtils(i, i2, i3, true, ColorSpaces.ICustomTabsCallback());
    }
}
