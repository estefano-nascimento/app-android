package io.ktor.client;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.features.HttpClientFeature;
import io.ktor.client.features.HttpClientFeatureKt;
import io.ktor.client.utils.SharedCollectionsKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.PlatformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@HttpClientDsl
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\t2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JP\u0010\u0010\u001a\u00020\t\"\b\b\u0001\u0010\u0012*\u00020\u0003\"\b\b\u0002\u0010\u0013*\u00020\u00032\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00142\u0019\b\u0002\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0004\b\u0010\u0010\u0017J.\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n¢\u0006\u0004\b\u0010\u0010\u001aJ \u0010\u001c\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0000H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dR,\u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b0\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010)\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(RH\u0010.\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b8A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\rR+\u00102\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R5\u00104\u001a#\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n0\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u0010 R0\u00105\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b0\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010 R+\u00109\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010$\u001a\u0004\b7\u0010&\"\u0004\b8\u0010(R+\u0010=\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010$\u001a\u0004\b;\u0010&\"\u0004\b<\u0010("}, d2 = {"Lio/ktor/client/HttpClientConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "T", "", "<init>", "()V", "clone", "()Lio/ktor/client/HttpClientConfig;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "block", "engine", "(Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/client/HttpClient;", "client", "install", "(Lio/ktor/client/HttpClient;)V", "TBuilder", "TFeature", "Lio/ktor/client/features/HttpClientFeature;", "feature", "configure", "(Lio/ktor/client/features/HttpClientFeature;Lkotlin/jvm/functions/Function1;)V", "", Constants.KEY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "other", "plusAssign", "(Lio/ktor/client/HttpClientConfig;)V", "", "customInterceptors", "Ljava/util/Map;", "", "<set-?>", "developmentMode$delegate", "Lkotlin/properties/ReadWriteProperty;", "getDevelopmentMode", "()Z", "setDevelopmentMode", "(Z)V", "developmentMode", "engineConfig$delegate", "getEngineConfig$ktor_client_core", "()Lkotlin/jvm/functions/Function1;", "setEngineConfig$ktor_client_core", "engineConfig", "expectSuccess$delegate", "getExpectSuccess", "setExpectSuccess", "expectSuccess", "Lio/ktor/util/AttributeKey;", "featureConfigurations", "features", "followRedirects$delegate", "getFollowRedirects", "setFollowRedirects", "followRedirects", "useDefaultTransformers$delegate", "getUseDefaultTransformers", "setUseDefaultTransformers", "useDefaultTransformers"}, k = 1, mv = {1, 4, 1})
public final class HttpClientConfig<T extends HttpClientEngineConfig> {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpClientConfig.class, "engineConfig", "getEngineConfig$ktor_client_core()Lkotlin/jvm/functions/Function1;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpClientConfig.class, "followRedirects", "getFollowRedirects()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpClientConfig.class, "useDefaultTransformers", "getUseDefaultTransformers()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpClientConfig.class, "expectSuccess", "getExpectSuccess()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(HttpClientConfig.class, "developmentMode", "getDevelopmentMode()Z", 0))};

    /* JADX INFO: renamed from: developmentMode$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty developmentMode;

    /* JADX INFO: renamed from: engineConfig$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty engineConfig;

    /* JADX INFO: renamed from: expectSuccess$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty expectSuccess;

    /* JADX INFO: renamed from: followRedirects$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty followRedirects;

    /* JADX INFO: renamed from: useDefaultTransformers$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty useDefaultTransformers;
    private final Map<AttributeKey<?>, Function1<HttpClient, Unit>> features = SharedCollectionsKt.sharedMap();
    private final Map<AttributeKey<?>, Function1<Object, Unit>> featureConfigurations = SharedCollectionsKt.sharedMap();
    private final Map<String, Function1<HttpClient, Unit>> customInterceptors = SharedCollectionsKt.sharedMap();

    public HttpClientConfig() {
        final HttpClientConfig$engineConfig$2 httpClientConfig$engineConfig$2 = new Function1<T, Unit>() { // from class: io.ktor.client.HttpClientConfig$engineConfig$2
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke((HttpClientEngineConfig) obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void invoke(HttpClientEngineConfig httpClientEngineConfig) {
                Intrinsics.checkNotNullParameter(httpClientEngineConfig, "");
            }
        };
        this.engineConfig = new ReadWriteProperty<Object, Function1<? super T, ? extends Unit>>(httpClientConfig$engineConfig$2) { // from class: io.ktor.client.HttpClientConfig$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private Function1<? super T, ? extends Unit> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = httpClientConfig$engineConfig$2;
                this.value = httpClientConfig$engineConfig$2;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Function1<? super T, ? extends Unit> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Function1<? super T, ? extends Unit> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final Boolean bool = Boolean.TRUE;
        this.followRedirects = new ReadWriteProperty<Object, Boolean>(bool) { // from class: io.ktor.client.HttpClientConfig$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private Boolean value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = bool;
                this.value = bool;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this.useDefaultTransformers = new ReadWriteProperty<Object, Boolean>(bool) { // from class: io.ktor.client.HttpClientConfig$$special$$inlined$shared$3
            final /* synthetic */ Object $value;
            private Boolean value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = bool;
                this.value = bool;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this.expectSuccess = new ReadWriteProperty<Object, Boolean>(bool) { // from class: io.ktor.client.HttpClientConfig$$special$$inlined$shared$4
            final /* synthetic */ Object $value;
            private Boolean value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = bool;
                this.value = bool;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final Boolean boolValueOf = Boolean.valueOf(PlatformUtils.INSTANCE.getIS_DEVELOPMENT_MODE());
        this.developmentMode = new ReadWriteProperty<Object, Boolean>(boolValueOf) { // from class: io.ktor.client.HttpClientConfig$$special$$inlined$shared$5
            final /* synthetic */ Object $value;
            private Boolean value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = boolValueOf;
                this.value = boolValueOf;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
    }

    public final void engine(final Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "");
        final Function1<T, Unit> engineConfig$ktor_client_core = getEngineConfig$ktor_client_core();
        setEngineConfig$ktor_client_core((Function1) new Function1<T, Unit>() { // from class: io.ktor.client.HttpClientConfig.engine.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke((HttpClientEngineConfig) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(T t) {
                Intrinsics.checkNotNullParameter(t, "");
                engineConfig$ktor_client_core.invoke(t);
                block.invoke(t);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public static /* synthetic */ void install$default(HttpClientConfig httpClientConfig, HttpClientFeature httpClientFeature, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1<TBuilder, Unit>() { // from class: io.ktor.client.HttpClientConfig.install.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Object obj2) {
                    invoke2(obj2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TBuilder tbuilder) {
                    Intrinsics.checkNotNullParameter(tbuilder, "");
                }
            };
        }
        httpClientConfig.install(httpClientFeature, function1);
    }

    public final <TBuilder, TFeature> void install(final HttpClientFeature<? extends TBuilder, TFeature> feature, final Function1<? super TBuilder, Unit> configure) {
        Intrinsics.checkNotNullParameter(feature, "");
        Intrinsics.checkNotNullParameter(configure, "");
        final Function1<Object, Unit> function1 = this.featureConfigurations.get(feature.getKey());
        this.featureConfigurations.put(feature.getKey(), new Function1<Object, Unit>() { // from class: io.ktor.client.HttpClientConfig.install.2
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object obj) {
                Intrinsics.checkNotNullParameter(obj, "");
                Function1 function12 = function1;
                if (function12 != null) {
                }
                configure.invoke(obj);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        if (this.features.containsKey(feature.getKey())) {
            return;
        }
        this.features.put(feature.getKey(), new Function1<HttpClient, Unit>() { // from class: io.ktor.client.HttpClientConfig.install.3
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(HttpClient httpClient) {
                invoke2(httpClient);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HttpClient httpClient) {
                Intrinsics.checkNotNullParameter(httpClient, "");
                Attributes attributes = (Attributes) httpClient.getAttributes().computeIfAbsent(HttpClientFeatureKt.getFEATURE_INSTALLED_LIST(), new Function0<Attributes>() { // from class: io.ktor.client.HttpClientConfig$install$3$attributes$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Attributes invoke() {
                        return AttributesJvmKt.Attributes(true);
                    }
                });
                Object obj = ((HttpClientConfig) httpClient.getConfig$ktor_client_core()).featureConfigurations.get(feature.getKey());
                Intrinsics.checkNotNull(obj);
                Object objPrepare = feature.prepare((Function1) obj);
                feature.install(objPrepare, httpClient);
                attributes.put(feature.getKey(), objPrepare);
            }

            {
                super(1);
            }
        });
    }

    public final void install(String key, Function1<? super HttpClient, Unit> block) {
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(block, "");
        this.customInterceptors.put(key, block);
    }

    public final void install(HttpClient client) {
        Intrinsics.checkNotNullParameter(client, "");
        Iterator<T> it = this.features.values().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(client);
        }
        Iterator<T> it2 = this.customInterceptors.values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(client);
        }
    }

    public final HttpClientConfig<T> clone() {
        HttpClientConfig<T> httpClientConfig = new HttpClientConfig<>();
        httpClientConfig.plusAssign(this);
        return httpClientConfig;
    }

    public final void plusAssign(HttpClientConfig<? extends T> other) {
        Intrinsics.checkNotNullParameter(other, "");
        setFollowRedirects(other.getFollowRedirects());
        setUseDefaultTransformers(other.getUseDefaultTransformers());
        setExpectSuccess(other.getExpectSuccess());
        this.features.putAll(other.features);
        this.featureConfigurations.putAll(other.featureConfigurations);
        this.customInterceptors.putAll(other.customInterceptors);
    }

    public final void setUseDefaultTransformers(boolean z) {
        this.useDefaultTransformers.setValue(this, $$delegatedProperties[2], Boolean.valueOf(z));
    }

    public final void setFollowRedirects(boolean z) {
        this.followRedirects.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    public final void setExpectSuccess(boolean z) {
        this.expectSuccess.setValue(this, $$delegatedProperties[3], Boolean.valueOf(z));
    }

    public final void setEngineConfig$ktor_client_core(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.engineConfig.setValue(this, $$delegatedProperties[0], function1);
    }

    public final void setDevelopmentMode(boolean z) {
        this.developmentMode.setValue(this, $$delegatedProperties[4], Boolean.valueOf(z));
    }

    public final boolean getUseDefaultTransformers() {
        return ((Boolean) this.useDefaultTransformers.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final boolean getFollowRedirects() {
        return ((Boolean) this.followRedirects.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final boolean getExpectSuccess() {
        return ((Boolean) this.expectSuccess.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    public final Function1<T, Unit> getEngineConfig$ktor_client_core() {
        return (Function1) this.engineConfig.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean getDevelopmentMode() {
        return ((Boolean) this.developmentMode.getValue(this, $$delegatedProperties[4])).booleanValue();
    }
}
