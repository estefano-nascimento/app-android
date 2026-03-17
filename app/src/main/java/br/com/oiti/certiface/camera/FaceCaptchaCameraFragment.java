package br.com.oiti.certiface.camera;

import android.hardware.Camera;
import android.view.View;
import br.com.oiti.certiface.FaceCaptchaFragment;
import br.com.oiti.certiface.challenge.camera.CameraPreview;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\u0003J;\u0010\b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0016\u0010\u0012\u001a\u0012\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\b\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/oiti/certiface/camera/FaceCaptchaCameraFragment;", "Lbr/com/oiti/certiface/FaceCaptchaFragment;", "<init>", "()V", "Landroid/view/View;", "Messages_gKt", "()Landroid/view/View;", "", "IsEnabledMessage", "()I", "", "onResume", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/Function1;", "", "p0", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p1", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/hardware/Camera;", "ColorUtils", "Landroid/hardware/Camera;", "ColorUtilsCompanion", "Ljava/lang/Integer;", "FlutterError", "Landroid/hardware/Camera$CameraInfo;", "IsEnabledMessageCompanion", "Landroid/hardware/Camera$CameraInfo;", "Lbr/com/oiti/certiface/challenge/camera/CameraPreview;", "ToggleMessageCompanion", "Lbr/com/oiti/certiface/challenge/camera/CameraPreview;", "Companion_"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaCameraFragment extends FaceCaptchaFragment {
    private static final String FlutterError = "FaceCaptchaCameraFragment";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Camera IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Integer FlutterError;
    private HashMap IsEnabledMessage;
    private final Camera.CameraInfo IsEnabledMessageCompanion = new Camera.CameraInfo();

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private CameraPreview ColorUtils;

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final View Messages_gKt() {
        return this.ColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    @Override // br.com.oiti.certiface.FaceCaptchaFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onResume() {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.oiti.certiface.camera.FaceCaptchaCameraFragment.onResume():void");
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessage(final Function1<? super byte[], Unit> p0, Function1<? super Exception, Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Camera camera = this.IsEnabledMessage;
        if (camera != null) {
            camera.takePicture(null, null, new Camera.PictureCallback() { // from class: br.com.oiti.certiface.camera.FaceCaptchaCameraFragment$takePicture$1
                @Override // android.hardware.Camera.PictureCallback
                public final void onPictureTaken(byte[] bArr, Camera camera2) {
                    Function1 function1 = p0;
                    Intrinsics.checkNotNullExpressionValue(bArr, "");
                    function1.invoke(bArr);
                }
            });
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final int IsEnabledMessage() {
        return this.IsEnabledMessageCompanion.orientation;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Camera camera = this.IsEnabledMessage;
        if (camera != null) {
            camera.release();
        }
        this.IsEnabledMessage = null;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        HashMap map = this.IsEnabledMessage;
        if (map != null) {
            map.clear();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final View FlutterError(int i) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = new HashMap();
        }
        View view = (View) this.IsEnabledMessage.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewFindViewById = view2.findViewById(i);
        this.IsEnabledMessage.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final void WakelockPlusApi() {
        HashMap map = this.IsEnabledMessage;
        if (map != null) {
            map.clear();
        }
    }
}
