package androidx.media3.common.util;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ ListenableFuture ColorUtils;
    public final /* synthetic */ SettableFuture IsEnabledMessage;
    public final /* synthetic */ AsyncFunction IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        Util.FlutterError(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
    }
}
