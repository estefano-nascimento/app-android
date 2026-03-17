package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.BitmapUtil;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.decoder.SimpleDecoder;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.image.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class BitmapFactoryImageDecoder extends SimpleDecoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> implements ImageDecoder {
    private final BitmapDecoder IsEnabledMessageCompanion;

    public interface BitmapDecoder {
        Bitmap ColorUtilsCompanion(byte[] bArr, int i) throws ImageDecoderException;
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderException IsEnabledMessageCompanion(DecoderInputBuffer decoderInputBuffer, DecoderOutputBuffer decoderOutputBuffer, boolean z) {
        return ColorUtils(decoderInputBuffer, (ImageOutputBuffer) decoderOutputBuffer);
    }

    @Override // androidx.media3.exoplayer.image.ImageDecoder
    public final /* synthetic */ ImageOutputBuffer ToggleMessageCompanion() throws ImageDecoderException {
        return (ImageOutputBuffer) super.ColorUtils();
    }

    /* synthetic */ BitmapFactoryImageDecoder(BitmapDecoder bitmapDecoder, byte b) {
        this(bitmapDecoder);
    }

    public static final class Factory implements ImageDecoder.Factory {
        private final BitmapDecoder IsEnabledMessage = new BitmapDecoder() { // from class: androidx.media3.exoplayer.image.BitmapFactoryImageDecoder$Factory$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.BitmapDecoder
            public final Bitmap ColorUtilsCompanion(byte[] bArr, int i) {
                return BitmapFactoryImageDecoder.ColorUtilsCompanion(bArr, i);
            }
        };

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        public final int IsEnabledMessage(Format format) {
            if (format.MediaBrowserCompatApi21Impl == null || !MimeTypes.Messages_gKt(format.MediaBrowserCompatApi21Impl)) {
                return RendererCapabilities.CC.ColorUtilsCompanion(0);
            }
            if (Util.ColorUtils(format.MediaBrowserCompatApi21Impl)) {
                return RendererCapabilities.CC.ColorUtilsCompanion(4);
            }
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }

        @Override // androidx.media3.exoplayer.image.ImageDecoder.Factory
        public final /* synthetic */ ImageDecoder FlutterError() {
            return new BitmapFactoryImageDecoder(this.IsEnabledMessage, (byte) 0);
        }
    }

    private BitmapFactoryImageDecoder(BitmapDecoder bitmapDecoder) {
        super(new DecoderInputBuffer[1], new ImageOutputBuffer[1]);
        this.IsEnabledMessageCompanion = bitmapDecoder;
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final DecoderInputBuffer ColorUtilsCompanion() {
        return new DecoderInputBuffer(1);
    }

    private ImageDecoderException ColorUtils(DecoderInputBuffer decoderInputBuffer, ImageOutputBuffer imageOutputBuffer) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(decoderInputBuffer.IsEnabledMessageCompanion);
            Assertions.FlutterError(byteBuffer.hasArray());
            Assertions.ColorUtilsCompanion(byteBuffer.arrayOffset() == 0);
            imageOutputBuffer.ToggleMessageCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(byteBuffer.array(), byteBuffer.remaining());
            imageOutputBuffer.FlutterError = decoderInputBuffer.ToggleMessage;
            return null;
        } catch (ImageDecoderException e) {
            return e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap ColorUtilsCompanion(byte[] bArr, int i) throws ImageDecoderException {
        try {
            return BitmapUtil.ColorUtils(bArr, i, null);
        } catch (ParserException e) {
            StringBuilder sb = new StringBuilder("Could not decode image data with BitmapFactory. (data.length = ");
            sb.append(bArr.length);
            sb.append(", input length = ");
            sb.append(i);
            sb.append(")");
            throw new ImageDecoderException(sb.toString(), e);
        } catch (IOException e2) {
            throw new ImageDecoderException(e2);
        }
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderOutputBuffer WakelockPlusApi() {
        return new ImageOutputBuffer() { // from class: androidx.media3.exoplayer.image.BitmapFactoryImageDecoder.1
            @Override // androidx.media3.decoder.DecoderOutputBuffer
            public final void ColorUtilsCompanion() {
                BitmapFactoryImageDecoder.this.FlutterError(this);
            }
        };
    }

    @Override // androidx.media3.decoder.SimpleDecoder
    public final /* synthetic */ DecoderException IsEnabledMessage(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }
}
