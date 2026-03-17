package androidx.core.location;

import android.location.Location;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LocationManagerCompat$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ Consumer IsEnabledMessage;
    public final /* synthetic */ Location IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        this.IsEnabledMessage.accept(this.IsEnabledMessageCompanion);
    }
}
