package com.tencent.youtu.sdkkitframework.common;

import android.content.Context;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.text.TextUtils;
import android.view.WindowManager;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class YtCameraSetting {
    public static final String TAG = "YtCameraSetting";
    public static int customFPS = 15000;
    public static int mCameraFacing = 1;
    public static int mDesiredPreviewHeight = 480;
    public static int mDesiredPreviewWidth = 640;
    public static int mRotate;

    public static int chooseFixedPreviewFps(Camera.Parameters parameters, int i) {
        int i2;
        Iterator<int[]> it = parameters.getSupportedPreviewFpsRange().iterator();
        while (true) {
            if (!it.hasNext()) {
                int[] iArr = new int[2];
                parameters.getPreviewFpsRange(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                if (i3 != i4) {
                    if (i > i4) {
                        i = i4;
                    }
                    if (i >= i3) {
                        i3 = i;
                    }
                }
                String str = parameters.get("preview-frame-rate-values");
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = new StringBuilder("");
                    sb.append(i3 / 1000);
                    if (!str.contains(sb.toString())) {
                        String[] strArrSplit = str.split(",");
                        for (String str2 : strArrSplit) {
                            int i5 = Integer.parseInt(str2) * 1000;
                            if (i3 < i5) {
                                parameters.setPreviewFrameRate(i5 / 1000);
                                return i5;
                            }
                        }
                        if (strArrSplit.length > 0 && i3 > (i2 = Integer.parseInt(strArrSplit[strArrSplit.length - 1]) * 1000)) {
                            i3 = i2;
                        }
                    }
                }
                parameters.setPreviewFrameRate(i3 / 1000);
                return i3;
            }
            int[] next = it.next();
            String str3 = TAG;
            StringBuilder sb2 = new StringBuilder("entry: ");
            sb2.append(next[0]);
            sb2.append(" - ");
            sb2.append(next[1]);
            YtLogger.d(str3, sb2.toString());
            int i6 = next[0];
            int i7 = next[1];
            if (i6 == i7 && i6 == i) {
                parameters.setPreviewFpsRange(i6, i7);
                StringBuilder sb3 = new StringBuilder("use preview fps range: ");
                sb3.append(next[0]);
                sb3.append(" ");
                sb3.append(next[1]);
                YtLogger.d(str3, sb3.toString());
                return next[0];
            }
        }
    }

    public static Camera.Size getOptimalPreviewSize(List<Camera.Size> list, int i, int i2) {
        Camera.Size size = null;
        if (list == null) {
            return null;
        }
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        double d = ((double) iMax) / ((double) iMin);
        String str = TAG;
        StringBuilder sb = new StringBuilder("sizes size=");
        sb.append(list.size());
        YtLogger.d(str, sb.toString());
        double dAbs = Double.MAX_VALUE;
        double dAbs2 = Double.MAX_VALUE;
        for (Camera.Size size2 : list) {
            if (Math.abs((((double) size2.width) / ((double) size2.height)) - d) <= 0.001d && Math.abs(size2.height - iMin) < dAbs2) {
                dAbs2 = Math.abs(size2.height - iMin);
                size = size2;
            }
        }
        if (size == null) {
            YtLogger.d(TAG, "No preview size match the aspect ratio");
            for (Camera.Size size3 : list) {
                if (Math.abs(size3.height - iMin) < dAbs) {
                    dAbs = Math.abs(size3.height - iMin);
                    size = size3;
                }
            }
        }
        return size;
    }

    public static int getRotate(Context context, int i, int i2) {
        return getRotateTag(getVideoRotate(context, i), i2);
    }

    public static int getRotateTag(int i, int i2) {
        int i3;
        if (i == 90) {
            i3 = 7;
        } else if (i == 180) {
            i3 = 3;
        } else if (i == 270) {
            i3 = 5;
        } else {
            String str = TAG;
            StringBuilder sb = new StringBuilder("camera rotate not 90degree or 180degree, input: ");
            sb.append(i);
            YtLogger.i(str, sb.toString());
            i3 = 1;
        }
        return i2 != 1 ? transBackFacingCameraRatateTag(i3) : i3;
    }

    public static int getVideoRotate(Context context, int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        int i2 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        int i3 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i2) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS)) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS : ((cameraInfo.orientation - i2) + SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
        String str = TAG;
        StringBuilder sb = new StringBuilder("debug camera orientation is ");
        sb.append(cameraInfo.orientation);
        sb.append(" ui degrees is ");
        sb.append(i2);
        YtLogger.i(str, sb.toString());
        return i3;
    }

    public static int initCamera(Context context, Camera camera, int i) {
        return initCamera(context, camera, i, 4, false);
    }

    public static void setVideoSize(Camera.Parameters parameters, CamcorderProfile camcorderProfile) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (parameters.getSupportedVideoSizes() == null) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("video size from profile is : ");
            sb.append(camcorderProfile.videoFrameWidth);
            sb.append(" ");
            sb.append(camcorderProfile.videoFrameHeight);
            YtLogger.d(str, sb.toString());
            if (getOptimalPreviewSize(supportedPreviewSizes, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight) == null) {
                YtLogger.d(str, "do not find proper preview size, use default");
                camcorderProfile.videoFrameWidth = 640;
                camcorderProfile.videoFrameHeight = 480;
            }
        }
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        if (supportedVideoSizes != null) {
            boolean z = false;
            for (int i = 0; i < supportedVideoSizes.size(); i++) {
                Camera.Size size = supportedVideoSizes.get(i);
                if (size.width == camcorderProfile.videoFrameWidth && size.height == camcorderProfile.videoFrameHeight) {
                    z = true;
                }
            }
            if (!z) {
                camcorderProfile.videoFrameWidth = 640;
                camcorderProfile.videoFrameHeight = 480;
            }
        }
        String str2 = TAG;
        StringBuilder sb2 = new StringBuilder("select video size camcorderProfile:");
        sb2.append(camcorderProfile.videoFrameWidth);
        sb2.append("x");
        sb2.append(camcorderProfile.videoFrameHeight);
        YtLogger.d(str2, sb2.toString());
    }

    public static int transBackFacingCameraRatateTag(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 5) {
            return 8;
        }
        if (i == 6) {
            return 7;
        }
        if (i == 7) {
            return 6;
        }
        if (i == 8) {
            return 5;
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder("[YtCameraSetting.transBackFacingCameraRatateTag] unsurported rotateTag: ");
        sb.append(i);
        YtLogger.w(str, sb.toString(), null);
        return 0;
    }

    public static int initCamera(Context context, Camera camera, int i, int i2) {
        return initCamera(context, camera, i, i2, false);
    }

    /* JADX WARN: Finally extract failed */
    public static int initCamera(Context context, Camera camera, int i, int i2, boolean z) {
        CamcorderProfile camcorderProfile;
        mDesiredPreviewWidth = 640;
        mDesiredPreviewHeight = 480;
        try {
            Camera.Parameters parameters = camera.getParameters();
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            for (int i3 = 0; i3 < supportedFocusModes.size(); i3++) {
                String str = TAG;
                StringBuilder sb = new StringBuilder("suporrtedFocusModes ");
                sb.append(i3);
                sb.append(" :");
                sb.append(supportedFocusModes.get(i3));
                YtLogger.v(str, sb.toString());
            }
            if (supportedFocusModes.indexOf("continuous-video") >= 0) {
                parameters.setFocusMode("continuous-video");
                YtLogger.d(TAG, "set camera focus mode continuous video");
            } else if (supportedFocusModes.indexOf(TtmlNode.TEXT_EMPHASIS_AUTO) >= 0) {
                parameters.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
                YtLogger.d(TAG, "set camera focus mode auto");
            } else {
                YtLogger.d(TAG, "NOT set camera focus mode");
            }
            try {
                try {
                    camera.setParameters(parameters);
                } catch (Exception e) {
                    YtLogger.e(TAG, "Camera.setParameters.setPreviewSize failed!!: ", e);
                }
                Camera.Parameters parameters2 = camera.getParameters();
                int videoRotate = getVideoRotate(context, i);
                camera.setDisplayOrientation(videoRotate);
                String str2 = TAG;
                StringBuilder sb2 = new StringBuilder("videoOrietation is");
                sb2.append(videoRotate);
                YtLogger.d(str2, sb2.toString());
                if (CamcorderProfile.hasProfile(i, i2)) {
                    camcorderProfile = CamcorderProfile.get(i, i2);
                    StringBuilder sb3 = new StringBuilder("custom camcorderProfile:");
                    sb3.append(camcorderProfile.videoFrameWidth);
                    sb3.append("x");
                    sb3.append(camcorderProfile.videoFrameHeight);
                    YtLogger.d(str2, sb3.toString());
                } else if (CamcorderProfile.hasProfile(i, 4)) {
                    camcorderProfile = CamcorderProfile.get(i, 4);
                    StringBuilder sb4 = new StringBuilder("480P camcorderProfile:");
                    sb4.append(camcorderProfile.videoFrameWidth);
                    sb4.append("x");
                    sb4.append(camcorderProfile.videoFrameHeight);
                    YtLogger.d(str2, sb4.toString());
                } else if (CamcorderProfile.hasProfile(i, 5)) {
                    camcorderProfile = CamcorderProfile.get(i, 5);
                    StringBuilder sb5 = new StringBuilder("720P camcorderProfile:");
                    sb5.append(camcorderProfile.videoFrameWidth);
                    sb5.append("x");
                    sb5.append(camcorderProfile.videoFrameHeight);
                    YtLogger.d(str2, sb5.toString());
                } else {
                    camcorderProfile = CamcorderProfile.get(i, 1);
                    StringBuilder sb6 = new StringBuilder("High camcorderProfile:");
                    sb6.append(camcorderProfile.videoFrameWidth);
                    sb6.append("x");
                    sb6.append(camcorderProfile.videoFrameHeight);
                    YtLogger.d(str2, sb6.toString());
                }
                List<Camera.Size> supportedPictureSizes = camera.getParameters().getSupportedPictureSizes();
                List<Camera.Size> supportedPreviewSizes = camera.getParameters().getSupportedPreviewSizes();
                for (int i4 = 0; i4 < supportedPictureSizes.size(); i4++) {
                    Camera.Size size = supportedPictureSizes.get(i4);
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(size.width);
                    sb7.append(" x ");
                    sb7.append(size.height);
                    YtLogger.d("pictureSize", sb7.toString());
                }
                for (int i5 = 0; i5 < supportedPreviewSizes.size(); i5++) {
                    Camera.Size size2 = supportedPreviewSizes.get(i5);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(size2.width);
                    sb8.append(" x ");
                    sb8.append(size2.height);
                    YtLogger.d("previewSize", sb8.toString());
                }
                setVideoSize(parameters2, camcorderProfile);
                if (z) {
                    mDesiredPreviewWidth = camcorderProfile.videoFrameWidth;
                    mDesiredPreviewHeight = camcorderProfile.videoFrameHeight;
                }
                String str3 = TAG;
                StringBuilder sb9 = new StringBuilder("mDesiredPreviewWidth: ");
                sb9.append(mDesiredPreviewWidth);
                sb9.append(", mDesiredPreviewHeight: ");
                sb9.append(mDesiredPreviewHeight);
                YtLogger.d(str3, sb9.toString());
                parameters2.setPreviewSize(mDesiredPreviewWidth, mDesiredPreviewHeight);
                parameters2.setPreviewFormat(17);
                try {
                    camera.setParameters(parameters2);
                } catch (Exception e2) {
                    YtLogger.e(TAG, "Camera.setParameters.setPreviewSize failed!!: ", e2);
                }
                Camera.Parameters parameters3 = camera.getParameters();
                int iChooseFixedPreviewFps = chooseFixedPreviewFps(parameters3, customFPS);
                String str4 = TAG;
                StringBuilder sb10 = new StringBuilder("choose camera fps is : ");
                sb10.append(iChooseFixedPreviewFps);
                YtLogger.d(str4, sb10.toString());
                try {
                    camera.setParameters(parameters3);
                } catch (Exception e3) {
                    YtLogger.e(TAG, "Camera.setParameters.preview fps failed!!: ", e3);
                }
                Camera.Parameters parameters4 = camera.getParameters();
                int[] iArr = new int[2];
                parameters4.getPreviewFpsRange(iArr);
                int previewFrameRate = parameters4.getPreviewFrameRate();
                String str5 = TAG;
                StringBuilder sb11 = new StringBuilder("after set parameters getPreviewFpsRange=");
                sb11.append(iArr[0]);
                sb11.append(Global.HYPHEN);
                sb11.append(iArr[1]);
                sb11.append(" ;after set parameter fps=");
                sb11.append(previewFrameRate);
                YtLogger.d(str5, sb11.toString());
                Camera.Size previewSize = parameters4.getPreviewSize();
                StringBuilder sb12 = new StringBuilder("camera preview size is ");
                sb12.append(previewSize.width);
                sb12.append(" ");
                sb12.append(previewSize.height);
                YtLogger.d(str5, sb12.toString());
                return 0;
            } catch (Throwable th) {
                camera.getParameters();
                throw th;
            }
        } catch (Exception e4) {
            YtLogger.e(TAG, "get camera parameters failed. 1. Check Camera.getParameters() interface. 2. Get logs for more detail.", e4);
            return 1;
        }
    }

    public static void setCustomFPS(int i) {
        customFPS = i;
    }

    public static void setCameraRotate(int i) {
        mRotate = i;
    }

    public static void setCameraFacing(int i) {
        mCameraFacing = i;
    }

    public static int getDesiredPreviewWidth() {
        return mDesiredPreviewWidth;
    }

    public static int getDesiredPreviewHeight() {
        return mDesiredPreviewHeight;
    }
}
