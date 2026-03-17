package androidx.media3.datasource.cache;

import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.CacheKeyFactory;

/* JADX INFO: loaded from: classes6.dex */
public interface CacheKeyFactory {
    public static final CacheKeyFactory IsEnabledMessageCompanion = new CacheKeyFactory() { // from class: androidx.media3.datasource.cache.CacheKeyFactory$$ExternalSyntheticLambda0
        @Override // androidx.media3.datasource.cache.CacheKeyFactory
        public final String ColorUtilsCompanion(DataSpec dataSpec) {
            return CacheKeyFactory.CC.IsEnabledMessage(dataSpec);
        }
    };

    String ColorUtilsCompanion(DataSpec dataSpec);

    /* JADX INFO: renamed from: androidx.media3.datasource.cache.CacheKeyFactory$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ String IsEnabledMessage(DataSpec dataSpec) {
            return dataSpec.Messages_gKt != null ? dataSpec.Messages_gKt : dataSpec.WakelockPlusApi.toString();
        }

        static {
            CacheKeyFactory cacheKeyFactory = CacheKeyFactory.IsEnabledMessageCompanion;
        }
    }
}
