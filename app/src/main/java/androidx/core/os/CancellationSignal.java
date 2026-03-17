package androidx.core.os;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class CancellationSignal {
    public boolean ColorUtilsCompanion;
    public OnCancelListener FlutterError;
    private Object IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;

    public interface OnCancelListener {
        void ColorUtilsCompanion();
    }

    public final void FlutterError() {
        synchronized (this) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion = true;
            OnCancelListener onCancelListener = this.FlutterError;
            Object obj = this.IsEnabledMessage;
            if (onCancelListener != null) {
                try {
                    onCancelListener.ColorUtilsCompanion();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.ColorUtilsCompanion = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null) {
                ((android.os.CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.ColorUtilsCompanion = false;
                notifyAll();
            }
        }
    }

    public final Object IsEnabledMessage() {
        Object obj;
        synchronized (this) {
            if (this.IsEnabledMessage == null) {
                android.os.CancellationSignal cancellationSignal = new android.os.CancellationSignal();
                this.IsEnabledMessage = cancellationSignal;
                if (this.IsEnabledMessageCompanion) {
                    cancellationSignal.cancel();
                }
            }
            obj = this.IsEnabledMessage;
        }
        return obj;
    }
}
