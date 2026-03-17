package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\b\u001a\u00020\u00008\u0001X\u0080D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"", "p0", "p1", "Landroidx/compose/animation/core/Motion;", "IsEnabledMessage", "(FF)J", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpringSimulationKt {
    private static final float ColorUtils = Float.MAX_VALUE;

    public static final long IsEnabledMessage(float f, float f2) {
        return Motion.FlutterError((((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask) | (((long) Float.floatToRawIntBits(f)) << 32));
    }

    public static final float IsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
