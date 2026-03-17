package io.ktor.client.features;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.features.HttpCallValidator;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatementKt;
import io.ktor.util.AttributeKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006\" \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u0012\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/client/HttpClientConfig;", "", "addDefaultResponseValidation", "(Lio/ktor/client/HttpClientConfig;)V", "", "DEPRECATED_EXCEPTION_CTOR", "Ljava/lang/String;", "NO_RESPONSE_TEXT", "Lio/ktor/util/AttributeKey;", "ValidateMark", "Lio/ktor/util/AttributeKey;", "getValidateMark$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class DefaultResponseValidationKt {
    public static final String DEPRECATED_EXCEPTION_CTOR = "Please, provide response text in constructor";
    public static final String NO_RESPONSE_TEXT = "<no response text provided>";
    private static final AttributeKey<Unit> ValidateMark = new AttributeKey<>("ValidateMark");

    private static /* synthetic */ void getValidateMark$annotations() {
    }

    public static final void addDefaultResponseValidation(final HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "");
        HttpCallValidatorKt.HttpResponseValidator(httpClientConfig, new Function1<HttpCallValidator.Config, Unit>() { // from class: io.ktor.client.features.DefaultResponseValidationKt.addDefaultResponseValidation.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HttpCallValidator.Config config) {
                Intrinsics.checkNotNullParameter(config, "");
                config.setExpectSuccess(httpClientConfig.getExpectSuccess());
                config.validateResponse(new C02781(null));
            }

            /* JADX INFO: renamed from: io.ktor.client.features.DefaultResponseValidationKt$addDefaultResponseValidation$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "response", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DefaultResponseValidation.kt", FlutterError = "io.ktor.client.features.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", IsEnabledMessage = {0, 1, 1}, IsEnabledMessageCompanion = {30, 35}, ToggleMessage = {"I$0", "L$0", "I$0"}, ToggleMessageCompanion = {"statusCode", "exceptionResponse", "statusCode"})
            static final class C02781 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
                int I$0;
                private /* synthetic */ Object L$0;
                int label;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    int value;
                    int i;
                    HttpResponse httpResponse;
                    String str;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        HttpResponse httpResponse2 = (HttpResponse) this.L$0;
                        value = httpResponse2.getStatus().getValue();
                        HttpClientCall call = httpResponse2.getCall();
                        if (value < 300 || call.getAttributes().contains(DefaultResponseValidationKt.ValidateMark)) {
                            return Unit.INSTANCE;
                        }
                        this.I$0 = value;
                        this.label = 1;
                        obj = SavedCallKt.save(call, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i = this.I$0;
                            httpResponse = (HttpResponse) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            str = (String) obj;
                            if (300 > i && 399 >= i) {
                                throw new RedirectResponseException(httpResponse, str);
                            }
                            if (400 > i && 499 >= i) {
                                throw new ClientRequestException(httpResponse, str);
                            }
                            if (500 <= i || 599 < i) {
                                throw new ResponseException(httpResponse, str);
                            }
                            throw new ServerResponseException(httpResponse, str);
                        }
                        value = this.I$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    HttpClientCall httpClientCall = (HttpClientCall) obj;
                    httpClientCall.getAttributes().put(DefaultResponseValidationKt.ValidateMark, Unit.INSTANCE);
                    HttpResponse response = httpClientCall.getResponse();
                    this.L$0 = response;
                    this.I$0 = value;
                    this.label = 2;
                    Object text$default = HttpStatementKt.readText$default(response, null, this, 1, null);
                    if (text$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = value;
                    httpResponse = response;
                    obj = text$default;
                    str = (String) obj;
                    if (300 > i) {
                    }
                    if (400 > i) {
                    }
                    if (500 <= i) {
                    }
                    throw new ResponseException(httpResponse, str);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
                    return ((C02781) create(httpResponse, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    Intrinsics.checkNotNullParameter(continuation, "");
                    C02781 c02781 = new C02781(continuation);
                    c02781.L$0 = obj;
                    return c02781;
                }

                C02781(Continuation continuation) {
                    super(2, continuation);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(HttpCallValidator.Config config) {
                invoke2(config);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        });
    }
}
