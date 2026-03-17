package io.ktor.client.utils;

import io.ktor.util.KtorExperimentalAPI;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@KtorExperimentalAPI
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0013"}, d2 = {"Lio/ktor/client/utils/CacheControl;", "", "<init>", "()V", "", "getMAX_AGE", "()Ljava/lang/String;", "getMAX_STALE", "getMIN_FRESH", "getMUST_REVALIDATE", "getNO_CACHE", "getNO_STORE", "getNO_TRANSFORM", "getONLY_IF_CACHED", "getPRIVATE", "getPROXY_REVALIDATE", "getPUBLIC", "getS_MAX_AGE", "MAX_AGE", "Ljava/lang/String;", "MAX_STALE", "MIN_FRESH", "MUST_REVALIDATE", "NO_CACHE", "NO_STORE", "NO_TRANSFORM", "ONLY_IF_CACHED", "PRIVATE", "PROXY_REVALIDATE", "PUBLIC", "S_MAX_AGE"}, k = 1, mv = {1, 4, 1})
public final class CacheControl {
    public static final CacheControl INSTANCE = new CacheControl();
    public static final String MAX_AGE = "max-age";
    public static final String MAX_STALE = "max-stale";
    public static final String MIN_FRESH = "min-fresh";
    public static final String MUST_REVALIDATE = "must-revalidate";
    public static final String NO_CACHE = "no-cache";
    public static final String NO_STORE = "no-store";
    public static final String NO_TRANSFORM = "no-transform";
    public static final String ONLY_IF_CACHED = "only-if-cached";
    public static final String PRIVATE = "private";
    public static final String PROXY_REVALIDATE = "proxy-revalidate";
    public static final String PUBLIC = "public";
    public static final String S_MAX_AGE = "s-maxage";

    private CacheControl() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getS_MAX_AGE() {
        return S_MAX_AGE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getPUBLIC() {
        return PUBLIC;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getPROXY_REVALIDATE() {
        return PROXY_REVALIDATE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getPRIVATE() {
        return PRIVATE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getONLY_IF_CACHED() {
        return ONLY_IF_CACHED;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getNO_TRANSFORM() {
        return NO_TRANSFORM;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getNO_STORE() {
        return NO_STORE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getNO_CACHE() {
        return NO_CACHE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getMUST_REVALIDATE() {
        return MUST_REVALIDATE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getMIN_FRESH() {
        return MIN_FRESH;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getMAX_STALE() {
        return MAX_STALE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Compatibility")
    public final /* synthetic */ String getMAX_AGE() {
        return MAX_AGE;
    }
}
