package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.load.resource.gif.GifFrameLoader;

/* JADX INFO: loaded from: classes4.dex */
public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
    public GifDrawableResource(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<GifDrawable> ColorUtilsCompanion() {
        return GifDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        GifFrameLoader gifFrameLoader = ((GifDrawable) this.IsEnabledMessage).IsEnabledMessage.FlutterError;
        return gifFrameLoader.Messages_gKt.FlutterError() + gifFrameLoader.IsEnabledMessage;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
        ((GifDrawable) this.IsEnabledMessage).stop();
        GifDrawable gifDrawable = (GifDrawable) this.IsEnabledMessage;
        gifDrawable.IsEnabledMessageCompanion = true;
        GifFrameLoader gifFrameLoader = gifDrawable.IsEnabledMessage.FlutterError;
        gifFrameLoader.ColorUtils.clear();
        Bitmap bitmap = gifFrameLoader.FlutterError;
        if (bitmap != null) {
            gifFrameLoader.ColorUtilsCompanion.FlutterError(bitmap);
            gifFrameLoader.FlutterError = null;
        }
        gifFrameLoader.ToggleMessageCompanion = false;
        GifFrameLoader.DelayTarget delayTarget = gifFrameLoader.IsEnabledMessageCompanion;
        if (delayTarget != null) {
            gifFrameLoader.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(delayTarget);
            gifFrameLoader.IsEnabledMessageCompanion = null;
        }
        GifFrameLoader.DelayTarget delayTarget2 = gifFrameLoader.ToggleMessage;
        if (delayTarget2 != null) {
            gifFrameLoader.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(delayTarget2);
            gifFrameLoader.ToggleMessage = null;
        }
        GifFrameLoader.DelayTarget delayTarget3 = gifFrameLoader.ArtificialStackFrames;
        if (delayTarget3 != null) {
            gifFrameLoader.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(delayTarget3);
            gifFrameLoader.ArtificialStackFrames = null;
        }
        gifFrameLoader.Messages_gKt.IsEnabledMessageCompanion();
        gifFrameLoader.WakelockPlusApi = true;
    }

    @Override // com.bumptech.glide.load.resource.drawable.DrawableResource, com.bumptech.glide.load.engine.Initializable
    public final void ColorUtils() {
        ((GifDrawable) this.IsEnabledMessage).IsEnabledMessage.FlutterError.FlutterError.prepareToDraw();
    }
}
