package androidx.camera.core.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public interface Observable<T> {

    public interface Observer<T> {
        void FlutterError();

        void FlutterError(T t);
    }

    void FlutterError(Executor executor, Observer<T> observer);

    void IsEnabledMessage(Observer<T> observer);
}
