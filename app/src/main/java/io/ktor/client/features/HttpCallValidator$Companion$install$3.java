package io.ktor.client.features;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/features/Sender;", "Lio/ktor/client/call/HttpClientCall;", "call", "Lio/ktor/client/request/HttpRequestBuilder;", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "HttpCallValidator.kt", FlutterError = "io.ktor.client.features.HttpCallValidator$Companion$install$3", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {TsExtractor.TS_STREAM_TYPE_AC3}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"call"})
final class HttpCallValidator$Companion$install$3 extends SuspendLambda implements Function4<Sender, HttpClientCall, HttpRequestBuilder, Continuation<? super HttpClientCall>, Object> {
    final /* synthetic */ HttpCallValidator $feature;
    private /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpClientCall httpClientCall;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            HttpClientCall httpClientCall2 = (HttpClientCall) this.L$0;
            Boolean bool = (Boolean) httpClientCall2.getAttributes().getOrNull(HttpCallValidatorKt.ExpectSuccessAttributeKey);
            if (!(bool != null ? bool.booleanValue() : this.$feature.expectSuccess)) {
                return httpClientCall2;
            }
            HttpCallValidator httpCallValidator = this.$feature;
            HttpResponse response = httpClientCall2.getResponse();
            this.L$0 = httpClientCall2;
            this.label = 1;
            if (httpCallValidator.validateResponse(response, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpClientCall = httpClientCall2;
        } else if (i == 1) {
            httpClientCall = (HttpClientCall) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return httpClientCall;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        return ((HttpCallValidator$Companion$install$3) create(sender, httpClientCall, httpRequestBuilder, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    public final Continuation<Unit> create(Sender sender, HttpClientCall httpClientCall, HttpRequestBuilder httpRequestBuilder, Continuation<? super HttpClientCall> continuation) {
        Intrinsics.checkNotNullParameter(sender, "");
        Intrinsics.checkNotNullParameter(httpClientCall, "");
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        HttpCallValidator$Companion$install$3 httpCallValidator$Companion$install$3 = new HttpCallValidator$Companion$install$3(this.$feature, continuation);
        httpCallValidator$Companion$install$3.L$0 = httpClientCall;
        return httpCallValidator$Companion$install$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCallValidator$Companion$install$3(HttpCallValidator httpCallValidator, Continuation continuation) {
        super(4, continuation);
        this.$feature = httpCallValidator;
    }
}
