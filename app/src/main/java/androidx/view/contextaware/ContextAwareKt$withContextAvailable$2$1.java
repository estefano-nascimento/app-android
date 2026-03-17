package androidx.view.contextaware;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", "p0", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class ContextAwareKt$withContextAvailable$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ ContextAwareKt$withContextAvailable$2$listener$1 $FlutterError;
    final /* synthetic */ ContextAware $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        IsEnabledMessage(th);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(Throwable th) {
        this.$IsEnabledMessage.removeOnContextAvailableListener(this.$FlutterError);
    }
}
