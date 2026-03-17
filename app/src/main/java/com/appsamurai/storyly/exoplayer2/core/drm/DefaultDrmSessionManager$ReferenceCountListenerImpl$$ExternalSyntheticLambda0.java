package com.appsamurai.storyly.exoplayer2.core.drm;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ DefaultDrmSession f$0;

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 6233920;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int i3 = (int) Runtime.getRuntime().totalMemory();
        IsEnabledMessageCompanion = i3;
        return i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.release(null);
    }

    public /* synthetic */ DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0(DefaultDrmSession defaultDrmSession) {
        this.f$0 = defaultDrmSession;
    }
}
