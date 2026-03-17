package androidx.camera.core.internal;

import androidx.camera.core.ZoomState;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableZoomState implements ZoomState {
    @Override // androidx.camera.core.ZoomState
    public abstract float ColorUtilsCompanion();

    @Override // androidx.camera.core.ZoomState
    public abstract float FlutterError();

    @Override // androidx.camera.core.ZoomState
    public abstract float IsEnabledMessage();

    @Override // androidx.camera.core.ZoomState
    public abstract float IsEnabledMessageCompanion();

    public static ZoomState IsEnabledMessage(ZoomState zoomState) {
        return new AutoValue_ImmutableZoomState(zoomState.IsEnabledMessage(), zoomState.IsEnabledMessageCompanion(), zoomState.FlutterError(), zoomState.ColorUtilsCompanion());
    }
}
