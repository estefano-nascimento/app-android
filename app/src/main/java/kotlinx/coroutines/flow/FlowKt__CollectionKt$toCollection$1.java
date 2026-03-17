package kotlinx.coroutines.flow;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "toCollection", ColorUtilsCompanion = "Collection.kt", FlutterError = "kotlinx.coroutines.flow.FlowKt__CollectionKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {26}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {FirebaseAnalytics.Param.DESTINATION})
final class FlowKt__CollectionKt$toCollection$1<T, C extends Collection<? super T>> extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return FlowKt.ColorUtils((Flow) null, (Collection) null, this);
    }

    FlowKt__CollectionKt$toCollection$1(Continuation<? super FlowKt__CollectionKt$toCollection$1> continuation) {
        super(continuation);
    }
}
