package br.com.oiti.certiface.challenge.camera;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import br.com.oiti.certiface.FaceCaptchaActivity;
import br.com.oiti.certiface.FaceCaptchaFragment;
import br.com.oiti.certiface.R;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/oiti/certiface/challenge/camera/CameraPreview;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Landroid/content/Context;", "p0", "Landroid/hardware/Camera;", "p1", "<init>", "(Landroid/content/Context;Landroid/hardware/Camera;)V", "Landroid/view/SurfaceHolder;", "", "p2", "p3", "", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "surfaceDestroyed", "IsEnabledMessageCompanion", "Landroid/hardware/Camera;", "ColorUtils", "Companion"}, k = 1, mv = {1, 4, 2})
public final class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {
    private static final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Camera ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPreview(Context context, Camera camera) {
        super(context);
        Intrinsics.checkNotNullParameter(camera, "");
        this.ColorUtils = camera;
        getHolder().addCallback(this);
        getHolder().setType(3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            this.ColorUtils.setPreviewDisplay(p0);
            this.ColorUtils.startPreview();
        } catch (IOException e) {
            e.getMessage();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getSurface() == null) {
            return;
        }
        try {
            this.ColorUtils.stopPreview();
        } catch (Exception unused) {
        }
        try {
            Camera camera = this.ColorUtils;
            Camera.Parameters parameters = camera.getParameters();
            Object systemService = getContext().getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            Context context = getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.oiti.certiface.FaceCaptchaActivity");
            }
            FaceCaptchaActivity faceCaptchaActivity = (FaceCaptchaActivity) context;
            defaultDisplay.getRealSize(point);
            Intrinsics.checkNotNullExpressionValue(parameters, "");
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            Intrinsics.checkNotNullExpressionValue(supportedPreviewSizes, "");
            int i2 = point.x;
            int i3 = point.y;
            double d = ((double) i2) / ((double) i3);
            Camera.Size size = null;
            double dAbs = Double.MAX_VALUE;
            for (Camera.Size size2 : supportedPreviewSizes) {
                try {
                    Camera camera2 = camera;
                    Camera.Parameters parameters2 = parameters;
                    if (Math.abs((((double) size2.width) / ((double) size2.height)) - d) > 0.1d || Math.abs(size2.height - i3) >= dAbs) {
                        parameters = parameters2;
                        camera = camera2;
                    } else {
                        parameters = parameters2;
                        dAbs = Math.abs(size2.height - i3);
                        size = size2;
                        camera = camera2;
                    }
                } catch (Exception e) {
                    e = e;
                    e.getMessage();
                    return;
                }
            }
            Camera camera3 = camera;
            Camera.Parameters parameters3 = parameters;
            if (size == null) {
                double dAbs2 = Double.MAX_VALUE;
                for (Camera.Size size3 : supportedPreviewSizes) {
                    if (Math.abs(size3.height - i3) < dAbs2) {
                        dAbs2 = Math.abs(size3.height - i3);
                        size = size3;
                    }
                }
            }
            Intrinsics.checkNotNull(size);
            double d2 = ((double) size.width) / ((double) size.height);
            FaceCaptchaFragment faceCaptchaFragment = faceCaptchaActivity.IsEnabledMessageCompanion;
            if (faceCaptchaFragment != null) {
                if (FaceCaptchaFragment.FlutterError(d2)) {
                    Point pointToggleMessageCompanion = faceCaptchaFragment.ToggleMessageCompanion();
                    FrameLayout frameLayout = (FrameLayout) faceCaptchaFragment.FlutterError(R.id.ColorUtils);
                    Intrinsics.checkNotNullExpressionValue(frameLayout, "");
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int i4 = 0;
                    boolean z = p3 > p2;
                    if (z) {
                        int i5 = pointToggleMessageCompanion.y;
                        i = 0;
                    } else {
                        i = pointToggleMessageCompanion.x;
                    }
                    if (z) {
                        i4 = pointToggleMessageCompanion.x;
                    } else {
                        int i6 = pointToggleMessageCompanion.y;
                    }
                    if (z) {
                        int i7 = ((((int) (((double) p3) / d2)) - i4) / 2) * (-1);
                        marginLayoutParams.leftMargin = i7;
                        marginLayoutParams.rightMargin = i7;
                    } else {
                        int i8 = ((((int) (((double) p2) / d2)) - i) / 2) * (-1);
                        marginLayoutParams.topMargin = i8;
                        marginLayoutParams.bottomMargin = i8;
                    }
                } else {
                    FrameLayout frameLayout2 = (FrameLayout) faceCaptchaFragment.FlutterError(R.id.ColorUtils);
                    Intrinsics.checkNotNullExpressionValue(frameLayout2, "");
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    Point pointToggleMessageCompanion2 = faceCaptchaFragment.ToggleMessageCompanion();
                    int i9 = p3 - pointToggleMessageCompanion2.y;
                    int i10 = p2 - pointToggleMessageCompanion2.x;
                    if (i9 < 0) {
                        marginLayoutParams.bottomMargin = i9;
                    }
                    if (i10 < 0) {
                        int i11 = i10 / 2;
                        marginLayoutParams.leftMargin = i11;
                        marginLayoutParams.rightMargin = i11;
                    }
                }
                FrameLayout frameLayout3 = (FrameLayout) faceCaptchaFragment.FlutterError(R.id.ColorUtils);
                Intrinsics.checkNotNullExpressionValue(frameLayout3, "");
                frameLayout3.setLayoutParams(marginLayoutParams);
            }
            parameters3.setPreviewSize(size.width, size.height);
            camera3.setParameters(parameters3);
            this.ColorUtils.setPreviewDisplay(p0);
            this.ColorUtils.startPreview();
        } catch (Exception e2) {
            e = e2;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        ColorUtilsCompanion = companion.getClass().getName();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
