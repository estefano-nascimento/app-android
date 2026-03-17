package com.xpinc.soma.banners.expandable;

import androidx.constraintlayout.motion.widget.MotionLayout;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandable;", "", "", "p0", "", "IsEnabledMessage", "(Z)V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "ColorUtils", "()Landroidx/constraintlayout/motion/widget/MotionLayout;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SomaBannerExpandable {
    MotionLayout ColorUtils();

    void IsEnabledMessage(boolean p0);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void IsEnabledMessage(SomaBannerExpandable somaBannerExpandable, boolean z) {
            MotionLayout motionLayoutColorUtils = somaBannerExpandable.ColorUtils();
            if (z) {
                motionLayoutColorUtils.ColorUtilsCompanion(0.0f);
            } else {
                motionLayoutColorUtils.ColorUtilsCompanion(1.0f);
            }
        }
    }
}
