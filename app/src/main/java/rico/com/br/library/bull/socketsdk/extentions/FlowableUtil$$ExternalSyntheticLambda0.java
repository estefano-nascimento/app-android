package rico.com.br.library.bull.socketsdk.extentions;

import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class FlowableUtil$$ExternalSyntheticLambda0 implements FlowableOnSubscribe {
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.FlowableOnSubscribe
    public final void subscribe(FlowableEmitter flowableEmitter) {
        FlowableUtil.FlutterError(this.FlutterError, flowableEmitter);
    }
}
