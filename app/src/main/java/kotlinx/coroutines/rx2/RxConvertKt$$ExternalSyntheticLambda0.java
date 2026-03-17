package kotlinx.coroutines.rx2;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RxConvertKt$$ExternalSyntheticLambda0 implements ObservableOnSubscribe {
    public final /* synthetic */ Flow FlutterError;
    public final /* synthetic */ CoroutineContext IsEnabledMessageCompanion;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        observableEmitter.setCancellable(new RxCancellable(BuildersKt.ColorUtilsCompanion(GlobalScope.INSTANCE, Dispatchers.ColorUtils().plus(this.IsEnabledMessageCompanion), CoroutineStart.ATOMIC, new RxConvertKt$asObservable$1$job$1(this.FlutterError, observableEmitter, null))));
    }
}
