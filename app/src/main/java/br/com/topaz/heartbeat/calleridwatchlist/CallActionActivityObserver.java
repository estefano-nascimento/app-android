package br.com.topaz.heartbeat.calleridwatchlist;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class CallActionActivityObserver implements LifecycleEventObserver {
    private static final CallActionActivityObserver b = new CallActionActivityObserver();
    AtomicBoolean a = new AtomicBoolean();

    @Override // androidx.view.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        AtomicBoolean atomicBoolean;
        boolean z;
        if (event == Lifecycle.Event.ON_CREATE) {
            atomicBoolean = this.a;
            z = true;
        } else {
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            atomicBoolean = this.a;
            z = false;
        }
        atomicBoolean.set(z);
    }

    public boolean b() {
        return this.a.get();
    }

    public static CallActionActivityObserver a() {
        return b;
    }
}
