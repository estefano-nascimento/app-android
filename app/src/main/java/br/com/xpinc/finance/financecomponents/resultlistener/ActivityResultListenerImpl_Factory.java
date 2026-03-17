package br.com.xpinc.finance.financecomponents.resultlistener;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultListenerImpl_Factory implements Factory<ActivityResultListenerImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final ActivityResultListenerImpl_Factory FlutterError = new ActivityResultListenerImpl_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 90 / 0;
        }
    }

    private static ActivityResultListenerImpl IsEnabledMessage() {
        int i = 2 % 2;
        ActivityResultListenerImpl activityResultListenerImpl = new ActivityResultListenerImpl();
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return activityResultListenerImpl;
    }

    public static ActivityResultListenerImpl_Factory IsEnabledMessageCompanion() {
        ActivityResultListenerImpl_Factory activityResultListenerImpl_Factory;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            activityResultListenerImpl_Factory = FlutterError;
            int i4 = 69 / 0;
        } else {
            activityResultListenerImpl_Factory = FlutterError;
        }
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return activityResultListenerImpl_Factory;
        }
        throw null;
    }
}
