package androidx.camera.lifecycle;

import android.content.Context;
import android.graphics.Rect;
import android.util.Size;
import androidx.arch.core.util.Function;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraFilter;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.Logger;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.internal.ViewPorts;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.core.util.Preconditions;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ProcessCameraProvider implements LifecycleCameraProvider {
    private static final ProcessCameraProvider ColorUtilsCompanion = new ProcessCameraProvider();
    private final LifecycleCameraRepository IsEnabledMessage = new LifecycleCameraRepository();
    private CameraX IsEnabledMessageCompanion;

    public static ListenableFuture<ProcessCameraProvider> ColorUtilsCompanion(Context context) {
        Preconditions.IsEnabledMessage(context);
        return Futures.ColorUtils(CameraX.FlutterError(context), new Function() { // from class: androidx.camera.lifecycle.ProcessCameraProvider$$ExternalSyntheticLambda0
            @Override // androidx.arch.core.util.Function
            public final Object FlutterError(Object obj) {
                return ProcessCameraProvider.ColorUtils((CameraX) obj);
            }
        }, CameraXExecutors.FlutterError());
    }

    public final Camera IsEnabledMessageCompanion(LifecycleOwner lifecycleOwner, CameraSelector cameraSelector, ViewPort viewPort, UseCase... useCaseArr) {
        LifecycleCameraRepository lifecycleCameraRepository;
        LifecycleCamera lifecycleCamera;
        Threads.FlutterError();
        CameraSelector.Builder builderFlutterError = CameraSelector.Builder.FlutterError(cameraSelector);
        boolean z = false;
        for (UseCase useCase : useCaseArr) {
            CameraSelector cameraSelectorColorUtilsCompanion = useCase.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion();
            if (cameraSelectorColorUtilsCompanion != null) {
                Iterator<CameraFilter> it = cameraSelectorColorUtilsCompanion.IsEnabledMessageCompanion.iterator();
                while (it.hasNext()) {
                    builderFlutterError.IsEnabledMessage.add(it.next());
                }
            }
        }
        LinkedHashSet<CameraInternal> linkedHashSetFlutterError = new CameraSelector(builderFlutterError.IsEnabledMessage).FlutterError(this.IsEnabledMessageCompanion.Messages_gKt.ColorUtilsCompanion());
        LifecycleCamera lifecycleCameraFlutterError = this.IsEnabledMessage.FlutterError(lifecycleOwner, CameraUseCaseAdapter.FlutterError(linkedHashSetFlutterError));
        Collection<LifecycleCamera> collectionColorUtils = this.IsEnabledMessage.ColorUtils();
        int length = useCaseArr.length;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i < length) {
                UseCase useCase2 = useCaseArr[i];
                for (LifecycleCamera lifecycleCamera2 : collectionColorUtils) {
                    if (lifecycleCamera2.IsEnabledMessage(useCase2) && lifecycleCamera2 != lifecycleCameraFlutterError) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", useCase2));
                    }
                }
                i++;
            } else {
                if (lifecycleCameraFlutterError == null) {
                    LifecycleCameraRepository lifecycleCameraRepository2 = this.IsEnabledMessage;
                    CameraDeviceSurfaceManager cameraDeviceSurfaceManager = this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2;
                    if (cameraDeviceSurfaceManager == null) {
                        throw new IllegalStateException("CameraX not initialized yet.");
                    }
                    UseCaseConfigFactory useCaseConfigFactory = this.IsEnabledMessageCompanion.ToggleMessage;
                    if (useCaseConfigFactory != null) {
                        lifecycleCameraFlutterError = lifecycleCameraRepository2.ColorUtils(lifecycleOwner, new CameraUseCaseAdapter(linkedHashSetFlutterError, cameraDeviceSurfaceManager, useCaseConfigFactory));
                    } else {
                        throw new IllegalStateException("CameraX not initialized yet.");
                    }
                }
                if (useCaseArr.length == 0) {
                    return lifecycleCameraFlutterError;
                }
                LifecycleCameraRepository lifecycleCameraRepository3 = this.IsEnabledMessage;
                List<UseCase> listAsList = Arrays.asList(useCaseArr);
                synchronized (lifecycleCameraRepository3.IsEnabledMessage) {
                    Preconditions.ColorUtils(!listAsList.isEmpty());
                    LifecycleOwner lifecycleOwnerIsEnabledMessageCompanion = lifecycleCameraFlutterError.IsEnabledMessageCompanion();
                    Iterator<LifecycleCameraRepository.Key> it2 = lifecycleCameraRepository3.IsEnabledMessageCompanion.get(lifecycleCameraRepository3.FlutterError(lifecycleOwnerIsEnabledMessageCompanion)).iterator();
                    while (it2.hasNext()) {
                        LifecycleCamera lifecycleCamera3 = (LifecycleCamera) Preconditions.IsEnabledMessage(lifecycleCameraRepository3.FlutterError.get(it2.next()));
                        if (!lifecycleCamera3.equals(lifecycleCameraFlutterError) && !lifecycleCamera3.IsEnabledMessage().isEmpty()) {
                            throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                        }
                    }
                    try {
                        CameraUseCaseAdapter cameraUseCaseAdapter = lifecycleCameraFlutterError.ColorUtilsCompanion;
                        synchronized (cameraUseCaseAdapter.ToggleMessageCompanion) {
                            cameraUseCaseAdapter.WakelockPlusApiCompanion = viewPort;
                        }
                        synchronized (lifecycleCameraFlutterError.FlutterError) {
                            CameraUseCaseAdapter cameraUseCaseAdapter2 = lifecycleCameraFlutterError.ColorUtilsCompanion;
                            synchronized (cameraUseCaseAdapter2.ToggleMessageCompanion) {
                                ArrayList<UseCase> arrayList = new ArrayList();
                                for (UseCase useCase3 : listAsList) {
                                    if (cameraUseCaseAdapter2.WakelockPlusApi.contains(useCase3)) {
                                        Logger.ColorUtilsCompanion();
                                    } else {
                                        arrayList.add(useCase3);
                                    }
                                }
                                UseCaseConfigFactory useCaseConfigFactoryFlutterError = cameraUseCaseAdapter2.IsEnabledMessage.FlutterError();
                                UseCaseConfigFactory useCaseConfigFactory2 = cameraUseCaseAdapter2.Messages_gKt;
                                HashMap map = new HashMap();
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    UseCase useCase4 = (UseCase) it3.next();
                                    UseCaseConfigFactory useCaseConfigFactory3 = useCaseConfigFactoryFlutterError;
                                    Iterator it4 = it3;
                                    map.put(useCase4, new CameraUseCaseAdapter.ConfigPair(useCase4.ColorUtils(z, useCaseConfigFactoryFlutterError), useCase4.ColorUtils(true, useCaseConfigFactory2)));
                                    it3 = it4;
                                    z2 = true;
                                    z = false;
                                    useCaseConfigFactoryFlutterError = useCaseConfigFactory3;
                                }
                                try {
                                    CameraInfoInternal cameraInfoInternalWakelockPlusApi = cameraUseCaseAdapter2.IsEnabledMessageCompanion.WakelockPlusApi();
                                    List<UseCase> list = cameraUseCaseAdapter2.WakelockPlusApi;
                                    ArrayList arrayList2 = new ArrayList();
                                    String strFlutterError = cameraInfoInternalWakelockPlusApi.FlutterError();
                                    HashMap map2 = new HashMap();
                                    Iterator<UseCase> it5 = list.iterator();
                                    while (it5.hasNext()) {
                                        UseCase next = it5.next();
                                        arrayList2.add(cameraUseCaseAdapter2.ColorUtils.FlutterError(strFlutterError, next.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion(), next.Messages_gKt));
                                        map2.put(next, next.Messages_gKt);
                                        it5 = it5;
                                        lifecycleCameraFlutterError = lifecycleCameraFlutterError;
                                        lifecycleCameraRepository3 = lifecycleCameraRepository3;
                                    }
                                    lifecycleCameraRepository = lifecycleCameraRepository3;
                                    lifecycleCamera = lifecycleCameraFlutterError;
                                    if (!arrayList.isEmpty()) {
                                        HashMap map3 = new HashMap();
                                        for (Iterator it6 = arrayList.iterator(); it6.hasNext(); it6 = it6) {
                                            UseCase useCase5 = (UseCase) it6.next();
                                            CameraUseCaseAdapter.ConfigPair configPair = (CameraUseCaseAdapter.ConfigPair) map.get(useCase5);
                                            map3.put(useCase5.IsEnabledMessageCompanion(cameraInfoInternalWakelockPlusApi, configPair.FlutterError, configPair.ColorUtilsCompanion), useCase5);
                                        }
                                        Map<UseCaseConfig<?>, Size> mapFlutterError = cameraUseCaseAdapter2.ColorUtils.FlutterError(strFlutterError, arrayList2, new ArrayList(map3.keySet()));
                                        for (Map.Entry entry : map3.entrySet()) {
                                            map2.put((UseCase) entry.getValue(), mapFlutterError.get(entry.getKey()));
                                        }
                                    }
                                    synchronized (cameraUseCaseAdapter2.ToggleMessageCompanion) {
                                        if (cameraUseCaseAdapter2.WakelockPlusApiCompanion != null) {
                                            Map<UseCase, Rect> mapColorUtils = ViewPorts.ColorUtils(cameraUseCaseAdapter2.IsEnabledMessageCompanion.ToggleMessageCompanion().WakelockPlusApiCompanion(), cameraUseCaseAdapter2.IsEnabledMessageCompanion.WakelockPlusApi().ColorUtilsCompanion().intValue() == 0, cameraUseCaseAdapter2.WakelockPlusApiCompanion.ColorUtils, cameraUseCaseAdapter2.IsEnabledMessageCompanion.WakelockPlusApi().FlutterError(cameraUseCaseAdapter2.WakelockPlusApiCompanion.IsEnabledMessage), cameraUseCaseAdapter2.WakelockPlusApiCompanion.FlutterError, cameraUseCaseAdapter2.WakelockPlusApiCompanion.ColorUtilsCompanion, map2);
                                            for (UseCase useCase6 : listAsList) {
                                                useCase6.ColorUtils((Rect) Preconditions.IsEnabledMessage(mapColorUtils.get(useCase6)));
                                            }
                                        }
                                    }
                                    for (UseCase useCase7 : arrayList) {
                                        CameraUseCaseAdapter.ConfigPair configPair2 = (CameraUseCaseAdapter.ConfigPair) map.get(useCase7);
                                        CameraInternal cameraInternal = cameraUseCaseAdapter2.IsEnabledMessageCompanion;
                                        UseCaseConfig<?> useCaseConfig = configPair2.FlutterError;
                                        UseCaseConfig<?> useCaseConfig2 = configPair2.ColorUtilsCompanion;
                                        synchronized (useCase7.ArtificialStackFrames) {
                                            useCase7.WakelockPlusApiCompanioncodec2 = cameraInternal;
                                            useCase7._BOUNDARY.add(cameraInternal);
                                        }
                                        useCase7.CoroutineDebuggingKt = useCaseConfig;
                                        useCase7.WakelockPlusApiCodec = useCaseConfig2;
                                        UseCaseConfig<?> useCaseConfigIsEnabledMessageCompanion = useCase7.IsEnabledMessageCompanion(cameraInternal.WakelockPlusApi(), useCase7.CoroutineDebuggingKt, useCase7.WakelockPlusApiCodec);
                                        useCase7.WakelockPlusApiCompanionExternalSyntheticLambda0 = useCaseConfigIsEnabledMessageCompanion;
                                        if (useCaseConfigIsEnabledMessageCompanion.ToggleMessageCompanion() != null) {
                                            cameraInternal.WakelockPlusApi();
                                        }
                                        useCase7.ColorUtilsCompanion();
                                        useCase7.FlutterError((Size) Preconditions.IsEnabledMessage((Size) map2.get(useCase7)));
                                    }
                                    cameraUseCaseAdapter2.WakelockPlusApi.addAll(arrayList);
                                    if (cameraUseCaseAdapter2.ColorUtilsCompanion) {
                                        cameraUseCaseAdapter2.IsEnabledMessageCompanion.ColorUtilsCompanion(arrayList);
                                    }
                                    Iterator it7 = arrayList.iterator();
                                    while (it7.hasNext()) {
                                        ((UseCase) it7.next()).ICustomTabsCallback();
                                    }
                                } catch (IllegalArgumentException e) {
                                    throw new CameraUseCaseAdapter.CameraException(e.getMessage());
                                }
                            }
                        }
                        if (lifecycleOwnerIsEnabledMessageCompanion.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                            lifecycleCameraRepository.ColorUtilsCompanion(lifecycleOwnerIsEnabledMessageCompanion);
                        }
                    } catch (CameraUseCaseAdapter.CameraException e2) {
                        throw new IllegalArgumentException(e2.getMessage());
                    }
                }
                return lifecycleCamera;
            }
        }
    }

    public final void ColorUtilsCompanion(UseCase... useCaseArr) {
        Threads.FlutterError();
        LifecycleCameraRepository lifecycleCameraRepository = this.IsEnabledMessage;
        List listAsList = Arrays.asList(useCaseArr);
        synchronized (lifecycleCameraRepository.IsEnabledMessage) {
            Iterator<LifecycleCameraRepository.Key> it = lifecycleCameraRepository.FlutterError.keySet().iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = lifecycleCameraRepository.FlutterError.get(it.next());
                boolean zIsEmpty = lifecycleCamera.IsEnabledMessage().isEmpty();
                synchronized (lifecycleCamera.FlutterError) {
                    ArrayList arrayList = new ArrayList(listAsList);
                    arrayList.retainAll(lifecycleCamera.ColorUtilsCompanion.IsEnabledMessageCompanion());
                    lifecycleCamera.ColorUtilsCompanion.FlutterError(arrayList);
                }
                if ((!zIsEmpty) && lifecycleCamera.IsEnabledMessage().isEmpty()) {
                    lifecycleCameraRepository.ColorUtils(lifecycleCamera.IsEnabledMessageCompanion());
                }
            }
        }
    }

    public final void ColorUtilsCompanion() {
        Threads.FlutterError();
        LifecycleCameraRepository lifecycleCameraRepository = this.IsEnabledMessage;
        synchronized (lifecycleCameraRepository.IsEnabledMessage) {
            Iterator<LifecycleCameraRepository.Key> it = lifecycleCameraRepository.FlutterError.keySet().iterator();
            while (it.hasNext()) {
                LifecycleCamera lifecycleCamera = lifecycleCameraRepository.FlutterError.get(it.next());
                synchronized (lifecycleCamera.FlutterError) {
                    CameraUseCaseAdapter cameraUseCaseAdapter = lifecycleCamera.ColorUtilsCompanion;
                    cameraUseCaseAdapter.FlutterError(cameraUseCaseAdapter.IsEnabledMessageCompanion());
                }
                lifecycleCameraRepository.ColorUtils(lifecycleCamera.IsEnabledMessageCompanion());
            }
        }
    }

    private ProcessCameraProvider() {
    }

    static /* synthetic */ ProcessCameraProvider ColorUtils(CameraX cameraX) {
        ProcessCameraProvider processCameraProvider = ColorUtilsCompanion;
        processCameraProvider.IsEnabledMessageCompanion = cameraX;
        return processCameraProvider;
    }
}
