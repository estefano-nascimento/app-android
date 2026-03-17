package androidx.media3.extractor.avi;

import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
final class StreamFormatChunk implements AviChunk {
    public final Format FlutterError;

    @Override // androidx.media3.extractor.avi.AviChunk
    public final int FlutterError() {
        return com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strf;
    }

    private StreamFormatChunk(Format format) {
        this.FlutterError = format;
    }

    public static AviChunk ColorUtils(int i, ParsableByteArray parsableByteArray) {
        String str;
        String str2;
        if (i == 2) {
            parsableByteArray.IsEnabledMessageCompanion(4);
            int iIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion();
            parsableByteArray.IsEnabledMessageCompanion(4);
            int iIsEnabledMessageCompanion3 = parsableByteArray.IsEnabledMessageCompanion();
            switch (iIsEnabledMessageCompanion3) {
                case 808802372:
                case 877677894:
                case 1145656883:
                case 1145656920:
                case 1482049860:
                case 1684633208:
                case 2021026148:
                    str2 = MimeTypes.VIDEO_MP4V;
                    break;
                case 826496577:
                case 828601953:
                case 875967048:
                    str2 = "video/avc";
                    break;
                case 842289229:
                    str2 = MimeTypes.VIDEO_MP42;
                    break;
                case 859066445:
                    str2 = MimeTypes.VIDEO_MP43;
                    break;
                case 1196444237:
                case 1735420525:
                    str2 = MimeTypes.VIDEO_MJPEG;
                    break;
                default:
                    str2 = null;
                    break;
            }
            if (str2 == null) {
                StringBuilder sb = new StringBuilder("Ignoring track with unsupported compression ");
                sb.append(iIsEnabledMessageCompanion3);
                Log.ColorUtils("StreamFormatChunk", sb.toString());
                return null;
            }
            Format.Builder builder = new Format.Builder();
            builder.IPostMessageServiceStub = iIsEnabledMessageCompanion;
            builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion2;
            builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str2);
            return new StreamFormatChunk(new Format(builder, (byte) 0));
        }
        if (i != 1) {
            StringBuilder sb2 = new StringBuilder("Ignoring strf box for unsupported track type: ");
            sb2.append(Util.ToggleMessage(i));
            Log.ColorUtils("StreamFormatChunk", sb2.toString());
            return null;
        }
        int iToggleMessageCompanion = parsableByteArray.ToggleMessageCompanion();
        if (iToggleMessageCompanion == 1) {
            str = MimeTypes.AUDIO_RAW;
        } else if (iToggleMessageCompanion == 85) {
            str = MimeTypes.AUDIO_MPEG;
        } else if (iToggleMessageCompanion != 255) {
            str = iToggleMessageCompanion != 8192 ? iToggleMessageCompanion != 8193 ? null : MimeTypes.AUDIO_DTS : MimeTypes.AUDIO_AC3;
        } else {
            str = MimeTypes.AUDIO_AAC;
        }
        if (str == null) {
            StringBuilder sb3 = new StringBuilder("Ignoring track with unsupported format tag ");
            sb3.append(iToggleMessageCompanion);
            Log.ColorUtils("StreamFormatChunk", sb3.toString());
            return null;
        }
        int iToggleMessageCompanion2 = parsableByteArray.ToggleMessageCompanion();
        int iIsEnabledMessageCompanion4 = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(6);
        int iFlutterError = Util.FlutterError(parsableByteArray.ToggleMessageCompanion());
        int iToggleMessageCompanion3 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0 ? parsableByteArray.ToggleMessageCompanion() : 0;
        byte[] bArr = new byte[iToggleMessageCompanion3];
        parsableByteArray.IsEnabledMessageCompanion(bArr, 0, iToggleMessageCompanion3);
        Format.Builder builder2 = new Format.Builder();
        builder2.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
        builder2.FlutterError = iToggleMessageCompanion2;
        builder2.ICustomTabsServiceStubProxy = iIsEnabledMessageCompanion4;
        if (MimeTypes.AUDIO_RAW.equals(str) && iFlutterError != 0) {
            builder2.ICustomTabsCallback_Parcel = iFlutterError;
        }
        if (MimeTypes.AUDIO_AAC.equals(str) && iToggleMessageCompanion3 > 0) {
            builder2._CREATION = ImmutableList.of(bArr);
        }
        return new StreamFormatChunk(new Format(builder2, (byte) 0));
    }
}
