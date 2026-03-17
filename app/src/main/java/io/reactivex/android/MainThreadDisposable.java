package io.reactivex.android;

import android.os.Looper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MainThreadDisposable implements Disposable {
    private final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();

    protected abstract void K_();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.IsEnabledMessageCompanion.get();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                K_();
            } else {
                AndroidSchedulers.ColorUtilsCompanion().scheduleDirect(new Runnable() { // from class: io.reactivex.android.MainThreadDisposable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MainThreadDisposable.this.K_();
                    }
                });
            }
        }
    }
}
