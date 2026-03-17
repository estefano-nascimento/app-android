package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.util.Rational;
import android.util.Size;
import android.view.WindowManager;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.CameraManagerCompat;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.workaround.ExcludedSupportedSizesContainer;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.SurfaceCombination;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.SurfaceSizeDefinition;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.utils.CameraOrientationUtil;
import androidx.core.util.Preconditions;
import io.flutter.plugin.platform.PlatformPlugin;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class SupportedSurfaceCombination {
    private final Map<Integer, List<Size>> CoroutineDebuggingKt;
    private final int ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private SurfaceSizeDefinition ICustomTabsCallbackStub;
    private final Map<Integer, Size> ICustomTabsCallbackStubProxy;
    private Map<Integer, Size[]> ICustomTabsCallback_Parcel;
    private final List<SurfaceCombination> ICustomTabsService;
    final CameraCharacteristicsCompat ToggleMessage;
    final boolean ToggleMessageCompanion;
    final String WakelockPlusApi;
    private final CamcorderProfileHelper WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ExcludedSupportedSizesContainer _BOUNDARY;
    private boolean _CREATION;
    private static final Size WakelockPlusApiCompanion = new Size(1920, 1080);
    static final Size IsEnabledMessage = new Size(640, 480);
    static final Size Messages_gKt = new Size(0, 0);
    private static final Size WakelockPlusApiCodec = new Size(3840, 2160);
    private static final Size WakelockPlusApiCompanioncodec2 = new Size(1920, 1080);
    private static final Size WakelockPlusApiCompanionExternalSyntheticLambda0 = new Size(PlatformPlugin.DEFAULT_SYSTEM_UI, 720);
    private static final Size ArtificialStackFrames = new Size(720, 480);
    static final Rational IsEnabledMessageCompanion = new Rational(4, 3);
    static final Rational ColorUtils = new Rational(3, 4);
    static final Rational FlutterError = new Rational(16, 9);
    static final Rational ColorUtilsCompanion = new Rational(9, 16);

    SupportedSurfaceCombination(Context context, String str, CameraManagerCompat cameraManagerCompat, CamcorderProfileHelper camcorderProfileHelper) throws CameraUnavailableException {
        Size size;
        ArrayList arrayList = new ArrayList();
        this.ICustomTabsService = arrayList;
        this.ICustomTabsCallbackStubProxy = new HashMap();
        this.CoroutineDebuggingKt = new HashMap();
        this.ICustomTabsCallbackDefault = false;
        this._CREATION = false;
        this.ICustomTabsCallback_Parcel = new HashMap();
        String str2 = (String) Preconditions.IsEnabledMessage(str);
        this.WakelockPlusApi = str2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (CamcorderProfileHelper) Preconditions.IsEnabledMessage(camcorderProfileHelper);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this._BOUNDARY = new ExcludedSupportedSizesContainer(str);
        try {
            CameraCharacteristicsCompat cameraCharacteristicsCompatFlutterError = cameraManagerCompat.FlutterError(str2);
            this.ToggleMessage = cameraCharacteristicsCompatFlutterError;
            Integer num = (Integer) cameraCharacteristicsCompatFlutterError.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            int iIntValue = num != null ? num.intValue() : 2;
            this.ICustomTabsCallback = iIntValue;
            Size size2 = (Size) cameraCharacteristicsCompatFlutterError.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
            this.ToggleMessageCompanion = size2 == null || size2.getWidth() >= size2.getHeight();
            ArrayList arrayList2 = new ArrayList();
            SurfaceCombination surfaceCombination = new SurfaceCombination();
            surfaceCombination.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination);
            SurfaceCombination surfaceCombination2 = new SurfaceCombination();
            surfaceCombination2.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination2);
            SurfaceCombination surfaceCombination3 = new SurfaceCombination();
            surfaceCombination3.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination3);
            SurfaceCombination surfaceCombination4 = new SurfaceCombination();
            surfaceCombination4.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination4.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination4);
            SurfaceCombination surfaceCombination5 = new SurfaceCombination();
            surfaceCombination5.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination5.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination5);
            SurfaceCombination surfaceCombination6 = new SurfaceCombination();
            surfaceCombination6.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination6.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
            arrayList2.add(surfaceCombination6);
            SurfaceCombination surfaceCombination7 = new SurfaceCombination();
            surfaceCombination7.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination7.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
            arrayList2.add(surfaceCombination7);
            SurfaceCombination surfaceCombination8 = new SurfaceCombination();
            surfaceCombination8.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination8.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
            surfaceCombination8.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
            arrayList2.add(surfaceCombination8);
            arrayList.addAll(arrayList2);
            if (iIntValue == 0 || iIntValue == 1 || iIntValue == 3) {
                ArrayList arrayList3 = new ArrayList();
                SurfaceCombination surfaceCombination9 = new SurfaceCombination();
                surfaceCombination9.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination9.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.RECORD));
                arrayList3.add(surfaceCombination9);
                SurfaceCombination surfaceCombination10 = new SurfaceCombination();
                surfaceCombination10.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination10.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.RECORD));
                arrayList3.add(surfaceCombination10);
                SurfaceCombination surfaceCombination11 = new SurfaceCombination();
                surfaceCombination11.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination11.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.RECORD));
                arrayList3.add(surfaceCombination11);
                SurfaceCombination surfaceCombination12 = new SurfaceCombination();
                surfaceCombination12.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination12.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.RECORD));
                surfaceCombination12.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.RECORD));
                arrayList3.add(surfaceCombination12);
                SurfaceCombination surfaceCombination13 = new SurfaceCombination();
                surfaceCombination13.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination13.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.RECORD));
                surfaceCombination13.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.RECORD));
                arrayList3.add(surfaceCombination13);
                SurfaceCombination surfaceCombination14 = new SurfaceCombination();
                surfaceCombination14.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination14.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination14.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList3.add(surfaceCombination14);
                arrayList.addAll(arrayList3);
            }
            if (iIntValue == 1 || iIntValue == 3) {
                ArrayList arrayList4 = new ArrayList();
                SurfaceCombination surfaceCombination15 = new SurfaceCombination();
                surfaceCombination15.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination15.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination15);
                SurfaceCombination surfaceCombination16 = new SurfaceCombination();
                surfaceCombination16.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination16.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination16);
                SurfaceCombination surfaceCombination17 = new SurfaceCombination();
                surfaceCombination17.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination17.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination17);
                SurfaceCombination surfaceCombination18 = new SurfaceCombination();
                surfaceCombination18.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination18.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination18.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination18);
                SurfaceCombination surfaceCombination19 = new SurfaceCombination();
                surfaceCombination19.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.ANALYSIS));
                surfaceCombination19.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination19.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination19);
                SurfaceCombination surfaceCombination20 = new SurfaceCombination();
                surfaceCombination20.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.ANALYSIS));
                surfaceCombination20.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination20.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList4.add(surfaceCombination20);
                arrayList.addAll(arrayList4);
            }
            int[] iArr = (int[]) cameraCharacteristicsCompatFlutterError.IsEnabledMessageCompanion(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.ICustomTabsCallbackDefault = true;
                    } else if (i == 6) {
                        this._CREATION = true;
                    }
                }
            }
            if (this.ICustomTabsCallbackDefault) {
                List<SurfaceCombination> list = this.ICustomTabsService;
                ArrayList arrayList5 = new ArrayList();
                SurfaceCombination surfaceCombination21 = new SurfaceCombination();
                surfaceCombination21.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination21);
                SurfaceCombination surfaceCombination22 = new SurfaceCombination();
                surfaceCombination22.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination22.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination22);
                SurfaceCombination surfaceCombination23 = new SurfaceCombination();
                surfaceCombination23.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination23.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination23);
                SurfaceCombination surfaceCombination24 = new SurfaceCombination();
                surfaceCombination24.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination24.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination24.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination24);
                SurfaceCombination surfaceCombination25 = new SurfaceCombination();
                surfaceCombination25.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination25.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination25.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination25);
                SurfaceCombination surfaceCombination26 = new SurfaceCombination();
                surfaceCombination26.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination26.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination26.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination26);
                SurfaceCombination surfaceCombination27 = new SurfaceCombination();
                surfaceCombination27.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination27.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
                surfaceCombination27.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination27);
                SurfaceCombination surfaceCombination28 = new SurfaceCombination();
                surfaceCombination28.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination28.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
                surfaceCombination28.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList5.add(surfaceCombination28);
                list.addAll(arrayList5);
            }
            if (this._CREATION && this.ICustomTabsCallback == 0) {
                List<SurfaceCombination> list2 = this.ICustomTabsService;
                ArrayList arrayList6 = new ArrayList();
                SurfaceCombination surfaceCombination29 = new SurfaceCombination();
                surfaceCombination29.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination29.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList6.add(surfaceCombination29);
                SurfaceCombination surfaceCombination30 = new SurfaceCombination();
                surfaceCombination30.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination30.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList6.add(surfaceCombination30);
                SurfaceCombination surfaceCombination31 = new SurfaceCombination();
                surfaceCombination31.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination31.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList6.add(surfaceCombination31);
                list2.addAll(arrayList6);
            }
            if (this.ICustomTabsCallback == 3) {
                List<SurfaceCombination> list3 = this.ICustomTabsService;
                ArrayList arrayList7 = new ArrayList();
                SurfaceCombination surfaceCombination32 = new SurfaceCombination();
                surfaceCombination32.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination32.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.ANALYSIS));
                surfaceCombination32.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.YUV, SurfaceConfig.ConfigSize.MAXIMUM));
                surfaceCombination32.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList7.add(surfaceCombination32);
                SurfaceCombination surfaceCombination33 = new SurfaceCombination();
                surfaceCombination33.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.PREVIEW));
                surfaceCombination33.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.PRIV, SurfaceConfig.ConfigSize.ANALYSIS));
                surfaceCombination33.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.JPEG, SurfaceConfig.ConfigSize.MAXIMUM));
                surfaceCombination33.IsEnabledMessage.add(SurfaceConfig.ColorUtils(SurfaceConfig.ConfigType.RAW, SurfaceConfig.ConfigSize.MAXIMUM));
                arrayList7.add(surfaceCombination33);
                list3.addAll(arrayList7);
            }
            Size size3 = new Size(640, 480);
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            if (point.x > point.y) {
                size = new Size(point.x, point.y);
            } else {
                size = new Size(point.y, point.x);
            }
            this.ICustomTabsCallbackStub = SurfaceSizeDefinition.ColorUtilsCompanion(size3, (Size) Collections.min(Arrays.asList(new Size(size.getWidth(), size.getHeight()), WakelockPlusApiCompanion), new CompareSizesByArea()), ColorUtilsCompanion());
        } catch (CameraAccessExceptionCompat e) {
            throw CameraUnavailableExceptionHelper.FlutterError(e);
        }
    }

    final boolean FlutterError(List<SurfaceConfig> list) {
        Iterator<SurfaceCombination> it = this.ICustomTabsService.iterator();
        boolean zIsEnabledMessage = false;
        while (it.hasNext() && !(zIsEnabledMessage = it.next().IsEnabledMessage(list))) {
        }
        return zIsEnabledMessage;
    }

    final SurfaceConfig ColorUtilsCompanion(int i, Size size) {
        SurfaceConfig.ConfigType configType;
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.ConfigSize.NOT_SUPPORT;
        if (i == 35) {
            configType = SurfaceConfig.ConfigType.YUV;
        } else if (i == 256) {
            configType = SurfaceConfig.ConfigType.JPEG;
        } else if (i == 32) {
            configType = SurfaceConfig.ConfigType.RAW;
        } else {
            configType = SurfaceConfig.ConfigType.PRIV;
        }
        Size sizeIsEnabledMessage = IsEnabledMessage(i);
        if (size.getWidth() * size.getHeight() <= this.ICustomTabsCallbackStub.IsEnabledMessageCompanion().getWidth() * this.ICustomTabsCallbackStub.IsEnabledMessageCompanion().getHeight()) {
            configSize = SurfaceConfig.ConfigSize.ANALYSIS;
        } else {
            if (size.getWidth() * size.getHeight() <= this.ICustomTabsCallbackStub.ColorUtils().getWidth() * this.ICustomTabsCallbackStub.ColorUtils().getHeight()) {
                configSize = SurfaceConfig.ConfigSize.PREVIEW;
            } else {
                if (size.getWidth() * size.getHeight() <= this.ICustomTabsCallbackStub.ColorUtilsCompanion().getWidth() * this.ICustomTabsCallbackStub.ColorUtilsCompanion().getHeight()) {
                    configSize = SurfaceConfig.ConfigSize.RECORD;
                } else if (size.getWidth() * size.getHeight() <= sizeIsEnabledMessage.getWidth() * sizeIsEnabledMessage.getHeight()) {
                    configSize = SurfaceConfig.ConfigSize.MAXIMUM;
                }
            }
        }
        return SurfaceConfig.ColorUtils(configType, configSize);
    }

    final Size IsEnabledMessage(int i) {
        Size size = this.ICustomTabsCallbackStubProxy.get(Integer.valueOf(i));
        if (size != null) {
            return size;
        }
        Size size2 = (Size) Collections.max(Arrays.asList(ColorUtilsCompanion(i)), new CompareSizesByArea());
        this.ICustomTabsCallbackStubProxy.put(Integer.valueOf(i), size2);
        return size2;
    }

    static List<Integer> ColorUtilsCompanion(List<UseCaseConfig<?>> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<UseCaseConfig<?>> it = list.iterator();
        while (it.hasNext()) {
            int iToggleMessage = it.next().ToggleMessage();
            if (!arrayList2.contains(Integer.valueOf(iToggleMessage))) {
                arrayList2.add(Integer.valueOf(iToggleMessage));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            for (UseCaseConfig<?> useCaseConfig : list) {
                if (iIntValue == useCaseConfig.ToggleMessage()) {
                    arrayList.add(Integer.valueOf(list.indexOf(useCaseConfig)));
                }
            }
        }
        return arrayList;
    }

    final Size ColorUtils(Size size, int i) {
        if (size == null) {
            return size;
        }
        Integer num = (Integer) this.ToggleMessage.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_ORIENTATION);
        Preconditions.IsEnabledMessageCompanion(num, "Camera HAL in bad state, unable to retrieve the SENSOR_ORIENTATION");
        int iIsEnabledMessageCompanion = CameraOrientationUtil.IsEnabledMessageCompanion(i);
        Integer num2 = (Integer) this.ToggleMessage.IsEnabledMessageCompanion(CameraCharacteristics.LENS_FACING);
        Preconditions.IsEnabledMessageCompanion(num2, "Camera HAL in bad state, unable to retrieve the LENS_FACING");
        int iColorUtilsCompanion = CameraOrientationUtil.ColorUtilsCompanion(iIsEnabledMessageCompanion, num.intValue(), 1 == num2.intValue());
        return (iColorUtilsCompanion == 90 || iColorUtilsCompanion == 270) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    static int FlutterError(Size size) {
        return size.getWidth() * size.getHeight();
    }

    private static boolean ColorUtilsCompanion(int i, int i2, Rational rational) {
        Preconditions.ColorUtils(i2 % 16 == 0);
        double numerator = ((double) (i * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i2 + (-16))) && numerator < ((double) (i2 + 16));
    }

    static Map<Rational, List<Size>> ColorUtils(List<Size> list) {
        boolean zColorUtilsCompanion;
        HashMap map = new HashMap();
        map.put(IsEnabledMessageCompanion, new ArrayList());
        map.put(FlutterError, new ArrayList());
        for (Size size : list) {
            Rational rational = null;
            for (Rational rational2 : map.keySet()) {
                if (rational2 != null) {
                    if (!rational2.equals(new Rational(size.getWidth(), size.getHeight()))) {
                        int width = size.getWidth() * size.getHeight();
                        Size size2 = IsEnabledMessage;
                        if (width >= size2.getWidth() * size2.getHeight()) {
                            int width2 = size.getWidth();
                            int height = size.getHeight();
                            Rational rational3 = new Rational(rational2.getDenominator(), rational2.getNumerator());
                            int i = width2 % 16;
                            if (i != 0 || height % 16 != 0) {
                                if (i == 0) {
                                    zColorUtilsCompanion = ColorUtilsCompanion(height, width2, rational2);
                                } else if (height % 16 == 0) {
                                    zColorUtilsCompanion = ColorUtilsCompanion(width2, height, rational3);
                                }
                                if (zColorUtilsCompanion) {
                                }
                            } else if (ColorUtilsCompanion(Math.max(0, height - 16), width2, rational2) || ColorUtilsCompanion(Math.max(0, width2 - 16), height, rational3)) {
                            }
                        }
                    }
                    List list2 = (List) map.get(rational2);
                    if (!list2.contains(size)) {
                        list2.add(size);
                    }
                    rational = rational2;
                }
            }
            if (rational == null) {
                map.put(new Rational(size.getWidth(), size.getHeight()), new ArrayList(Collections.singleton(size)));
            }
        }
        return map;
    }

    static void FlutterError(List<Size> list, Size size) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            int i4 = i;
            i = i3;
            if (i >= list.size()) {
                break;
            }
            Size size2 = list.get(i);
            if (size2.getWidth() < size.getWidth() || size2.getHeight() < size.getHeight()) {
                break;
            }
            if (i4 >= 0) {
                arrayList.add(list.get(i4));
            }
            i2 = i + 1;
        }
        list.removeAll(arrayList);
    }

    static List<List<Size>> IsEnabledMessageCompanion(List<List<Size>> list) {
        Iterator<List<Size>> it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= it.next().size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / list.get(0).size();
        int i2 = size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            List<Size> list2 = list.get(i3);
            for (int i4 = 0; i4 < size; i4++) {
                ((List) arrayList.get(i4)).add(list2.get((i4 % i2) / size2));
            }
            if (i3 < list.size() - 1) {
                i2 = size2;
                size2 /= list.get(i3 + 1).size();
            }
        }
        return arrayList;
    }

    final Size[] FlutterError(Size[] sizeArr, int i) {
        List<Size> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        arrayList.removeAll(listIsEnabledMessageCompanion);
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    final Size[] ColorUtilsCompanion(int i) {
        Size[] sizeArr = this.ICustomTabsCallback_Parcel.get(Integer.valueOf(i));
        if (sizeArr != null) {
            return sizeArr;
        }
        Size[] sizeArrFlutterError = FlutterError(i);
        this.ICustomTabsCallback_Parcel.put(Integer.valueOf(i), sizeArrFlutterError);
        return sizeArrFlutterError;
    }

    private Size[] FlutterError(int i) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.ToggleMessage.IsEnabledMessageCompanion(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
        }
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null) {
            StringBuilder sb = new StringBuilder("Can not get supported output size for the format: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        Size[] sizeArrFlutterError = FlutterError(outputSizes, i);
        Arrays.sort(sizeArrFlutterError, new CompareSizesByArea((byte) 0));
        return sizeArrFlutterError;
    }

    private Size ColorUtilsCompanion() {
        Size size = ArtificialStackFrames;
        try {
            int i = Integer.parseInt(this.WakelockPlusApi);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i, 8)) {
                size = WakelockPlusApiCodec;
            } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i, 6)) {
                size = WakelockPlusApiCompanioncodec2;
            } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i, 5)) {
                size = WakelockPlusApiCompanionExternalSyntheticLambda0;
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(i, 4);
            }
            return size;
        } catch (NumberFormatException unused) {
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.ToggleMessage.IsEnabledMessageCompanion(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap == null) {
                throw new IllegalArgumentException("Can not retrieve SCALER_STREAM_CONFIGURATION_MAP");
            }
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
            if (outputSizes == null) {
                return ArtificialStackFrames;
            }
            Arrays.sort(outputSizes, new CompareSizesByArea((byte) 0));
            for (Size size2 : outputSizes) {
                int width = size2.getWidth();
                Size size3 = WakelockPlusApiCompanioncodec2;
                if (width <= size3.getWidth() && size2.getHeight() <= size3.getHeight()) {
                    return size2;
                }
            }
            return ArtificialStackFrames;
        }
    }

    private List<Size> IsEnabledMessageCompanion(int i) {
        List<Size> listColorUtilsCompanion = this.CoroutineDebuggingKt.get(Integer.valueOf(i));
        if (listColorUtilsCompanion == null) {
            ExcludedSupportedSizesContainer excludedSupportedSizesContainer = this._BOUNDARY;
            if (((ExcludedSupportedSizesQuirk) DeviceQuirks.ColorUtilsCompanion(ExcludedSupportedSizesQuirk.class)) == null) {
                listColorUtilsCompanion = new ArrayList<>();
            } else {
                listColorUtilsCompanion = ExcludedSupportedSizesQuirk.ColorUtilsCompanion(excludedSupportedSizesContainer.ColorUtils, i);
            }
            this.CoroutineDebuggingKt.put(Integer.valueOf(i), listColorUtilsCompanion);
        }
        return listColorUtilsCompanion;
    }

    static final class CompareSizesByArea implements Comparator<Size> {
        private boolean FlutterError = false;

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Size size, Size size2) {
            Size size3 = size;
            Size size4 = size2;
            int iSignum = Long.signum((((long) size3.getWidth()) * ((long) size3.getHeight())) - (((long) size4.getWidth()) * ((long) size4.getHeight())));
            return this.FlutterError ? iSignum * (-1) : iSignum;
        }

        CompareSizesByArea() {
        }

        CompareSizesByArea(byte b) {
        }
    }

    static final class CompareAspectRatiosByDistanceToTargetRatio implements Comparator<Rational> {
        private Rational FlutterError;

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Rational rational, Rational rational2) {
            Rational rational3 = rational;
            Rational rational4 = rational2;
            if (rational3.equals(rational4)) {
                return 0;
            }
            return (int) Math.signum(Math.abs(rational3.floatValue() - this.FlutterError.floatValue()) - Math.abs(rational4.floatValue() - this.FlutterError.floatValue()));
        }

        CompareAspectRatiosByDistanceToTargetRatio(Rational rational) {
            this.FlutterError = rational;
        }
    }
}
