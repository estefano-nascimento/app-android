package androidx.browser.trusted;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public interface TrustedWebActivityDisplayMode {
    Bundle IsEnabledMessageCompanion();

    public static class DefaultMode implements TrustedWebActivityDisplayMode {
        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public final Bundle IsEnabledMessageCompanion() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
            return bundle;
        }
    }

    public static class ImmersiveMode implements TrustedWebActivityDisplayMode {
        private final boolean ColorUtils;
        private final int ColorUtilsCompanion;

        public ImmersiveMode(boolean z, int i) {
            this.ColorUtils = z;
            this.ColorUtilsCompanion = i;
        }

        @Override // androidx.browser.trusted.TrustedWebActivityDisplayMode
        public final Bundle IsEnabledMessageCompanion() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
            bundle.putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", this.ColorUtils);
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", this.ColorUtilsCompanion);
            return bundle;
        }
    }
}
