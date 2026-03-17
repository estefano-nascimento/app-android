package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.VorbisUtil;
import androidx.media3.extractor.ogg.StreamReader;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
final class VorbisReader extends StreamReader {
    private int ArtificialStackFrames;
    private VorbisUtil.VorbisIdHeader WakelockPlusApiCodec;
    private VorbisUtil.CommentHeader WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private VorbisSetup WakelockPlusApiCompanionExternalSyntheticLambda1;

    VorbisReader() {
    }

    public static boolean ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.IsEnabledMessageCompanion(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final void ColorUtilsCompanion(boolean z) {
        super.ColorUtilsCompanion(z);
        if (z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.WakelockPlusApiCodec = null;
            this.WakelockPlusApiCompanion = null;
        }
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final void ColorUtilsCompanion(long j) {
        super.ColorUtilsCompanion(j);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j != 0;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.WakelockPlusApiCodec;
        this.ArtificialStackFrames = vorbisIdHeader != null ? vorbisIdHeader.FlutterError : 0;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    @EnsuresNonNullIf
    protected final boolean IsEnabledMessage(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) throws IOException {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            Assertions.FlutterError(setupData.FlutterError);
            return false;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.WakelockPlusApiCodec;
        VorbisSetup vorbisSetup = null;
        if (vorbisIdHeader == null) {
            this.WakelockPlusApiCodec = VorbisUtil.ColorUtils(parsableByteArray);
        } else {
            VorbisUtil.CommentHeader commentHeader = this.WakelockPlusApiCompanion;
            if (commentHeader == null) {
                this.WakelockPlusApiCompanion = VorbisUtil.FlutterError(parsableByteArray);
            } else {
                byte[] bArr = new byte[parsableByteArray.ColorUtilsCompanion];
                System.arraycopy(parsableByteArray.IsEnabledMessage, 0, bArr, 0, parsableByteArray.ColorUtilsCompanion);
                VorbisUtil.Mode[] modeArrIsEnabledMessageCompanion = VorbisUtil.IsEnabledMessageCompanion(parsableByteArray, vorbisIdHeader.WakelockPlusApiCompanion);
                vorbisSetup = new VorbisSetup(vorbisIdHeader, commentHeader, bArr, modeArrIsEnabledMessageCompanion, VorbisUtil.IsEnabledMessage(modeArrIsEnabledMessageCompanion.length - 1));
            }
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = vorbisSetup;
        if (vorbisSetup == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader2 = vorbisSetup.ColorUtils;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader2.WakelockPlusApi);
        arrayList.add(vorbisSetup.ColorUtilsCompanion);
        Metadata metadataIsEnabledMessageCompanion = VorbisUtil.IsEnabledMessageCompanion(ImmutableList.copyOf(vorbisSetup.IsEnabledMessageCompanion.FlutterError));
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_VORBIS);
        builder.IsEnabledMessageCompanion = vorbisIdHeader2.IsEnabledMessage;
        builder.ICustomTabsServiceDefault = vorbisIdHeader2.IsEnabledMessageCompanion;
        builder.FlutterError = vorbisIdHeader2.WakelockPlusApiCompanion;
        builder.ICustomTabsServiceStubProxy = vorbisIdHeader2.ToggleMessage;
        builder._CREATION = arrayList;
        builder.ICustomTabsCallbackStub = metadataIsEnabledMessageCompanion;
        setupData.FlutterError = new Format(builder, (byte) 0);
        return true;
    }

    static final class VorbisSetup {
        public final VorbisUtil.VorbisIdHeader ColorUtils;
        public final byte[] ColorUtilsCompanion;
        public final int FlutterError;
        public final VorbisUtil.Mode[] IsEnabledMessage;
        public final VorbisUtil.CommentHeader IsEnabledMessageCompanion;

        public VorbisSetup(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i) {
            this.ColorUtils = vorbisIdHeader;
            this.IsEnabledMessageCompanion = commentHeader;
            this.ColorUtilsCompanion = bArr;
            this.IsEnabledMessage = modeArr;
            this.FlutterError = i;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    protected final long IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        int i;
        boolean z = false;
        if ((parsableByteArray.IsEnabledMessage[0] & 1) == 1) {
            return -1L;
        }
        byte b = parsableByteArray.IsEnabledMessage[0];
        VorbisSetup vorbisSetup = (VorbisSetup) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        if (!vorbisSetup.IsEnabledMessage[(b >> 1) & (255 >>> (8 - vorbisSetup.FlutterError))].IsEnabledMessageCompanion) {
            i = vorbisSetup.ColorUtils.FlutterError;
        } else {
            i = vorbisSetup.ColorUtils.ColorUtilsCompanion;
        }
        long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0 ? (this.ArtificialStackFrames + i) / 4 : 0;
        if (parsableByteArray.IsEnabledMessage.length < parsableByteArray.ColorUtilsCompanion + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtilsCompanion + 4);
            int length = bArrCopyOf.length;
            parsableByteArray.IsEnabledMessage = bArrCopyOf;
            parsableByteArray.ColorUtilsCompanion = length;
            parsableByteArray.ColorUtils = 0;
        } else {
            int i2 = parsableByteArray.ColorUtilsCompanion + 4;
            if (i2 >= 0 && i2 <= parsableByteArray.IsEnabledMessage.length) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtilsCompanion = i2;
        }
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        bArr[parsableByteArray.ColorUtilsCompanion - 4] = (byte) (j & 255);
        bArr[parsableByteArray.ColorUtilsCompanion - 3] = (byte) ((j >>> 8) & 255);
        bArr[parsableByteArray.ColorUtilsCompanion - 2] = (byte) ((j >>> 16) & 255);
        bArr[parsableByteArray.ColorUtilsCompanion - 1] = (byte) ((j >>> 24) & 255);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.ArtificialStackFrames = i;
        return j;
    }
}
