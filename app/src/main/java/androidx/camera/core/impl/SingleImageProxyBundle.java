package androidx.camera.core.impl;

import androidx.camera.core.ImageInfo;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleImageProxyBundle implements ImageProxyBundle {
    private final int ColorUtils;
    public final ImageProxy IsEnabledMessageCompanion;

    public SingleImageProxyBundle(ImageProxy imageProxy, String str) {
        ImageInfo imageInfoIsEnabledMessage = imageProxy.IsEnabledMessage();
        if (imageInfoIsEnabledMessage == null) {
            throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
        }
        Integer numIsEnabledMessage = imageInfoIsEnabledMessage.ColorUtils().IsEnabledMessage(str);
        if (numIsEnabledMessage == null) {
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        this.ColorUtils = numIsEnabledMessage.intValue();
        this.IsEnabledMessageCompanion = imageProxy;
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public final ListenableFuture<ImageProxy> FlutterError(int i) {
        if (i != this.ColorUtils) {
            return Futures.ColorUtils(new IllegalArgumentException("Capture id does not exist in the bundle"));
        }
        return Futures.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public final List<Integer> ColorUtilsCompanion() {
        return Collections.singletonList(Integer.valueOf(this.ColorUtils));
    }
}
