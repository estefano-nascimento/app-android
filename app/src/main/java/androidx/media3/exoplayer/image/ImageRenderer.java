package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import androidx.media3.common.Format;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.image.ImageDecoder;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayDeque;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class ImageRenderer extends BaseRenderer {
    private long ArtificialStackFrames;
    private ImageDecoder ColorUtils;
    private boolean CoroutineDebuggingKt;
    private final ImageDecoder.Factory FlutterError;
    private OutputStreamInfo ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private int IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private ImageOutput Messages_gKt;
    private final DecoderInputBuffer ToggleMessage;
    private Format ToggleMessageCompanion;
    private DecoderInputBuffer WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;
    private TileInfo WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Bitmap WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;
    private final ArrayDeque<OutputStreamInfo> _BOUNDARY;
    private TileInfo _CREATION;

    public ImageRenderer(ImageDecoder.Factory factory) {
        super(4);
        this.FlutterError = factory;
        this.Messages_gKt = ImageOutput.ColorUtilsCompanion;
        this.ToggleMessage = DecoderInputBuffer.ColorUtilsCompanion();
        this.ICustomTabsCallback = OutputStreamInfo.ColorUtils;
        this._BOUNDARY = new ArrayDeque<>();
        this.ArtificialStackFrames = C.TIME_UNSET;
        this.WakelockPlusApiCodec = C.TIME_UNSET;
        this.IsEnabledMessageCompanion = 0;
        this.WakelockPlusApiCompanion = 1;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    public final int IsEnabledMessage(Format format) {
        return this.FlutterError.IsEnabledMessage(format);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01eb A[Catch: ImageDecoderException -> 0x034f, TryCatch #0 {ImageDecoderException -> 0x034f, blocks: (B:18:0x0044, B:19:0x0049, B:21:0x0051, B:91:0x01c5, B:93:0x01c9, B:185:0x034b, B:95:0x01cd, B:97:0x01d5, B:99:0x01d9, B:101:0x01dd, B:103:0x01e1, B:105:0x01eb, B:107:0x01ef, B:108:0x020b, B:115:0x021d, B:116:0x0222, B:117:0x0223, B:119:0x0229, B:120:0x022c, B:122:0x0230, B:123:0x0233, B:125:0x0243, B:131:0x0256, B:133:0x026e, B:135:0x027b, B:173:0x0301, B:175:0x030e, B:176:0x0313, B:178:0x0327, B:180:0x0335, B:179:0x032a, B:136:0x0280, B:138:0x0294, B:140:0x029c, B:144:0x02a5, B:146:0x02a9, B:152:0x02b6, B:154:0x02cb, B:156:0x02d1, B:167:0x02f3, B:172:0x02fb, B:183:0x033b, B:23:0x0055, B:25:0x0059, B:27:0x005f, B:29:0x0063, B:31:0x0070, B:33:0x007b, B:35:0x007f, B:36:0x008c, B:38:0x009d, B:39:0x00a1, B:40:0x00b5, B:42:0x00b9, B:44:0x00bd, B:46:0x00c1, B:48:0x00cc, B:56:0x00e1, B:64:0x0133, B:68:0x014a, B:76:0x015b, B:73:0x0153, B:74:0x0158, B:79:0x0162, B:80:0x0172, B:82:0x017a, B:84:0x0188, B:85:0x0193, B:87:0x0197, B:90:0x01bb, B:89:0x01b9, B:59:0x00e8, B:61:0x00ec, B:63:0x0131, B:62:0x0129, B:50:0x00d2, B:52:0x00d8), top: B:190:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b9 A[Catch: ImageDecoderException -> 0x034f, TryCatch #0 {ImageDecoderException -> 0x034f, blocks: (B:18:0x0044, B:19:0x0049, B:21:0x0051, B:91:0x01c5, B:93:0x01c9, B:185:0x034b, B:95:0x01cd, B:97:0x01d5, B:99:0x01d9, B:101:0x01dd, B:103:0x01e1, B:105:0x01eb, B:107:0x01ef, B:108:0x020b, B:115:0x021d, B:116:0x0222, B:117:0x0223, B:119:0x0229, B:120:0x022c, B:122:0x0230, B:123:0x0233, B:125:0x0243, B:131:0x0256, B:133:0x026e, B:135:0x027b, B:173:0x0301, B:175:0x030e, B:176:0x0313, B:178:0x0327, B:180:0x0335, B:179:0x032a, B:136:0x0280, B:138:0x0294, B:140:0x029c, B:144:0x02a5, B:146:0x02a9, B:152:0x02b6, B:154:0x02cb, B:156:0x02d1, B:167:0x02f3, B:172:0x02fb, B:183:0x033b, B:23:0x0055, B:25:0x0059, B:27:0x005f, B:29:0x0063, B:31:0x0070, B:33:0x007b, B:35:0x007f, B:36:0x008c, B:38:0x009d, B:39:0x00a1, B:40:0x00b5, B:42:0x00b9, B:44:0x00bd, B:46:0x00c1, B:48:0x00cc, B:56:0x00e1, B:64:0x0133, B:68:0x014a, B:76:0x015b, B:73:0x0153, B:74:0x0158, B:79:0x0162, B:80:0x0172, B:82:0x017a, B:84:0x0188, B:85:0x0193, B:87:0x0197, B:90:0x01bb, B:89:0x01b9, B:59:0x00e8, B:61:0x00ec, B:63:0x0131, B:62:0x0129, B:50:0x00d2, B:52:0x00d8), top: B:190:0x0044 }] */
    @Override // androidx.media3.exoplayer.Renderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(long r17, long r19) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.image.ImageRenderer.ColorUtilsCompanion(long, long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L14;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.media3.common.Format[] r5, long r6, long r8, androidx.media3.exoplayer.source.MediaSource.MediaPeriodId r10) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r4 = this;
            super.ColorUtilsCompanion(r5, r6, r8, r10)
            androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo r5 = r4.ICustomTabsCallback
            long r5 = r5.ColorUtilsCompanion
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L35
            java.util.ArrayDeque<androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo> r5 = r4._BOUNDARY
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L28
            long r5 = r4.ArtificialStackFrames
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L35
            long r2 = r4.WakelockPlusApiCodec
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L28
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L35
        L28:
            java.util.ArrayDeque<androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo> r5 = r4._BOUNDARY
            androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo r6 = new androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo
            long r0 = r4.ArtificialStackFrames
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L35:
            androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo r5 = new androidx.media3.exoplayer.image.ImageRenderer$OutputStreamInfo
            r5.<init>(r0, r8)
            r4.ICustomTabsCallback = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.image.ImageRenderer.ColorUtilsCompanion(androidx.media3.common.Format[], long, long, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId):void");
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) throws ExoPlaybackException {
        this.WakelockPlusApiCompanion = Math.min(this.WakelockPlusApiCompanion, 1);
        this.CoroutineDebuggingKt = false;
        this.WakelockPlusApiCompanioncodec2 = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this._CREATION = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.ICustomTabsCallbackDefault = false;
        this.WakelockPlusApi = null;
        ImageDecoder imageDecoder = this.ColorUtils;
        if (imageDecoder != null) {
            imageDecoder.IsEnabledMessage();
        }
        this._BOUNDARY.clear();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        this.ToggleMessageCompanion = null;
        this.ICustomTabsCallback = OutputStreamInfo.ColorUtils;
        this._BOUNDARY.clear();
        IPostMessageService_Parcel();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsCallbackStub() {
        IPostMessageService_Parcel();
        this.WakelockPlusApiCompanion = Math.min(this.WakelockPlusApiCompanion, 1);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsService() {
        IPostMessageService_Parcel();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void FlutterError(int i, Object obj) throws ExoPlaybackException {
        if (i == 15) {
            ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
            if (imageOutput == null) {
                imageOutput = ImageOutput.ColorUtilsCompanion;
            }
            this.Messages_gKt = imageOutput;
            return;
        }
        super.FlutterError(i, obj);
    }

    @EnsuresNonNull
    @RequiresNonNull
    private void IEngagementSignalsCallbackStubProxy() throws ExoPlaybackException {
        int iIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ToggleMessageCompanion);
        if (iIsEnabledMessage == RendererCapabilities.CC.ColorUtilsCompanion(4) || iIsEnabledMessage == RendererCapabilities.CC.ColorUtilsCompanion(3)) {
            ImageDecoder imageDecoder = this.ColorUtils;
            if (imageDecoder != null) {
                imageDecoder.FlutterError();
            }
            this.ColorUtils = this.FlutterError.FlutterError();
            return;
        }
        throw IsEnabledMessage(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.ToggleMessageCompanion, 4005);
    }

    private void IPostMessageService_Parcel() {
        this.WakelockPlusApi = null;
        this.IsEnabledMessageCompanion = 0;
        this.ArtificialStackFrames = C.TIME_UNSET;
        ImageDecoder imageDecoder = this.ColorUtils;
        if (imageDecoder != null) {
            imageDecoder.FlutterError();
            this.ColorUtils = null;
        }
    }

    static class TileInfo {
        Bitmap ColorUtilsCompanion;
        final long FlutterError;
        final int IsEnabledMessageCompanion;

        public TileInfo(int i, long j) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = j;
        }
    }

    static final class OutputStreamInfo {
        public static final OutputStreamInfo ColorUtils = new OutputStreamInfo(C.TIME_UNSET, C.TIME_UNSET);
        public final long ColorUtilsCompanion;
        public final long IsEnabledMessage;

        public OutputStreamInfo(long j, long j2) {
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = j2;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void FlutterError(boolean z, boolean z2) throws ExoPlaybackException {
        this.WakelockPlusApiCompanion = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        int i = this.WakelockPlusApiCompanion;
        return i == 3 || (i == 0 && this.ICustomTabsCallbackDefault);
    }

    @Override // androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        return this.CoroutineDebuggingKt;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "ImageRenderer";
    }
}
