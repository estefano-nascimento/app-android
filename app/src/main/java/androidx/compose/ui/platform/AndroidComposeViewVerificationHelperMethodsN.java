package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.input.pointer.AndroidPointerIcon;
import androidx.compose.ui.input.pointer.AndroidPointerIconType;
import androidx.compose.ui.input.pointer.PointerIcon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewVerificationHelperMethodsN;", "", "<init>", "()V", "Landroid/view/View;", "p0", "Landroidx/compose/ui/input/pointer/PointerIcon;", "p1", "", "ColorUtils", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PointerIcon;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AndroidComposeViewVerificationHelperMethodsN {
    public static final AndroidComposeViewVerificationHelperMethodsN INSTANCE = new AndroidComposeViewVerificationHelperMethodsN();

    private AndroidComposeViewVerificationHelperMethodsN() {
    }

    public static void ColorUtils(View p0, PointerIcon p1) {
        android.view.PointerIcon systemIcon;
        if (p1 instanceof AndroidPointerIcon) {
            systemIcon = ((AndroidPointerIcon) p1).getColorUtilsCompanion();
        } else {
            systemIcon = p1 instanceof AndroidPointerIconType ? android.view.PointerIcon.getSystemIcon(p0.getContext(), ((AndroidPointerIconType) p1).getFlutterError()) : android.view.PointerIcon.getSystemIcon(p0.getContext(), 1000);
        }
        if (Intrinsics.areEqual(p0.getPointerIcon(), systemIcon)) {
            return;
        }
        p0.setPointerIcon(systemIcon);
    }
}
