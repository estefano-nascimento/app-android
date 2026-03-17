package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u001c\u0010\u0007\u001a\u00020\u00038'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0004\u0010\u0006R$\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/IntState;", "Landroidx/compose/runtime/MutableState;", "", "IsEnabledMessageCompanion", "()I", "(I)V", "FlutterError", "p0", "ColorUtils", "()Ljava/lang/Integer;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MutableIntState extends IntState, MutableState<Integer> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    Integer ColorUtils();

    void FlutterError(int i);

    @Override // androidx.compose.runtime.IntState
    int IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int i);

    /* JADX INFO: renamed from: androidx.compose.runtime.MutableIntState$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Integer IsEnabledMessage(MutableIntState mutableIntState) {
            return Integer.valueOf(mutableIntState.IsEnabledMessageCompanion());
        }

        public static void IsEnabledMessage(MutableIntState mutableIntState, int i) {
            mutableIntState.IsEnabledMessageCompanion(i);
        }
    }
}
