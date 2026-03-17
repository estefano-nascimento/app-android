package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "transferKey", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {159}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$transferKey$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    Object ColorUtils;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        Object obj_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY(this);
        int i4 = FlutterError + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return obj_BOUNDARY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$transferKey$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$transferKey$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pixApiGeeRequestHandler;
    }
}
