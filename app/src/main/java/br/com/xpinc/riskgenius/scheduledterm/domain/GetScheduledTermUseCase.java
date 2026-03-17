package br.com.xpinc.riskgenius.scheduledterm.domain;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.riskgenius.scheduledterm.domain.model.ScheduledTermResult;
import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import com.squareup.moshi.JsonAdapter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Function;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\"BC\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/domain/GetScheduledTermUseCase;", "", "Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "p4", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "p5", "<init>", "(Lcom/squareup/moshi/JsonAdapter;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "FlutterError", "()Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "ColorUtils", "Lcom/squareup/moshi/JsonAdapter;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "ToggleMessageCompanion", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "WakelockPlusApi", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetScheduledTermUseCase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final JsonAdapter<TextContent> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfig FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AuthorizeRequestCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SimulateRiskCache WakelockPlusApi;

    @Inject
    public GetScheduledTermUseCase(@Named(IsEnabledMessage = "RiskGeniusScheduledTermAdapter") JsonAdapter<TextContent> jsonAdapter, RemoteConfig remoteConfig, Resources resources, IReporter iReporter, AuthorizeRequestCache authorizeRequestCache, @Named(IsEnabledMessage = "RiskGeniusScheduledTermRiskCache") SimulateRiskCache simulateRiskCache) {
        Intrinsics.checkNotNullParameter(jsonAdapter, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(authorizeRequestCache, "");
        Intrinsics.checkNotNullParameter(simulateRiskCache, "");
        this.ColorUtils = jsonAdapter;
        this.FlutterError = remoteConfig;
        this.IsEnabledMessageCompanion = resources;
        this.IsEnabledMessage = iReporter;
        this.ColorUtilsCompanion = authorizeRequestCache;
        this.WakelockPlusApi = simulateRiskCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase r8, io.reactivex.SingleEmitter r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase.IsEnabledMessage(br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase, io.reactivex.SingleEmitter):void");
    }

    public final Single<ScheduledTermResult> FlutterError() {
        int i = 2 % 2;
        Single<ScheduledTermResult> singleOnErrorReturn = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                GetScheduledTermUseCase.IsEnabledMessageCompanion(this.ColorUtils, singleEmitter);
                int i5 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.riskgenius.scheduledterm.domain.GetScheduledTermUseCase$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    GetScheduledTermUseCase.FlutterError(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                ScheduledTermResult scheduledTermResultFlutterError = GetScheduledTermUseCase.FlutterError(this.ColorUtils, (Throwable) obj);
                int i4 = FlutterError + 95;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return scheduledTermResultFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "");
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleOnErrorReturn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final ScheduledTermResult IsEnabledMessage(GetScheduledTermUseCase getScheduledTermUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(getScheduledTermUseCase, "");
        Intrinsics.checkNotNullParameter(th, "");
        getScheduledTermUseCase.IsEnabledMessage.FlutterError(th);
        ScheduledTermResult scheduledTermResultColorUtilsCompanion = getScheduledTermUseCase.ColorUtilsCompanion();
        int i4 = Messages_gKt + 33;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return scheduledTermResultColorUtilsCompanion;
        }
        throw null;
    }

    private final ScheduledTermResult ColorUtilsCompanion() {
        int i = 2 % 2;
        String string = this.IsEnabledMessageCompanion.getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        ScheduledTermResult.Term term = new ScheduledTermResult.Term(new TextContent(string, string2, string3));
        int i2 = WakelockPlusApi + 39;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return term;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/domain/GetScheduledTermUseCase$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 109;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ ScheduledTermResult FlutterError(GetScheduledTermUseCase getScheduledTermUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ScheduledTermResult scheduledTermResultIsEnabledMessage = IsEnabledMessage(getScheduledTermUseCase, th);
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return scheduledTermResultIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(GetScheduledTermUseCase getScheduledTermUseCase, SingleEmitter singleEmitter) throws IOException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(getScheduledTermUseCase, singleEmitter);
        int i4 = Messages_gKt + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
    }
}
