package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "claimPixKey", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {154}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$claimPixKey$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    int ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        Object objMessages_gKt = this.IsEnabledMessageCompanion.Messages_gKt(this);
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return objMessages_gKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$claimPixKey$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$claimPixKey$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = pixRequestHandler;
    }
}
