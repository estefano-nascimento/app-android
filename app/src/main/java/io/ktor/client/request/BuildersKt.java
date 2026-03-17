package io.ktor.client.request;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.TypeBase;
import io.ktor.client.call.TypeInfo;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.EmptyContent;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.http.Url;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0005\u001a\u00020\u00012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aB\u0010\n\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000e\u001al\u0010\n\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0016\u001a'\u0010\u0017\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u000b\u001aB\u0010\u0017\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u000e\u001al\u0010\u0017\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0016\u001a'\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u000b\u001aB\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u000e\u001al\u0010\u0018\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a'\u0010\u0019\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u000b\u001aB\u0010\u0019\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u000e\u001al\u0010\u0019\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016\u001a'\u0010\u001a\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000b\u001aB\u0010\u001a\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u000e\u001al\u0010\u001a\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0016\u001a'\u0010\u001b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000b\u001aB\u0010\u001b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000e\u001al\u0010\u001b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0016\u001a'\u0010\u001c\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u000b\u001aB\u0010\u001c\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u000e\u001al\u0010\u001c\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0016\u001a)\u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000b\u001a8\u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u001d\u001aB\u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010 \u001aB\u0010\u0005\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0007\u0018\u0001*\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlin/Function1;", "Lio/ktor/client/request/HttpRequestBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", "request", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/request/HttpRequestBuilder;", "T", "Lio/ktor/client/HttpClient;", "builder", "delete", "(Lio/ktor/client/HttpClient;Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "urlString", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheme", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "path", "", "body", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", TtmlNode.TAG_HEAD, "options", "patch", "post", "put", "(Lio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Url;", "url", "(Lio/ktor/client/HttpClient;Lio/ktor/http/Url;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class BuildersKt {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;

    public static /* synthetic */ Object request$default(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            httpRequestBuilder = new HttpRequestBuilder();
        }
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$receive$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object request(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$receive$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object request(HttpClient httpClient, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object request$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass4.INSTANCE;
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object request(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object request$default(HttpClient httpClient, Url url, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass7.INSTANCE;
        }
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        BuildersWithUrlKt.url(httpRequestBuilder, url);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$request$5
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object request(HttpClient httpClient, Url url, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        BuildersWithUrlKt.url(httpRequestBuilder, url);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$request$$inlined$request$4
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object get(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$get$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object post(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$post$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object put(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$put$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object delete(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$delete$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object options(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getOptions());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$options$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object patch(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPatch());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$patch$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object head(HttpClient httpClient, HttpRequestBuilder httpRequestBuilder, Continuation<? super T> continuation) {
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getHead());
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$head$$inlined$request$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object get$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04253.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$get$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object post$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04333.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$post$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object put$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04353.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$put$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object delete$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? AnonymousClass3.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$delete$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object patch$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04313.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPatch());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$patch$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object head$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04273.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getHead());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$head$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object options$default(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1 function1, Continuation continuation, int i2, Object obj2) {
        String str4 = (i2 & 1) != 0 ? "http" : str;
        String str5 = (i2 & 2) != 0 ? "localhost" : str2;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        String str6 = (i2 & 8) != 0 ? "/" : str3;
        Object obj3 = (i2 & 16) != 0 ? EmptyContent.INSTANCE : obj;
        Function1 function12 = (i2 & 32) != 0 ? C04293.INSTANCE : function1;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str4, str5, i3, str6, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getOptions());
        httpRequestBuilder.setBody(obj3);
        function12.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$options$$inlined$request$3
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj4 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final HttpRequestBuilder request(Function1<? super HttpRequestBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        function1.invoke(httpRequestBuilder);
        return httpRequestBuilder;
    }

    public static /* synthetic */ Object get$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04266.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$get$$inlined$get$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object post$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04346.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$post$$inlined$post$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object put$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04366.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$put$$inlined$put$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object delete$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass6.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$delete$$inlined$delete$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object options$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04306.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getOptions());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$options$$inlined$options$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object patch$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04326.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPatch());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$patch$$inlined$patch$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object head$default(HttpClient httpClient, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = C04286.INSTANCE;
        }
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getHead());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$head$$inlined$head$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object get(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$get$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object post(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$post$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object put(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$put$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object delete(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$delete$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object patch(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPatch());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$patch$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object head(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getHead());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$head$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object options(HttpClient httpClient, String str, String str2, int i, String str3, Object obj, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, str, str2, i, str3, null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getOptions());
        httpRequestBuilder.setBody(obj);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$options$$inlined$request$2
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj2 = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object get(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$get$$inlined$get$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object post(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$post$$inlined$post$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object put(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$put$$inlined$put$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object delete(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getDelete());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$delete$$inlined$delete$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object options(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getOptions());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$options$$inlined$options$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object patch(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPatch());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$patch$$inlined$patch$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T> Object head(HttpClient httpClient, String str, Function1<? super HttpRequestBuilder, Unit> function1, Continuation<? super T> continuation) {
        EmptyContent emptyContent = EmptyContent.INSTANCE;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url$default(httpRequestBuilder, "http", "localhost", 0, "/", null, 16, null);
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getHead());
        httpRequestBuilder.setBody(emptyContent);
        URLParserKt.takeFrom(httpRequestBuilder.getUrl(), str);
        function1.invoke(httpRequestBuilder);
        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpStatement.class))) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return httpStatement;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HttpResponse.class))) {
            InlineMarker.mark(0);
            Object objExecute = httpStatement.execute(continuation);
            InlineMarker.mark(1);
            Intrinsics.reifiedOperationMarker(1, "T");
            return objExecute;
        }
        InlineMarker.mark(0);
        Object objExecuteUnsafe = httpStatement.executeUnsafe(continuation);
        InlineMarker.mark(1);
        HttpResponse httpResponse = (HttpResponse) objExecuteUnsafe;
        try {
            HttpClientCall call = httpResponse.getCall();
            Intrinsics.needClassReification();
            Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.request.BuildersKt$head$$inlined$head$1
            }.getClass().getGenericSuperclass();
            Intrinsics.checkNotNull(genericSuperclass);
            if (genericSuperclass != null) {
                Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
                Object objFirst = ArraysKt.first(actualTypeArguments);
                Intrinsics.checkNotNull(objFirst);
                Intrinsics.reifiedOperationMarker(4, "T");
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                Intrinsics.reifiedOperationMarker(6, "T");
                TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass2, (Type) objFirst, null);
                InlineMarker.mark(0);
                Object objReceive = call.receive(typeInfo, continuation);
                InlineMarker.mark(1);
                Intrinsics.reifiedOperationMarker(1, "T");
                Object obj = objReceive;
                return objReceive;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        } finally {
            InlineMarker.finallyStart(1);
            HttpResponseKt.complete(httpResponse);
            InlineMarker.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$delete$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass3 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final AnonymousClass3 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$delete$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass6 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final AnonymousClass6 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$get$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04253 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04253 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$get$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04266 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04266 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$head$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04273 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04273 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$head$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04286 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04286 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$options$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04293 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04293 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$options$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04306 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04306 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$patch$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04313 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04313 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$patch$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04326 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04326 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$post$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04333 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04333 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$post$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04346 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04346 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$put$3 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04353 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04353 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$put$6 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class C04366 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final C04366 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$request$4 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass4 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final AnonymousClass4 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.request.BuildersKt$request$7 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lio/ktor/client/request/HttpRequestBuilder;", "", "invoke", "(Lio/ktor/client/request/HttpRequestBuilder;)V"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass7 extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public static final AnonymousClass7 INSTANCE = ;

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(HttpRequestBuilder httpRequestBuilder) {
            Intrinsics.checkNotNullParameter(httpRequestBuilder, "");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            invoke2(httpRequestBuilder);
            return Unit.INSTANCE;
        }
    }

    public static int IsEnabledMessage() {
        int i = IsEnabledMessageCompanion;
        int i2 = i % 5897530;
        IsEnabledMessageCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        FlutterError = iMaxMemory;
        return iMaxMemory;
    }
}
