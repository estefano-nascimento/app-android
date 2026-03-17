package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class MediaCodecInfo {
    private final boolean ArtificialStackFrames;
    public final MediaCodecInfo.CodecCapabilities ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final String FlutterError;
    public final boolean IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final boolean Messages_gKt;
    public final boolean ToggleMessage;
    public final boolean ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public final boolean WakelockPlusApiCompanion;

    private MediaCodecInfo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.WakelockPlusApi = (String) Assertions.FlutterError(str);
        this.FlutterError = str2;
        this.IsEnabledMessageCompanion = str3;
        this.ColorUtils = codecCapabilities;
        this.ColorUtilsCompanion = z;
        this.ToggleMessage = z2;
        this.Messages_gKt = z3;
        this.IsEnabledMessage = z4;
        this.ToggleMessageCompanion = z5;
        this.WakelockPlusApiCompanion = z6;
        this.ArtificialStackFrames = MimeTypes.WakelockPlusApiCompanion(str2);
    }

    public final MediaCodecInfo.CodecProfileLevel[] ColorUtils() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.ColorUtils;
        return (codecCapabilities == null || codecCapabilities.profileLevels == null) ? new MediaCodecInfo.CodecProfileLevel[0] : this.ColorUtils.profileLevels;
    }

    public final boolean IsEnabledMessage(Format format) throws MediaCodecUtil.DecoderQueryException {
        if (!IsEnabledMessageCompanion(format) || !IsEnabledMessage(format, true)) {
            return false;
        }
        if (this.ArtificialStackFrames) {
            if (format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal <= 0 || format.INotificationSideChannel <= 0) {
                return true;
            }
            if (Util.ToggleMessage >= 21) {
                return FlutterError(format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, format.INotificationSideChannel, format.ITrustedWebActivityServiceDefault);
            }
            boolean z = format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal * format.INotificationSideChannel <= MediaCodecUtil.ColorUtils();
            if (!z) {
                StringBuilder sb = new StringBuilder("legacyFrameSize, ");
                sb.append(format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
                sb.append("x");
                sb.append(format.INotificationSideChannel);
                IsEnabledMessage(sb.toString());
            }
            return z;
        }
        if (Util.ToggleMessage >= 21) {
            if (format.AudioAttributesImplBaseParcelizer != -1 && !ColorUtils(format.AudioAttributesImplBaseParcelizer)) {
                return false;
            }
            if (format.IPostMessageService != -1 && !ColorUtilsCompanion(format.IPostMessageService)) {
                return false;
            }
        }
        return true;
    }

    final boolean IsEnabledMessageCompanion(Format format) {
        return this.FlutterError.equals(format.MediaBrowserCompatApi21Impl) || this.FlutterError.equals(MediaCodecUtil.IsEnabledMessageCompanion(format));
    }

    final boolean IsEnabledMessage(Format format, boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair<Integer, Integer> pairColorUtils = MediaCodecUtil.ColorUtils(format);
        if (pairColorUtils == null) {
            return true;
        }
        int iIntValue = ((Integer) pairColorUtils.first).intValue();
        int iIntValue2 = ((Integer) pairColorUtils.second).intValue();
        int i = 8;
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION.equals(format.MediaBrowserCompatApi21Impl)) {
            if ("video/avc".equals(this.FlutterError)) {
                iIntValue = 8;
            } else if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265.equals(this.FlutterError)) {
                iIntValue = 2;
            }
            iIntValue2 = 0;
        }
        if (!this.ArtificialStackFrames && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrColorUtils = ColorUtils();
        if (Util.ToggleMessage <= 23 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP9.equals(this.FlutterError) && codecProfileLevelArrColorUtils.length == 0) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.ColorUtils;
            int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
            if (iIntValue3 >= 180000000) {
                i = 1024;
            } else if (iIntValue3 >= 120000000) {
                i = 512;
            } else if (iIntValue3 >= 60000000) {
                i = 256;
            } else if (iIntValue3 >= 30000000) {
                i = 128;
            } else if (iIntValue3 >= 18000000) {
                i = 64;
            } else if (iIntValue3 >= 12000000) {
                i = 32;
            } else if (iIntValue3 >= 7200000) {
                i = 16;
            } else if (iIntValue3 < 3600000) {
                i = iIntValue3 >= 1800000 ? 4 : iIntValue3 >= 800000 ? 2 : 1;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i;
            codecProfileLevelArrColorUtils = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArrColorUtils) {
            if (codecProfileLevel2.profile == iIntValue && ((codecProfileLevel2.level >= iIntValue2 || !z) && (!com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265.equals(this.FlutterError) || 2 != iIntValue || (!"sailfish".equals(Util.IsEnabledMessage) && !"marlin".equals(Util.IsEnabledMessage))))) {
                return true;
            }
        }
        StringBuilder sb = new StringBuilder("codec.profileLevel, ");
        sb.append(format.IPostMessageServiceStub);
        sb.append(", ");
        sb.append(this.IsEnabledMessageCompanion);
        IsEnabledMessage(sb.toString());
        return false;
    }

    public final boolean FlutterError(Format format) {
        if (this.ArtificialStackFrames) {
            return this.IsEnabledMessage;
        }
        Pair<Integer, Integer> pairColorUtils = MediaCodecUtil.ColorUtils(format);
        return pairColorUtils != null && ((Integer) pairColorUtils.first).intValue() == 42;
    }

    public final DecoderReuseEvaluation IsEnabledMessage(Format format, Format format2) {
        int i = !Util.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl, format2.MediaBrowserCompatApi21Impl) ? 8 : 0;
        if (this.ArtificialStackFrames) {
            if (format.AudioAttributesImplApi21Parcelizer != format2.AudioAttributesImplApi21Parcelizer) {
                i |= 1024;
            }
            if (!this.IsEnabledMessage && (format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal != format2.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal || format.INotificationSideChannel != format2.INotificationSideChannel)) {
                i |= 512;
            }
            if ((!ColorInfo.ColorUtils(format.ITrustedWebActivityCallbackDefault) || !ColorInfo.ColorUtils(format2.ITrustedWebActivityCallbackDefault)) && !Util.IsEnabledMessageCompanion(format.ITrustedWebActivityCallbackDefault, format2.ITrustedWebActivityCallbackDefault)) {
                i |= 2048;
            }
            String str = this.WakelockPlusApi;
            if (Util.Messages_gKt.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str) && !format.IsEnabledMessage(format2)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.WakelockPlusApi, format, format2, format.IsEnabledMessage(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.IPostMessageService != format2.IPostMessageService) {
                i |= 4096;
            }
            if (format.AudioAttributesImplBaseParcelizer != format2.AudioAttributesImplBaseParcelizer) {
                i |= 8192;
            }
            if (format.read != format2.read) {
                i |= 16384;
            }
            if (i == 0 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC.equals(this.FlutterError)) {
                Pair<Integer, Integer> pairColorUtils = MediaCodecUtil.ColorUtils(format);
                Pair<Integer, Integer> pairColorUtils2 = MediaCodecUtil.ColorUtils(format2);
                if (pairColorUtils != null && pairColorUtils2 != null) {
                    int iIntValue = ((Integer) pairColorUtils.first).intValue();
                    int iIntValue2 = ((Integer) pairColorUtils2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new DecoderReuseEvaluation(this.WakelockPlusApi, format, format2, 3, 0);
                    }
                }
            }
            if (!format.IsEnabledMessage(format2)) {
                i |= 32;
            }
            if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS.equals(this.FlutterError)) {
                i |= 2;
            }
            if (i == 0) {
                return new DecoderReuseEvaluation(this.WakelockPlusApi, format, format2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.WakelockPlusApi, format, format2, 0, i);
    }

    public final boolean FlutterError(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.ColorUtils;
        if (codecCapabilities == null) {
            IsEnabledMessage("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            IsEnabledMessage("sizeAndRate.vCaps");
            return false;
        }
        if (Util.ToggleMessage >= 29) {
            int iIsEnabledMessage = MediaCodecPerformancePointCoverageProvider.IsEnabledMessage(videoCapabilities, i, i2, d);
            if (iIsEnabledMessage == 2) {
                return true;
            }
            if (iIsEnabledMessage == 1) {
                StringBuilder sb = new StringBuilder("sizeAndRate.cover, ");
                sb.append(i);
                sb.append("x");
                sb.append(i2);
                sb.append("@");
                sb.append(d);
                IsEnabledMessage(sb.toString());
                return false;
            }
        }
        if (!ColorUtils(videoCapabilities, i, i2, d)) {
            if (i >= i2 || (("OMX.MTK.VIDEO.DECODER.HEVC".equals(this.WakelockPlusApi) && "mcv5a".equals(Util.IsEnabledMessage)) || !ColorUtils(videoCapabilities, i2, i, d))) {
                StringBuilder sb2 = new StringBuilder("sizeAndRate.support, ");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                sb2.append("@");
                sb2.append(d);
                IsEnabledMessage(sb2.toString());
                return false;
            }
            StringBuilder sb3 = new StringBuilder("sizeAndRate.rotated, ");
            sb3.append(i);
            sb3.append("x");
            sb3.append(i2);
            sb3.append("@");
            sb3.append(d);
            ColorUtilsCompanion(sb3.toString());
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.ColorUtils;
        if (codecCapabilities == null) {
            IsEnabledMessage("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            IsEnabledMessage("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("sampleRate.support, ");
        sb.append(i);
        IsEnabledMessage(sb.toString());
        return false;
    }

    private boolean ColorUtilsCompanion(int i) {
        int i2;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.ColorUtils;
        if (codecCapabilities == null) {
            IsEnabledMessage("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            IsEnabledMessage("channelCount.aCaps");
            return false;
        }
        String str = this.WakelockPlusApi;
        String str2 = this.FlutterError;
        int maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
        if (maxInputChannelCount <= 1 && ((Util.ToggleMessage < 26 || maxInputChannelCount <= 0) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEG.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AMR_NB.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AMR_WB.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_VORBIS.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_FLAC.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_ALAW.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MLAW.equals(str2) && !com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MSGSM.equals(str2))) {
            if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3.equals(str2)) {
                i2 = 6;
            } else {
                i2 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
            }
            StringBuilder sb = new StringBuilder("AssumedMaxChannelAdjustment: ");
            sb.append(str);
            sb.append(", [");
            sb.append(maxInputChannelCount);
            sb.append(" to ");
            sb.append(i2);
            sb.append("]");
            Log.ColorUtils(com.appsamurai.storyly.exoplayer2.core.mediacodec.MediaCodecInfo.TAG, sb.toString());
            maxInputChannelCount = i2;
        }
        if (maxInputChannelCount >= i) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("channelCount.support, ");
        sb2.append(i);
        IsEnabledMessage(sb2.toString());
        return false;
    }

    private void IsEnabledMessage(String str) {
        StringBuilder sb = new StringBuilder("NoSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(this.WakelockPlusApi);
        sb.append(", ");
        sb.append(this.FlutterError);
        sb.append("] [");
        sb.append(Util.ColorUtils);
        sb.append("]");
        Log.IsEnabledMessage(com.appsamurai.storyly.exoplayer2.core.mediacodec.MediaCodecInfo.TAG, sb.toString());
    }

    private void ColorUtilsCompanion(String str) {
        StringBuilder sb = new StringBuilder("AssumedSupport [");
        sb.append(str);
        sb.append("] [");
        sb.append(this.WakelockPlusApi);
        sb.append(", ");
        sb.append(this.FlutterError);
        sb.append("] [");
        sb.append(Util.ColorUtils);
        sb.append("]");
        Log.IsEnabledMessage(com.appsamurai.storyly.exoplayer2.core.mediacodec.MediaCodecInfo.TAG, sb.toString());
    }

    private static boolean ColorUtils(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointColorUtils = ColorUtils(videoCapabilities, i, i2);
        int i3 = pointColorUtils.x;
        int i4 = pointColorUtils.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        return videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    public static Point ColorUtils(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.FlutterError(i, widthAlignment) * widthAlignment, Util.FlutterError(i2, heightAlignment) * heightAlignment);
    }

    public static MediaCodecInfo ColorUtils(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z, z2, z3, codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback") && (Util.ToggleMessage > 22 || !(("ODROID-XU3".equals(Util.Messages_gKt) || "Nexus 10".equals(Util.Messages_gKt)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str)))), codecCapabilities != null && Util.ToggleMessage >= 21 && codecCapabilities.isFeatureSupported("tunneled-playback"), z4 || (codecCapabilities != null && Util.ToggleMessage >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final String toString() {
        return this.WakelockPlusApi;
    }
}
