package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public class ActivityOptionsCompat {
    public Bundle IsEnabledMessageCompanion() {
        return null;
    }

    public static ActivityOptionsCompat IsEnabledMessage(Context context, int i, int i2) {
        return new ActivityOptionsCompatImpl(ActivityOptions.makeCustomAnimation(context, i, i2));
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ActivityOptionsCompatImpl extends ActivityOptionsCompat {
        private final ActivityOptions ColorUtilsCompanion;

        ActivityOptionsCompatImpl(ActivityOptions activityOptions) {
            this.ColorUtilsCompanion = activityOptions;
        }

        @Override // androidx.core.app.ActivityOptionsCompat
        public Bundle IsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion.toBundle();
        }
    }

    protected ActivityOptionsCompat() {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api23Impl {
        private Api23Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api21Impl {
        private Api21Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api24Impl {
        private Api24Impl() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api34Impl {
        private Api34Impl() {
        }
    }
}
