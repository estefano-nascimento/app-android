package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BitmapPainterKt {
    public static /* synthetic */ BitmapPainter IsEnabledMessageCompanion(ImageBitmap imageBitmap, int i) {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        BitmapPainter bitmapPainter = new BitmapPainter(imageBitmap, IntOffset.Companion.FlutterError(), IntSizeKt.FlutterError(imageBitmap.IsEnabledMessageCompanion(), imageBitmap.IsEnabledMessage()), null);
        bitmapPainter.IsEnabledMessage = i;
        return bitmapPainter;
    }
}
