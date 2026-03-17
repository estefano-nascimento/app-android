package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes4.dex */
public interface RequestCoordinator {
    void ColorUtils(Request request);

    RequestCoordinator ColorUtilsCompanion();

    boolean FlutterError(Request request);

    boolean IsEnabledMessage();

    boolean IsEnabledMessage(Request request);

    boolean IsEnabledMessageCompanion(Request request);

    void Messages_gKt(Request request);

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        final boolean ToggleMessageCompanion;

        RequestState(boolean z) {
            this.ToggleMessageCompanion = z;
        }
    }
}
