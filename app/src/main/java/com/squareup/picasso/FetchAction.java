package com.squareup.picasso;

import android.graphics.Bitmap;
import com.squareup.picasso.Picasso;

/* JADX INFO: loaded from: classes10.dex */
class FetchAction extends Action<Object> {
    private Callback ArtificialStackFrames;
    private final Object WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // com.squareup.picasso.Action
    final void IsEnabledMessage(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        Callback callback = this.ArtificialStackFrames;
        if (callback != null) {
            callback.ColorUtilsCompanion();
        }
    }

    @Override // com.squareup.picasso.Action
    final void IsEnabledMessage(Exception exc) {
        Callback callback = this.ArtificialStackFrames;
        if (callback != null) {
            callback.IsEnabledMessage(exc);
        }
    }

    @Override // com.squareup.picasso.Action
    final void FlutterError() {
        super.FlutterError();
        this.ArtificialStackFrames = null;
    }

    @Override // com.squareup.picasso.Action
    final Object ColorUtils() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
