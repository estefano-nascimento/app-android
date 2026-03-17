package io.ktor.client.features;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.util.AttributeKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/client/features/HttpRequestLifecycle;", "", "<init>", "()V", "Feature"}, k = 1, mv = {1, 4, 1})
public final class HttpRequestLifecycle {

    /* JADX INFO: renamed from: Feature, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AttributeKey<HttpRequestLifecycle> key = new AttributeKey<>("RequestLifecycle");

    /* JADX INFO: renamed from: io.ktor.client.features.HttpRequestLifecycle$Feature, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\u00020\u00032\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lio/ktor/client/features/HttpRequestLifecycle$Feature;", "Lio/ktor/client/features/HttpClientFeature;", "", "Lio/ktor/client/features/HttpRequestLifecycle;", "<init>", "()V", "feature", "Lio/ktor/client/HttpClient;", "scope", "install", "(Lio/ktor/client/features/HttpRequestLifecycle;Lio/ktor/client/HttpClient;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/features/HttpRequestLifecycle;", "Lio/ktor/util/AttributeKey;", Constants.KEY, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion implements HttpClientFeature<Unit, HttpRequestLifecycle> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final AttributeKey<HttpRequestLifecycle> getKey() {
            return HttpRequestLifecycle.key;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.features.HttpClientFeature
        public final HttpRequestLifecycle prepare(Function1<? super Unit, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "");
            return new HttpRequestLifecycle();
        }

        @Override // io.ktor.client.features.HttpClientFeature
        public final void install(HttpRequestLifecycle feature, HttpClient scope) {
            Intrinsics.checkNotNullParameter(feature, "");
            Intrinsics.checkNotNullParameter(scope, "");
            scope.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getBefore(), new HttpRequestLifecycle$Feature$install$1(scope, null));
        }
    }
}
