package kotlinx.coroutines.rx2;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RxObservableKt$$ExternalSyntheticLambda0 implements ObservableOnSubscribe {
    public final /* synthetic */ CoroutineContext ColorUtils;
    public final /* synthetic */ Function2 ColorUtilsCompanion;
    public final /* synthetic */ CoroutineScope IsEnabledMessage;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        RxObservableKt.IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, observableEmitter);
    }
}
