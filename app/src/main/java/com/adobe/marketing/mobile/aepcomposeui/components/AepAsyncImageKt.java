package com.adobe.marketing.mobile.aepcomposeui.components;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u001aM\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"AepAsyncImage", "", "image", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "onSuccess", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onError", "", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepAsyncImageKt {
    /* JADX WARN: Removed duplicated region for block: B:103:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012e A[LOOP:0: B:76:0x012c->B:77:0x012e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AepAsyncImage(final com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage r20, com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle r21, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt.AepAsyncImage(com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage, com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final Bitmap AepAsyncImage$lambda$1(MutableState<Bitmap> mutableState) {
        return mutableState.getIsEnabledMessage();
    }

    private static final boolean AepAsyncImage$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getIsEnabledMessage().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AepAsyncImage$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.IsEnabledMessage(Boolean.valueOf(z));
    }
}
