package androidx.compose.foundation.pager;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\r8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/foundation/pager/PagerStateImpl;", "Landroidx/compose/foundation/pager/PagerState;", "", "p0", "", "p1", "Lkotlin/Function0;", "p2", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "ToggleMessageCompanion", "()I", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableState;", "WakelockPlusApiCodec", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PagerStateImpl extends PagerState {
    private static final Saver<PagerStateImpl, ?> WakelockPlusApiCompanioncodec2 = ListSaverKt.FlutterError(new Function2<SaverScope, PagerStateImpl, List<? extends Object>>() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(SaverScope saverScope, PagerStateImpl pagerStateImpl) {
            return CollectionsKt.listOf(Integer.valueOf(pagerStateImpl.Messages_gKt.IsEnabledMessageCompanion()), Float.valueOf(pagerStateImpl.Messages_gKt.ColorUtils()), Integer.valueOf(pagerStateImpl.IsEnabledMessage.IsEnabledMessage().invoke().intValue()));
        }
    }, new Function1<List, PagerStateImpl>() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final PagerStateImpl invoke(final List<? extends Object> list) {
            Object obj = list.get(0);
            Intrinsics.checkNotNull(obj, "");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(1);
            Intrinsics.checkNotNull(obj2, "");
            return new PagerStateImpl(iIntValue, ((Float) obj2).floatValue(), new Function0<Integer>() { // from class: androidx.compose.foundation.pager.PagerStateImpl$Companion$Saver$2.1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    Object obj3 = list.get(2);
                    Intrinsics.checkNotNull(obj3, "");
                    return (Integer) obj3;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public MutableState<Function0<Integer>> IsEnabledMessage;

    public PagerStateImpl(int i, float f, Function0<Integer> function0) {
        super(i, f);
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(function0, null, 2, null);
    }

    @Override // androidx.compose.foundation.pager.PagerState
    public final int ToggleMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessage().invoke().intValue();
    }
}
