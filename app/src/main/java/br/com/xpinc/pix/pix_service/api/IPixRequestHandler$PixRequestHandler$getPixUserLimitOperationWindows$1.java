package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPixUserLimitOperationWindows", ColorUtilsCompanion = "PixRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixRequestHandler$PixRequestHandler", IsEnabledMessage = {}, IsEnabledMessageCompanion = {StatusLine.HTTP_TEMP_REDIRECT}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ IPixRequestHandler.PixRequestHandler IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objICustomTabsCallback = this.IsEnabledMessage.ICustomTabsCallback(this);
        int i4 = FlutterError + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return objICustomTabsCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1(IPixRequestHandler.PixRequestHandler pixRequestHandler, Continuation<? super IPixRequestHandler$PixRequestHandler$getPixUserLimitOperationWindows$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = pixRequestHandler;
    }
}
