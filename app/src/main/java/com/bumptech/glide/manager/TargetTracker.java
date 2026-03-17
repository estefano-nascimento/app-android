package com.bumptech.glide.manager;

import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class TargetTracker implements LifecycleListener {
    public final Set<Target<?>> IsEnabledMessageCompanion = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void IsEnabledMessage() {
        Iterator it = Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).IsEnabledMessage();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void FlutterError() {
        Iterator it = Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).FlutterError();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public final void ColorUtils() {
        Iterator it = Util.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).ColorUtils();
        }
    }
}
