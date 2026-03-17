package kotlinx.coroutines.rx2;

import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RxCompletableKt$$ExternalSyntheticLambda0 implements CompletableOnSubscribe {
    public final /* synthetic */ CoroutineScope ColorUtils;
    public final /* synthetic */ CoroutineContext FlutterError;
    public final /* synthetic */ Function2 IsEnabledMessageCompanion;

    @Override // io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter) {
        RxCompletableKt.ColorUtilsCompanion(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, completableEmitter);
    }
}
