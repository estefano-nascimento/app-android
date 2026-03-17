package io.flutter.embedding.engine.plugins.lifecycle;

import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public class HiddenLifecycleReference {
    private final Lifecycle lifecycle;

    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    public HiddenLifecycleReference(Lifecycle lifecycle) {
        this.lifecycle = lifecycle;
    }
}
