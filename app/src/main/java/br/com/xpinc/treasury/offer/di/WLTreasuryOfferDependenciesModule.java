package br.com.xpinc.treasury.offer.di;

import br.com.xpinc.treasury.offer.data.TreasuryOfferRepository;
import br.com.xpinc.treasury.offer.data.TreasuryOfferRepositoryImpl;
import br.com.xpinc.treasury.offer.data.TreasuryOfferService;
import br.com.xpinc.treasury.offer.domain.TreasuryOfferInteractor;
import br.com.xpinc.treasury.offer.domain.TreasuryOfferInteractorImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/treasury/offer/di/WLTreasuryOfferDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepositoryImpl;", "p0", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepositoryImpl;)Lbr/com/xpinc/treasury/offer/data/TreasuryOfferRepository;", "Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractorImpl;", "Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractorImpl;)Lbr/com/xpinc/treasury/offer/domain/TreasuryOfferInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLTreasuryOfferDependenciesModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract TreasuryOfferInteractor ColorUtilsCompanion(TreasuryOfferInteractorImpl p0);

    @Binds
    public abstract TreasuryOfferRepository IsEnabledMessage(TreasuryOfferRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/offer/di/WLTreasuryOfferDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/offer/data/TreasuryOfferService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/offer/data/TreasuryOfferService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final TreasuryOfferService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(TreasuryOfferService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (TreasuryOfferService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(TreasuryOfferService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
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
    public static final TreasuryOfferService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TreasuryOfferService treasuryOfferServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return treasuryOfferServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
