package androidx.emoji2.text;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ConcurrencyHelpers$$ExternalSyntheticLambda1 implements Executor {
    public final /* synthetic */ Handler IsEnabledMessageCompanion;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.IsEnabledMessageCompanion.post(runnable);
    }
}
