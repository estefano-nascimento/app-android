package br.com.xpinc.antifraud.domain.handler;

import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV1;", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandler;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p0", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;)V", "", "p1", "", "p2", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Z)Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;Z)Lio/reactivex/Completable;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudAnalysisHandlerV1 implements AntifraudAnalysisHandler {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AntifraudRepository ColorUtils;

    public AntifraudAnalysisHandlerV1(AntifraudRepository antifraudRepository) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        this.ColorUtils = antifraudRepository;
    }

    public final Flowable<SSEData> FlutterError(String p0, String p1, boolean p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Flowable<SSEData> flowableColorUtils = this.ColorUtils.ColorUtils(p0, p1, p2);
        int i4 = IsEnabledMessage + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return flowableColorUtils;
    }

    public final Completable FlutterError(AntifraudAnalysisData p0, boolean p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableColorUtils = this.ColorUtils.ColorUtils(p0, p1);
        int i4 = IsEnabledMessage + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return completableColorUtils;
        }
        throw null;
    }
}
