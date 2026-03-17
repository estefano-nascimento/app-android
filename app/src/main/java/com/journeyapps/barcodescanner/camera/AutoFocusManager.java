package com.journeyapps.barcodescanner.camera;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.journeyapps.barcodescanner.camera.AutoFocusManager;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public final class AutoFocusManager {
    private static final Collection<String> IsEnabledMessageCompanion;
    private final Camera ColorUtils;
    private final Handler.Callback ColorUtilsCompanion;
    private int FlutterError = 1;
    private final Camera.AutoFocusCallback IsEnabledMessage;
    private final boolean Messages_gKt;
    private Handler ToggleMessage;
    private boolean WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;

    static /* synthetic */ boolean ColorUtilsCompanion(AutoFocusManager autoFocusManager) {
        autoFocusManager.WakelockPlusApi = false;
        return false;
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        IsEnabledMessageCompanion = arrayList;
        arrayList.add(TtmlNode.TEXT_EMPHASIS_AUTO);
        arrayList.add("macro");
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.camera.AutoFocusManager$2, reason: invalid class name */
    class AnonymousClass2 implements Camera.AutoFocusCallback {
        AnonymousClass2() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            AutoFocusManager.this.ToggleMessage.post(new Runnable() { // from class: com.journeyapps.barcodescanner.camera.AutoFocusManager$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AutoFocusManager.AnonymousClass2 anonymousClass2 = this.IsEnabledMessageCompanion;
                    AutoFocusManager.ColorUtilsCompanion(AutoFocusManager.this);
                    AutoFocusManager.this.FlutterError();
                }
            });
        }
    }

    public AutoFocusManager(Camera camera, CameraSettings cameraSettings) {
        Handler.Callback callback = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.camera.AutoFocusManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != AutoFocusManager.this.FlutterError) {
                    return false;
                }
                AutoFocusManager.this.ColorUtilsCompanion();
                return true;
            }
        };
        this.ColorUtilsCompanion = callback;
        this.IsEnabledMessage = new AnonymousClass2();
        this.ToggleMessage = new Handler(callback);
        this.ColorUtils = camera;
        this.Messages_gKt = cameraSettings.IsEnabledMessageCompanion && IsEnabledMessageCompanion.contains(camera.getParameters().getFocusMode());
        this.WakelockPlusApiCompanion = false;
        ColorUtilsCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FlutterError() {
        synchronized (this) {
            if (!this.WakelockPlusApiCompanion && !this.ToggleMessage.hasMessages(this.FlutterError)) {
                Handler handler = this.ToggleMessage;
                handler.sendMessageDelayed(handler.obtainMessage(this.FlutterError), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            }
        }
    }

    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanion = false;
        ColorUtilsCompanion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtilsCompanion() {
        if (!this.Messages_gKt || this.WakelockPlusApiCompanion || this.WakelockPlusApi) {
            return;
        }
        try {
            this.ColorUtils.autoFocus(this.IsEnabledMessage);
            this.WakelockPlusApi = true;
        } catch (RuntimeException unused) {
            FlutterError();
        }
    }

    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApiCompanion = true;
        this.WakelockPlusApi = false;
        this.ToggleMessage.removeMessages(this.FlutterError);
        if (this.Messages_gKt) {
            try {
                this.ColorUtils.cancelAutoFocus();
            } catch (RuntimeException unused) {
            }
        }
    }
}
