package br.com.oiti.certiface;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
final class FaceCaptchaFragment$sam$java_lang_Runnable$0 implements Runnable {
    private final /* synthetic */ Function0 ColorUtils;

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        Intrinsics.checkNotNullExpressionValue(this.ColorUtils.invoke(), "");
    }

    FaceCaptchaFragment$sam$java_lang_Runnable$0(Function0 function0) {
        this.ColorUtils = function0;
    }
}
