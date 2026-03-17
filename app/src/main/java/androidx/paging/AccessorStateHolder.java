package androidx.paging;

import androidx.paging.LoadStates;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\n\u001a\u00028\u0002\"\u0004\b\u0002\u0010\u00062\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00028\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Landroidx/paging/AccessorStateHolder;", "", "Key", "Value", "<init>", "()V", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "Landroidx/paging/AccessorState;", "p0", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/paging/LoadStates;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/flow/MutableStateFlow;", "ColorUtilsCompanion", "Landroidx/paging/AccessorState;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;"}, k = 1, mv = {1, 4, 2})
final class AccessorStateHolder<Key, Value> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AccessorState<Key, Value> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ReentrantLock ColorUtilsCompanion = new ReentrantLock();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final MutableStateFlow<LoadStates> FlutterError;

    public AccessorStateHolder() {
        LoadStates.Companion companion = LoadStates.INSTANCE;
        this.FlutterError = StateFlowKt.IsEnabledMessage(LoadStates.Companion.ColorUtilsCompanion());
        this.IsEnabledMessageCompanion = new AccessorState<>();
    }

    public final <R> R FlutterError(Function1<? super AccessorState<Key, Value>, ? extends R> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ReentrantLock reentrantLock = this.ColorUtilsCompanion;
        reentrantLock.lock();
        try {
            R rInvoke = p0.invoke(this.IsEnabledMessageCompanion);
            this.FlutterError.ColorUtilsCompanion(this.IsEnabledMessageCompanion.FlutterError());
            return rInvoke;
        } finally {
            reentrantLock.unlock();
        }
    }
}
