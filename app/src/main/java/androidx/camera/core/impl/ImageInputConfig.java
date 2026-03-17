package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageInputConfig extends ReadableConfig {
    public static final Config.Option<Integer> a_ = Config.Option.IsEnabledMessageCompanion("camerax.core.imageInput.inputFormat", Integer.TYPE);

    int WakelockPlusApiCompanion();

    /* JADX INFO: renamed from: androidx.camera.core.impl.ImageInputConfig$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static int ColorUtils(ImageInputConfig imageInputConfig) {
            return ((Integer) imageInputConfig.FlutterError(ImageInputConfig.a_)).intValue();
        }
    }
}
