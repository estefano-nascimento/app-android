package br.com.xp.productfilterrepository.di;

import br.com.xp.productfilterrepository.data.WealthProductFilterRepository;
import br.com.xp.productfilterrepository.data.WealthProductFilterRepositoryImpl;
import br.com.xp.productfilterrepository.data.WealthProductFiltersService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productfilterrepository/di/WealthProductFilterRepositoryModule;", "", "<init>", "()V", "Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepositoryImpl;", "p0", "Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepositoryImpl;)Lbr/com/xp/productfilterrepository/data/WealthProductFilterRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WealthProductFilterRepositoryModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract WealthProductFilterRepository IsEnabledMessageCompanion(WealthProductFilterRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productfilterrepository/di/WealthProductFilterRepositoryModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final WealthProductFiltersService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(WealthProductFiltersService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            WealthProductFiltersService wealthProductFiltersService = (WealthProductFiltersService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 13;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return wealthProductFiltersService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final WealthProductFiltersService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthProductFiltersService wealthProductFiltersServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return wealthProductFiltersServiceColorUtilsCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 31;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
