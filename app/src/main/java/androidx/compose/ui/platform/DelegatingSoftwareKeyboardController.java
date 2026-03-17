package androidx.compose.ui.platform;

import androidx.compose.ui.text.input.TextInputService;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/platform/DelegatingSoftwareKeyboardController;", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "Landroidx/compose/ui/text/input/TextInputService;", "p0", "<init>", "(Landroidx/compose/ui/text/input/TextInputService;)V", "", "ColorUtils", "()V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/input/TextInputService;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DelegatingSoftwareKeyboardController implements SoftwareKeyboardController {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TextInputService IsEnabledMessage;

    public DelegatingSoftwareKeyboardController(TextInputService textInputService) {
        this.IsEnabledMessage = textInputService;
    }

    @Override // androidx.compose.ui.platform.SoftwareKeyboardController
    public final void ColorUtils() {
        this.IsEnabledMessage.IsEnabledMessage.FlutterError();
    }

    @Override // androidx.compose.ui.platform.SoftwareKeyboardController
    public final void IsEnabledMessage() {
        TextInputService textInputService = this.IsEnabledMessage;
        if (textInputService.IsEnabledMessageCompanion.get() != null) {
            textInputService.IsEnabledMessage.IsEnabledMessageCompanion();
        }
    }
}
