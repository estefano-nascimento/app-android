package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class ProcessingImageReader implements ImageReaderProxy {
    private FutureCallback<List<ImageProxy>> ArtificialStackFrames;
    final CaptureProcessor ColorUtils;
    Executor ColorUtilsCompanion;
    private ImageReaderProxy.OnImageAvailableListener CoroutineDebuggingKt;
    final List<Integer> FlutterError;
    private ImageReaderProxy.OnImageAvailableListener ICustomTabsCallback;
    boolean IsEnabledMessage;
    CallbackToFutureAdapter.Completer<Void> IsEnabledMessageCompanion;
    final Executor Messages_gKt;
    ImageReaderProxy.OnImageAvailableListener ToggleMessage;
    final MetadataImageReader ToggleMessageCompanion;
    final ImageReaderProxy WakelockPlusApi;
    SettableImageProxyBundle WakelockPlusApiCodec;
    final Object WakelockPlusApiCompanion;
    private ListenableFuture<Void> WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    String WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: androidx.camera.core.ProcessingImageReader$2, reason: invalid class name */
    class AnonymousClass2 implements ImageReaderProxy.OnImageAvailableListener {
        AnonymousClass2() {
        }

        @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
        public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
            final ImageReaderProxy.OnImageAvailableListener onImageAvailableListener;
            Executor executor;
            synchronized (ProcessingImageReader.this.WakelockPlusApiCompanion) {
                onImageAvailableListener = ProcessingImageReader.this.ToggleMessage;
                executor = ProcessingImageReader.this.ColorUtilsCompanion;
                SettableImageProxyBundle settableImageProxyBundle = ProcessingImageReader.this.WakelockPlusApiCodec;
                synchronized (settableImageProxyBundle.ColorUtils) {
                    if (!settableImageProxyBundle.FlutterError) {
                        Iterator<ImageProxy> it = settableImageProxyBundle.IsEnabledMessage.iterator();
                        while (it.hasNext()) {
                            it.next().close();
                        }
                        settableImageProxyBundle.IsEnabledMessage.clear();
                        settableImageProxyBundle.ColorUtilsCompanion.clear();
                        settableImageProxyBundle.IsEnabledMessageCompanion.clear();
                        settableImageProxyBundle.FlutterError();
                    }
                }
                ProcessingImageReader.this.ArtificialStackFrames();
            }
            if (onImageAvailableListener != null) {
                if (executor != null) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.ProcessingImageReader$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            onImageAvailableListener.ColorUtilsCompanion(ProcessingImageReader.this);
                        }
                    });
                } else {
                    onImageAvailableListener.ColorUtilsCompanion(ProcessingImageReader.this);
                }
            }
        }
    }

    ProcessingImageReader(int i, int i2, int i3, int i4, Executor executor, CaptureBundle captureBundle, CaptureProcessor captureProcessor, int i5) {
        this(new MetadataImageReader(i, i2, i3, i4), executor, captureBundle, captureProcessor, i5);
    }

    private ProcessingImageReader(MetadataImageReader metadataImageReader, Executor executor, CaptureBundle captureBundle, CaptureProcessor captureProcessor, int i) {
        this.WakelockPlusApiCompanion = new Object();
        this.CoroutineDebuggingKt = new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.ProcessingImageReader.1
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
                ProcessingImageReader processingImageReader = ProcessingImageReader.this;
                synchronized (processingImageReader.WakelockPlusApiCompanion) {
                    if (processingImageReader.IsEnabledMessage) {
                        return;
                    }
                    try {
                        ImageProxy imageProxyColorUtilsCompanion = imageReaderProxy.ColorUtilsCompanion();
                        if (imageProxyColorUtilsCompanion != null) {
                            if (!processingImageReader.FlutterError.contains(imageProxyColorUtilsCompanion.IsEnabledMessage().ColorUtils().IsEnabledMessage(processingImageReader.WakelockPlusApiCompanioncodec2))) {
                                Logger.IsEnabledMessageCompanion();
                                imageProxyColorUtilsCompanion.close();
                            } else {
                                SettableImageProxyBundle settableImageProxyBundle = processingImageReader.WakelockPlusApiCodec;
                                synchronized (settableImageProxyBundle.ColorUtils) {
                                    if (!settableImageProxyBundle.FlutterError) {
                                        Integer numIsEnabledMessage = imageProxyColorUtilsCompanion.IsEnabledMessage().ColorUtils().IsEnabledMessage(settableImageProxyBundle.WakelockPlusApiCompanion);
                                        if (numIsEnabledMessage == null) {
                                            throw new IllegalArgumentException("CaptureId is null.");
                                        }
                                        CallbackToFutureAdapter.Completer<ImageProxy> completer = settableImageProxyBundle.IsEnabledMessageCompanion.get(numIsEnabledMessage.intValue());
                                        if (completer != null) {
                                            settableImageProxyBundle.IsEnabledMessage.add(imageProxyColorUtilsCompanion);
                                            completer.FlutterError(imageProxyColorUtilsCompanion);
                                        } else {
                                            StringBuilder sb = new StringBuilder("ImageProxyBundle does not contain this id: ");
                                            sb.append(numIsEnabledMessage);
                                            throw new IllegalArgumentException(sb.toString());
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IllegalStateException unused) {
                        Logger.IsEnabledMessage("ProcessingImageReader");
                    }
                }
            }
        };
        this.ICustomTabsCallback = new AnonymousClass2();
        this.ArtificialStackFrames = new FutureCallback<List<ImageProxy>>() { // from class: androidx.camera.core.ProcessingImageReader.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(List<ImageProxy> list) {
                synchronized (ProcessingImageReader.this.WakelockPlusApiCompanion) {
                    if (ProcessingImageReader.this.IsEnabledMessage) {
                        return;
                    }
                    ProcessingImageReader.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                    ProcessingImageReader.this.ColorUtils.IsEnabledMessage(ProcessingImageReader.this.WakelockPlusApiCodec);
                    synchronized (ProcessingImageReader.this.WakelockPlusApiCompanion) {
                        ProcessingImageReader.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                        if (ProcessingImageReader.this.IsEnabledMessage) {
                            ProcessingImageReader.this.ToggleMessageCompanion.IsEnabledMessageCompanion();
                            ProcessingImageReader.this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
                            ProcessingImageReader.this.WakelockPlusApi.IsEnabledMessageCompanion();
                            if (ProcessingImageReader.this.IsEnabledMessageCompanion != null) {
                                ProcessingImageReader.this.IsEnabledMessageCompanion.FlutterError((Void) null);
                            }
                        }
                    }
                }
            }
        };
        this.IsEnabledMessage = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.WakelockPlusApiCompanioncodec2 = new String();
        this.WakelockPlusApiCodec = new SettableImageProxyBundle(Collections.emptyList(), this.WakelockPlusApiCompanioncodec2);
        this.FlutterError = new ArrayList();
        if (metadataImageReader.WakelockPlusApiCompanion() < captureBundle.ColorUtils().size()) {
            throw new IllegalArgumentException("MetadataImageReader is smaller than CaptureBundle.");
        }
        this.ToggleMessageCompanion = metadataImageReader;
        int iWakelockPlusApi = metadataImageReader.WakelockPlusApi();
        int iColorUtils = metadataImageReader.ColorUtils();
        if (i == 256) {
            iWakelockPlusApi = metadataImageReader.WakelockPlusApi() * metadataImageReader.ColorUtils();
            iColorUtils = 1;
        }
        AndroidImageReaderProxy androidImageReaderProxy = new AndroidImageReaderProxy(ImageReader.newInstance(iWakelockPlusApi, iColorUtils, i, metadataImageReader.WakelockPlusApiCompanion()));
        this.WakelockPlusApi = androidImageReaderProxy;
        this.Messages_gKt = executor;
        this.ColorUtils = captureProcessor;
        captureProcessor.ColorUtils(androidImageReaderProxy.Messages_gKt(), i);
        captureProcessor.ColorUtils(new Size(metadataImageReader.WakelockPlusApi(), metadataImageReader.ColorUtils()));
        ColorUtils(captureBundle);
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy IsEnabledMessage() {
        ImageProxy imageProxyIsEnabledMessage;
        synchronized (this.WakelockPlusApiCompanion) {
            imageProxyIsEnabledMessage = this.WakelockPlusApi.IsEnabledMessage();
        }
        return imageProxyIsEnabledMessage;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final ImageProxy ColorUtilsCompanion() {
        ImageProxy imageProxyColorUtilsCompanion;
        synchronized (this.WakelockPlusApiCompanion) {
            imageProxyColorUtilsCompanion = this.WakelockPlusApi.ColorUtilsCompanion();
        }
        return imageProxyColorUtilsCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessageCompanion() {
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.IsEnabledMessage) {
                return;
            }
            this.WakelockPlusApi.FlutterError();
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.ToggleMessageCompanion.IsEnabledMessageCompanion();
                this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
                this.WakelockPlusApi.IsEnabledMessageCompanion();
                CallbackToFutureAdapter.Completer<Void> completer = this.IsEnabledMessageCompanion;
                if (completer != null) {
                    completer.FlutterError((Void) null);
                }
            }
            this.IsEnabledMessage = true;
        }
    }

    final ListenableFuture<Void> ToggleMessage() {
        ListenableFuture<Void> listenableFutureColorUtils;
        synchronized (this.WakelockPlusApiCompanion) {
            if (this.IsEnabledMessage && !this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                listenableFutureColorUtils = Futures.ColorUtilsCompanion((Object) null);
            } else {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.ProcessingImageReader$$ExternalSyntheticLambda0
                        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                        public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                            return this.IsEnabledMessageCompanion.ColorUtils(completer);
                        }
                    });
                }
                listenableFutureColorUtils = Futures.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            }
        }
        return listenableFutureColorUtils;
    }

    final /* synthetic */ Object ColorUtils(CallbackToFutureAdapter.Completer completer) throws Exception {
        synchronized (this.WakelockPlusApiCompanion) {
            this.IsEnabledMessageCompanion = completer;
        }
        return "ProcessingImageReader-close";
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int ColorUtils() {
        int iColorUtils;
        synchronized (this.WakelockPlusApiCompanion) {
            iColorUtils = this.ToggleMessageCompanion.ColorUtils();
        }
        return iColorUtils;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApi() {
        int iWakelockPlusApi;
        synchronized (this.WakelockPlusApiCompanion) {
            iWakelockPlusApi = this.ToggleMessageCompanion.WakelockPlusApi();
        }
        return iWakelockPlusApi;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final int WakelockPlusApiCompanion() {
        int iWakelockPlusApiCompanion;
        synchronized (this.WakelockPlusApiCompanion) {
            iWakelockPlusApiCompanion = this.ToggleMessageCompanion.WakelockPlusApiCompanion();
        }
        return iWakelockPlusApiCompanion;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final Surface Messages_gKt() {
        Surface surfaceMessages_gKt;
        synchronized (this.WakelockPlusApiCompanion) {
            surfaceMessages_gKt = this.ToggleMessageCompanion.Messages_gKt();
        }
        return surfaceMessages_gKt;
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void IsEnabledMessage(ImageReaderProxy.OnImageAvailableListener onImageAvailableListener, Executor executor) {
        synchronized (this.WakelockPlusApiCompanion) {
            this.ToggleMessage = (ImageReaderProxy.OnImageAvailableListener) Preconditions.IsEnabledMessage(onImageAvailableListener);
            this.ColorUtilsCompanion = (Executor) Preconditions.IsEnabledMessage(executor);
            this.ToggleMessageCompanion.IsEnabledMessage(this.CoroutineDebuggingKt, executor);
            this.WakelockPlusApi.IsEnabledMessage(this.ICustomTabsCallback, executor);
        }
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy
    public final void FlutterError() {
        synchronized (this.WakelockPlusApiCompanion) {
            this.ToggleMessage = null;
            this.ColorUtilsCompanion = null;
            MetadataImageReader metadataImageReader = this.ToggleMessageCompanion;
            synchronized (metadataImageReader.ColorUtilsCompanion) {
                metadataImageReader.FlutterError = null;
                metadataImageReader.IsEnabledMessageCompanion = null;
            }
            this.WakelockPlusApi.FlutterError();
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
            }
        }
    }

    public final void ColorUtils(CaptureBundle captureBundle) {
        synchronized (this.WakelockPlusApiCompanion) {
            if (captureBundle.ColorUtils() != null) {
                if (this.ToggleMessageCompanion.WakelockPlusApiCompanion() < captureBundle.ColorUtils().size()) {
                    throw new IllegalArgumentException("CaptureBundle is larger than InputImageReader.");
                }
                this.FlutterError.clear();
                for (CaptureStage captureStage : captureBundle.ColorUtils()) {
                    if (captureStage != null) {
                        this.FlutterError.add(Integer.valueOf(captureStage.FlutterError()));
                    }
                }
            }
            String string = Integer.toString(captureBundle.hashCode());
            this.WakelockPlusApiCompanioncodec2 = string;
            this.WakelockPlusApiCodec = new SettableImageProxyBundle(this.FlutterError, string);
            ArtificialStackFrames();
        }
    }

    final CameraCaptureCallback ToggleMessageCompanion() {
        CameraCaptureCallback cameraCaptureCallback;
        synchronized (this.WakelockPlusApiCompanion) {
            cameraCaptureCallback = this.ToggleMessageCompanion.IsEnabledMessage;
        }
        return cameraCaptureCallback;
    }

    final void ArtificialStackFrames() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.FlutterError.iterator();
        while (it.hasNext()) {
            arrayList.add(this.WakelockPlusApiCodec.FlutterError(it.next().intValue()));
        }
        Futures.ColorUtils(Futures.ColorUtilsCompanion((Collection) arrayList), this.ArtificialStackFrames, this.Messages_gKt);
    }
}
