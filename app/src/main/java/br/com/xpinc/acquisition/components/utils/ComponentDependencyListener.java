package br.com.xpinc.acquisition.components.utils;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\fJ/\u0010\r\u001a\u00020\b2%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "", "notifyIds", "", "", "getNotifyIds", "()Ljava/util/List;", "onQuantityChangedFromDependency", "", FirebaseAnalytics.Param.QUANTITY, "", "unitValue", "(DLjava/lang/Double;)V", "onMaximumValueRequestedFromDependency", "onQuantityChanged", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "components_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ComponentDependencyListener {
    void ColorUtilsCompanion(double d, Double d2);

    void IsEnabledMessage(Function1<? super Double, Unit> function1);

    List<String> IsEnabledMessageCompanion();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ void IsEnabledMessageCompanion(ComponentDependencyListener componentDependencyListener, double d) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            componentDependencyListener.ColorUtilsCompanion(d, null);
            if (i3 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }
}
