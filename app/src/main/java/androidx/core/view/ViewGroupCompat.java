package androidx.core.view;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewGroupCompat {
    private ViewGroupCompat() {
    }

    public static boolean ColorUtilsCompanion(ViewGroup viewGroup) {
        return Api21Impl.IsEnabledMessageCompanion(viewGroup);
    }

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean IsEnabledMessageCompanion(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }
    }
}
