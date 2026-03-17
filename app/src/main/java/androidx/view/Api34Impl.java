package androidx.view;

import android.window.BackEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\b"}, d2 = {"Landroidx/activity/Api34Impl;", "", "<init>", "()V", "Landroid/window/BackEvent;", "p0", "", "ac_", "(Landroid/window/BackEvent;)F", "", "ad_", "(Landroid/window/BackEvent;)I", "ae_", "af_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Api34Impl {
    public static final Api34Impl INSTANCE = new Api34Impl();

    private Api34Impl() {
    }

    public final float ac_(BackEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.getProgress();
    }

    public final float ae_(BackEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.getTouchX();
    }

    public final float af_(BackEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.getTouchY();
    }

    public final int ad_(BackEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.getSwipeEdge();
    }
}
