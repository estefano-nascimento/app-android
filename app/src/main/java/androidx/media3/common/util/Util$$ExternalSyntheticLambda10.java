package androidx.media3.common.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda10 implements ThreadFactory {
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion, runnable);
    }
}
