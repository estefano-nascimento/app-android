package androidx.compose.ui.graphics;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/graphics/TransformOrigin;", "IsEnabledMessageCompanion", "(FF)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransformOriginKt {
    public static final long IsEnabledMessageCompanion(float f, float f2) {
        return TransformOrigin.FlutterError((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }
}
