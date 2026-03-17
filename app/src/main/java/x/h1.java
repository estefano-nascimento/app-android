package x;

import androidx.content.preferences.core.MutablePreferences;
import androidx.content.preferences.core.Preferences;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DataStorePref.kt", FlutterError = "br.com.xpinc.xmd.common.util.DataStorePrefImpl$putString$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class h1 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Preferences.Key<String> ColorUtils;
    public final /* synthetic */ String IsEnabledMessage;
    public /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((h1) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.IsEnabledMessageCompanion;
        String str = this.IsEnabledMessage;
        if (str == null) {
            mutablePreferences.IsEnabledMessage(this.ColorUtils);
        } else {
            Preferences.Key<String> key = this.ColorUtils;
            Intrinsics.checkNotNullParameter(key, "");
            mutablePreferences.IsEnabledMessage(key, str);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h1 h1Var = new h1(this.IsEnabledMessage, this.ColorUtils, continuation);
        h1Var.IsEnabledMessageCompanion = obj;
        return h1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(String str, Preferences.Key<String> key, Continuation<? super h1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = str;
        this.ColorUtils = key;
    }
}
