package androidx.compose.ui.text.input;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/input/TextInputSession;", "", "Landroidx/compose/ui/text/input/TextInputService;", "p0", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "p1", "<init>", "(Landroidx/compose/ui/text/input/TextInputService;Landroidx/compose/ui/text/input/PlatformTextInputService;)V", "FlutterError", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "ColorUtils", "Landroidx/compose/ui/text/input/TextInputService;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextInputSession {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final TextInputService IsEnabledMessage;
    public final PlatformTextInputService FlutterError;

    public TextInputSession(TextInputService textInputService, PlatformTextInputService platformTextInputService) {
        this.IsEnabledMessage = textInputService;
        this.FlutterError = platformTextInputService;
    }
}
