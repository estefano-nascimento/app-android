package io.flutter.plugins.camera.media;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.media.MediaRecorder;
import com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0;
import io.flutter.plugins.camera.SdkCapabilityChecker;
import io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class MediaRecorderBuilder {
    private final CamcorderProfile camcorderProfile;
    private boolean enableAudio;
    private final EncoderProfiles encoderProfiles;
    private int mediaOrientation;
    private final RecordingParameters parameters;
    private final MediaRecorderFactory recorderFactory;

    static class MediaRecorderFactory {
        MediaRecorderFactory() {
        }

        MediaRecorder makeMediaRecorder() {
            return new MediaRecorder();
        }
    }

    public static class RecordingParameters {
        public final Integer audioBitrate;
        public final Integer fps;
        public final String outputFilePath;
        public final Integer videoBitrate;

        public RecordingParameters(String str) {
            this(str, null, null, null);
        }

        public RecordingParameters(String str, Integer num, Integer num2, Integer num3) {
            this.outputFilePath = str;
            this.fps = num;
            this.videoBitrate = num2;
            this.audioBitrate = num3;
        }
    }

    public MediaRecorderBuilder(CamcorderProfile camcorderProfile, RecordingParameters recordingParameters) {
        this(camcorderProfile, new MediaRecorderFactory(), recordingParameters);
    }

    public MediaRecorderBuilder(EncoderProfiles encoderProfiles, RecordingParameters recordingParameters) {
        this(encoderProfiles, new MediaRecorderFactory(), recordingParameters);
    }

    MediaRecorderBuilder(CamcorderProfile camcorderProfile, MediaRecorderFactory mediaRecorderFactory, RecordingParameters recordingParameters) {
        this.camcorderProfile = camcorderProfile;
        this.encoderProfiles = null;
        this.recorderFactory = mediaRecorderFactory;
        this.parameters = recordingParameters;
    }

    MediaRecorderBuilder(EncoderProfiles encoderProfiles, MediaRecorderFactory mediaRecorderFactory, RecordingParameters recordingParameters) {
        this.encoderProfiles = encoderProfiles;
        this.camcorderProfile = null;
        this.recorderFactory = mediaRecorderFactory;
        this.parameters = recordingParameters;
    }

    public MediaRecorder build() throws IndexOutOfBoundsException, IOException, NullPointerException {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        EncoderProfiles encoderProfiles;
        int bitrate;
        int frameRate;
        int bitrate2;
        MediaRecorder mediaRecorderMakeMediaRecorder = this.recorderFactory.makeMediaRecorder();
        if (this.enableAudio) {
            mediaRecorderMakeMediaRecorder.setAudioSource(1);
        }
        mediaRecorderMakeMediaRecorder.setVideoSource(2);
        if (!SdkCapabilityChecker.supportsEncoderProfiles() || (encoderProfiles = this.encoderProfiles) == null) {
            CamcorderProfile camcorderProfile = this.camcorderProfile;
            if (camcorderProfile != null) {
                mediaRecorderMakeMediaRecorder.setOutputFormat(camcorderProfile.fileFormat);
                if (this.enableAudio) {
                    mediaRecorderMakeMediaRecorder.setAudioEncoder(this.camcorderProfile.audioCodec);
                    if (this.parameters.audioBitrate != null && this.parameters.audioBitrate.intValue() > 0) {
                        iIntValue3 = this.parameters.audioBitrate.intValue();
                    } else {
                        iIntValue3 = this.camcorderProfile.audioBitRate;
                    }
                    mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate(iIntValue3);
                    mediaRecorderMakeMediaRecorder.setAudioSamplingRate(this.camcorderProfile.audioSampleRate);
                }
                mediaRecorderMakeMediaRecorder.setVideoEncoder(this.camcorderProfile.videoCodec);
                if (this.parameters.videoBitrate != null && this.parameters.videoBitrate.intValue() > 0) {
                    iIntValue = this.parameters.videoBitrate.intValue();
                } else {
                    iIntValue = this.camcorderProfile.videoBitRate;
                }
                mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate(iIntValue);
                if (this.parameters.fps != null && this.parameters.fps.intValue() > 0) {
                    iIntValue2 = this.parameters.fps.intValue();
                } else {
                    iIntValue2 = this.camcorderProfile.videoFrameRate;
                }
                mediaRecorderMakeMediaRecorder.setVideoFrameRate(iIntValue2);
                mediaRecorderMakeMediaRecorder.setVideoSize(this.camcorderProfile.videoFrameWidth, this.camcorderProfile.videoFrameHeight);
            }
        } else {
            mediaRecorderMakeMediaRecorder.setOutputFormat(encoderProfiles.getRecommendedFileFormat());
            EncoderProfiles.VideoProfile videoProfileM1307m = YmjBd$$ExternalSyntheticApiModelOutline0.m1307m(this.encoderProfiles.getVideoProfiles().get(0));
            if (this.enableAudio) {
                EncoderProfiles.AudioProfile audioProfileM = NioPathKt$$ExternalSyntheticApiModelOutline0.m(this.encoderProfiles.getAudioProfiles().get(0));
                mediaRecorderMakeMediaRecorder.setAudioEncoder(audioProfileM.getCodec());
                if (this.parameters.audioBitrate != null && this.parameters.audioBitrate.intValue() > 0) {
                    bitrate2 = this.parameters.audioBitrate.intValue();
                } else {
                    bitrate2 = audioProfileM.getBitrate();
                }
                mediaRecorderMakeMediaRecorder.setAudioEncodingBitRate(bitrate2);
                mediaRecorderMakeMediaRecorder.setAudioSamplingRate(audioProfileM.getSampleRate());
            }
            mediaRecorderMakeMediaRecorder.setVideoEncoder(videoProfileM1307m.getCodec());
            if (this.parameters.videoBitrate != null && this.parameters.videoBitrate.intValue() > 0) {
                bitrate = this.parameters.videoBitrate.intValue();
            } else {
                bitrate = videoProfileM1307m.getBitrate();
            }
            mediaRecorderMakeMediaRecorder.setVideoEncodingBitRate(bitrate);
            if (this.parameters.fps != null && this.parameters.fps.intValue() > 0) {
                frameRate = this.parameters.fps.intValue();
            } else {
                frameRate = videoProfileM1307m.getFrameRate();
            }
            mediaRecorderMakeMediaRecorder.setVideoFrameRate(frameRate);
            mediaRecorderMakeMediaRecorder.setVideoSize(videoProfileM1307m.getWidth(), videoProfileM1307m.getHeight());
        }
        mediaRecorderMakeMediaRecorder.setOutputFile(this.parameters.outputFilePath);
        mediaRecorderMakeMediaRecorder.setOrientationHint(this.mediaOrientation);
        mediaRecorderMakeMediaRecorder.prepare();
        return mediaRecorderMakeMediaRecorder;
    }

    public MediaRecorderBuilder setMediaOrientation(int i) {
        this.mediaOrientation = i;
        return this;
    }

    public MediaRecorderBuilder setEnableAudio(boolean z) {
        this.enableAudio = z;
        return this;
    }
}
