package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface EngagementSignalsCallback {
    void onGreatestScrollPercentageIncreased(int i, Bundle bundle);

    void onSessionEnded(boolean z, Bundle bundle);

    void onVerticalScrollEvent(boolean z, Bundle bundle);
}
