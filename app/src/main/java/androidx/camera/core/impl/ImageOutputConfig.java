package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.AspectRatio;
import androidx.camera.core.impl.Config;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageOutputConfig extends ReadableConfig {
    public static final Config.Option<Integer> g_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.targetAspectRatio", AspectRatio.class);
    public static final Config.Option<Integer> i_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.targetRotation", Integer.TYPE);
    public static final Config.Option<Size> h_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.targetResolution", Size.class);
    public static final Config.Option<Size> b_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.defaultResolution", Size.class);
    public static final Config.Option<Size> c_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.maxResolution", Size.class);
    public static final Config.Option<List<Pair<Integer, Size[]>>> f_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageOutput.supportedResolutions", List.class);

    public interface Builder<B> {
        B ColorUtils(int i);

        B FlutterError(Size size);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationDegreesValue {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RotationValue {
    }

    int ArtificialStackFrames();

    int ColorUtils(int i);

    Size WakelockPlusApiCodec();

    Size WakelockPlusApiCompanionExternalSyntheticLambda0();

    List<Pair<Integer, Size[]>> WakelockPlusApiCompanionExternalSyntheticLambda1();

    Size WakelockPlusApiCompanioncodec2();

    boolean _CREATION();

    /* JADX INFO: renamed from: androidx.camera.core.impl.ImageOutputConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean ColorUtilsCompanion(ImageOutputConfig imageOutputConfig) {
            return imageOutputConfig.ColorUtils(ImageOutputConfig.g_);
        }

        public static int FlutterError(ImageOutputConfig imageOutputConfig) {
            return ((Integer) imageOutputConfig.FlutterError(ImageOutputConfig.g_)).intValue();
        }

        public static int IsEnabledMessageCompanion(ImageOutputConfig imageOutputConfig, int i) {
            return ((Integer) imageOutputConfig.IsEnabledMessageCompanion(ImageOutputConfig.i_, Integer.valueOf(i))).intValue();
        }

        public static Size ColorUtilsCompanion(ImageOutputConfig imageOutputConfig, Size size) {
            return (Size) imageOutputConfig.IsEnabledMessageCompanion(ImageOutputConfig.h_, (Object) null);
        }

        public static Size IsEnabledMessage(ImageOutputConfig imageOutputConfig, Size size) {
            return (Size) imageOutputConfig.IsEnabledMessageCompanion(ImageOutputConfig.b_, (Object) null);
        }

        public static Size IsEnabledMessageCompanion(ImageOutputConfig imageOutputConfig, Size size) {
            return (Size) imageOutputConfig.IsEnabledMessageCompanion(ImageOutputConfig.c_, (Object) null);
        }

        public static List FlutterError(ImageOutputConfig imageOutputConfig, List list) {
            return (List) imageOutputConfig.IsEnabledMessageCompanion(ImageOutputConfig.f_, (Object) null);
        }
    }
}
