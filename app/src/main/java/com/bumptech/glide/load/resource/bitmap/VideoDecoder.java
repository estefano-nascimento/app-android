package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {
    private final BitmapPool ColorUtils;
    private final MediaMetadataRetrieverFactory IsEnabledMessageCompanion;
    private final MediaMetadataRetrieverInitializer<T> WakelockPlusApiCompanion;
    public static final Option<Long> IsEnabledMessage = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new Option.CacheKeyUpdater<Long>() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder.1
        private final ByteBuffer FlutterError = ByteBuffer.allocate(8);

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        public final /* synthetic */ void IsEnabledMessage(byte[] bArr, Long l, MessageDigest messageDigest) {
            Long l2 = l;
            messageDigest.update(bArr);
            synchronized (this.FlutterError) {
                this.FlutterError.position(0);
                messageDigest.update(this.FlutterError.putLong(l2.longValue()).array());
            }
        }
    });
    public static final Option<Integer> FlutterError = Option.IsEnabledMessageCompanion("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new Option.CacheKeyUpdater<Integer>() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder.2
        private final ByteBuffer IsEnabledMessage = ByteBuffer.allocate(4);

        @Override // com.bumptech.glide.load.Option.CacheKeyUpdater
        public final /* synthetic */ void IsEnabledMessage(byte[] bArr, Integer num, MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 != null) {
                messageDigest.update(bArr);
                synchronized (this.IsEnabledMessage) {
                    this.IsEnabledMessage.position(0);
                    messageDigest.update(this.IsEnabledMessage.putInt(num2.intValue()).array());
                }
            }
        }
    });
    private static final MediaMetadataRetrieverFactory ColorUtilsCompanion = new MediaMetadataRetrieverFactory();

    interface MediaMetadataRetrieverInitializer<T> {
        void IsEnabledMessage(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final boolean IsEnabledMessageCompanion(T t, Options options) {
        return true;
    }

    public static ResourceDecoder<AssetFileDescriptor, Bitmap> FlutterError(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new AssetFileDescriptorInitializer((byte) 0));
    }

    public static ResourceDecoder<ParcelFileDescriptor, Bitmap> ColorUtils(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new ParcelFileDescriptorInitializer());
    }

    public static ResourceDecoder<ByteBuffer, Bitmap> ColorUtilsCompanion(BitmapPool bitmapPool) {
        return new VideoDecoder(bitmapPool, new ByteBufferInitializer());
    }

    private VideoDecoder(BitmapPool bitmapPool, MediaMetadataRetrieverInitializer<T> mediaMetadataRetrieverInitializer) {
        this(bitmapPool, mediaMetadataRetrieverInitializer, ColorUtilsCompanion);
    }

    private VideoDecoder(BitmapPool bitmapPool, MediaMetadataRetrieverInitializer<T> mediaMetadataRetrieverInitializer, MediaMetadataRetrieverFactory mediaMetadataRetrieverFactory) {
        this.ColorUtils = bitmapPool;
        this.WakelockPlusApiCompanion = mediaMetadataRetrieverInitializer;
        this.IsEnabledMessageCompanion = mediaMetadataRetrieverFactory;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final Resource<Bitmap> IsEnabledMessageCompanion(T t, int i, int i2, Options options) throws IOException {
        Option<Long> option = IsEnabledMessage;
        long jLongValue = ((Long) (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            StringBuilder sb = new StringBuilder("Requested frame must be non-negative, or DEFAULT_FRAME, given: ");
            sb.append(jLongValue);
            throw new IllegalArgumentException(sb.toString());
        }
        Option<Integer> option2 = FlutterError;
        Integer num = (Integer) (options.IsEnabledMessage.containsKey(option2) ? options.IsEnabledMessage.get(option2) : option2.FlutterError);
        if (num == null) {
            num = 2;
        }
        Option<DownsampleStrategy> option3 = DownsampleStrategy.WakelockPlusApi;
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) (options.IsEnabledMessage.containsKey(option3) ? options.IsEnabledMessage.get(option3) : option3.FlutterError);
        if (downsampleStrategy == null) {
            downsampleStrategy = DownsampleStrategy.IsEnabledMessageCompanion;
        }
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        MediaMetadataRetriever mediaMetadataRetrieverIsEnabledMessage = MediaMetadataRetrieverFactory.IsEnabledMessage();
        try {
            try {
                this.WakelockPlusApiCompanion.IsEnabledMessage(mediaMetadataRetrieverIsEnabledMessage, t);
                int iIntValue = num.intValue();
                Bitmap bitmapIsEnabledMessageCompanion = (Build.VERSION.SDK_INT < 27 || i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || downsampleStrategy2 == DownsampleStrategy.ToggleMessageCompanion) ? null : IsEnabledMessageCompanion(mediaMetadataRetrieverIsEnabledMessage, jLongValue, iIntValue, i, i2, downsampleStrategy2);
                if (bitmapIsEnabledMessageCompanion == null) {
                    bitmapIsEnabledMessageCompanion = mediaMetadataRetrieverIsEnabledMessage.getFrameAtTime(jLongValue, iIntValue);
                }
                mediaMetadataRetrieverIsEnabledMessage.release();
                return BitmapResource.IsEnabledMessage(bitmapIsEnabledMessageCompanion, this.ColorUtils);
            } catch (RuntimeException e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            mediaMetadataRetrieverIsEnabledMessage.release();
            throw th;
        }
    }

    private static Bitmap IsEnabledMessageCompanion(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i6 == 90 || i6 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fFlutterError = downsampleStrategy.FlutterError(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fFlutterError), Math.round(fFlutterError * i5));
        } catch (Throwable unused) {
            return null;
        }
    }

    static class MediaMetadataRetrieverFactory {
        MediaMetadataRetrieverFactory() {
        }

        public static MediaMetadataRetriever IsEnabledMessage() {
            return new MediaMetadataRetriever();
        }
    }

    static final class AssetFileDescriptorInitializer implements MediaMetadataRetrieverInitializer<AssetFileDescriptor> {
        private AssetFileDescriptorInitializer() {
        }

        /* synthetic */ AssetFileDescriptorInitializer(byte b) {
            this();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaMetadataRetrieverInitializer
        public final /* synthetic */ void IsEnabledMessage(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    static final class ParcelFileDescriptorInitializer implements MediaMetadataRetrieverInitializer<ParcelFileDescriptor> {
        ParcelFileDescriptorInitializer() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaMetadataRetrieverInitializer
        public final /* synthetic */ void IsEnabledMessage(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    static final class ByteBufferInitializer implements MediaMetadataRetrieverInitializer<ByteBuffer> {
        @Override // com.bumptech.glide.load.resource.bitmap.VideoDecoder.MediaMetadataRetrieverInitializer
        public final /* synthetic */ void IsEnabledMessage(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            final ByteBuffer byteBuffer2 = byteBuffer;
            mediaMetadataRetriever.setDataSource(new MediaDataSource() { // from class: com.bumptech.glide.load.resource.bitmap.VideoDecoder.ByteBufferInitializer.1
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // android.media.MediaDataSource
                public int readAt(long j, byte[] bArr, int i, int i2) {
                    if (j >= byteBuffer2.limit()) {
                        return -1;
                    }
                    byteBuffer2.position((int) j);
                    int iMin = Math.min(i2, byteBuffer2.remaining());
                    byteBuffer2.get(bArr, i, iMin);
                    return iMin;
                }

                @Override // android.media.MediaDataSource
                public long getSize() {
                    return byteBuffer2.limit();
                }
            });
        }

        ByteBufferInitializer() {
        }
    }
}
