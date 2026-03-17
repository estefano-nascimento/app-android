package androidx.media3.exoplayer.image;

import androidx.media3.common.Format;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.image.BitmapFactoryImageDecoder;

/* JADX INFO: loaded from: classes6.dex */
public interface ImageDecoder extends Decoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> {

    public interface Factory {
        public static final Factory ColorUtils = new BitmapFactoryImageDecoder.Factory();

        ImageDecoder FlutterError();

        int IsEnabledMessage(Format format);
    }

    void IsEnabledMessageCompanion(DecoderInputBuffer decoderInputBuffer) throws ImageDecoderException;

    ImageOutputBuffer ToggleMessageCompanion() throws ImageDecoderException;
}
