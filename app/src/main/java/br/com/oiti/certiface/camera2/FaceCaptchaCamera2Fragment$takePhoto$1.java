package br.com.oiti.certiface.camera2;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import br.com.oiti.certiface.DebugHelper;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/oiti/certiface/camera2/FaceCaptchaCamera2Fragment$takePhoto$1;", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "Landroid/hardware/camera2/CameraCaptureSession;", "p0", "Landroid/hardware/camera2/CaptureRequest;", "p1", "Landroid/hardware/camera2/TotalCaptureResult;", "p2", "", "onCaptureCompleted", "(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/TotalCaptureResult;)V"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaCamera2Fragment$takePhoto$1 extends CameraCaptureSession.CaptureCallback {
    final /* synthetic */ Function1 ColorUtils;
    final /* synthetic */ Function1 FlutterError;
    final /* synthetic */ FaceCaptchaCamera2Fragment IsEnabledMessage;

    FaceCaptchaCamera2Fragment$takePhoto$1(FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment, Function1 function1, Function1 function12) {
        this.IsEnabledMessage = faceCaptchaCamera2Fragment;
        this.FlutterError = function1;
        this.ColorUtils = function12;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession p0, CaptureRequest p1, TotalCaptureResult p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        super.onCaptureCompleted(p0, p1, p2);
        final Long l = (Long) p2.get(CaptureResult.SENSOR_TIMESTAMP);
        String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
        DebugHelper.Companion companion = DebugHelper.INSTANCE;
        DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
        StringBuilder sb = new StringBuilder("Capture result received: ");
        sb.append(l);
        String string = sb.toString();
        Intrinsics.checkNotNullParameter(string, "");
        debugHelperFlutterError.IsEnabledMessage(string);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Runnable runnable = new Runnable() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$takePhoto$1$onCaptureCompleted$timeoutRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                booleanRef.element = true;
                StringBuilder sb2 = new StringBuilder("Image dequeuing took too long for ");
                sb2.append(l);
                TimeoutException timeoutException = new TimeoutException(sb2.toString());
                timeoutException.printStackTrace();
                this.IsEnabledMessageCompanion.FlutterError.invoke(timeoutException);
            }
        };
        this.IsEnabledMessage.Messages_gKt.postDelayed(runnable, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        while (!booleanRef.element) {
            try {
                String unused2 = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                DebugHelper.Companion companion2 = DebugHelper.INSTANCE;
                DebugHelper debugHelperFlutterError2 = DebugHelper.Companion.FlutterError();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Trying to dequeue image for ");
                sb2.append(l);
                String string2 = sb2.toString();
                Intrinsics.checkNotNullParameter(string2, "");
                debugHelperFlutterError2.IsEnabledMessage(string2);
                Image image = (Image) this.IsEnabledMessage.WakelockPlusApi.take();
                Intrinsics.checkNotNullExpressionValue(image, "");
                long timestamp = image.getTimestamp();
                if (l != null && timestamp == l.longValue()) {
                    String unused3 = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                    image.getTimestamp();
                    DebugHelper.Companion companion3 = DebugHelper.INSTANCE;
                    DebugHelper debugHelperFlutterError3 = DebugHelper.Companion.FlutterError();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Matching image dequeued: ");
                    sb3.append(image.getTimestamp());
                    String string3 = sb3.toString();
                    Intrinsics.checkNotNullParameter(string3, "");
                    debugHelperFlutterError3.IsEnabledMessage(string3);
                    this.IsEnabledMessage.Messages_gKt.removeCallbacks(runnable);
                    Image.Plane plane = image.getPlanes()[0];
                    Intrinsics.checkNotNullExpressionValue(plane, "");
                    ByteBuffer buffer = plane.getBuffer();
                    byte[] bArr = new byte[buffer.capacity()];
                    buffer.get(bArr);
                    image.close();
                    this.ColorUtils.invoke(bArr);
                    return;
                }
                String unused4 = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                image.getTimestamp();
                DebugHelper.Companion companion4 = DebugHelper.INSTANCE;
                DebugHelper debugHelperFlutterError4 = DebugHelper.Companion.FlutterError();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Image unmatched ");
                sb4.append(image.getTimestamp());
                String string4 = sb4.toString();
                Intrinsics.checkNotNullParameter(string4, "");
                debugHelperFlutterError4.IsEnabledMessage(string4);
                image.close();
            } catch (Exception e) {
                e.printStackTrace();
                this.IsEnabledMessage.Messages_gKt.removeCallbacks(runnable);
                this.FlutterError.invoke(e);
                return;
            }
        }
    }
}
