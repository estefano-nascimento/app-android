package androidx.compose.ui.platform;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import androidx.compose.ui.text.AnnotatedString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011"}, d2 = {"Landroidx/compose/ui/platform/AndroidClipboardManager;", "Landroidx/compose/ui/platform/ClipboardManager;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Landroid/content/ClipboardManager;", "(Landroid/content/ClipboardManager;)V", "Landroidx/compose/ui/text/AnnotatedString;", "ColorUtils", "()Landroidx/compose/ui/text/AnnotatedString;", "", "ColorUtilsCompanion", "()Z", "", "FlutterError", "(Landroidx/compose/ui/text/AnnotatedString;)V", "Landroid/content/ClipboardManager;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidClipboardManager implements ClipboardManager {
    final android.content.ClipboardManager ColorUtilsCompanion;

    private AndroidClipboardManager(android.content.ClipboardManager clipboardManager) {
        this.ColorUtilsCompanion = clipboardManager;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AndroidClipboardManager(Context context) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "");
        this((android.content.ClipboardManager) systemService);
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public final void FlutterError(AnnotatedString p0) {
        this.ColorUtilsCompanion.setPrimaryClip(ClipData.newPlainText("plain text", AndroidClipboardManager_androidKt.FlutterError(p0)));
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public final AnnotatedString ColorUtils() {
        ClipData primaryClip = this.ColorUtilsCompanion.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return AndroidClipboardManager_androidKt.ColorUtils(itemAt != null ? itemAt.getText() : null);
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public final boolean ColorUtilsCompanion() {
        ClipDescription primaryClipDescription = this.ColorUtilsCompanion.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/*");
        }
        return false;
    }
}
