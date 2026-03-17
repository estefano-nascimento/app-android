package androidx.paging;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0005H\u0086@¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Landroidx/paging/PageEvent;", "p0", "Lkotlin/coroutines/Continuation;", "p1", "IsEnabledMessage", "(Landroidx/paging/PageEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "onEvent", ColorUtilsCompanion = "Separators.kt", FlutterError = "androidx.paging.SeparatorState", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {213, ModuleDescriptor.MODULE_VERSION}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
final class SeparatorState$onEvent$1 extends ContinuationImpl {
    int ColorUtils;
    Object FlutterError;
    final /* synthetic */ SeparatorState IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.IsEnabledMessage((PageEvent) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SeparatorState$onEvent$1(SeparatorState separatorState, Continuation continuation) {
        super(continuation);
        this.IsEnabledMessage = separatorState;
    }
}
