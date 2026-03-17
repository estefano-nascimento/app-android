package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0006\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\b\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0005\u001a\u0004\b\t\u0010\u0004"}, d2 = {"", "p0", "Landroidx/compose/ui/input/pointer/PointerIcon;", "ColorUtils", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PointerIcon_androidKt {
    private static final PointerIcon IsEnabledMessageCompanion = new AndroidPointerIconType(1000);
    private static final PointerIcon ColorUtils = new AndroidPointerIconType(1007);
    private static final PointerIcon ColorUtilsCompanion = new AndroidPointerIconType(1008);
    private static final PointerIcon IsEnabledMessage = new AndroidPointerIconType(1002);

    public static final PointerIcon ColorUtils() {
        return new AndroidPointerIconType(1008);
    }

    public static final PointerIcon FlutterError() {
        return ColorUtilsCompanion;
    }

    public static final PointerIcon IsEnabledMessage() {
        return IsEnabledMessage;
    }

    public static final PointerIcon ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static final PointerIcon IsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
