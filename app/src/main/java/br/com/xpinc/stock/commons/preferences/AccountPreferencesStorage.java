package br.com.xpinc.stock.commons.preferences;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H&J\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000bH&J7\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u0001H\u000eH&¢\u0006\u0002\u0010\u0011J3\u0010\u0012\u001a\u00020\b\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u0001H\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0010H&¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;", "", "getBoolean", "", Constants.KEY, "Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;", "default", "putBoolean", "", "value", "getString", "", "putString", "getJsonModel", "T", "clazz", "Ljava/lang/Class;", "(Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "putJsonObject", "(Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;Ljava/lang/Object;Ljava/lang/Class;)V", "commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AccountPreferencesStorage {
    <T> void ColorUtilsCompanion(StocksPreferencesKeys stocksPreferencesKeys, T t, Class<T> cls);

    <T> T FlutterError(StocksPreferencesKeys stocksPreferencesKeys, Class<T> cls, T t);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ Object ColorUtilsCompanion(AccountPreferencesStorage accountPreferencesStorage, StocksPreferencesKeys stocksPreferencesKeys, Class cls) {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objFlutterError = accountPreferencesStorage.FlutterError(stocksPreferencesKeys, cls, null);
            int i4 = IsEnabledMessageCompanion + 47;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return objFlutterError;
        }
    }
}
