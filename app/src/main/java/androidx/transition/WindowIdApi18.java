package androidx.transition;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes2.dex */
class WindowIdApi18 implements WindowIdImpl {
    private final WindowId IsEnabledMessageCompanion;

    WindowIdApi18(View view) {
        this.IsEnabledMessageCompanion = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi18) && ((WindowIdApi18) obj).IsEnabledMessageCompanion.equals(this.IsEnabledMessageCompanion);
    }

    public int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }
}
