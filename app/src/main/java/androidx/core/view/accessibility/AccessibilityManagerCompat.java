package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes6.dex */
public final class AccessibilityManagerCompat {

    @Deprecated
    public interface AccessibilityStateChangeListener {
        @Deprecated
        void ColorUtilsCompanion(boolean z);
    }

    @Deprecated
    public static abstract class AccessibilityStateChangeListenerCompat implements AccessibilityStateChangeListener {
    }

    public interface TouchExplorationStateChangeListener {
        void IsEnabledMessageCompanion(boolean z);
    }

    static class AccessibilityStateChangeListenerWrapper implements AccessibilityManager.AccessibilityStateChangeListener {
        AccessibilityStateChangeListener IsEnabledMessageCompanion;

        public int hashCode() {
            return this.IsEnabledMessageCompanion.hashCode();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AccessibilityStateChangeListenerWrapper) {
                return this.IsEnabledMessageCompanion.equals(((AccessibilityStateChangeListenerWrapper) obj).IsEnabledMessageCompanion);
            }
            return false;
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(z);
        }
    }

    static final class TouchExplorationStateChangeListenerWrapper implements AccessibilityManager.TouchExplorationStateChangeListener {
        final TouchExplorationStateChangeListener IsEnabledMessage;

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TouchExplorationStateChangeListenerWrapper) {
                return this.IsEnabledMessage.equals(((TouchExplorationStateChangeListenerWrapper) obj).IsEnabledMessage);
            }
            return false;
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public final void onTouchExplorationStateChanged(boolean z) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(z);
        }
    }

    private AccessibilityManagerCompat() {
    }

    static class Api34Impl {
        private Api34Impl() {
        }
    }
}
