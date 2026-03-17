package x;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(ColorUtils = "getString", ColorUtilsCompanion = "DataStorePref.kt", FlutterError = "br.com.xpinc.xmd.common.util.DataStorePrefImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {52}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {Constants.KEY, "defaultValue"})
public final class g1 extends ContinuationImpl {
    public String ColorUtils;
    public /* synthetic */ Object ColorUtilsCompanion;
    public String FlutterError;
    public int IsEnabledMessage;
    public final /* synthetic */ f1 IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessage(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(f1 f1Var, Continuation<? super g1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = f1Var;
    }
}
