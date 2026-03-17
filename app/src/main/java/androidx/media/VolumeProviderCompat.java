package androidx.media;

import android.media.VolumeProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VolumeProviderCompat {
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private int IsEnabledMessage;

    public static abstract class Callback {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ControlType {
    }

    public void ColorUtils(int i) {
    }

    public void ColorUtilsCompanion(int i) {
    }

    /* JADX INFO: renamed from: androidx.media.VolumeProviderCompat$1, reason: invalid class name */
    class AnonymousClass1 extends VolumeProvider {
        final /* synthetic */ VolumeProviderCompat FlutterError;

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i) {
            this.FlutterError.ColorUtils(i);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i) {
            this.FlutterError.ColorUtilsCompanion(i);
        }
    }

    /* JADX INFO: renamed from: androidx.media.VolumeProviderCompat$2, reason: invalid class name */
    class AnonymousClass2 extends VolumeProvider {
        final /* synthetic */ VolumeProviderCompat ColorUtilsCompanion;

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i) {
            this.ColorUtilsCompanion.ColorUtils(i);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(i);
        }
    }

    static class Api21Impl {
        private Api21Impl() {
        }
    }

    public final int ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    public final int IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    public final int IsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
