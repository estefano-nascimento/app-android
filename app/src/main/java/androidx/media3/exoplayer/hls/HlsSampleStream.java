package androidx.media3.exoplayer.hls;

import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.Iterables;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class HlsSampleStream implements SampleStream {
    int ColorUtilsCompanion = -1;
    final int FlutterError;
    final HlsSampleStreamWrapper IsEnabledMessageCompanion;

    public HlsSampleStream(HlsSampleStreamWrapper hlsSampleStreamWrapper, int i) {
        this.IsEnabledMessageCompanion = hlsSampleStreamWrapper;
        this.FlutterError = i;
    }

    public final void IsEnabledMessageCompanion() {
        Assertions.ColorUtilsCompanion(this.ColorUtilsCompanion == -1);
        this.ColorUtilsCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.FlutterError);
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final boolean C_() {
        int i = this.ColorUtilsCompanion;
        if (i != -3) {
            if (i != -1 && i != -3 && i != -2) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper = this.IsEnabledMessageCompanion;
                if (hlsSampleStreamWrapper.WakelockPlusApiCodec == C.TIME_UNSET && hlsSampleStreamWrapper.ICustomTabsServiceDefault[i].IsEnabledMessage(hlsSampleStreamWrapper.ArtificialStackFrames)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final void D_() throws IOException {
        int i = this.ColorUtilsCompanion;
        if (i == -2) {
            HlsSampleStreamWrapper hlsSampleStreamWrapper = this.IsEnabledMessageCompanion;
            Assertions.FlutterError(hlsSampleStreamWrapper.CoroutineDebuggingKt);
            Assertions.FlutterError(hlsSampleStreamWrapper.ICustomTabsService_Parcel);
            Assertions.FlutterError(hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda0);
            TrackGroupArray trackGroupArray = hlsSampleStreamWrapper.ICustomTabsService_Parcel;
            throw new SampleQueueMappingException(trackGroupArray.ColorUtils.get(this.FlutterError).IsEnabledMessageCompanion[0].MediaBrowserCompatApi21Impl);
        }
        if (i == -1) {
            HlsSampleStreamWrapper hlsSampleStreamWrapper2 = this.IsEnabledMessageCompanion;
            hlsSampleStreamWrapper2.ToggleMessageCompanion.FlutterError(Integer.MIN_VALUE);
            hlsSampleStreamWrapper2.FlutterError.ColorUtils();
        } else if (i != -3) {
            HlsSampleStreamWrapper hlsSampleStreamWrapper3 = this.IsEnabledMessageCompanion;
            hlsSampleStreamWrapper3.ToggleMessageCompanion.FlutterError(Integer.MIN_VALUE);
            hlsSampleStreamWrapper3.FlutterError.ColorUtils();
            hlsSampleStreamWrapper3.ICustomTabsServiceDefault[i].WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        if (r5.WakelockPlusApiCompanionExternalSyntheticLambda1.get(0).ColorUtils == false) goto L56;
     */
    @Override // androidx.media3.exoplayer.source.SampleStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtilsCompanion(androidx.media3.exoplayer.FormatHolder r21, androidx.media3.decoder.DecoderInputBuffer r22, int r23) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsSampleStream.ColorUtilsCompanion(androidx.media3.exoplayer.FormatHolder, androidx.media3.decoder.DecoderInputBuffer, int):int");
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int FlutterError(long j) {
        int i = this.ColorUtilsCompanion;
        if (i == -1 || i == -3 || i == -2) {
            return 0;
        }
        HlsSampleStreamWrapper hlsSampleStreamWrapper = this.IsEnabledMessageCompanion;
        if (hlsSampleStreamWrapper.WakelockPlusApiCodec != C.TIME_UNSET) {
            return 0;
        }
        HlsSampleStreamWrapper.HlsSampleQueue hlsSampleQueue = hlsSampleStreamWrapper.ICustomTabsServiceDefault[i];
        int iColorUtilsCompanion = hlsSampleQueue.ColorUtilsCompanion(j, hlsSampleStreamWrapper.ArtificialStackFrames);
        HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.getLast(hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda1, null);
        if (hlsMediaChunk != null && !hlsMediaChunk.ColorUtils) {
            iColorUtilsCompanion = Math.min(iColorUtilsCompanion, hlsMediaChunk.IsEnabledMessage(i) - hlsSampleQueue.ToggleMessage());
        }
        hlsSampleQueue.ColorUtils(iColorUtilsCompanion);
        return iColorUtilsCompanion;
    }
}
