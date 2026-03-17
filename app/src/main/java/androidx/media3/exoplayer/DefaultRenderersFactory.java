package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.image.ImageDecoder;
import androidx.media3.exoplayer.image.ImageRenderer;
import androidx.media3.exoplayer.mediacodec.DefaultMediaCodecAdapterFactory;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionRenderer;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Constructor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultRenderersFactory implements RenderersFactory {
    private boolean ColorUtilsCompanion;
    private boolean FlutterError;
    private final Context IsEnabledMessage;
    private final DefaultMediaCodecAdapterFactory IsEnabledMessageCompanion;
    private boolean WakelockPlusApi;
    private int ToggleMessage = 0;
    private long ColorUtils = 5000;
    private MediaCodecSelector WakelockPlusApiCompanion = MediaCodecSelector.IsEnabledMessage;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(Context context) {
        this.IsEnabledMessage = context;
        this.IsEnabledMessageCompanion = new DefaultMediaCodecAdapterFactory(context);
    }

    @Override // androidx.media3.exoplayer.RenderersFactory
    public final Renderer[] ColorUtils(Handler handler, VideoRendererEventListener videoRendererEventListener, AudioRendererEventListener audioRendererEventListener, TextOutput textOutput, MetadataOutput metadataOutput) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList();
        Context context = this.IsEnabledMessage;
        int i6 = this.ToggleMessage;
        MediaCodecSelector mediaCodecSelector = this.WakelockPlusApiCompanion;
        boolean z = this.FlutterError;
        long j = this.ColorUtils;
        arrayList.add(new MediaCodecVideoRenderer(context, this.IsEnabledMessageCompanion, mediaCodecSelector, j, z, handler, videoRendererEventListener));
        if (i6 != 0) {
            int size = arrayList.size();
            if (i6 == 2) {
                size--;
            }
            try {
                try {
                    i4 = size + 1;
                    try {
                        arrayList.add(size, (Renderer) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, videoRendererEventListener, 50));
                        Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                }
                try {
                    try {
                        i5 = i4 + 1;
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating AV1 extension", e);
                    }
                } catch (ClassNotFoundException unused3) {
                }
                try {
                    arrayList.add(i4, (Renderer) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, videoRendererEventListener, 50));
                    Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused4) {
                    i4 = i5;
                    i5 = i4;
                }
                try {
                    arrayList.add(i5, (Renderer) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, videoRendererEventListener, 50));
                    Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating VP9 extension", e3);
            }
        }
        Context context2 = this.IsEnabledMessage;
        boolean z2 = this.WakelockPlusApi;
        boolean z3 = this.ColorUtilsCompanion;
        DefaultAudioSink.Builder builder = new DefaultAudioSink.Builder(context2);
        builder.FlutterError = z2;
        builder.IsEnabledMessage = z3;
        DefaultAudioSink defaultAudioSinkFlutterError = builder.FlutterError();
        Context context3 = this.IsEnabledMessage;
        int i7 = this.ToggleMessage;
        arrayList.add(new MediaCodecAudioRenderer(context3, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion, this.FlutterError, handler, audioRendererEventListener, defaultAudioSinkFlutterError));
        if (i7 != 0) {
            int size2 = arrayList.size();
            if (i7 == 2) {
                size2--;
            }
            try {
                try {
                    Class<?> cls = Class.forName("androidx.media3.decoder.midi.MidiRenderer");
                    Class<?>[] clsArr = new Class[1];
                    i = 0;
                    try {
                        clsArr[0] = Context.class;
                        i2 = size2 + 1;
                        try {
                            arrayList.add(size2, (Renderer) cls.getConstructor(clsArr).newInstance(context3));
                            Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded MidiRenderer.");
                        } catch (ClassNotFoundException unused6) {
                            size2 = i2;
                            i2 = size2;
                        }
                    } catch (ClassNotFoundException unused7) {
                    }
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating MIDI extension", e4);
                }
            } catch (ClassNotFoundException unused8) {
                i = 0;
            }
            try {
                try {
                    Class<?> cls2 = Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer");
                    Class<?>[] clsArr2 = new Class[3];
                    clsArr2[i] = Handler.class;
                    clsArr2[1] = AudioRendererEventListener.class;
                    clsArr2[2] = AudioSink.class;
                    Constructor<?> constructor = cls2.getConstructor(clsArr2);
                    Object[] objArr = new Object[3];
                    objArr[i] = handler;
                    objArr[1] = audioRendererEventListener;
                    objArr[2] = defaultAudioSinkFlutterError;
                    int i8 = i2 + 1;
                    try {
                        arrayList.add(i2, (Renderer) constructor.newInstance(objArr));
                        Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused9) {
                    }
                    i2 = i8;
                } catch (ClassNotFoundException unused10) {
                }
                try {
                    try {
                        Class<?> cls3 = Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer");
                        Class<?>[] clsArr3 = new Class[3];
                        clsArr3[i] = Handler.class;
                        clsArr3[1] = AudioRendererEventListener.class;
                        clsArr3[2] = AudioSink.class;
                        Constructor<?> constructor2 = cls3.getConstructor(clsArr3);
                        Object[] objArr2 = new Object[3];
                        objArr2[i] = handler;
                        objArr2[1] = audioRendererEventListener;
                        objArr2[2] = defaultAudioSinkFlutterError;
                        i3 = i2 + 1;
                        try {
                            arrayList.add(i2, (Renderer) constructor2.newInstance(objArr2));
                            Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused11) {
                            i2 = i3;
                            i3 = i2;
                        }
                    } catch (ClassNotFoundException unused12) {
                    }
                    try {
                        Class<?> cls4 = Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer");
                        Class<?>[] clsArr4 = new Class[3];
                        clsArr4[i] = Handler.class;
                        clsArr4[1] = AudioRendererEventListener.class;
                        clsArr4[2] = AudioSink.class;
                        Constructor<?> constructor3 = cls4.getConstructor(clsArr4);
                        Object[] objArr3 = new Object[3];
                        objArr3[i] = handler;
                        objArr3[1] = audioRendererEventListener;
                        objArr3[2] = defaultAudioSinkFlutterError;
                        arrayList.add(i3, (Renderer) constructor3.newInstance(objArr3));
                        Log.IsEnabledMessageCompanion("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused13) {
                    } catch (Exception e5) {
                        throw new RuntimeException("Error instantiating FFmpeg extension", e5);
                    }
                } catch (Exception e6) {
                    throw new RuntimeException("Error instantiating FLAC extension", e6);
                }
            } catch (Exception e7) {
                throw new RuntimeException("Error instantiating Opus extension", e7);
            }
        } else {
            i = 0;
        }
        arrayList.add(new TextRenderer(textOutput, handler.getLooper()));
        arrayList.add(new MetadataRenderer(metadataOutput, handler.getLooper()));
        arrayList.add(new CameraMotionRenderer());
        arrayList.add(new ImageRenderer(ImageDecoder.Factory.ColorUtils));
        return (Renderer[]) arrayList.toArray(new Renderer[i]);
    }
}
