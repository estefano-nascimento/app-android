package androidx.camera.view;

import androidx.arch.core.util.Function;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.view.PreviewView;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class PreviewStreamStateObserver implements Observable.Observer<CameraInternal.State> {
    ListenableFuture<Void> ColorUtils;
    private PreviewView.StreamState ColorUtilsCompanion;
    private boolean FlutterError = false;
    private final CameraInfoInternal IsEnabledMessage;
    final PreviewViewImplementation IsEnabledMessageCompanion;
    private final MutableLiveData<PreviewView.StreamState> ToggleMessageCompanion;

    @Override // androidx.camera.core.impl.Observable.Observer
    public final /* synthetic */ void FlutterError(CameraInternal.State state) {
        CameraInternal.State state2 = state;
        if (state2 == CameraInternal.State.CLOSING || state2 == CameraInternal.State.CLOSED || state2 == CameraInternal.State.RELEASING || state2 == CameraInternal.State.RELEASED) {
            IsEnabledMessageCompanion(PreviewView.StreamState.IDLE);
            if (this.FlutterError) {
                this.FlutterError = false;
                ListenableFuture<Void> listenableFuture = this.ColorUtils;
                if (listenableFuture != null) {
                    listenableFuture.cancel(false);
                    this.ColorUtils = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((state2 == CameraInternal.State.OPENING || state2 == CameraInternal.State.OPEN || state2 == CameraInternal.State.PENDING_OPEN) && !this.FlutterError) {
            final CameraInfoInternal cameraInfoInternal = this.IsEnabledMessage;
            IsEnabledMessageCompanion(PreviewView.StreamState.IDLE);
            final ArrayList arrayList = new ArrayList();
            FutureChain futureChain = (FutureChain) Futures.ColorUtils((FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.view.PreviewStreamStateObserver$$ExternalSyntheticLambda2
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                    final PreviewStreamStateObserver previewStreamStateObserver = this.IsEnabledMessage;
                    final CameraInfo cameraInfo = cameraInfoInternal;
                    List list = arrayList;
                    CameraCaptureCallback cameraCaptureCallback = new CameraCaptureCallback() { // from class: androidx.camera.view.PreviewStreamStateObserver.2
                        @Override // androidx.camera.core.impl.CameraCaptureCallback
                        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                            completer.FlutterError((Object) null);
                            ((CameraInfoInternal) cameraInfo).FlutterError(this);
                        }
                    };
                    list.add(cameraCaptureCallback);
                    ((CameraInfoInternal) cameraInfo).IsEnabledMessageCompanion(CameraXExecutors.FlutterError(), cameraCaptureCallback);
                    return "waitForCaptureResult";
                }
            })), new AsyncFunction() { // from class: androidx.camera.view.PreviewStreamStateObserver$$ExternalSyntheticLambda0
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final ListenableFuture IsEnabledMessage(Object obj) {
                    return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
                }
            }, CameraXExecutors.FlutterError()), new Function() { // from class: androidx.camera.view.PreviewStreamStateObserver$$ExternalSyntheticLambda1
                @Override // androidx.arch.core.util.Function
                public final Object FlutterError(Object obj) {
                    return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                }
            }, CameraXExecutors.FlutterError());
            this.ColorUtils = futureChain;
            Futures.ColorUtils(futureChain, new FutureCallback<Void>() { // from class: androidx.camera.view.PreviewStreamStateObserver.1
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
                    PreviewStreamStateObserver.this.ColorUtils = null;
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final void FlutterError(Throwable th) {
                    PreviewStreamStateObserver.this.ColorUtils = null;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((CameraInfoInternal) cameraInfoInternal).FlutterError((CameraCaptureCallback) it.next());
                    }
                    arrayList.clear();
                }
            }, CameraXExecutors.FlutterError());
            this.FlutterError = true;
        }
    }

    PreviewStreamStateObserver(CameraInfoInternal cameraInfoInternal, MutableLiveData<PreviewView.StreamState> mutableLiveData, PreviewViewImplementation previewViewImplementation) {
        this.IsEnabledMessage = cameraInfoInternal;
        this.ToggleMessageCompanion = mutableLiveData;
        this.IsEnabledMessageCompanion = previewViewImplementation;
        synchronized (this) {
            this.ColorUtilsCompanion = mutableLiveData.getValue();
        }
    }

    final /* synthetic */ Void IsEnabledMessageCompanion() {
        IsEnabledMessageCompanion(PreviewView.StreamState.STREAMING);
        return null;
    }

    final void IsEnabledMessageCompanion(PreviewView.StreamState streamState) {
        synchronized (this) {
            if (this.ColorUtilsCompanion.equals(streamState)) {
                return;
            }
            this.ColorUtilsCompanion = streamState;
            Logger.ColorUtilsCompanion();
            this.ToggleMessageCompanion.postValue(streamState);
        }
    }

    @Override // androidx.camera.core.impl.Observable.Observer
    public final void FlutterError() {
        ListenableFuture<Void> listenableFuture = this.ColorUtils;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
            this.ColorUtils = null;
        }
        IsEnabledMessageCompanion(PreviewView.StreamState.IDLE);
    }
}
