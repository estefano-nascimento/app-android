package androidx.camera.core.impl.utils.futures;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes6.dex */
@FunctionalInterface
public interface AsyncFunction<I, O> {
    ListenableFuture<O> IsEnabledMessage(I i) throws Exception;
}
