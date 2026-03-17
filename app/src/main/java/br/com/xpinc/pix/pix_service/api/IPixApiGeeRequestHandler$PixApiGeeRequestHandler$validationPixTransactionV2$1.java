package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "validationPixTransactionV2", ColorUtilsCompanion = "PixApiGeeRequestHandler.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.IPixApiGeeRequestHandler$PixApiGeeRequestHandler", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransactionV2$1 extends ContinuationImpl {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    final /* synthetic */ IPixApiGeeRequestHandler.PixApiGeeRequestHandler ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler = this.ColorUtils;
        if (i3 == 0) {
            pixApiGeeRequestHandler.ICustomTabsCallbackStub(this);
            throw null;
        }
        Object objICustomTabsCallbackStub = pixApiGeeRequestHandler.ICustomTabsCallbackStub(this);
        int i4 = Messages_gKt + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objICustomTabsCallbackStub;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransactionV2$1(IPixApiGeeRequestHandler.PixApiGeeRequestHandler pixApiGeeRequestHandler, Continuation<? super IPixApiGeeRequestHandler$PixApiGeeRequestHandler$validationPixTransactionV2$1> continuation) {
        super(continuation);
        this.ColorUtils = pixApiGeeRequestHandler;
    }
}
