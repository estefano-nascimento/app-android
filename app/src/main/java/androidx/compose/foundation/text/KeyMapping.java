package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/KeyMapping;", "", "Landroidx/compose/ui/input/key/KeyEvent;", "p0", "Landroidx/compose/foundation/text/KeyCommand;", "IsEnabledMessage", "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/KeyCommand;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface KeyMapping {
    KeyCommand IsEnabledMessage(KeyEvent p0);
}
