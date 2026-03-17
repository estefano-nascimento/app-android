package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u001c\u0010\b\u001a\u00020\u00038'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\u0004\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableFloatState;", "Landroidx/compose/runtime/FloatState;", "Landroidx/compose/runtime/MutableState;", "", "IsEnabledMessageCompanion", "()F", "IsEnabledMessage", "(F)V", "FlutterError", "p0", "ColorUtilsCompanion", "()Ljava/lang/Float;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MutableFloatState extends FloatState, MutableState<Float> {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Float ColorUtilsCompanion();

    void IsEnabledMessage(float f);

    @Override // androidx.compose.runtime.FloatState
    float IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(float f);

    /* JADX INFO: renamed from: androidx.compose.runtime.MutableFloatState$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static Float ColorUtilsCompanion(MutableFloatState mutableFloatState) {
            return Float.valueOf(mutableFloatState.IsEnabledMessageCompanion());
        }

        public static void IsEnabledMessage(MutableFloatState mutableFloatState, float f) {
            mutableFloatState.IsEnabledMessage(f);
        }
    }
}
