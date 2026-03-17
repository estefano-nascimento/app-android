package androidx.compose.ui.text.platform;

import androidx.compose.runtime.State;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0006\u001a\u00020\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\t"}, d2 = {"Landroidx/compose/ui/text/platform/EmojiCompatStatus;", "Landroidx/compose/ui/text/platform/EmojiCompatStatusDelegate;", "<init>", "()V", "ColorUtilsCompanion", "Landroidx/compose/ui/text/platform/EmojiCompatStatusDelegate;", "FlutterError", "Landroidx/compose/runtime/State;", "", "()Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmojiCompatStatus implements EmojiCompatStatusDelegate {
    public static final EmojiCompatStatus INSTANCE = new EmojiCompatStatus();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static EmojiCompatStatusDelegate FlutterError = new DefaultImpl();
    public static final int IsEnabledMessage = 8;

    private EmojiCompatStatus() {
    }

    @Override // androidx.compose.ui.text.platform.EmojiCompatStatusDelegate
    public final State<Boolean> ColorUtilsCompanion() {
        return FlutterError.ColorUtilsCompanion();
    }
}
