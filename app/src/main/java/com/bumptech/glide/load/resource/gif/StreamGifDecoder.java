package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {
    private final ResourceDecoder<ByteBuffer, GifDrawable> ColorUtils;
    private final ArrayPool IsEnabledMessage;
    private final List<ImageHeaderParser> IsEnabledMessageCompanion;

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ Resource<GifDrawable> IsEnabledMessageCompanion(InputStream inputStream, int i, int i2, Options options) throws IOException {
        byte[] bArrFlutterError = FlutterError(inputStream);
        if (bArrFlutterError == null) {
            return null;
        }
        return this.ColorUtils.IsEnabledMessageCompanion(ByteBuffer.wrap(bArrFlutterError), i, i2, options);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(InputStream inputStream, Options options) throws IOException {
        InputStream inputStream2 = inputStream;
        Option<Boolean> option = GifOptions.ColorUtilsCompanion;
        return !((Boolean) (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError)).booleanValue() && ImageHeaderParserUtils.ColorUtils(this.IsEnabledMessageCompanion, inputStream2, this.IsEnabledMessage) == ImageHeaderParser.ImageType.GIF;
    }

    public StreamGifDecoder(List<ImageHeaderParser> list, ResourceDecoder<ByteBuffer, GifDrawable> resourceDecoder, ArrayPool arrayPool) {
        this.IsEnabledMessageCompanion = list;
        this.ColorUtils = resourceDecoder;
        this.IsEnabledMessage = arrayPool;
    }

    private static byte[] FlutterError(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
