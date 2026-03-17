package androidx.compose.ui.input.key;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0005\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0088\u0001\t\u0092\u0001\u00060\u0002j\u0002`\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "", "Landroid/view/KeyEvent;", "Landroidx/compose/ui/input/key/FlutterError;", "p0", "ColorUtils", "(Landroid/view/KeyEvent;)Landroid/view/KeyEvent;", "IsEnabledMessageCompanion", "Landroid/view/KeyEvent;", "nativeKeyEvent"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class KeyEvent {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final android.view.KeyEvent ColorUtils;

    public static android.view.KeyEvent ColorUtils(android.view.KeyEvent keyEvent) {
        return keyEvent;
    }

    private /* synthetic */ KeyEvent(android.view.KeyEvent keyEvent) {
        this.ColorUtils = keyEvent;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof KeyEvent) && Intrinsics.areEqual(this.ColorUtils, ((KeyEvent) obj).ColorUtils);
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    public final String toString() {
        android.view.KeyEvent keyEvent = this.ColorUtils;
        StringBuilder sb = new StringBuilder("KeyEvent(nativeKeyEvent=");
        sb.append(keyEvent);
        sb.append(')');
        return sb.toString();
    }

    public static final /* synthetic */ KeyEvent IsEnabledMessageCompanion(android.view.KeyEvent keyEvent) {
        return new KeyEvent(keyEvent);
    }
}
