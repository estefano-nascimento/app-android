package br.com.xpinc.antifraud.domain.handler;

import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.models.AntifraudOperationAction;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV2;", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandler;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;)V", "", "p1", "", "p2", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "Lio/reactivex/Completable;", "FlutterError", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;Z)Lio/reactivex/Completable;", "IsEnabledMessage", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "IsEnabledMessageCompanion", "Lio/reactivex/FlowableEmitter;", "Lio/reactivex/FlowableEmitter;", "Lio/reactivex/Flowable;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudAnalysisHandlerV2 implements AntifraudAnalysisHandler {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Flowable<SSEData> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AntifraudRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FlowableEmitter<SSEData> IsEnabledMessage;

    public AntifraudAnalysisHandlerV2(AntifraudRepository antifraudRepository) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        this.IsEnabledMessageCompanion = antifraudRepository;
        Flowable<SSEData> flowableCreate = Flowable.create(new FlowableOnSubscribe() { // from class: br.com.xpinc.antifraud.domain.handler.AntifraudAnalysisHandlerV2$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.FlowableOnSubscribe
            public final void subscribe(FlowableEmitter flowableEmitter) {
                int i = 2 % 2;
                int i2 = FlutterError + 65;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                AntifraudAnalysisHandlerV2.ColorUtilsCompanion(this.ColorUtils, flowableEmitter);
                int i4 = FlutterError + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }, BackpressureStrategy.BUFFER);
        Intrinsics.checkNotNullExpressionValue(flowableCreate, "");
        this.ColorUtils = flowableCreate;
    }

    private static final void ColorUtils(AntifraudAnalysisHandlerV2 antifraudAnalysisHandlerV2, FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(antifraudAnalysisHandlerV2, "");
            Intrinsics.checkNotNullParameter(flowableEmitter, "");
            antifraudAnalysisHandlerV2.IsEnabledMessage = flowableEmitter;
        } else {
            Intrinsics.checkNotNullParameter(antifraudAnalysisHandlerV2, "");
            Intrinsics.checkNotNullParameter(flowableEmitter, "");
            antifraudAnalysisHandlerV2.IsEnabledMessage = flowableEmitter;
            throw null;
        }
    }

    public final Flowable<SSEData> ColorUtilsCompanion(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Flowable<SSEData> flowableStartWith = this.ColorUtils.startWith(new SSEData(null, 0, Integer.valueOf(AntifraudOperationAction.V2_STARTER.INSTANCE.getValue()), null, null, null, 59, null));
        Intrinsics.checkNotNullExpressionValue(flowableStartWith, "");
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return flowableStartWith;
    }

    private static final CompletableSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return completableSource;
    }

    public final Completable FlutterError(AntifraudAnalysisData p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<SSEData> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0, p1);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.antifraud.domain.handler.AntifraudAnalysisHandlerV2$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 81;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AntifraudAnalysisHandlerV2.FlutterError(this.ColorUtils, (SSEData) obj);
                    throw null;
                }
                CompletableSource completableSourceFlutterError = AntifraudAnalysisHandlerV2.FlutterError(this.ColorUtils, (SSEData) obj);
                int i4 = IsEnabledMessage + 27;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return completableSourceFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Completable completableFlatMapCompletable = singleFlutterError.flatMapCompletable(new Function() { // from class: br.com.xpinc.antifraud.domain.handler.AntifraudAnalysisHandlerV2$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CompletableSource completableSourceColorUtilsCompanion = AntifraudAnalysisHandlerV2.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 33;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return completableSourceColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "");
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return completableFlatMapCompletable;
    }

    private static final CompletableSource ColorUtilsCompanion(AntifraudAnalysisHandlerV2 antifraudAnalysisHandlerV2, SSEData sSEData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudAnalysisHandlerV2, "");
        Intrinsics.checkNotNullParameter(sSEData, "");
        Integer action = sSEData.getAction();
        if (action != null && action.intValue() == -1) {
            int i2 = ColorUtils + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            sSEData = SSEData.copy$default(sSEData, null, 0, null, null, null, null, 59, null);
        }
        FlowableEmitter<SSEData> flowableEmitter = antifraudAnalysisHandlerV2.IsEnabledMessage;
        if (flowableEmitter != null) {
            int i4 = FlutterError + 47;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            flowableEmitter.onNext(sSEData);
        }
        return Completable.complete();
    }

    public static /* synthetic */ void ColorUtilsCompanion(AntifraudAnalysisHandlerV2 antifraudAnalysisHandlerV2, FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(antifraudAnalysisHandlerV2, flowableEmitter);
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    public static /* synthetic */ CompletableSource FlutterError(AntifraudAnalysisHandlerV2 antifraudAnalysisHandlerV2, SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(antifraudAnalysisHandlerV2, sSEData);
            obj.hashCode();
            throw null;
        }
        CompletableSource completableSourceColorUtilsCompanion = ColorUtilsCompanion(antifraudAnalysisHandlerV2, sSEData);
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return completableSourceColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = ColorUtils + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return completableSourceIsEnabledMessageCompanion;
    }
}
