package com.appsamurai.storyly.data.managers.cache;

import android.content.Context;
import com.appsamurai.storyly.exoplayer2.database.StandaloneDatabaseProvider;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultHttpDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.FileDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheDataSink;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.SimpleCache;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final C0146a d = new C0146a();

    @Deprecated
    public static volatile SimpleCache e;
    public final Context a;
    public final String b;
    public final Lazy c;

    /* JADX INFO: renamed from: com.appsamurai.storyly.data.managers.cache.a$a, reason: collision with other inner class name */
    public static final class C0146a {
        public final SimpleCache a(Context context) {
            SimpleCache simpleCache;
            Intrinsics.checkNotNullParameter(context, "");
            SimpleCache simpleCache2 = a.e;
            if (simpleCache2 != null) {
                return simpleCache2;
            }
            synchronized (this) {
                simpleCache = new SimpleCache(new File(context.getCacheDir(), "stryly_videos"), new LeastRecentlyUsedCacheEvictor(209715200L), new StandaloneDatabaseProvider(context));
                a.e = simpleCache;
            }
            return simpleCache;
        }
    }

    public a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.a = context;
        this.b = str;
        this.c = LazyKt.lazy(new b());
    }

    public static final class b extends Lambda implements Function0<CacheDataSource.Factory> {
        @Override // kotlin.jvm.functions.Function0
        public final CacheDataSource.Factory invoke() {
            SimpleCache simpleCacheA = a.d.a(a.this.a);
            CacheDataSink.Factory cache = new CacheDataSink.Factory().setCache(simpleCacheA);
            Intrinsics.checkNotNullExpressionValue(cache, "");
            Context context = a.this.a;
            DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
            factory.setUserAgent(a.this.b);
            Unit unit = Unit.INSTANCE;
            CacheDataSource.Factory flags = new CacheDataSource.Factory().setCache(simpleCacheA).setCacheWriteDataSinkFactory(cache).setCacheReadDataSourceFactory(new FileDataSource.Factory()).setUpstreamDataSourceFactory(new DefaultDataSource.Factory(context, factory)).setFlags(2);
            Intrinsics.checkNotNullExpressionValue(flags, "");
            return flags;
        }

        public b() {
            super(0);
        }
    }
}
