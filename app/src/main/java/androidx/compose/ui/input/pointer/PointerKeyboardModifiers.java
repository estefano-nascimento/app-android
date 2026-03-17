package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0005\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007\u0088\u0001\b\u0092\u0001\u00060\u0002j\u0002`\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "", "", "Landroidx/compose/ui/input/pointer/NativePointerKeyboardModifiers;", "p0", "FlutterError", "(I)I", "I", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class PointerKeyboardModifiers {
    private final int FlutterError;

    public static int FlutterError(int i) {
        return i;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    private /* synthetic */ PointerKeyboardModifiers(int i) {
        this.FlutterError = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PointerKeyboardModifiers) && this.FlutterError == ((PointerKeyboardModifiers) obj).FlutterError;
    }

    public final String toString() {
        int i = this.FlutterError;
        StringBuilder sb = new StringBuilder("PointerKeyboardModifiers(packedValue=");
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }

    public static final /* synthetic */ PointerKeyboardModifiers ColorUtilsCompanion(int i) {
        return new PointerKeyboardModifiers(i);
    }
}
