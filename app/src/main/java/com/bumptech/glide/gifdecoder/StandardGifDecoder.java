package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class StandardGifDecoder implements GifDecoder {
    private static final String IsEnabledMessageCompanion = "StandardGifDecoder";
    private byte[] ArtificialStackFrames;
    private int[] ColorUtils;
    private final GifDecoder.BitmapProvider ColorUtilsCompanion;
    private ByteBuffer CoroutineDebuggingKt;
    private byte[] FlutterError;
    private boolean ICustomTabsCallback;
    private int ICustomTabsCallbackDefault;
    private byte[] ICustomTabsServiceDefault;
    private Bitmap.Config IsEnabledMessage;
    private int Messages_gKt;
    private GifHeader ToggleMessage;
    private Boolean ToggleMessageCompanion;
    private int WakelockPlusApi;
    private short[] WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private byte[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int[] WakelockPlusApiCompanioncodec2;
    private Bitmap _BOUNDARY;
    private int _CREATION;

    public StandardGifDecoder(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
        this(bitmapProvider);
        synchronized (this) {
            if (i <= 0) {
                StringBuilder sb = new StringBuilder("Sample size must be >=0, not: ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this._CREATION = 0;
            this.ToggleMessage = gifHeader;
            this.WakelockPlusApiCompanion = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.CoroutineDebuggingKt = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.CoroutineDebuggingKt.order(ByteOrder.LITTLE_ENDIAN);
            this.ICustomTabsCallback = false;
            Iterator<GifFrame> it = gifHeader.IsEnabledMessageCompanion.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().IsEnabledMessageCompanion == 3) {
                    this.ICustomTabsCallback = true;
                    break;
                }
            }
            this.ICustomTabsCallbackDefault = iHighestOneBit;
            this.WakelockPlusApi = gifHeader.WakelockPlusApiCompanionExternalSyntheticLambda0 / iHighestOneBit;
            this.Messages_gKt = gifHeader.WakelockPlusApi / iHighestOneBit;
            this.ArtificialStackFrames = this.ColorUtilsCompanion.IsEnabledMessage(gifHeader.WakelockPlusApiCompanionExternalSyntheticLambda0 * gifHeader.WakelockPlusApi);
            this.WakelockPlusApiCompanioncodec2 = this.ColorUtilsCompanion.FlutterError(this.WakelockPlusApi * this.Messages_gKt);
        }
    }

    private StandardGifDecoder(GifDecoder.BitmapProvider bitmapProvider) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new int[256];
        this.IsEnabledMessage = Bitmap.Config.ARGB_8888;
        this.ColorUtilsCompanion = bitmapProvider;
        this.ToggleMessage = new GifHeader();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final void ColorUtilsCompanion() {
        this.WakelockPlusApiCompanion = (this.WakelockPlusApiCompanion + 1) % this.ToggleMessage.FlutterError;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final int WakelockPlusApi() {
        int i;
        if (this.ToggleMessage.FlutterError <= 0 || (i = this.WakelockPlusApiCompanion) < 0) {
            return 0;
        }
        if (i < 0 || i >= this.ToggleMessage.FlutterError) {
            return -1;
        }
        return this.ToggleMessage.IsEnabledMessageCompanion.get(i).IsEnabledMessage;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final int Messages_gKt() {
        return this.ToggleMessage.FlutterError;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final int FlutterError() {
        return this.CoroutineDebuggingKt.limit() + this.ArtificialStackFrames.length + (this.WakelockPlusApiCompanioncodec2.length * 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v37, types: [short] */
    /* JADX WARN: Type inference failed for: r5v39 */
    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap WakelockPlusApiCompanion() {
        /*
            Method dump skipped, instruction units count: 1253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.gifdecoder.StandardGifDecoder.WakelockPlusApiCompanion():android.graphics.Bitmap");
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final void IsEnabledMessageCompanion() {
        this.ToggleMessage = null;
        byte[] bArr = this.ArtificialStackFrames;
        if (bArr != null) {
            this.ColorUtilsCompanion.IsEnabledMessage(bArr);
        }
        int[] iArr = this.WakelockPlusApiCompanioncodec2;
        if (iArr != null) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(iArr);
        }
        Bitmap bitmap = this._BOUNDARY;
        if (bitmap != null) {
            this.ColorUtilsCompanion.IsEnabledMessage(bitmap);
        }
        this._BOUNDARY = null;
        this.CoroutineDebuggingKt = null;
        this.ToggleMessageCompanion = null;
        byte[] bArr2 = this.FlutterError;
        if (bArr2 != null) {
            this.ColorUtilsCompanion.IsEnabledMessage(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final void IsEnabledMessage(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.IsEnabledMessage = config;
            return;
        }
        StringBuilder sb = new StringBuilder("Unsupported format: ");
        sb.append(config);
        sb.append(", must be one of ");
        sb.append(Bitmap.Config.ARGB_8888);
        sb.append(" or ");
        sb.append(Bitmap.Config.RGB_565);
        throw new IllegalArgumentException(sb.toString());
    }

    private Bitmap ToggleMessage() {
        Boolean bool = this.ToggleMessageCompanion;
        Bitmap bitmapIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(this.WakelockPlusApi, this.Messages_gKt, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.IsEnabledMessage);
        bitmapIsEnabledMessage.setHasAlpha(true);
        return bitmapIsEnabledMessage;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final void ToggleMessageCompanion() {
        this.WakelockPlusApiCompanion = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final ByteBuffer IsEnabledMessage() {
        return this.CoroutineDebuggingKt;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public final int ColorUtils() {
        return this.WakelockPlusApiCompanion;
    }
}
