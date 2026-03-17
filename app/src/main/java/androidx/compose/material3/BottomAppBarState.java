package androidx.compose.material3;

import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0014\u0010\u0005\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001c\u0010\b\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0004\"\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0006\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0004\"\u0004\b\t\u0010\u0007R\u001c\u0010\u0003\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0004\"\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/BottomAppBarState;", "", "", "FlutterError", "()F", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "(F)V", "IsEnabledMessage", "ColorUtils", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface BottomAppBarState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    float ColorUtils();

    void ColorUtils(float f);

    float ColorUtilsCompanion();

    void ColorUtilsCompanion(float f);

    float FlutterError();

    void IsEnabledMessage(float f);

    float IsEnabledMessageCompanion();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/material3/BottomAppBarState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/BottomAppBarState;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final Saver<BottomAppBarState, ?> IsEnabledMessage = ListSaverKt.FlutterError(new Function2<SaverScope, BottomAppBarState, List<? extends Float>>() { // from class: androidx.compose.material3.BottomAppBarState$Companion$Saver$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final List<Float> invoke(SaverScope saverScope, BottomAppBarState bottomAppBarState) {
                return CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(bottomAppBarState.ColorUtilsCompanion()), Float.valueOf(bottomAppBarState.ColorUtils()), Float.valueOf(bottomAppBarState.IsEnabledMessageCompanion())});
            }
        }, new Function1<List<? extends Float>, BottomAppBarState>() { // from class: androidx.compose.material3.BottomAppBarState$Companion$Saver$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final BottomAppBarState invoke(List<Float> list) {
                return AppBarKt.ColorUtils(list.get(0).floatValue(), list.get(1).floatValue(), list.get(2).floatValue());
            }
        });

        private Companion() {
        }
    }
}
