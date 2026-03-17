package br.com.xpinc.acquisition.components.inputvalue;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;", "", "checkErrorsForValue", "", "value", "", "onValueAdjustedByQuantity", "onQuantityChanged", FirebaseAnalytics.Param.QUANTITY, "forceNotify", "", "components_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionQuantityValuesListener {
    void ColorUtilsCompanion(double d);

    void IsEnabledMessageCompanion(double d);

    void IsEnabledMessageCompanion(double d, boolean z);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        public static /* synthetic */ void ColorUtils(AcquisitionQuantityValuesListener acquisitionQuantityValuesListener, double d) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            acquisitionQuantityValuesListener.IsEnabledMessageCompanion(d, true);
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
    }
}
