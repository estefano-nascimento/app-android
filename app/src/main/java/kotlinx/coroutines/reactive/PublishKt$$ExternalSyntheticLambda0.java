package kotlinx.coroutines.reactive;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class PublishKt$$ExternalSyntheticLambda0 implements Publisher {
    public final /* synthetic */ CoroutineContext ColorUtils;
    public final /* synthetic */ Function2 FlutterError;
    public final /* synthetic */ CoroutineScope IsEnabledMessage;
    public final /* synthetic */ Function2 IsEnabledMessageCompanion;

    @Override // org.reactivestreams.Publisher
    public final void subscribe(Subscriber subscriber) {
        PublishKt.IsEnabledMessage(this.IsEnabledMessage, this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, subscriber);
    }
}
