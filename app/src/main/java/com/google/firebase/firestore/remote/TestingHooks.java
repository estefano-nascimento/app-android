package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.util.Executors;
import com.google.firebase.firestore.util.Preconditions;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
final class TestingHooks {
    private static final TestingHooks instance = new TestingHooks();
    private final CopyOnWriteArrayList<AtomicReference<ExistenceFilterMismatchListener>> existenceFilterMismatchListeners = new CopyOnWriteArrayList<>();

    interface ExistenceFilterMismatchListener {
        void onExistenceFilterMismatch(ExistenceFilterMismatchInfo existenceFilterMismatchInfo);
    }

    private TestingHooks() {
    }

    final void notifyOnExistenceFilterMismatch(final ExistenceFilterMismatchInfo existenceFilterMismatchInfo) {
        for (final AtomicReference<ExistenceFilterMismatchListener> atomicReference : this.existenceFilterMismatchListeners) {
            Executors.BACKGROUND_EXECUTOR.execute(new Runnable() { // from class: com.google.firebase.firestore.remote.TestingHooks$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TestingHooks.lambda$notifyOnExistenceFilterMismatch$0(atomicReference, existenceFilterMismatchInfo);
                }
            });
        }
    }

    static /* synthetic */ void lambda$notifyOnExistenceFilterMismatch$0(AtomicReference atomicReference, ExistenceFilterMismatchInfo existenceFilterMismatchInfo) {
        ExistenceFilterMismatchListener existenceFilterMismatchListener = (ExistenceFilterMismatchListener) atomicReference.get();
        if (existenceFilterMismatchListener != null) {
            existenceFilterMismatchListener.onExistenceFilterMismatch(existenceFilterMismatchInfo);
        }
    }

    final ListenerRegistration addExistenceFilterMismatchListener(ExistenceFilterMismatchListener existenceFilterMismatchListener) {
        Preconditions.checkNotNull(existenceFilterMismatchListener, "a null listener is not allowed");
        final AtomicReference<ExistenceFilterMismatchListener> atomicReference = new AtomicReference<>(existenceFilterMismatchListener);
        this.existenceFilterMismatchListeners.add(atomicReference);
        return new ListenerRegistration() { // from class: com.google.firebase.firestore.remote.TestingHooks$$ExternalSyntheticLambda0
            @Override // com.google.firebase.firestore.ListenerRegistration
            public final void remove() {
                this.f$0.m1159xd6414c8(atomicReference);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$addExistenceFilterMismatchListener$1$com-google-firebase-firestore-remote-TestingHooks, reason: not valid java name */
    final /* synthetic */ void m1159xd6414c8(AtomicReference atomicReference) {
        atomicReference.set(null);
        this.existenceFilterMismatchListeners.remove(atomicReference);
    }

    static abstract class ExistenceFilterMismatchInfo {
        abstract int existenceFilterCount();

        abstract int localCacheCount();

        ExistenceFilterMismatchInfo() {
        }

        static ExistenceFilterMismatchInfo create(int i, int i2) {
            return new AutoValue_TestingHooks_ExistenceFilterMismatchInfo(i, i2);
        }

        static ExistenceFilterMismatchInfo from(int i, ExistenceFilter existenceFilter) {
            return create(i, existenceFilter.getCount());
        }
    }

    static TestingHooks getInstance() {
        return instance;
    }
}
