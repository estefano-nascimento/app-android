package androidx.camera.view;

import androidx.camera.core.Camera;
import androidx.camera.core.UseCase;
import androidx.camera.core.UseCaseGroup;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class LifecycleCameraController extends CameraController {
    private LifecycleOwner ICustomTabsCallbackStub;

    @Override // androidx.camera.view.CameraController
    final Camera ColorUtilsCompanion() {
        UseCaseGroup useCaseGroupColorUtils;
        if (this.ICustomTabsCallbackStub == null || this.FlutterError == null || (useCaseGroupColorUtils = ColorUtils()) == null) {
            return null;
        }
        return this.FlutterError.IsEnabledMessageCompanion(this.ICustomTabsCallbackStub, this.IsEnabledMessage, useCaseGroupColorUtils.ColorUtils, (UseCase[]) useCaseGroupColorUtils.IsEnabledMessageCompanion.toArray(new UseCase[0]));
    }
}
