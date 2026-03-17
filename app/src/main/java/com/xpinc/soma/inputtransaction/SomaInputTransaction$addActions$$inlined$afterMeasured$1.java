package com.xpinc.soma.inputtransaction;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¸\u0006\u0005"}, d2 = {"Lcom/xpinc/soma/utils/ViewExtentionKt$afterMeasured$1;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "com/xpinc/soma/utils/ViewExtentionKt$afterMeasured$1"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaInputTransaction$addActions$$inlined$afterMeasured$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ SomaInputTransaction ColorUtils;
    final /* synthetic */ View ColorUtilsCompanion;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.ColorUtilsCompanion.getMeasuredWidth() <= 0 || this.ColorUtilsCompanion.getMeasuredHeight() <= 0) {
            return;
        }
        this.ColorUtilsCompanion.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        SomaInputTransaction.FlutterError(this.ColorUtils);
    }
}
