package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class ParcelFileDescriptorBitmapDecoder implements ResourceDecoder<ParcelFileDescriptor, Bitmap> {
    private final Downsampler FlutterError;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<Bitmap> IsEnabledMessageCompanion(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, Options options) throws IOException {
        Downsampler downsampler = this.FlutterError;
        return downsampler.IsEnabledMessage(new ImageReader.ParcelFileDescriptorImageReader(parcelFileDescriptor, downsampler.ToggleMessageCompanion, downsampler.Messages_gKt), i, i2, options, Downsampler.IsEnabledMessageCompanion);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(ParcelFileDescriptor parcelFileDescriptor, Options options) throws IOException {
        return Downsampler.ColorUtils();
    }

    public ParcelFileDescriptorBitmapDecoder(Downsampler downsampler) {
        this.FlutterError = downsampler;
    }
}
