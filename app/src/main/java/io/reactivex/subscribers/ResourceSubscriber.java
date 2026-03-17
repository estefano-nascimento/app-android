package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public abstract class ResourceSubscriber<T> implements FlowableSubscriber<T>, Disposable {
    private final AtomicReference<Subscription> ColorUtilsCompanion = new AtomicReference<>();
    private final ListCompositeDisposable IsEnabledMessageCompanion = new ListCompositeDisposable();
    private final AtomicLong IsEnabledMessage = new AtomicLong();
}
