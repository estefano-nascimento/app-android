package br.com.xp.push.shoppingCart.presentation.fragment.order.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class PushOrderInteractorImpl_Factory implements Factory<PushOrderInteractorImpl> {
    private static final PushOrderInteractorImpl_Factory ColorUtils = new PushOrderInteractorImpl_Factory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PushOrderInteractorImpl pushOrderInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pushOrderInteractorImplFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PushOrderInteractorImpl FlutterError() {
        int i = 2 % 2;
        PushOrderInteractorImpl pushOrderInteractorImpl = new PushOrderInteractorImpl();
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pushOrderInteractorImpl;
        }
        throw null;
    }

    public static PushOrderInteractorImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushOrderInteractorImpl_Factory pushOrderInteractorImpl_Factory = ColorUtils;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return pushOrderInteractorImpl_Factory;
    }
}
