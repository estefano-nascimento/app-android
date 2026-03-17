package androidx.camera.camera2.internal;

import android.content.Context;
import android.media.CamcorderProfile;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.SupportedSurfaceCombination;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.camera2.internal.compat.workaround.TargetAspectRatio;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CameraDeviceSurfaceManager;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2DeviceSurfaceManager implements CameraDeviceSurfaceManager {
    private final Map<String, SupportedSurfaceCombination> IsEnabledMessage;
    private final CamcorderProfileHelper IsEnabledMessageCompanion;

    public Camera2DeviceSurfaceManager(Context context, Object obj, Set<String> set) throws CameraUnavailableException {
        this(context, new CamcorderProfileHelper() { // from class: androidx.camera.camera2.internal.Camera2DeviceSurfaceManager$$ExternalSyntheticLambda0
            @Override // androidx.camera.camera2.internal.CamcorderProfileHelper
            public final boolean ColorUtilsCompanion(int i, int i2) {
                return CamcorderProfile.hasProfile(i, i2);
            }
        }, obj, set);
    }

    private Camera2DeviceSurfaceManager(Context context, CamcorderProfileHelper camcorderProfileHelper, Object obj, Set<String> set) throws CameraUnavailableException {
        CameraManagerCompat cameraManagerCompatIsEnabledMessage;
        this.IsEnabledMessage = new HashMap();
        Preconditions.IsEnabledMessage(camcorderProfileHelper);
        this.IsEnabledMessageCompanion = camcorderProfileHelper;
        if (obj instanceof CameraManagerCompat) {
            cameraManagerCompatIsEnabledMessage = (CameraManagerCompat) obj;
        } else {
            cameraManagerCompatIsEnabledMessage = CameraManagerCompat.IsEnabledMessage(context);
        }
        Preconditions.IsEnabledMessage(context);
        for (String str : set) {
            this.IsEnabledMessage.put(str, new SupportedSurfaceCombination(context, str, cameraManagerCompatIsEnabledMessage, this.IsEnabledMessageCompanion));
        }
    }

    @Override // androidx.camera.core.impl.CameraDeviceSurfaceManager
    public final SurfaceConfig FlutterError(String str, int i, Size size) {
        SupportedSurfaceCombination supportedSurfaceCombination = this.IsEnabledMessage.get(str);
        if (supportedSurfaceCombination != null) {
            return supportedSurfaceCombination.ColorUtilsCompanion(i, size);
        }
        return null;
    }

    @Override // androidx.camera.core.impl.CameraDeviceSurfaceManager
    public final Map<UseCaseConfig<?>, Size> FlutterError(String str, List<SurfaceConfig> list, List<UseCaseConfig<?>> list2) {
        Size[] sizeArrColorUtilsCompanion;
        boolean z;
        Rational rational;
        Rational rational2;
        Preconditions.FlutterError(!list2.isEmpty(), "No new use cases to be bound.");
        ArrayList arrayList = new ArrayList(list);
        Iterator<UseCaseConfig<?>> it = list2.iterator();
        while (it.hasNext()) {
            int iWakelockPlusApiCompanion = it.next().WakelockPlusApiCompanion();
            Size size = new Size(640, 480);
            SupportedSurfaceCombination supportedSurfaceCombination = this.IsEnabledMessage.get(str);
            arrayList.add(supportedSurfaceCombination != null ? supportedSurfaceCombination.ColorUtilsCompanion(iWakelockPlusApiCompanion, size) : null);
        }
        SupportedSurfaceCombination supportedSurfaceCombination2 = this.IsEnabledMessage.get(str);
        if (supportedSurfaceCombination2 == null) {
            StringBuilder sb = new StringBuilder("No such camera id in supported combination list: ");
            sb.append(str);
            throw new IllegalArgumentException(sb.toString());
        }
        if (!supportedSurfaceCombination2.FlutterError(arrayList)) {
            StringBuilder sb2 = new StringBuilder("No supported surface combination is found for camera device - Id : ");
            sb2.append(str);
            sb2.append(".  May be attempting to bind too many use cases. Existing surfaces: ");
            sb2.append(list);
            sb2.append(" New configs: ");
            sb2.append(list2);
            throw new IllegalArgumentException(sb2.toString());
        }
        HashMap map = new HashMap();
        List<Integer> listColorUtilsCompanion = SupportedSurfaceCombination.ColorUtilsCompanion(list2);
        ArrayList arrayList2 = new ArrayList();
        Iterator<Integer> it2 = listColorUtilsCompanion.iterator();
        while (it2.hasNext()) {
            UseCaseConfig<?> useCaseConfig = list2.get(it2.next().intValue());
            int iWakelockPlusApiCompanion2 = useCaseConfig.WakelockPlusApiCompanion();
            ImageOutputConfig imageOutputConfig = (ImageOutputConfig) useCaseConfig;
            List<Pair<Integer, Size[]>> listWakelockPlusApiCompanionExternalSyntheticLambda1 = imageOutputConfig.WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (listWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                for (Pair<Integer, Size[]> pair : listWakelockPlusApiCompanionExternalSyntheticLambda1) {
                    if (((Integer) pair.first).intValue() == iWakelockPlusApiCompanion2) {
                        sizeArrColorUtilsCompanion = (Size[]) pair.second;
                        break;
                    }
                }
                sizeArrColorUtilsCompanion = null;
            } else {
                sizeArrColorUtilsCompanion = null;
            }
            if (sizeArrColorUtilsCompanion != null) {
                sizeArrColorUtilsCompanion = supportedSurfaceCombination2.FlutterError(sizeArrColorUtilsCompanion, iWakelockPlusApiCompanion2);
                Arrays.sort(sizeArrColorUtilsCompanion, new SupportedSurfaceCombination.CompareSizesByArea((byte) 0));
            }
            if (sizeArrColorUtilsCompanion == null) {
                sizeArrColorUtilsCompanion = supportedSurfaceCombination2.ColorUtilsCompanion(iWakelockPlusApiCompanion2);
            }
            ArrayList arrayList3 = new ArrayList();
            Size sizeWakelockPlusApiCodec = imageOutputConfig.WakelockPlusApiCodec();
            Size size2 = (Size) Collections.max(Arrays.asList(supportedSurfaceCombination2.ColorUtilsCompanion(iWakelockPlusApiCompanion2)), new SupportedSurfaceCombination.CompareSizesByArea());
            if (sizeWakelockPlusApiCodec == null || SupportedSurfaceCombination.FlutterError(size2) < SupportedSurfaceCombination.FlutterError(sizeWakelockPlusApiCodec)) {
                sizeWakelockPlusApiCodec = size2;
            }
            Arrays.sort(sizeArrColorUtilsCompanion, new SupportedSurfaceCombination.CompareSizesByArea((byte) 0));
            Size sizeColorUtils = supportedSurfaceCombination2.ColorUtils(imageOutputConfig.WakelockPlusApiCompanioncodec2(), imageOutputConfig.ColorUtils(0));
            Size size3 = SupportedSurfaceCombination.IsEnabledMessage;
            int iFlutterError = SupportedSurfaceCombination.FlutterError(size3);
            if (SupportedSurfaceCombination.FlutterError(sizeWakelockPlusApiCodec) < iFlutterError) {
                size3 = SupportedSurfaceCombination.Messages_gKt;
            } else if (sizeColorUtils != null && SupportedSurfaceCombination.FlutterError(sizeColorUtils) < iFlutterError) {
                size3 = sizeColorUtils;
            }
            int length = sizeArrColorUtilsCompanion.length;
            int i = 0;
            while (i < length) {
                int i2 = length;
                Size size4 = sizeArrColorUtilsCompanion[i];
                Iterator<Integer> it3 = it2;
                Size[] sizeArr = sizeArrColorUtilsCompanion;
                if (SupportedSurfaceCombination.FlutterError(size4) <= SupportedSurfaceCombination.FlutterError(sizeWakelockPlusApiCodec) && SupportedSurfaceCombination.FlutterError(size4) >= SupportedSurfaceCombination.FlutterError(size3) && !arrayList3.contains(size4)) {
                    arrayList3.add(size4);
                }
                i++;
                length = i2;
                it2 = it3;
                sizeArrColorUtilsCompanion = sizeArr;
            }
            Iterator<Integer> it4 = it2;
            if (arrayList3.isEmpty()) {
                StringBuilder sb3 = new StringBuilder("Can not get supported output size under supported maximum for the format: ");
                sb3.append(iWakelockPlusApiCompanion2);
                throw new IllegalArgumentException(sb3.toString());
            }
            new TargetAspectRatio();
            String str2 = supportedSurfaceCombination2.WakelockPlusApi;
            int iColorUtilsCompanion = TargetAspectRatio.ColorUtilsCompanion(imageOutputConfig, supportedSurfaceCombination2.ToggleMessage);
            if (iColorUtilsCompanion != 0) {
                z = true;
                if (iColorUtilsCompanion != 1) {
                    if (iColorUtilsCompanion == 2) {
                        z = true;
                        Size sizeIsEnabledMessage = supportedSurfaceCombination2.IsEnabledMessage(256);
                        rational2 = new Rational(sizeIsEnabledMessage.getWidth(), sizeIsEnabledMessage.getHeight());
                    } else if (iColorUtilsCompanion != 3) {
                        rational = null;
                        z = true;
                    } else {
                        Size sizeColorUtils2 = supportedSurfaceCombination2.ColorUtils(imageOutputConfig.WakelockPlusApiCompanioncodec2(), imageOutputConfig.ColorUtils(0));
                        if (imageOutputConfig._CREATION()) {
                            int iArtificialStackFrames = imageOutputConfig.ArtificialStackFrames();
                            if (iArtificialStackFrames != 0) {
                                z = true;
                                if (iArtificialStackFrames != 1) {
                                    Logger.FlutterError();
                                } else {
                                    rational = supportedSurfaceCombination2.ToggleMessageCompanion ? SupportedSurfaceCombination.FlutterError : SupportedSurfaceCombination.ColorUtilsCompanion;
                                }
                            } else {
                                z = true;
                                rational = supportedSurfaceCombination2.ToggleMessageCompanion ? SupportedSurfaceCombination.IsEnabledMessageCompanion : SupportedSurfaceCombination.ColorUtils;
                            }
                        } else {
                            z = true;
                            if (sizeColorUtils2 != null) {
                                rational2 = new Rational(sizeColorUtils2.getWidth(), sizeColorUtils2.getHeight());
                            }
                        }
                        rational = null;
                    }
                    rational = rational2;
                } else {
                    rational = supportedSurfaceCombination2.ToggleMessageCompanion ? SupportedSurfaceCombination.FlutterError : SupportedSurfaceCombination.ColorUtilsCompanion;
                }
            } else {
                z = true;
                rational = supportedSurfaceCombination2.ToggleMessageCompanion ? SupportedSurfaceCombination.IsEnabledMessageCompanion : SupportedSurfaceCombination.ColorUtils;
            }
            if (sizeColorUtils == null) {
                sizeColorUtils = imageOutputConfig.WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
            ArrayList arrayList4 = new ArrayList();
            new HashMap();
            if (rational == null) {
                arrayList4.addAll(arrayList3);
                if (sizeColorUtils != null) {
                    SupportedSurfaceCombination.FlutterError(arrayList4, sizeColorUtils);
                }
            } else {
                Map<Rational, List<Size>> mapColorUtils = SupportedSurfaceCombination.ColorUtils(arrayList3);
                if (sizeColorUtils != null) {
                    Iterator<Rational> it5 = mapColorUtils.keySet().iterator();
                    while (it5.hasNext()) {
                        SupportedSurfaceCombination.FlutterError(mapColorUtils.get(it5.next()), sizeColorUtils);
                    }
                }
                ArrayList arrayList5 = new ArrayList(mapColorUtils.keySet());
                Collections.sort(arrayList5, new SupportedSurfaceCombination.CompareAspectRatiosByDistanceToTargetRatio(rational));
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    for (Size size5 : mapColorUtils.get((Rational) it6.next())) {
                        if (!arrayList4.contains(size5)) {
                            arrayList4.add(size5);
                        }
                    }
                }
            }
            arrayList2.add(arrayList4);
            it2 = it4;
        }
        Iterator<List<Size>> it7 = SupportedSurfaceCombination.IsEnabledMessageCompanion(arrayList2).iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            List<Size> next = it7.next();
            ArrayList arrayList6 = new ArrayList(list);
            for (int i3 = 0; i3 < next.size(); i3++) {
                arrayList6.add(supportedSurfaceCombination2.ColorUtilsCompanion(list2.get(listColorUtilsCompanion.get(i3).intValue()).WakelockPlusApiCompanion(), next.get(i3)));
            }
            if (supportedSurfaceCombination2.FlutterError(arrayList6)) {
                for (UseCaseConfig<?> useCaseConfig2 : list2) {
                    map.put(useCaseConfig2, next.get(listColorUtilsCompanion.indexOf(Integer.valueOf(list2.indexOf(useCaseConfig2)))));
                }
            }
        }
        return map;
    }
}
