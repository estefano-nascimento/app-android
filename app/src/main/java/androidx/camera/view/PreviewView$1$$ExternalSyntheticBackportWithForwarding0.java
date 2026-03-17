package androidx.camera.view;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PreviewView$1$$ExternalSyntheticBackportWithForwarding0 {
    public static /* synthetic */ boolean IsEnabledMessage(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
