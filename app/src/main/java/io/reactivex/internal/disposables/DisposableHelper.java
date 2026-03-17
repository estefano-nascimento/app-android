package io.reactivex.internal.disposables;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public enum DisposableHelper implements Disposable {
    DISPOSED;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return true;
    }

    public static boolean ColorUtils(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = atomicReference.get();
            if (disposable2 == DISPOSED) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, disposable2, disposable));
        if (disposable2 == null) {
            return true;
        }
        disposable2.dispose();
        return true;
    }

    public static boolean IsEnabledMessage(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        ObjectHelper.ColorUtils(disposable, "d is null");
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, disposable)) {
            return true;
        }
        disposable.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static boolean ColorUtilsCompanion(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = atomicReference.get();
            if (disposable2 == DISPOSED) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, disposable2, disposable));
        return true;
    }

    public static boolean IsEnabledMessage(AtomicReference<Disposable> atomicReference) {
        Disposable andSet;
        Disposable disposable = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (disposable == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean FlutterError(Disposable disposable, Disposable disposable2) {
        if (disposable2 == null) {
            RxJavaPlugins.IsEnabledMessageCompanion(new NullPointerException("next is null"));
            return false;
        }
        if (disposable == null) {
            return true;
        }
        disposable2.dispose();
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static boolean IsEnabledMessageCompanion(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, disposable)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        disposable.dispose();
        return false;
    }

    public static boolean FlutterError(Disposable disposable) {
        return disposable == DISPOSED;
    }
}
