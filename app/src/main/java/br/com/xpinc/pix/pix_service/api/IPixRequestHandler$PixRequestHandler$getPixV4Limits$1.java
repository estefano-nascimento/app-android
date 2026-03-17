package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixV4Limits", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {271}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixV4Limits$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler ColorUtils;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        Object objICustomTabsCallback_Parcel = this.ColorUtils.ICustomTabsCallback_Parcel(this);
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objICustomTabsCallback_Parcel;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixV4Limits$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixV4Limits$1> continuation) {
        super(continuation);
        this.ColorUtils = pixRequestHandler;
    }
}
