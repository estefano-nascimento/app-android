package io.reactivex.disposables;

/* JADX INFO: loaded from: classes5.dex */
final class RunnableDisposable extends ReferenceDisposable<Runnable> {
    @Override // io.reactivex.disposables.ReferenceDisposable
    protected final /* synthetic */ void IsEnabledMessage(Runnable runnable) {
        runnable.run();
    }

    RunnableDisposable(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        StringBuilder sb = new StringBuilder("RunnableDisposable(disposed=");
        sb.append(isDisposed());
        sb.append(", ");
        sb.append(get());
        sb.append(")");
        return sb.toString();
    }
}
