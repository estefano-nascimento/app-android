package kotlinx.coroutines.selects;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u000e8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0001\u0011"}, d2 = {"Lkotlinx/coroutines/selects/SelectInstance;", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "Lkotlinx/coroutines/DisposableHandle;", "p0", "", "FlutterError", "(Lkotlinx/coroutines/DisposableHandle;)V", "IsEnabledMessage", "(Ljava/lang/Object;)V", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lkotlin/coroutines/CoroutineContext;", "ColorUtils", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SelectInstance<R> {
    CoroutineContext ColorUtils();

    boolean ColorUtilsCompanion(Object p0, Object p1);

    void FlutterError(DisposableHandle p0);

    void IsEnabledMessage(Object p0);
}
