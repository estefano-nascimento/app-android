package io.ktor.client.features.json;

import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.HttpClient;
import io.ktor.client.features.HttpClientFeature;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.ContentTypeMatcher;
import io.ktor.util.AttributeKey;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0011\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u0004\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lio/ktor/client/features/json/JsonFeature;", "", "Lio/ktor/client/features/json/JsonSerializer;", "serializer", "<init>", "(Lio/ktor/client/features/json/JsonSerializer;)V", "Lio/ktor/client/features/json/JsonFeature$Config;", ConfigurationDownloader.CONFIG_CACHE_NAME, "(Lio/ktor/client/features/json/JsonFeature$Config;)V", "", "Lio/ktor/http/ContentType;", "acceptContentTypes", "Lio/ktor/http/ContentTypeMatcher;", "receiveContentTypeMatchers", "(Lio/ktor/client/features/json/JsonSerializer;Ljava/util/List;Ljava/util/List;)V", "contentType", "", "canHandle$ktor_client_json", "(Lio/ktor/http/ContentType;)Z", "Ljava/util/List;", "getAcceptContentTypes", "()Ljava/util/List;", "Lio/ktor/client/features/json/JsonSerializer;", "getSerializer", "()Lio/ktor/client/features/json/JsonSerializer;", "Feature", "Config"}, k = 1, mv = {1, 4, 1})
public final class JsonFeature {

    /* JADX INFO: renamed from: Feature, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttributeKey<JsonFeature> key = new AttributeKey<>("Json");
    private final List<ContentType> acceptContentTypes;
    private final List<ContentTypeMatcher> receiveContentTypeMatchers;
    private final JsonSerializer serializer;

    /* JADX WARN: Multi-variable type inference failed */
    public JsonFeature(JsonSerializer jsonSerializer, List<ContentType> list, List<? extends ContentTypeMatcher> list2) {
        Intrinsics.checkNotNullParameter(jsonSerializer, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.serializer = jsonSerializer;
        this.acceptContentTypes = list;
        this.receiveContentTypeMatchers = list2;
    }

    public /* synthetic */ JsonFeature(JsonSerializer jsonSerializer, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonSerializer, (i & 2) != 0 ? CollectionsKt.listOf(ContentType.Application.INSTANCE.getJson()) : list, (i & 4) != 0 ? CollectionsKt.listOf(new JsonContentTypeMatcher()) : list2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.ERROR, message = "Install feature properly instead of direct instantiation.")
    public JsonFeature(JsonSerializer jsonSerializer) {
        this(jsonSerializer, CollectionsKt.listOf(ContentType.Application.INSTANCE.getJson()), null, 4, null);
        Intrinsics.checkNotNullParameter(jsonSerializer, "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JsonFeature(Config config) {
        Intrinsics.checkNotNullParameter(config, "");
        JsonSerializer serializer = config.getSerializer();
        this(serializer == null ? DefaultJvmKt.defaultSerializer() : serializer, config.getAcceptContentTypes(), config.getReceiveContentTypeMatchers());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R0\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R0\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\""}, d2 = {"Lio/ktor/client/features/json/JsonFeature$Config;", "", "<init>", "()V", "", "Lio/ktor/http/ContentType;", "contentTypes", "", "accept", "([Lio/ktor/http/ContentType;)V", "Lio/ktor/http/ContentTypeMatcher;", "matcher", "receive", "(Lio/ktor/http/ContentTypeMatcher;)V", "", "_acceptContentTypes", "Ljava/util/List;", "_receiveContentTypeMatchers", "", "value", "getAcceptContentTypes", "()Ljava/util/List;", "setAcceptContentTypes", "(Ljava/util/List;)V", "acceptContentTypes", "getReceiveContentTypeMatchers", "setReceiveContentTypeMatchers", "receiveContentTypeMatchers", "Lio/ktor/client/features/json/JsonSerializer;", "serializer", "Lio/ktor/client/features/json/JsonSerializer;", "getSerializer", "()Lio/ktor/client/features/json/JsonSerializer;", "setSerializer", "(Lio/ktor/client/features/json/JsonSerializer;)V"}, k = 1, mv = {1, 4, 1})
    public static final class Config {
        private final List<ContentType> _acceptContentTypes = CollectionsKt.mutableListOf(ContentType.Application.INSTANCE.getJson());
        private final List<ContentTypeMatcher> _receiveContentTypeMatchers = CollectionsKt.mutableListOf(new JsonContentTypeMatcher());
        private JsonSerializer serializer;

        public final void setAcceptContentTypes(List<ContentType> list) {
            Intrinsics.checkNotNullParameter(list, "");
            List<ContentType> list2 = list;
            if (!(!list2.isEmpty())) {
                throw new IllegalArgumentException("At least one content type should be provided to acceptContentTypes".toString());
            }
            this._acceptContentTypes.clear();
            this._acceptContentTypes.addAll(list2);
        }

        public final void setReceiveContentTypeMatchers(List<? extends ContentTypeMatcher> list) {
            Intrinsics.checkNotNullParameter(list, "");
            List<? extends ContentTypeMatcher> list2 = list;
            if (!(!list2.isEmpty())) {
                throw new IllegalArgumentException("At least one content type should be provided to acceptContentTypes".toString());
            }
            this._receiveContentTypeMatchers.clear();
            this._receiveContentTypeMatchers.addAll(list2);
        }

        public final void accept(ContentType... contentTypes) {
            Intrinsics.checkNotNullParameter(contentTypes, "");
            CollectionsKt.addAll(this._acceptContentTypes, contentTypes);
        }

        public final void receive(ContentTypeMatcher matcher) {
            Intrinsics.checkNotNullParameter(matcher, "");
            this._receiveContentTypeMatchers.add(matcher);
        }

        public final void setSerializer(JsonSerializer jsonSerializer) {
            this.serializer = jsonSerializer;
        }

        public final JsonSerializer getSerializer() {
            return this.serializer;
        }

        public final List<ContentTypeMatcher> getReceiveContentTypeMatchers() {
            return this._receiveContentTypeMatchers;
        }

        public final List<ContentType> getAcceptContentTypes() {
            return this._acceptContentTypes;
        }
    }

    public final boolean canHandle$ktor_client_json(ContentType contentType) {
        boolean z;
        Intrinsics.checkNotNullParameter(contentType, "");
        List<ContentType> list = this.acceptContentTypes;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (contentType.match((ContentType) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        List<ContentTypeMatcher> list2 = this.receiveContentTypeMatchers;
        if (!z) {
            List<ContentTypeMatcher> list3 = list2;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((ContentTypeMatcher) it2.next()).contains(contentType)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: io.ktor.client.features.json.JsonFeature$Feature, reason: from kotlin metadata */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000f\u001a\u00020\u00032\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0002\b\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lio/ktor/client/features/json/JsonFeature$Feature;", "Lio/ktor/client/features/HttpClientFeature;", "Lio/ktor/client/features/json/JsonFeature$Config;", "Lio/ktor/client/features/json/JsonFeature;", "<init>", "()V", "feature", "Lio/ktor/client/HttpClient;", "scope", "", "install", "(Lio/ktor/client/features/json/JsonFeature;Lio/ktor/client/HttpClient;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/features/json/JsonFeature;", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements HttpClientFeature<Config, JsonFeature> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final AttributeKey<JsonFeature> getKey() {
            return JsonFeature.key;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.features.HttpClientFeature
        public final JsonFeature prepare(Function1<? super Config, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            Config config = new Config();
            block.invoke(config);
            JsonSerializer serializer = config.getSerializer();
            if (serializer == null) {
                serializer = DefaultJvmKt.defaultSerializer();
            }
            return new JsonFeature(serializer, CollectionsKt.toList(config.getAcceptContentTypes()), config.getReceiveContentTypeMatchers());
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final void install(JsonFeature feature, HttpClient scope) {
            Intrinsics.checkNotNullParameter(feature, "");
            Intrinsics.checkNotNullParameter(scope, "");
            scope.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getTransform(), new JsonFeature$Feature$install$1(feature, null));
            scope.getResponsePipeline().intercept(HttpResponsePipeline.INSTANCE.getTransform(), new JsonFeature$Feature$install$2(feature, null));
        }
    }

    public final JsonSerializer getSerializer() {
        return this.serializer;
    }

    public final List<ContentType> getAcceptContentTypes() {
        return this.acceptContentTypes;
    }
}
