package io.flutter.embedding.engine.plugins.service;

import android.app.Service;
import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public interface ServiceControlSurface {
    void attachToService(Service service, Lifecycle lifecycle, boolean z);

    void detachFromService();

    void onMoveToBackground();

    void onMoveToForeground();
}
