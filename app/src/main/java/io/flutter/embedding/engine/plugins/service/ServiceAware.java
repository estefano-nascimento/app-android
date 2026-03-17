package io.flutter.embedding.engine.plugins.service;

/* JADX INFO: loaded from: classes5.dex */
public interface ServiceAware {

    /* JADX INFO: loaded from: classes10.dex */
    public interface OnModeChangeListener {
        void onMoveToBackground();

        void onMoveToForeground();
    }

    void onAttachedToService(ServicePluginBinding servicePluginBinding);

    void onDetachedFromService();
}
