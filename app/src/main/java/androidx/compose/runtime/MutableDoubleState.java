package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u001c\u0010\u0006\u001a\u00020\u00038'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\t\"\u0004\b\u0004\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableDoubleState;", "Landroidx/compose/runtime/DoubleState;", "Landroidx/compose/runtime/MutableState;", "", "IsEnabledMessageCompanion", "()D", "ColorUtilsCompanion", "(D)V", "p0", "()Ljava/lang/Double;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MutableDoubleState extends DoubleState, MutableState<Double> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Double ColorUtilsCompanion();

    void ColorUtilsCompanion(double d);

    double IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(double d);

    /* JADX INFO: renamed from: androidx.compose.runtime.MutableDoubleState$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Double FlutterError(MutableDoubleState mutableDoubleState) {
            return Double.valueOf(mutableDoubleState.IsEnabledMessageCompanion());
        }

        public static void ColorUtils(MutableDoubleState mutableDoubleState, double d) {
            mutableDoubleState.ColorUtilsCompanion(d);
        }
    }
}
