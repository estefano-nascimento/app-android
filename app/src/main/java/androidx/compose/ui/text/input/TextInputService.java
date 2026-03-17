package androidx.compose.ui.text.input;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/text/input/TextInputService;", "", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "p0", "<init>", "(Landroidx/compose/ui/text/input/PlatformTextInputService;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/text/input/TextInputSession;", "Landroidx/compose/ui/text/ColorUtilsCompanion;", "FlutterError", "Ljava/util/concurrent/atomic/AtomicReference;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/compose/ui/text/input/PlatformTextInputService;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class TextInputService {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final AtomicReference<TextInputSession> IsEnabledMessageCompanion = new AtomicReference<>(null);
    public final PlatformTextInputService IsEnabledMessage;

    public TextInputService(PlatformTextInputService platformTextInputService) {
        this.IsEnabledMessage = platformTextInputService;
    }
}
