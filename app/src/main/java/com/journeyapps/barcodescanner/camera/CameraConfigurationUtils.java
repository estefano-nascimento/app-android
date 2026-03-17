package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import android.hardware.Camera;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class CameraConfigurationUtils {
    private static final Pattern FlutterError = Pattern.compile(Global.SEMICOLON);

    private CameraConfigurationUtils() {
    }

    public static void ColorUtils(Camera.Parameters parameters, CameraSettings.FocusMode focusMode, boolean z) {
        String strIsEnabledMessageCompanion;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z || focusMode == CameraSettings.FocusMode.AUTO) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFocusModes, TtmlNode.TEXT_EMPHASIS_AUTO);
        } else if (focusMode == CameraSettings.FocusMode.CONTINUOUS) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFocusModes, "continuous-picture", "continuous-video", TtmlNode.TEXT_EMPHASIS_AUTO);
        } else if (focusMode == CameraSettings.FocusMode.INFINITY) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFocusModes, "infinity");
        } else {
            strIsEnabledMessageCompanion = focusMode == CameraSettings.FocusMode.MACRO ? IsEnabledMessageCompanion(supportedFocusModes, "macro") : null;
        }
        if (!z && strIsEnabledMessageCompanion == null) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFocusModes, "macro", "edof");
        }
        if (strIsEnabledMessageCompanion == null || strIsEnabledMessageCompanion.equals(parameters.getFocusMode())) {
            return;
        }
        parameters.setFocusMode(strIsEnabledMessageCompanion);
    }

    public static void IsEnabledMessageCompanion(Camera.Parameters parameters, boolean z) {
        String strIsEnabledMessageCompanion;
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFlashModes, "torch", "on");
        } else {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion(supportedFlashModes, "off");
        }
        if (strIsEnabledMessageCompanion == null || strIsEnabledMessageCompanion.equals(parameters.getFlashMode())) {
            return;
        }
        parameters.setFlashMode(strIsEnabledMessageCompanion);
    }

    public static void IsEnabledMessage(Camera.Parameters parameters, boolean z) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            return;
        }
        if (exposureCompensationStep > 0.0f) {
            int iMax = Math.max(Math.min(Math.round((z ? 0.0f : 1.5f) / exposureCompensationStep), maxExposureCompensation), minExposureCompensation);
            if (parameters.getExposureCompensation() != iMax) {
                parameters.setExposureCompensation(iMax);
            }
        }
    }

    public static void FlutterError(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() > 0) {
            FlutterError(parameters.getFocusAreas());
            List<Camera.Area> listSingletonList = Collections.singletonList(new Camera.Area(new Rect(-400, -400, 400, 400), 1));
            FlutterError(listSingletonList);
            parameters.setFocusAreas(listSingletonList);
        }
    }

    public static void IsEnabledMessage(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() > 0) {
            parameters.getMeteringAreas();
            List<Camera.Area> listSingletonList = Collections.singletonList(new Camera.Area(new Rect(-400, -400, 400, 400), 1));
            FlutterError(listSingletonList);
            parameters.setMeteringAreas(listSingletonList);
        }
    }

    public static void ToggleMessage(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported() || parameters.getVideoStabilization()) {
            return;
        }
        parameters.setVideoStabilization(true);
    }

    public static void ColorUtils(Camera.Parameters parameters) {
        String strIsEnabledMessageCompanion;
        if ("barcode".equals(parameters.getSceneMode()) || (strIsEnabledMessageCompanion = IsEnabledMessageCompanion(parameters.getSupportedSceneModes(), "barcode")) == null) {
            return;
        }
        parameters.setSceneMode(strIsEnabledMessageCompanion);
    }

    public static void ColorUtilsCompanion(Camera.Parameters parameters) {
        String strIsEnabledMessageCompanion;
        if ("negative".equals(parameters.getColorEffect()) || (strIsEnabledMessageCompanion = IsEnabledMessageCompanion(parameters.getSupportedColorEffects(), "negative")) == null) {
            return;
        }
        parameters.setColorEffect(strIsEnabledMessageCompanion);
    }

    private static String IsEnabledMessageCompanion(Collection<String> collection, String... strArr) {
        Arrays.toString(strArr);
        if (collection == null) {
            return null;
        }
        for (String str : strArr) {
            if (collection.contains(str)) {
                return str;
            }
        }
        return null;
    }

    private static String FlutterError(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }

    public static void IsEnabledMessageCompanion(Camera.Parameters parameters) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
            Iterator<int[]> it = supportedPreviewFpsRange.iterator();
            while (it.hasNext()) {
                Arrays.toString(it.next());
                it.hasNext();
            }
        }
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it2 = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            int i = next[0];
            int i2 = next[1];
            if (i >= 10000 && i2 <= 20000) {
                break;
            }
        }
        if (next != null) {
            int[] iArr = new int[2];
            parameters.getPreviewFpsRange(iArr);
            if (Arrays.equals(iArr, next)) {
                Arrays.toString(next);
            } else {
                Arrays.toString(next);
                parameters.setPreviewFpsRange(next[0], next[1]);
            }
        }
    }
}
