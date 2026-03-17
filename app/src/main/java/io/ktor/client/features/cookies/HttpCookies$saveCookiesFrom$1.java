package io.ktor.client.features.cookies;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080@"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "response", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "saveCookiesFrom"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "saveCookiesFrom$ktor_client_core", ColorUtilsCompanion = "HttpCookies.kt", FlutterError = "io.ktor.client.features.cookies.HttpCookies", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {55}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "url"})
final class HttpCookies$saveCookiesFrom$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HttpCookies this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveCookiesFrom$ktor_client_core(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$saveCookiesFrom$1(HttpCookies httpCookies, Continuation continuation) {
        super(continuation);
        this.this$0 = httpCookies;
    }
}
