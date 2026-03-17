package androidx.compose.ui.platform;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u00058W@WX\u0096\f¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR!\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8W@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\t\u0010\f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/WindowInfoImpl;", "Landroidx/compose/ui/platform/WindowInfo;", "<init>", "()V", "Landroidx/compose/runtime/MutableState;", "", "FlutterError", "Landroidx/compose/runtime/MutableState;", "()Z", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "p0", "(I)V", "ColorUtils", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowInfoImpl implements WindowInfo {
    final MutableState<Boolean> FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
    private static final MutableState<PointerKeyboardModifiers> ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(PointerKeyboardModifiers.ColorUtilsCompanion(PointerEvent_androidKt.ColorUtils()), null, 2, null);

    @Override // androidx.compose.ui.platform.WindowInfo
    public final boolean FlutterError() {
        return this.FlutterError.getIsEnabledMessage().booleanValue();
    }

    public static void IsEnabledMessageCompanion(int i) {
        ColorUtilsCompanion.IsEnabledMessage(PointerKeyboardModifiers.ColorUtilsCompanion(i));
    }
}
