package androidx.camera.camera2.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class FocusMeteringControl$$ExternalSyntheticLambda2 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ FocusMeteringControl FlutterError;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
        final FocusMeteringControl focusMeteringControl = this.FlutterError;
        focusMeteringControl.ToggleMessageCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.FocusMeteringControl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                focusMeteringControl.ColorUtilsCompanion(completer);
            }
        });
        return "cancelFocusAndMetering";
    }
}
