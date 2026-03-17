package io.ktor.client.engine;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.UnsafeHeaderException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a@\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0006*\u00020\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\f\" \u0010\u000e\u001a\u00020\r8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lio/ktor/client/request/HttpRequestData;", "request", "", "validateHeaders", "(Lio/ktor/client/request/HttpRequestData;)V", "Lio/ktor/client/engine/HttpClientEngineConfig;", "T", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "nested", ConfigurationDownloader.CONFIG_CACHE_NAME, "(Lio/ktor/client/engine/HttpClientEngineFactory;Lkotlin/jvm/functions/Function1;)Lio/ktor/client/engine/HttpClientEngineFactory;", "Lkotlinx/coroutines/CoroutineName;", "CALL_COROUTINE", "Lkotlinx/coroutines/CoroutineName;", "getCALL_COROUTINE", "()Lkotlinx/coroutines/CoroutineName;", "getCALL_COROUTINE$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class HttpClientEngineKt {
    private static final CoroutineName CALL_COROUTINE = new CoroutineName("call-context");

    public static /* synthetic */ void getCALL_COROUTINE$annotations() {
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.HttpClientEngineKt$config$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J(\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineKt$config$1;", "Lio/ktor/client/engine/HttpClientEngineFactory;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lio/ktor/client/engine/HttpClientEngine;", "create", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/engine/HttpClientEngine;"}, k = 1, mv = {1, 4, 1})
    public static final class AnonymousClass1<T> implements HttpClientEngineFactory<T> {
        final /* synthetic */ Function1 $nested;
        final /* synthetic */ HttpClientEngineFactory $parent;

        AnonymousClass1(HttpClientEngineFactory httpClientEngineFactory, Function1 function1) {
            this.$parent = httpClientEngineFactory;
            this.$nested = function1;
        }

        @Override // io.ktor.client.engine.HttpClientEngineFactory
        public final HttpClientEngine create(final Function1<? super T, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            return this.$parent.create(new Function1<T, Unit>() { // from class: io.ktor.client.engine.HttpClientEngineKt$config$1$create$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke((HttpClientEngineConfig) obj);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                public final void invoke(HttpClientEngineConfig httpClientEngineConfig) {
                    Intrinsics.checkNotNullParameter(httpClientEngineConfig, "");
                    this.this$0.$nested.invoke(httpClientEngineConfig);
                    block.invoke(httpClientEngineConfig);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
    }

    public static final <T extends HttpClientEngineConfig> HttpClientEngineFactory<T> config(HttpClientEngineFactory<? extends T> httpClientEngineFactory, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(httpClientEngineFactory, "");
        Intrinsics.checkNotNullParameter(function1, "");
        return new AnonymousClass1(httpClientEngineFactory, function1);
    }

    public static final void validateHeaders(HttpRequestData httpRequestData) {
        Headers headers = httpRequestData.getHeaders();
        for (String str : HttpHeaders.INSTANCE.getUnsafeHeadersList()) {
            if (headers.contains(str)) {
                throw new UnsafeHeaderException(str);
            }
        }
    }

    public static final CoroutineName getCALL_COROUTINE() {
        return CALL_COROUTINE;
    }
}
