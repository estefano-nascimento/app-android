package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifFrame;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {
    private final Context ColorUtils;
    private final GifDecoderFactory FlutterError;
    private final GifHeaderParserPool IsEnabledMessageCompanion;
    private final List<ImageHeaderParser> ToggleMessageCompanion;
    private final GifBitmapProvider WakelockPlusApi;
    private static final GifDecoderFactory IsEnabledMessage = new GifDecoderFactory();
    private static final GifHeaderParserPool ColorUtilsCompanion = new GifHeaderParserPool();

    @Override // com.bumptech.glide.load.ResourceDecoder
    public final /* synthetic */ boolean IsEnabledMessageCompanion(ByteBuffer byteBuffer, Options options) throws IOException {
        ByteBuffer byteBuffer2 = byteBuffer;
        Option<Boolean> option = GifOptions.ColorUtilsCompanion;
        return !((Boolean) (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError)).booleanValue() && ImageHeaderParserUtils.ColorUtils(this.ToggleMessageCompanion, byteBuffer2) == ImageHeaderParser.ImageType.GIF;
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this(context, list, bitmapPool, arrayPool, ColorUtilsCompanion, IsEnabledMessage);
    }

    private ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool, GifHeaderParserPool gifHeaderParserPool, GifDecoderFactory gifDecoderFactory) {
        this.ColorUtils = context.getApplicationContext();
        this.ToggleMessageCompanion = list;
        this.FlutterError = gifDecoderFactory;
        this.WakelockPlusApi = new GifBitmapProvider(bitmapPool, arrayPool);
        this.IsEnabledMessageCompanion = gifHeaderParserPool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bumptech.glide.load.ResourceDecoder
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public GifDrawableResource IsEnabledMessageCompanion(ByteBuffer byteBuffer, int i, int i2, Options options) {
        GifHeaderParser gifHeaderParserColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(byteBuffer);
        try {
            GifDrawableResource gifDrawableResourceColorUtils = ColorUtils(byteBuffer, i, i2, gifHeaderParserColorUtilsCompanion, options);
            GifHeaderParserPool gifHeaderParserPool = this.IsEnabledMessageCompanion;
            synchronized (gifHeaderParserPool) {
                gifHeaderParserColorUtilsCompanion.ColorUtils = null;
                gifHeaderParserColorUtilsCompanion.IsEnabledMessage = null;
                gifHeaderParserPool.ColorUtils.offer(gifHeaderParserColorUtilsCompanion);
            }
            return gifDrawableResourceColorUtils;
        } catch (Throwable th) {
            GifHeaderParserPool gifHeaderParserPool2 = this.IsEnabledMessageCompanion;
            synchronized (gifHeaderParserPool2) {
                gifHeaderParserColorUtilsCompanion.ColorUtils = null;
                gifHeaderParserColorUtilsCompanion.IsEnabledMessage = null;
                gifHeaderParserPool2.ColorUtils.offer(gifHeaderParserColorUtilsCompanion);
                throw th;
            }
        }
    }

    private GifDrawableResource ColorUtils(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser gifHeaderParser, Options options) {
        boolean z;
        GifHeader gifHeader;
        long jFlutterError = LogTime.FlutterError();
        try {
            if (gifHeaderParser.ColorUtils == null) {
                throw new IllegalStateException("You must call setData() before parseHeader()");
            }
            int iHighestOneBit = 0;
            if (gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec != 0) {
                gifHeader = gifHeaderParser.IsEnabledMessage;
            } else {
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < 6; i3++) {
                    sb.append((char) gifHeaderParser.ColorUtilsCompanion());
                }
                if (sb.toString().startsWith("GIF")) {
                    gifHeaderParser.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 = gifHeaderParser.ColorUtils.getShort();
                    gifHeaderParser.IsEnabledMessage.WakelockPlusApi = gifHeaderParser.ColorUtils.getShort();
                    gifHeaderParser.IsEnabledMessage.Messages_gKt = (gifHeaderParser.ColorUtilsCompanion() & 128) != 0;
                    gifHeaderParser.IsEnabledMessage.ToggleMessage = (int) Math.pow(2.0d, (r7 & 7) + 1);
                    gifHeaderParser.IsEnabledMessage.ColorUtils = gifHeaderParser.ColorUtilsCompanion();
                    gifHeaderParser.IsEnabledMessage.ArtificialStackFrames = gifHeaderParser.ColorUtilsCompanion();
                    if (gifHeaderParser.IsEnabledMessage.Messages_gKt && gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec == 0) {
                        GifHeader gifHeader2 = gifHeaderParser.IsEnabledMessage;
                        gifHeader2.WakelockPlusApiCompanion = gifHeaderParser.IsEnabledMessage(gifHeader2.ToggleMessage);
                        GifHeader gifHeader3 = gifHeaderParser.IsEnabledMessage;
                        gifHeader3.ColorUtilsCompanion = gifHeader3.WakelockPlusApiCompanion[gifHeaderParser.IsEnabledMessage.ColorUtils];
                    }
                } else {
                    gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec = 1;
                }
                if (gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec == 0) {
                    boolean z2 = false;
                    while (!z2 && gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec == 0 && gifHeaderParser.IsEnabledMessage.FlutterError <= Integer.MAX_VALUE) {
                        int iColorUtilsCompanion = gifHeaderParser.ColorUtilsCompanion();
                        if (iColorUtilsCompanion == 33) {
                            z = z2;
                            int iColorUtilsCompanion2 = gifHeaderParser.ColorUtilsCompanion();
                            if (iColorUtilsCompanion2 == 1) {
                                gifHeaderParser.IsEnabledMessage();
                            } else if (iColorUtilsCompanion2 == 249) {
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage = new GifFrame();
                                gifHeaderParser.ColorUtilsCompanion();
                                int iColorUtilsCompanion3 = gifHeaderParser.ColorUtilsCompanion();
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.IsEnabledMessageCompanion = (iColorUtilsCompanion3 & 28) >> 2;
                                if (gifHeaderParser.IsEnabledMessage.IsEnabledMessage.IsEnabledMessageCompanion == 0) {
                                    gifHeaderParser.IsEnabledMessage.IsEnabledMessage.IsEnabledMessageCompanion = 1;
                                }
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1 = (iColorUtilsCompanion3 & 1) != 0;
                                short s = gifHeaderParser.ColorUtils.getShort();
                                if (s < 2) {
                                    s = 10;
                                }
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.IsEnabledMessage = s * 10;
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.ToggleMessageCompanion = gifHeaderParser.ColorUtilsCompanion();
                                gifHeaderParser.ColorUtilsCompanion();
                            } else if (iColorUtilsCompanion2 == 254 || iColorUtilsCompanion2 != 255) {
                                gifHeaderParser.IsEnabledMessage();
                            } else {
                                gifHeaderParser.IsEnabledMessageCompanion();
                                StringBuilder sb2 = new StringBuilder();
                                for (int i4 = 0; i4 < 11; i4++) {
                                    sb2.append((char) gifHeaderParser.IsEnabledMessageCompanion[i4]);
                                }
                                if (sb2.toString().equals("NETSCAPE2.0")) {
                                    do {
                                        gifHeaderParser.IsEnabledMessageCompanion();
                                        byte[] bArr = gifHeaderParser.IsEnabledMessageCompanion;
                                        if (bArr[0] == 1) {
                                            gifHeaderParser.IsEnabledMessage.ToggleMessageCompanion = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
                                        }
                                        if (gifHeaderParser.ColorUtilsCompanion <= 0) {
                                            break;
                                        }
                                    } while (gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec == 0);
                                } else {
                                    gifHeaderParser.IsEnabledMessage();
                                }
                            }
                        } else if (iColorUtilsCompanion == 44) {
                            if (gifHeaderParser.IsEnabledMessage.IsEnabledMessage == null) {
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage = new GifFrame();
                            }
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.Messages_gKt = gifHeaderParser.ColorUtils.getShort();
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.ToggleMessage = gifHeaderParser.ColorUtils.getShort();
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.WakelockPlusApiCompanion = gifHeaderParser.ColorUtils.getShort();
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.ColorUtils = gifHeaderParser.ColorUtils.getShort();
                            int iColorUtilsCompanion4 = gifHeaderParser.ColorUtilsCompanion();
                            boolean z3 = (iColorUtilsCompanion4 & 128) != 0;
                            z = z2;
                            int iPow = (int) Math.pow(2.0d, (iColorUtilsCompanion4 & 7) + 1);
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.FlutterError = (iColorUtilsCompanion4 & 64) != 0;
                            if (z3) {
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.WakelockPlusApi = gifHeaderParser.IsEnabledMessage(iPow);
                            } else {
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessage.WakelockPlusApi = null;
                            }
                            gifHeaderParser.IsEnabledMessage.IsEnabledMessage.ColorUtilsCompanion = gifHeaderParser.ColorUtils.position();
                            gifHeaderParser.ColorUtilsCompanion();
                            gifHeaderParser.IsEnabledMessage();
                            if (gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec == 0) {
                                gifHeaderParser.IsEnabledMessage.FlutterError++;
                                gifHeaderParser.IsEnabledMessage.IsEnabledMessageCompanion.add(gifHeaderParser.IsEnabledMessage.IsEnabledMessage);
                            }
                        } else if (iColorUtilsCompanion != 59) {
                            gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec = 1;
                            z = z2;
                        } else {
                            z2 = true;
                        }
                        z2 = z;
                    }
                    if (gifHeaderParser.IsEnabledMessage.FlutterError < 0) {
                        gifHeaderParser.IsEnabledMessage.WakelockPlusApiCodec = 1;
                    }
                }
                gifHeader = gifHeaderParser.IsEnabledMessage;
            }
            if (gifHeader.FlutterError > 0 && gifHeader.WakelockPlusApiCodec == 0) {
                Option<DecodeFormat> option = GifOptions.ColorUtils;
                Bitmap.Config config = (options.IsEnabledMessage.containsKey(option) ? options.IsEnabledMessage.get(option) : option.FlutterError) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(gifHeader.WakelockPlusApi / i2, gifHeader.WakelockPlusApiCompanionExternalSyntheticLambda0 / i);
                if (iMin != 0) {
                    iHighestOneBit = Integer.highestOneBit(iMin);
                }
                int iMax = Math.max(1, iHighestOneBit);
                if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
                    int i5 = gifHeader.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    int i6 = gifHeader.WakelockPlusApi;
                }
                GifDecoder gifDecoderColorUtilsCompanion = GifDecoderFactory.ColorUtilsCompanion(this.WakelockPlusApi, gifHeader, byteBuffer, iMax);
                gifDecoderColorUtilsCompanion.IsEnabledMessage(config);
                gifDecoderColorUtilsCompanion.ColorUtilsCompanion();
                Bitmap bitmapWakelockPlusApiCompanion = gifDecoderColorUtilsCompanion.WakelockPlusApiCompanion();
                if (bitmapWakelockPlusApiCompanion == null) {
                    return null;
                }
                GifDrawableResource gifDrawableResource = new GifDrawableResource(new GifDrawable(this.ColorUtils, gifDecoderColorUtilsCompanion, UnitTransformation.IsEnabledMessage(), i, i2, bitmapWakelockPlusApiCompanion));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    LogTime.IsEnabledMessage(jFlutterError);
                }
                return gifDrawableResource;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                LogTime.IsEnabledMessage(jFlutterError);
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                LogTime.IsEnabledMessage(jFlutterError);
            }
        }
    }

    static class GifDecoderFactory {
        GifDecoderFactory() {
        }

        static GifDecoder ColorUtilsCompanion(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(bitmapProvider, gifHeader, byteBuffer, i);
        }
    }

    static class GifHeaderParserPool {
        final Queue<GifHeaderParser> ColorUtils = Util.IsEnabledMessageCompanion(0);

        GifHeaderParserPool() {
        }

        final GifHeaderParser ColorUtilsCompanion(ByteBuffer byteBuffer) {
            GifHeaderParser gifHeaderParserPoll;
            synchronized (this) {
                gifHeaderParserPoll = this.ColorUtils.poll();
                if (gifHeaderParserPoll == null) {
                    gifHeaderParserPoll = new GifHeaderParser();
                }
                gifHeaderParserPoll.ColorUtils = null;
                Arrays.fill(gifHeaderParserPoll.IsEnabledMessageCompanion, (byte) 0);
                gifHeaderParserPoll.IsEnabledMessage = new GifHeader();
                gifHeaderParserPoll.ColorUtilsCompanion = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                gifHeaderParserPoll.ColorUtils = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                gifHeaderParserPoll.ColorUtils.order(ByteOrder.LITTLE_ENDIAN);
            }
            return gifHeaderParserPoll;
        }
    }
}
