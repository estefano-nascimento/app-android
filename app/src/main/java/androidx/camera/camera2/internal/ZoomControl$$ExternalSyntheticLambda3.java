package androidx.camera.camera2.internal;

import androidx.camera.core.ZoomState;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ZoomControl$$ExternalSyntheticLambda3 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ZoomState FlutterError;
    public final /* synthetic */ ZoomControl IsEnabledMessageCompanion;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
        final ZoomControl zoomControl = this.IsEnabledMessageCompanion;
        final ZoomState zoomState = this.FlutterError;
        zoomControl.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.ZoomControl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                zoomControl.FlutterError(completer, zoomState);
            }
        });
        return "setLinearZoom";
    }
}
