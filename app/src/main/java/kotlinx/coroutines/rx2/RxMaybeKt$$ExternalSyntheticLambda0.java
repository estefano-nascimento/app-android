package kotlinx.coroutines.rx2;

import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RxMaybeKt$$ExternalSyntheticLambda0 implements MaybeOnSubscribe {
    public final /* synthetic */ Function2 ColorUtils;
    public final /* synthetic */ CoroutineScope IsEnabledMessage;
    public final /* synthetic */ CoroutineContext IsEnabledMessageCompanion;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter maybeEmitter) {
        RxMaybeKt.ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, maybeEmitter);
    }
}
