package kotlinx.coroutines.debug.internal;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;", "p0", "ColorUtils", "(Lkotlinx/coroutines/debug/internal/DebugProbesImpl$CoroutineOwner;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class DebugProbesImpl$dumpCoroutinesInfoImpl$3<R> extends Lambda implements Function1<DebugProbesImpl.CoroutineOwner<?>, R> {
    final /* synthetic */ Function2<DebugProbesImpl.CoroutineOwner<?>, CoroutineContext, R> $FlutterError;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final R invoke(DebugProbesImpl.CoroutineOwner<?> coroutineOwner) {
        CoroutineContext coroutineContext;
        DebugProbesImpl debugProbesImpl = DebugProbesImpl.FlutterError;
        if (DebugProbesImpl.ColorUtils(coroutineOwner) || (coroutineContext = coroutineOwner.ColorUtilsCompanion.IsEnabledMessageCompanion.get()) == null) {
            return null;
        }
        return this.$FlutterError.invoke(coroutineOwner, coroutineContext);
    }
}
