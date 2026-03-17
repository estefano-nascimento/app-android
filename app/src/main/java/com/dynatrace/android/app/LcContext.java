package com.dynatrace.android.app;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class LcContext {
    private static volatile LcContext theInstance;
    private LcCallbacks lifecycleCB = new LcCallbacks();

    public final LcCallbacks getActivityLcCallbacks() {
        return this.lifecycleCB;
    }

    public final boolean isLifecycleInEffect() {
        return false;
    }

    private LcContext() {
    }

    public static LcContext getInstance() {
        if (theInstance == null) {
            synchronized (LcContext.class) {
                if (theInstance == null) {
                    theInstance = new LcContext();
                }
            }
        }
        return theInstance;
    }
}
