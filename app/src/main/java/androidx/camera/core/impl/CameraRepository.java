package androidx.camera.core.impl;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraRepository {
    ListenableFuture<Void> ColorUtils;
    CallbackToFutureAdapter.Completer<Void> IsEnabledMessageCompanion;
    final Object IsEnabledMessage = new Object();
    private final Map<String, CameraInternal> ColorUtilsCompanion = new LinkedHashMap();
    final Set<CameraInternal> FlutterError = new HashSet();

    public final void ColorUtils(CameraFactory cameraFactory) throws InitializationException {
        synchronized (this.IsEnabledMessage) {
            try {
                for (String str : cameraFactory.IsEnabledMessage()) {
                    Logger.ColorUtilsCompanion();
                    this.ColorUtilsCompanion.put(str, cameraFactory.FlutterError(str));
                }
            } catch (CameraUnavailableException e) {
                throw new InitializationException(e);
            }
        }
    }

    public final ListenableFuture<Void> ColorUtils() {
        synchronized (this.IsEnabledMessage) {
            if (this.ColorUtilsCompanion.isEmpty()) {
                ListenableFuture<Void> listenableFutureColorUtilsCompanion = this.ColorUtils;
                if (listenableFutureColorUtilsCompanion == null) {
                    listenableFutureColorUtilsCompanion = Futures.ColorUtilsCompanion((Object) null);
                }
                return listenableFutureColorUtilsCompanion;
            }
            ListenableFuture<Void> listenableFutureFlutterError = this.ColorUtils;
            if (listenableFutureFlutterError == null) {
                listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.CameraRepository$$ExternalSyntheticLambda0
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                        return this.IsEnabledMessageCompanion.ColorUtils(completer);
                    }
                });
                this.ColorUtils = listenableFutureFlutterError;
            }
            this.FlutterError.addAll(this.ColorUtilsCompanion.values());
            for (final CameraInternal cameraInternal : this.ColorUtilsCompanion.values()) {
                cameraInternal.WakelockPlusApiCompanionExternalSyntheticLambda1().addListener(new Runnable() { // from class: androidx.camera.core.impl.CameraRepository$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraRepository cameraRepository = this.FlutterError;
                        CameraInternal cameraInternal2 = cameraInternal;
                        synchronized (cameraRepository.IsEnabledMessage) {
                            cameraRepository.FlutterError.remove(cameraInternal2);
                            if (cameraRepository.FlutterError.isEmpty()) {
                                Preconditions.IsEnabledMessage(cameraRepository.IsEnabledMessageCompanion);
                                cameraRepository.IsEnabledMessageCompanion.FlutterError((Void) null);
                                cameraRepository.IsEnabledMessageCompanion = null;
                                cameraRepository.ColorUtils = null;
                            }
                        }
                    }
                }, CameraXExecutors.FlutterError());
            }
            this.ColorUtilsCompanion.clear();
            return listenableFutureFlutterError;
        }
    }

    final /* synthetic */ Object ColorUtils(CallbackToFutureAdapter.Completer completer) throws Exception {
        synchronized (this.IsEnabledMessage) {
            this.IsEnabledMessageCompanion = completer;
        }
        return "CameraRepository-deinit";
    }

    public final LinkedHashSet<CameraInternal> ColorUtilsCompanion() {
        LinkedHashSet<CameraInternal> linkedHashSet;
        synchronized (this.IsEnabledMessage) {
            linkedHashSet = new LinkedHashSet<>(this.ColorUtilsCompanion.values());
        }
        return linkedHashSet;
    }
}
