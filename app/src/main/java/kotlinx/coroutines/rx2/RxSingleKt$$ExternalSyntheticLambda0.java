package kotlinx.coroutines.rx2;

import android.os.Process;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RxSingleKt$$ExternalSyntheticLambda0 implements SingleOnSubscribe {
    public static int ColorUtils;
    public static int ColorUtilsCompanion;
    public final /* synthetic */ Function2 FlutterError;
    public final /* synthetic */ CoroutineScope IsEnabledMessage;
    public final /* synthetic */ CoroutineContext IsEnabledMessageCompanion;

    public static int IsEnabledMessage() {
        int i = ColorUtilsCompanion;
        int i2 = i % 7071727;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iMyUid = Process.myUid();
        ColorUtils = iMyUid;
        return iMyUid;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        RxSingleKt.IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, singleEmitter);
    }
}
