package androidx.camera.camera2.internal;

import androidx.camera.core.UseCase;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Camera2CameraImpl$$ExternalSyntheticLambda13 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ UseCase ColorUtilsCompanion;
    public final /* synthetic */ Camera2CameraImpl IsEnabledMessageCompanion;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtilsCompanion, completer);
    }
}
