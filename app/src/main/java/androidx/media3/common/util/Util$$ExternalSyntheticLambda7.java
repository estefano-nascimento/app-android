package androidx.media3.common.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ ListenableFuture ColorUtils;
    public final /* synthetic */ SettableFuture FlutterError;

    @Override // java.lang.Runnable
    public final void run() {
        Util.IsEnabledMessage(this.FlutterError, this.ColorUtils);
    }
}
