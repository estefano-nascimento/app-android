package androidx.view;

import android.app.NotificationChannel;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.MediaMuxer;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.inspector.InspectionCompanion;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ComponentDialog$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void ToggleMessageCompanion() {
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher aD_(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback aA_(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* synthetic */ InspectionCompanion.UninitializedPropertyMapException az_() {
        return new InspectionCompanion.UninitializedPropertyMapException();
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimationController ax_(Object obj) {
        return (WindowInsetsAnimationController) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimationControlListener aw_(Object obj) {
        return (WindowInsetsAnimationControlListener) obj;
    }

    public static /* synthetic */ MediaMuxer IsEnabledMessageCompanion(FileDescriptor fileDescriptor, int i) {
        return new MediaMuxer(fileDescriptor, i);
    }

    public static /* bridge */ /* synthetic */ OutputConfiguration as_(Object obj) {
        return (OutputConfiguration) obj;
    }

    public static /* synthetic */ NotificationChannel ap_(String str, CharSequence charSequence, int i) {
        return new NotificationChannel(str, charSequence, i);
    }
}
