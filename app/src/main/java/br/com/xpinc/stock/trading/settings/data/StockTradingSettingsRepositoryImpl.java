package br.com.xpinc.stock.trading.settings.data;

import br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage;
import br.com.xpinc.stock.commons.preferences.StocksPreferencesKeys;
import br.com.xpinc.stock.trading.settings.data.model.StockTradingSettingsEntity;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepositoryImpl;", "Lbr/com/xpinc/stock/trading/settings/data/StockTradingSettingsRepository;", "Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;", "p0", "<init>", "(Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingSettingsRepositoryImpl implements StockTradingSettingsRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final AccountPreferencesStorage ColorUtilsCompanion;

    @Inject
    public StockTradingSettingsRepositoryImpl(AccountPreferencesStorage accountPreferencesStorage) {
        Intrinsics.checkNotNullParameter(accountPreferencesStorage, "");
        this.ColorUtilsCompanion = accountPreferencesStorage;
    }

    @Override // br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepository
    public final Single<StockTradingSettings> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        Single<StockTradingSettings> singleFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 57;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 14 / 0;
        }
        return singleFlutterError;
    }

    private static final Boolean IsEnabledMessage(StockTradingSettings stockTradingSettings, StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImpl) {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingSettings, "");
            Intrinsics.checkNotNullParameter(stockTradingSettingsRepositoryImpl, "");
            StockTradingSettingsEntity.Companion companion = StockTradingSettingsEntity.INSTANCE;
            stockTradingSettingsRepositoryImpl.ColorUtilsCompanion.ColorUtilsCompanion(StocksPreferencesKeys.IsEnabledMessage, StockTradingSettingsEntity.Companion.ColorUtils(stockTradingSettings), StockTradingSettingsEntity.class);
            bool = Boolean.TRUE;
            int i3 = 51 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stockTradingSettings, "");
            Intrinsics.checkNotNullParameter(stockTradingSettingsRepositoryImpl, "");
            StockTradingSettingsEntity.Companion companion2 = StockTradingSettingsEntity.INSTANCE;
            stockTradingSettingsRepositoryImpl.ColorUtilsCompanion.ColorUtilsCompanion(StocksPreferencesKeys.IsEnabledMessage, StockTradingSettingsEntity.Companion.ColorUtils(stockTradingSettings), StockTradingSettingsEntity.class);
            bool = Boolean.TRUE;
        }
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    private final Single<StockTradingSettings> FlutterError() {
        int i = 2 % 2;
        Single<StockTradingSettings> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.trading.settings.data.StockTradingSettingsRepositoryImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockTradingSettingsRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtils);
                    throw null;
                }
                StockTradingSettings stockTradingSettingsIsEnabledMessageCompanion = StockTradingSettingsRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtils);
                int i4 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return stockTradingSettingsIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final StockTradingSettings FlutterError(StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingSettingsRepositoryImpl, "");
            StockTradingSettingsEntity.Companion companion = StockTradingSettingsEntity.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingSettingsRepositoryImpl, "");
        StockTradingSettingsEntity.Companion companion2 = StockTradingSettingsEntity.INSTANCE;
        StockTradingSettingsEntity stockTradingSettingsEntity = (StockTradingSettingsEntity) AccountPreferencesStorage.DefaultImpls.ColorUtilsCompanion(stockTradingSettingsRepositoryImpl.ColorUtilsCompanion, StocksPreferencesKeys.IsEnabledMessage, StockTradingSettingsEntity.class);
        if (stockTradingSettingsEntity == null) {
            stockTradingSettingsEntity = new StockTradingSettingsEntity(null, false, null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 511, null);
        }
        StockTradingSettings stockTradingSettingsColorUtilsCompanion = StockTradingSettingsEntity.Companion.ColorUtilsCompanion(stockTradingSettingsEntity);
        int i3 = ColorUtils + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingSettingsColorUtilsCompanion;
    }

    public static /* synthetic */ StockTradingSettings IsEnabledMessageCompanion(StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSettings stockTradingSettingsFlutterError = FlutterError(stockTradingSettingsRepositoryImpl);
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        int i5 = ColorUtils + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingSettingsFlutterError;
    }

    public static /* synthetic */ Boolean IsEnabledMessageCompanion(StockTradingSettings stockTradingSettings, StockTradingSettingsRepositoryImpl stockTradingSettingsRepositoryImpl) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessage = IsEnabledMessage(stockTradingSettings, stockTradingSettingsRepositoryImpl);
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessage;
    }
}
