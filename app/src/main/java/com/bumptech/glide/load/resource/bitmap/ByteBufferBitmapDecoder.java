package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {
    private final Downsampler ColorUtilsCompanion;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<Bitmap> IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2, Options options) throws IOException {
        InputStream inputStreamFlutterError = ByteBufferUtil.FlutterError(byteBuffer);
        Downsampler downsampler = this.ColorUtilsCompanion;
        return downsampler.IsEnabledMessage(new ImageReader.InputStreamImageReader(inputStreamFlutterError, downsampler.ToggleMessageCompanion, downsampler.Messages_gKt), i, i2, options, Downsampler.IsEnabledMessageCompanion);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(ByteBuffer byteBuffer, Options options) throws IOException {
        return Downsampler.FlutterError();
    }

    public ByteBufferBitmapDecoder(Downsampler downsampler) {
        this.ColorUtilsCompanion = downsampler;
    }
}
