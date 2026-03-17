package com.bumptech.glide.manager;

import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
class ActivityFragmentLifecycle implements Lifecycle {
    private final Set<LifecycleListener> ColorUtils = Collections.newSetFromMap(new WeakHashMap());
    private boolean FlutterError;
    private boolean IsEnabledMessage;

    ActivityFragmentLifecycle() {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public final void IsEnabledMessage(LifecycleListener lifecycleListener) {
        this.ColorUtils.add(lifecycleListener);
        if (this.FlutterError) {
            lifecycleListener.ColorUtils();
        } else if (this.IsEnabledMessage) {
            lifecycleListener.IsEnabledMessage();
        } else {
            lifecycleListener.FlutterError();
        }
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public final void IsEnabledMessageCompanion(LifecycleListener lifecycleListener) {
        this.ColorUtils.remove(lifecycleListener);
    }

    final void IsEnabledMessageCompanion() {
        this.IsEnabledMessage = true;
        Iterator it = Util.IsEnabledMessageCompanion(this.ColorUtils).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).IsEnabledMessage();
        }
    }

    final void FlutterError() {
        this.IsEnabledMessage = false;
        Iterator it = Util.IsEnabledMessageCompanion(this.ColorUtils).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).FlutterError();
        }
    }

    final void IsEnabledMessage() {
        this.FlutterError = true;
        Iterator it = Util.IsEnabledMessageCompanion(this.ColorUtils).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).ColorUtils();
        }
    }
}
