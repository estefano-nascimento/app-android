package io.ktor.client.features;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a;\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a<\u0010\u0007\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006\"&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r"}, d2 = {"", "B", CoreConstants.Wrapper.Type.FLUTTER, "Lio/ktor/client/HttpClient;", "Lio/ktor/client/features/HttpClientFeature;", "feature", "(Lio/ktor/client/HttpClient;Lio/ktor/client/features/HttpClientFeature;)Ljava/lang/Object;", "get", "Lio/ktor/util/AttributeKey;", "Lio/ktor/util/Attributes;", "FEATURE_INSTALLED_LIST", "Lio/ktor/util/AttributeKey;", "getFEATURE_INSTALLED_LIST", "()Lio/ktor/util/AttributeKey;", "getFEATURE_INSTALLED_LIST$annotations", "()V"}, k = 2, mv = {1, 4, 1})
public final class HttpClientFeatureKt {
    private static final AttributeKey<Attributes> FEATURE_INSTALLED_LIST = new AttributeKey<>("ApplicationFeatureRegistry");

    public static /* synthetic */ void getFEATURE_INSTALLED_LIST$annotations() {
    }

    public static final <B, F> F feature(HttpClient httpClient, HttpClientFeature<? extends B, F> httpClientFeature) {
        Intrinsics.checkNotNullParameter(httpClient, "");
        Intrinsics.checkNotNullParameter(httpClientFeature, "");
        Attributes attributes = (Attributes) httpClient.getAttributes().getOrNull(FEATURE_INSTALLED_LIST);
        if (attributes != null) {
            return (F) attributes.getOrNull(httpClientFeature.getKey());
        }
        return null;
    }

    public static final <B, F> F get(HttpClient httpClient, HttpClientFeature<? extends B, F> httpClientFeature) {
        Intrinsics.checkNotNullParameter(httpClient, "");
        Intrinsics.checkNotNullParameter(httpClientFeature, "");
        F f = (F) feature(httpClient, httpClientFeature);
        if (f != null) {
            return f;
        }
        StringBuilder sb = new StringBuilder("Feature ");
        sb.append(httpClientFeature);
        sb.append(" is not installed. Consider using `install(");
        sb.append(httpClientFeature.getKey());
        sb.append(")` in client config first.");
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final AttributeKey<Attributes> getFEATURE_INSTALLED_LIST() {
        return FEATURE_INSTALLED_LIST;
    }
}
