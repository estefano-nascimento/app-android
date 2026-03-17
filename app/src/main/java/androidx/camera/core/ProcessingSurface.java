package androidx.camera.core;

import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.SingleImageProxyBundle;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class ProcessingSurface extends DeferrableSurface {
    final Object ColorUtils = new Object();
    final CaptureStage ColorUtilsCompanion;
    private final Size CoroutineDebuggingKt;
    final CaptureProcessor FlutterError;
    private final DeferrableSurface ICustomTabsCallback;
    final MetadataImageReader IsEnabledMessage;
    final Surface IsEnabledMessageCompanion;
    String ToggleMessage;
    boolean WakelockPlusApi;
    private final CameraCaptureCallback WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Handler _BOUNDARY;
    private final ImageReaderProxy.OnImageAvailableListener _CREATION;

    ProcessingSurface(int i, int i2, int i3, Handler handler, CaptureStage captureStage, CaptureProcessor captureProcessor, DeferrableSurface deferrableSurface, String str) {
        ImageReaderProxy.OnImageAvailableListener onImageAvailableListener = new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.ProcessingSurface$$ExternalSyntheticLambda0
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
                ImageProxy imageProxyColorUtilsCompanion;
                Integer numIsEnabledMessage;
                ProcessingSurface processingSurface = this.ColorUtils;
                synchronized (processingSurface.ColorUtils) {
                    if (!processingSurface.WakelockPlusApi) {
                        try {
                            imageProxyColorUtilsCompanion = imageReaderProxy.ColorUtilsCompanion();
                        } catch (IllegalStateException unused) {
                            Logger.IsEnabledMessage("ProcessingSurfaceTextur");
                            imageProxyColorUtilsCompanion = null;
                        }
                        if (imageProxyColorUtilsCompanion != null) {
                            ImageInfo imageInfoIsEnabledMessage = imageProxyColorUtilsCompanion.IsEnabledMessage();
                            if (imageInfoIsEnabledMessage == null || (numIsEnabledMessage = imageInfoIsEnabledMessage.ColorUtils().IsEnabledMessage(processingSurface.ToggleMessage)) == null) {
                                imageProxyColorUtilsCompanion.close();
                            } else if (processingSurface.ColorUtilsCompanion.FlutterError() != numIsEnabledMessage.intValue()) {
                                Logger.IsEnabledMessageCompanion();
                                imageProxyColorUtilsCompanion.close();
                            } else {
                                SingleImageProxyBundle singleImageProxyBundle = new SingleImageProxyBundle(imageProxyColorUtilsCompanion, processingSurface.ToggleMessage);
                                processingSurface.FlutterError.IsEnabledMessage(singleImageProxyBundle);
                                singleImageProxyBundle.IsEnabledMessageCompanion.close();
                            }
                        }
                    }
                }
            }
        };
        this._CREATION = onImageAvailableListener;
        this.WakelockPlusApi = false;
        Size size = new Size(i, i2);
        this.CoroutineDebuggingKt = size;
        this._BOUNDARY = handler;
        ScheduledExecutorService scheduledExecutorServiceIsEnabledMessageCompanion = CameraXExecutors.IsEnabledMessageCompanion(handler);
        MetadataImageReader metadataImageReader = new MetadataImageReader(i, i2, i3, 2);
        this.IsEnabledMessage = metadataImageReader;
        metadataImageReader.IsEnabledMessage(onImageAvailableListener, scheduledExecutorServiceIsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion = metadataImageReader.Messages_gKt();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = metadataImageReader.IsEnabledMessage;
        this.FlutterError = captureProcessor;
        captureProcessor.ColorUtils(size);
        this.ColorUtilsCompanion = captureStage;
        this.ICustomTabsCallback = deferrableSurface;
        this.ToggleMessage = str;
        Futures.ColorUtils(deferrableSurface.IsEnabledMessage(), new FutureCallback<Surface>() { // from class: androidx.camera.core.ProcessingSurface.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Surface surface) {
                Surface surface2 = surface;
                synchronized (ProcessingSurface.this.ColorUtils) {
                    ProcessingSurface.this.FlutterError.ColorUtils(surface2, 1);
                }
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                Logger.IsEnabledMessage("ProcessingSurfaceTextur");
            }
        }, CameraXExecutors.FlutterError());
        Futures.ColorUtils(this.WakelockPlusApiCompanioncodec2).addListener(new Runnable() { // from class: androidx.camera.core.ProcessingSurface$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ProcessingSurface.FlutterError(this.IsEnabledMessage);
            }
        }, CameraXExecutors.FlutterError());
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public final ListenableFuture<Surface> IsEnabledMessageCompanion() {
        ListenableFuture<Surface> listenableFutureColorUtilsCompanion;
        synchronized (this.ColorUtils) {
            listenableFutureColorUtilsCompanion = Futures.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        }
        return listenableFutureColorUtilsCompanion;
    }

    final CameraCaptureCallback ColorUtilsCompanion() {
        CameraCaptureCallback cameraCaptureCallback;
        synchronized (this.ColorUtils) {
            if (this.WakelockPlusApi) {
                throw new IllegalStateException("ProcessingSurface already released!");
            }
            cameraCaptureCallback = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        return cameraCaptureCallback;
    }

    public static /* synthetic */ void FlutterError(ProcessingSurface processingSurface) {
        synchronized (processingSurface.ColorUtils) {
            if (processingSurface.WakelockPlusApi) {
                return;
            }
            processingSurface.IsEnabledMessage.IsEnabledMessageCompanion();
            processingSurface.IsEnabledMessageCompanion.release();
            processingSurface.ICustomTabsCallback.ColorUtils();
            processingSurface.WakelockPlusApi = true;
        }
    }
}
