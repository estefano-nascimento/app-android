package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "createPixDevolution", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {265}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$createPixDevolution$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        IPixRequestHandler.PixRequestHandler pixRequestHandler = this.FlutterError;
        if (i3 == 0) {
            pixRequestHandler.ToggleMessageCompanion(this);
            throw null;
        }
        Object objToggleMessageCompanion = pixRequestHandler.ToggleMessageCompanion(this);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objToggleMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$createPixDevolution$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$createPixDevolution$1> continuation) {
        super(continuation);
        this.FlutterError = pixRequestHandler;
    }
}
