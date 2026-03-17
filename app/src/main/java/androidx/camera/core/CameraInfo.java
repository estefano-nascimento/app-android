package androidx.camera.core;

import androidx.view.LiveData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInfo {

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImplementationType {
    }

    int FlutterError(int i);

    LiveData<Integer> IsEnabledMessage();

    String IsEnabledMessageCompanion();

    LiveData<ZoomState> WakelockPlusApiCompanion();
}
