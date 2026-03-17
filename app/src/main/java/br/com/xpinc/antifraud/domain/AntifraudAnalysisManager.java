package br.com.xpinc.antifraud.domain;

import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.data.models.AntifraudAnalysisData;
import br.com.xpinc.antifraud.data.models.SSEData;
import br.com.xpinc.antifraud.domain.handler.AntifraudAnalysisHandlerV1;
import br.com.xpinc.antifraud.domain.handler.AntifraudAnalysisHandlerV2;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001d"}, d2 = {"Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisManager;", "", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p0", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "p1", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;)V", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/SSEData;", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;", "", "Lio/reactivex/Completable;", "ColorUtils", "(Lbr/com/xpinc/antifraud/data/models/AntifraudAnalysisData;Z)Lio/reactivex/Completable;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV1;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV1;", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV2;", "Lbr/com/xpinc/antifraud/domain/handler/AntifraudAnalysisHandlerV2;", "", "Ljava/lang/String;", "()Ljava/lang/String;", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudAnalysisManager {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final AntifraudAnalysisHandlerV2 ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String IsEnabledMessage;
    private final FeatureManager FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AntifraudRepository ColorUtilsCompanion;
    private final AntifraudAnalysisHandlerV1 IsEnabledMessageCompanion;

    public AntifraudAnalysisManager(AntifraudRepository antifraudRepository, FeatureManager featureManager) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        this.ColorUtilsCompanion = antifraudRepository;
        this.FlutterError = featureManager;
        this.IsEnabledMessageCompanion = new AntifraudAnalysisHandlerV1(antifraudRepository);
        this.ColorUtils = new AntifraudAnalysisHandlerV2(antifraudRepository);
        this.IsEnabledMessage = "v1";
    }

    public final Flowable<SSEData> IsEnabledMessage(AntifraudAnalysisInputData p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.FlutterError.IsEnabledMessageCompanion()) {
            this.IsEnabledMessage = "v1";
            Flowable<SSEData> flowableFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0.getProductAggregateId(), String.valueOf(p0.getProductId()), p0.isLoggedIn());
            int i2 = Messages_gKt + 103;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return flowableFlutterError;
        }
        this.IsEnabledMessage = "v2";
        AntifraudAnalysisHandlerV2 antifraudAnalysisHandlerV2 = this.ColorUtils;
        String productAggregateId = p0.getProductAggregateId();
        String strValueOf = String.valueOf(p0.getProductId());
        p0.isLoggedIn();
        Flowable<SSEData> flowableColorUtilsCompanion = antifraudAnalysisHandlerV2.ColorUtilsCompanion(productAggregateId, strValueOf);
        int i4 = Messages_gKt + 91;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return flowableColorUtilsCompanion;
    }

    public final Completable ColorUtils(AntifraudAnalysisData p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Intrinsics.areEqual(this.IsEnabledMessage, "v2")) {
            return this.IsEnabledMessageCompanion.FlutterError(p0, p1);
        }
        int i2 = Messages_gKt + 73;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtils.FlutterError(p0, p1);
            obj.hashCode();
            throw null;
        }
        Completable completableFlutterError = this.ColorUtils.FlutterError(p0, p1);
        int i3 = Messages_gKt + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return completableFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return str;
    }
}
