package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1;", "Landroid/view/Choreographer$FrameCallback;", "Ljava/lang/Runnable;", "", "p0", "", "doFrame", "(J)V", "run", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidUiDispatcher$dispatchCallback$1 implements Choreographer.FrameCallback, Runnable {
    final /* synthetic */ AndroidUiDispatcher ColorUtilsCompanion;

    AndroidUiDispatcher$dispatchCallback$1(AndroidUiDispatcher androidUiDispatcher) {
        this.ColorUtilsCompanion = androidUiDispatcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidUiDispatcher.IsEnabledMessage(this.ColorUtilsCompanion);
        Object obj = this.ColorUtilsCompanion.ColorUtilsCompanion;
        AndroidUiDispatcher androidUiDispatcher = this.ColorUtilsCompanion;
        synchronized (obj) {
            if (androidUiDispatcher.ToggleMessage.isEmpty()) {
                androidUiDispatcher.getIsEnabledMessageCompanion().removeFrameCallback(this);
                androidUiDispatcher.Messages_gKt = false;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long p0) {
        this.ColorUtilsCompanion.IsEnabledMessage.removeCallbacks(this);
        AndroidUiDispatcher.IsEnabledMessage(this.ColorUtilsCompanion);
        AndroidUiDispatcher.IsEnabledMessage(this.ColorUtilsCompanion, p0);
    }
}
