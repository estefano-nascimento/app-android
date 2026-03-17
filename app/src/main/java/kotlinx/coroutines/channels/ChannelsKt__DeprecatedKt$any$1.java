package kotlinx.coroutines.channels;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "any", ColorUtilsCompanion = "Deprecated.kt", FlutterError = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {WalletConstants.ERROR_CODE_INVALID_PARAMETERS}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$consume$iv"})
final class ChannelsKt__DeprecatedKt$any$1<E> extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return ChannelsKt__DeprecatedKt.ColorUtils(null, this);
    }

    ChannelsKt__DeprecatedKt$any$1(Continuation<? super ChannelsKt__DeprecatedKt$any$1> continuation) {
        super(continuation);
    }
}
