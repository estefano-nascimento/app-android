package br.com.xpinc.riskgenius.geniusenable.data.datasource;

import io.reactivex.Maybe;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/datasource/CustomerRiskGeniusDataSource;", "", "riskGeniusEnabled", "Lio/reactivex/Maybe;", "", "saveRiskValueInCache", "", "riskValue", "geniusenable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CustomerRiskGeniusDataSource {
    Maybe<Boolean> FlutterError();

    void FlutterError(boolean z);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static void ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
    }
}
