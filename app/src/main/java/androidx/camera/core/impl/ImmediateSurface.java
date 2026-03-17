package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmediateSurface extends DeferrableSurface {
    private final Surface IsEnabledMessageCompanion;

    public ImmediateSurface(Surface surface) {
        this.IsEnabledMessageCompanion = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public final ListenableFuture<Surface> IsEnabledMessageCompanion() {
        return Futures.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }
}
