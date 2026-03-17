package br.com.xpinc.mobile.facialbiometrics.processor.facetec.colors;

import android.content.Context;
import br.com.xpinc.mobile.facialbiometrics.R;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecCustomization;
import com.google.android.gms.common.ConnectionResult;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/processor/facetec/colors/FacetecTheme;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lcom/facetec/sdk/FaceTecCustomization;", "ColorUtils", "(Landroid/content/Context;)Lcom/facetec/sdk/FaceTecCustomization;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacetecTheme {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static FaceTecCustomization ColorUtils(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FaceTecCustomization faceTecCustomization = new FaceTecCustomization();
        int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.FlutterError);
        int iIsEnabledMessageCompanion2 = ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.IsEnabledMessageCompanion);
        int iIsEnabledMessageCompanion3 = ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.ColorUtils);
        int iIsEnabledMessageCompanion4 = ContextExtensionKt.IsEnabledMessageCompanion(p0, R.attr.IsEnabledMessage);
        faceTecCustomization.getOverlayCustomization().backgroundColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getOverlayCustomization().showBrandingImage = true;
        faceTecCustomization.getOverlayCustomization().brandingImage = R.drawable.FlutterError;
        faceTecCustomization.getGuidanceCustomization().backgroundColors = iIsEnabledMessageCompanion;
        faceTecCustomization.getGuidanceCustomization().foregroundColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().buttonTextNormalColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getGuidanceCustomization().buttonBackgroundNormalColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().buttonTextHighlightColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getGuidanceCustomization().buttonBackgroundHighlightColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().buttonTextDisabledColor = iIsEnabledMessageCompanion2;
        faceTecCustomization.getGuidanceCustomization().buttonBackgroundDisabledColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().buttonBorderColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().buttonBorderWidth = 2;
        faceTecCustomization.getGuidanceCustomization().buttonCornerRadius = 2;
        faceTecCustomization.getGuidanceCustomization().readyScreenOvalFillColor = 0;
        faceTecCustomization.getGuidanceCustomization().readyScreenTextBackgroundColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getGuidanceCustomization().readyScreenTextBackgroundCornerRadius = 2;
        faceTecCustomization.getGuidanceCustomization().retryScreenImageBorderColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().retryScreenImageBorderWidth = 2;
        faceTecCustomization.getGuidanceCustomization().retryScreenImageCornerRadius = 2;
        faceTecCustomization.getGuidanceCustomization().retryScreenOvalStrokeColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getGuidanceCustomization().retryScreenSlideshowInterval = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        faceTecCustomization.getGuidanceCustomization().enableRetryScreenSlideshowShuffle = false;
        faceTecCustomization.getGuidanceCustomization().cameraPermissionsScreenImage = R.drawable.IsEnabledMessageCompanion;
        faceTecCustomization.getFeedbackCustomization().backgroundColors = iIsEnabledMessageCompanion3;
        faceTecCustomization.getFeedbackCustomization().textColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getFeedbackCustomization().cornerRadius = 2;
        faceTecCustomization.getFeedbackCustomization().elevation = 0;
        faceTecCustomization.getFrameCustomization().backgroundColor = iIsEnabledMessageCompanion;
        faceTecCustomization.getFrameCustomization().borderColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getFrameCustomization().borderWidth = 2;
        faceTecCustomization.getFrameCustomization().cornerRadius = 2;
        faceTecCustomization.getFrameCustomization().elevation = 10;
        faceTecCustomization.getOvalCustomization().strokeColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getOvalCustomization().progressColor1 = iIsEnabledMessageCompanion4;
        faceTecCustomization.getOvalCustomization().progressColor2 = iIsEnabledMessageCompanion4;
        faceTecCustomization.getCancelButtonCustomization().customImage = R.drawable.ColorUtilsCompanion;
        faceTecCustomization.getCancelButtonCustomization().setLocation(FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT);
        faceTecCustomization.getResultScreenCustomization().backgroundColors = iIsEnabledMessageCompanion;
        faceTecCustomization.getResultScreenCustomization().foregroundColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getResultScreenCustomization().activityIndicatorColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getResultScreenCustomization().customActivityIndicatorRotationInterval = 1000;
        faceTecCustomization.getResultScreenCustomization().customActivityIndicatorAnimation = 0;
        faceTecCustomization.getResultScreenCustomization().resultAnimationBackgroundColor = 0;
        faceTecCustomization.getResultScreenCustomization().resultAnimationForegroundColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getResultScreenCustomization().customResultAnimationSuccess = 0;
        faceTecCustomization.getResultScreenCustomization().customResultAnimationUnsuccess = 0;
        faceTecCustomization.getResultScreenCustomization().resultAnimationSuccessBackgroundImage = 0;
        faceTecCustomization.getResultScreenCustomization().resultAnimationUnsuccessBackgroundImage = 0;
        faceTecCustomization.getResultScreenCustomization().showUploadProgressBar = true;
        faceTecCustomization.getResultScreenCustomization().uploadProgressFillColor = iIsEnabledMessageCompanion3;
        faceTecCustomization.getResultScreenCustomization().animationRelativeScale = 1.0f;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return faceTecCustomization;
    }
}
