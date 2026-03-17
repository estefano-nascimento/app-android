package androidx.compose.ui.platform.coreshims;

import android.view.autofill.AutofillId;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes2.dex */
public class AutofillIdCompat {
    private final Object IsEnabledMessageCompanion;

    private AutofillIdCompat(AutofillId autofillId) {
        this.IsEnabledMessageCompanion = autofillId;
    }

    public static AutofillIdCompat gk_(AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    public AutofillId gl_() {
        return NotificationCompat$$ExternalSyntheticApiModelOutline0.gY_(this.IsEnabledMessageCompanion);
    }
}
