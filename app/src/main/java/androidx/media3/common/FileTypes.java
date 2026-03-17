package androidx.media3.common;

import android.net.Uri;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.google.common.base.Ascii;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class FileTypes {

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private FileTypes() {
    }

    public static int ColorUtils(Map<String, List<String>> map) {
        List<String> list = map.get("Content-Type");
        return ColorUtils((list == null || list.isEmpty()) ? null : list.get(0));
    }

    public static int ColorUtils(String str) {
        byte b;
        if (str == null) {
            return -1;
        }
        String strArtificialStackFrames = MimeTypes.ArtificialStackFrames(str);
        strArtificialStackFrames.hashCode();
        switch (strArtificialStackFrames.hashCode()) {
            case -2123537834:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3_JOC) ? (byte) -1 : (byte) 0;
                break;
            case -1662384011:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_PS) ? (byte) -1 : (byte) 1;
                break;
            case -1662384007:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MP2T) ? (byte) -1 : (byte) 2;
                break;
            case -1662095187:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_WEBM) ? (byte) -1 : (byte) 3;
                break;
            case -1606874997:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AMR_WB) ? (byte) -1 : (byte) 4;
                break;
            case -1487656890:
                b = !strArtificialStackFrames.equals("image/avif") ? (byte) -1 : (byte) 5;
                break;
            case -1487464693:
                b = !strArtificialStackFrames.equals("image/heic") ? (byte) -1 : (byte) 6;
                break;
            case -1487464690:
                b = !strArtificialStackFrames.equals("image/heif") ? (byte) -1 : (byte) 7;
                break;
            case -1487394660:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.IMAGE_JPEG) ? (byte) -1 : (byte) 8;
                break;
            case -1487018032:
                b = !strArtificialStackFrames.equals("image/webp") ? (byte) -1 : (byte) 9;
                break;
            case -1248337486:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_MP4) ? (byte) -1 : (byte) 10;
                break;
            case -1079884372:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_AVI) ? (byte) -1 : (byte) 11;
                break;
            case -1004728940:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_VTT) ? (byte) -1 : (byte) 12;
                break;
            case -879272239:
                b = !strArtificialStackFrames.equals("image/bmp") ? (byte) -1 : (byte) 13;
                break;
            case -879258763:
                b = !strArtificialStackFrames.equals("image/png") ? (byte) -1 : (byte) 14;
                break;
            case -387023398:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MATROSKA) ? (byte) -1 : (byte) 15;
                break;
            case -43467528:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_WEBM) ? (byte) -1 : (byte) 16;
                break;
            case 13915911:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_FLV) ? (byte) -1 : (byte) 17;
                break;
            case 187078296:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3) ? (byte) -1 : (byte) 18;
                break;
            case 187078297:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4) ? (byte) -1 : (byte) 19;
                break;
            case 187078669:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AMR) ? (byte) -1 : (byte) 20;
                break;
            case 187090232:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MP4) ? (byte) -1 : (byte) 21;
                break;
            case 187091926:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OGG) ? (byte) -1 : Ascii.SYN;
                break;
            case 187099443:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_WAV) ? (byte) -1 : Ascii.ETB;
                break;
            case 1331848029:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MP4) ? (byte) -1 : Ascii.CAN;
                break;
            case 1503095341:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AMR_NB) ? (byte) -1 : Ascii.EM;
                break;
            case 1504578661:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3) ? (byte) -1 : Ascii.SUB;
                break;
            case 1504619009:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_FLAC) ? (byte) -1 : Ascii.ESC;
                break;
            case 1504824762:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MIDI) ? (byte) -1 : Ascii.FS;
                break;
            case 1504831518:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEG) ? (byte) -1 : Ascii.GS;
                break;
            case 1505118770:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_WEBM) ? (byte) -1 : Ascii.RS;
                break;
            case 2039520277:
                b = !strArtificialStackFrames.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MATROSKA) ? (byte) -1 : Ascii.US;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
        }
        return -1;
    }

    public static int ColorUtils(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(ListViewHelper.IMAGE_TYPE) || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }
}
