package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ImageReader;
import com.bumptech.glide.util.ExceptionCatchingInputStream;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {
    private final Downsampler ColorUtilsCompanion;
    private final ArrayPool IsEnabledMessage;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion(InputStream inputStream, Options options) throws IOException {
        return Downsampler.IsEnabledMessageCompanion();
    }

    public StreamBitmapDecoder(Downsampler downsampler, ArrayPool arrayPool) {
        this.ColorUtilsCompanion = downsampler;
        this.IsEnabledMessage = arrayPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public Resource<Bitmap> IsEnabledMessageCompanion(InputStream inputStream, int i, int i2, Options options) throws IOException {
        boolean z;
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            z = true;
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.IsEnabledMessage);
        }
        ExceptionCatchingInputStream exceptionCatchingInputStreamIsEnabledMessageCompanion = ExceptionCatchingInputStream.IsEnabledMessageCompanion(recyclableBufferedInputStream);
        MarkEnforcingInputStream markEnforcingInputStream = new MarkEnforcingInputStream(exceptionCatchingInputStreamIsEnabledMessageCompanion);
        UntrustedCallbacks untrustedCallbacks = new UntrustedCallbacks(recyclableBufferedInputStream, exceptionCatchingInputStreamIsEnabledMessageCompanion);
        try {
            Downsampler downsampler = this.ColorUtilsCompanion;
            Resource<Bitmap> resourceIsEnabledMessage = downsampler.IsEnabledMessage(new ImageReader.InputStreamImageReader(markEnforcingInputStream, downsampler.ToggleMessageCompanion, downsampler.Messages_gKt), i, i2, options, untrustedCallbacks);
            exceptionCatchingInputStreamIsEnabledMessageCompanion.FlutterError = null;
            exceptionCatchingInputStreamIsEnabledMessageCompanion.IsEnabledMessageCompanion = null;
            Queue<ExceptionCatchingInputStream> queue = ExceptionCatchingInputStream.IsEnabledMessage;
            synchronized (queue) {
                queue.offer(exceptionCatchingInputStreamIsEnabledMessageCompanion);
            }
            if (z) {
                recyclableBufferedInputStream.IsEnabledMessage();
            }
            return resourceIsEnabledMessage;
        } catch (Throwable th) {
            exceptionCatchingInputStreamIsEnabledMessageCompanion.FlutterError = null;
            exceptionCatchingInputStreamIsEnabledMessageCompanion.IsEnabledMessageCompanion = null;
            Queue<ExceptionCatchingInputStream> queue2 = ExceptionCatchingInputStream.IsEnabledMessage;
            synchronized (queue2) {
                queue2.offer(exceptionCatchingInputStreamIsEnabledMessageCompanion);
                if (z) {
                    recyclableBufferedInputStream.IsEnabledMessage();
                }
                throw th;
            }
        }
    }

    static class UntrustedCallbacks implements Downsampler.DecodeCallbacks {
        private final RecyclableBufferedInputStream ColorUtilsCompanion;
        private final ExceptionCatchingInputStream IsEnabledMessage;

        UntrustedCallbacks(RecyclableBufferedInputStream recyclableBufferedInputStream, ExceptionCatchingInputStream exceptionCatchingInputStream) {
            this.ColorUtilsCompanion = recyclableBufferedInputStream;
            this.IsEnabledMessage = exceptionCatchingInputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public final void IsEnabledMessage() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.ColorUtilsCompanion;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.ColorUtilsCompanion = recyclableBufferedInputStream.IsEnabledMessage.length;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        public final void ColorUtilsCompanion(BitmapPool bitmapPool, Bitmap bitmap) throws IOException {
            IOException iOException = this.IsEnabledMessage.FlutterError;
            if (iOException != null) {
                if (bitmap != null) {
                    bitmapPool.FlutterError(bitmap);
                    throw iOException;
                }
                throw iOException;
            }
        }
    }
}
