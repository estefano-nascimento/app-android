package androidx.media3.exoplayer.offline;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DownloadManager$$ExternalSyntheticLambda0 implements Handler.Callback {
    public final /* synthetic */ DownloadManager IsEnabledMessage;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return DownloadManager.IsEnabledMessageCompanion(this.IsEnabledMessage, message);
    }
}
