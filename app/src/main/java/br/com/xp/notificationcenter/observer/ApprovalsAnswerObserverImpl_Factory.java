package br.com.xp.notificationcenter.observer;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class ApprovalsAnswerObserverImpl_Factory implements Factory<ApprovalsAnswerObserverImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final ApprovalsAnswerObserverImpl_Factory IsEnabledMessageCompanion = new ApprovalsAnswerObserverImpl_Factory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ApprovalsAnswerObserverImpl approvalsAnswerObserverImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            approvalsAnswerObserverImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 94 / 0;
        } else {
            approvalsAnswerObserverImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return approvalsAnswerObserverImplIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessage + 61;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static ApprovalsAnswerObserverImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ApprovalsAnswerObserverImpl approvalsAnswerObserverImpl = new ApprovalsAnswerObserverImpl();
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return approvalsAnswerObserverImpl;
    }

    public static ApprovalsAnswerObserverImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
