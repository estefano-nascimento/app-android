package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
interface ImageReader {
    Bitmap ColorUtils(BitmapFactory.Options options) throws IOException;

    ImageHeaderParser.ImageType ColorUtils() throws IOException;

    void IsEnabledMessage();

    int IsEnabledMessageCompanion() throws IOException;

    public static final class InputStreamImageReader implements ImageReader {
        private final ArrayPool FlutterError;
        private final InputStreamRewinder IsEnabledMessage;
        private final List<ImageHeaderParser> IsEnabledMessageCompanion;

        InputStreamImageReader(InputStream inputStream, List<ImageHeaderParser> list, ArrayPool arrayPool) {
            this.FlutterError = (ArrayPool) Preconditions.IsEnabledMessage(arrayPool);
            this.IsEnabledMessageCompanion = (List) Preconditions.IsEnabledMessage(list);
            this.IsEnabledMessage = new InputStreamRewinder(inputStream, arrayPool);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final Bitmap ColorUtils(BitmapFactory.Options options) throws IOException {
            InputStreamRewinder inputStreamRewinder = this.IsEnabledMessage;
            inputStreamRewinder.ColorUtilsCompanion.reset();
            return BitmapFactory.decodeStream(inputStreamRewinder.ColorUtilsCompanion, null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final ImageHeaderParser.ImageType ColorUtils() throws IOException {
            List<ImageHeaderParser> list = this.IsEnabledMessageCompanion;
            InputStreamRewinder inputStreamRewinder = this.IsEnabledMessage;
            inputStreamRewinder.ColorUtilsCompanion.reset();
            return ImageHeaderParserUtils.ColorUtils(list, inputStreamRewinder.ColorUtilsCompanion, this.FlutterError);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final int IsEnabledMessageCompanion() throws IOException {
            List<ImageHeaderParser> list = this.IsEnabledMessageCompanion;
            InputStreamRewinder inputStreamRewinder = this.IsEnabledMessage;
            inputStreamRewinder.ColorUtilsCompanion.reset();
            return ImageHeaderParserUtils.ColorUtilsCompanion(list, inputStreamRewinder.ColorUtilsCompanion, this.FlutterError);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final void IsEnabledMessage() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.IsEnabledMessage.ColorUtilsCompanion;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.ColorUtilsCompanion = recyclableBufferedInputStream.IsEnabledMessage.length;
            }
        }
    }

    public static final class ParcelFileDescriptorImageReader implements ImageReader {
        private final List<ImageHeaderParser> ColorUtilsCompanion;
        private final ArrayPool FlutterError;
        private final ParcelFileDescriptorRewinder IsEnabledMessageCompanion;

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final void IsEnabledMessage() {
        }

        ParcelFileDescriptorImageReader(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ArrayPool arrayPool) {
            this.FlutterError = (ArrayPool) Preconditions.IsEnabledMessage(arrayPool);
            this.ColorUtilsCompanion = (List) Preconditions.IsEnabledMessage(list);
            this.IsEnabledMessageCompanion = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final Bitmap ColorUtils(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.IsEnabledMessageCompanion.ColorUtils.IsEnabledMessage().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final ImageHeaderParser.ImageType ColorUtils() throws IOException {
            return ImageHeaderParserUtils.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        public final int IsEnabledMessageCompanion() throws IOException {
            return ImageHeaderParserUtils.ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
        }
    }
}
