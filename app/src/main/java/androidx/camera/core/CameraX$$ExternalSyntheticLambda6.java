package androidx.camera.core;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import androidx.camera.core.CameraX;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraFactory;
import androidx.camera.core.impl.CameraThreadConfig;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.internal.compat.quirk.DeviceQuirks;
import androidx.camera.core.internal.compat.quirk.IncompleteCameraListQuirk;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.HandlerCompat;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class CameraX$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtils;
    public final /* synthetic */ Executor ColorUtilsCompanion;
    public final /* synthetic */ long FlutterError;
    public final /* synthetic */ CameraX IsEnabledMessage;
    public final /* synthetic */ Context IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        final CameraX cameraX = this.IsEnabledMessage;
        Context context = this.IsEnabledMessageCompanion;
        final Executor executor = this.ColorUtilsCompanion;
        final CallbackToFutureAdapter.Completer completer = this.ColorUtils;
        final long j = this.FlutterError;
        try {
            Application applicationIsEnabledMessage = CameraX.IsEnabledMessage(context);
            cameraX.FlutterError = applicationIsEnabledMessage;
            if (applicationIsEnabledMessage == null) {
                cameraX.FlutterError = context.getApplicationContext();
            }
            CameraFactory.Provider provider = (CameraFactory.Provider) cameraX.WakelockPlusApiCompanion.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.ColorUtilsCompanion, (Object) null);
            if (provider == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
            }
            CameraThreadConfig cameraThreadConfigIsEnabledMessage = CameraThreadConfig.IsEnabledMessage(cameraX.ColorUtils, cameraX.ArtificialStackFrames);
            CameraSelector cameraSelector = (CameraSelector) cameraX.WakelockPlusApiCompanion.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.FlutterError, (Object) null);
            cameraX.IsEnabledMessageCompanion = provider.IsEnabledMessageCompanion(cameraX.FlutterError, cameraThreadConfigIsEnabledMessage, cameraSelector);
            CameraDeviceSurfaceManager.Provider provider2 = (CameraDeviceSurfaceManager.Provider) cameraX.WakelockPlusApiCompanion.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.IsEnabledMessageCompanion, (Object) null);
            if (provider2 == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            cameraX.WakelockPlusApiCompanioncodec2 = provider2.IsEnabledMessageCompanion(cameraX.FlutterError, cameraX.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), cameraX.IsEnabledMessageCompanion.IsEnabledMessage());
            UseCaseConfigFactory.Provider provider3 = (UseCaseConfigFactory.Provider) cameraX.WakelockPlusApiCompanion.ToggleMessage.IsEnabledMessageCompanion(CameraXConfig.Messages_gKt, (Object) null);
            if (provider3 == null) {
                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
            }
            cameraX.ToggleMessage = provider3.ColorUtilsCompanion(cameraX.FlutterError);
            if (executor instanceof CameraExecutor) {
                ((CameraExecutor) executor).IsEnabledMessage(cameraX.IsEnabledMessageCompanion);
            }
            cameraX.Messages_gKt.ColorUtils(cameraX.IsEnabledMessageCompanion);
            if (DeviceQuirks.ColorUtils(IncompleteCameraListQuirk.class) != null) {
                CameraValidator.FlutterError(cameraX.FlutterError, cameraX.Messages_gKt, cameraSelector);
            }
            cameraX.ColorUtils();
            completer.FlutterError((Object) null);
        } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e) {
            if (SystemClock.elapsedRealtime() - j < 2500) {
                SystemClock.elapsedRealtime();
                Logger.ColorUtilsCompanion("CameraX");
                HandlerCompat.IsEnabledMessage(cameraX.ArtificialStackFrames, new Runnable() { // from class: androidx.camera.core.CameraX$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraX cameraX2 = cameraX;
                        Executor executor2 = executor;
                        long j2 = j;
                        executor2.execute(new CameraX$$ExternalSyntheticLambda6(cameraX2, cameraX2.FlutterError, executor2, completer, j2));
                    }
                }, "retry_token", 500L);
                return;
            }
            synchronized (cameraX.ToggleMessageCompanion) {
                cameraX.WakelockPlusApi = CameraX.InternalInitState.INITIALIZED;
            }
            if (e instanceof CameraValidator.CameraIdListIncorrectException) {
                Logger.FlutterError();
                completer.FlutterError((Object) null);
            } else if (e instanceof InitializationException) {
                completer.FlutterError(e);
            } else {
                completer.FlutterError((Throwable) new InitializationException(e));
            }
        }
    }

    public /* synthetic */ CameraX$$ExternalSyntheticLambda6(CameraX cameraX, Context context, Executor executor, CallbackToFutureAdapter.Completer completer, long j) {
        this.IsEnabledMessage = cameraX;
        this.IsEnabledMessageCompanion = context;
        this.ColorUtilsCompanion = executor;
        this.ColorUtils = completer;
        this.FlutterError = j;
    }
}
