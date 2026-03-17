package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern;

import android.content.SharedPreferences;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/ShowInvestmentHomeAccountDisclaimer;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "", "WakelockPlusApiCodec", "()Lio/reactivex/Single;", "IsEnabledMessage", "Landroid/content/SharedPreferences;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShowInvestmentHomeAccountDisclaimer implements IShowDisclaimerStrategy {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    @Inject
    public ShowInvestmentHomeAccountDisclaimer(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessageCompanion = sharedPreferences;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/pattern/ShowInvestmentHomeAccountDisclaimer$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Completable ToggleMessage() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.pattern.ShowInvestmentHomeAccountDisclaimer$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ShowInvestmentHomeAccountDisclaimer.FlutterError(this.FlutterError, completableEmitter);
                int i5 = IsEnabledMessage + 63;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return completableCreate;
    }

    private static final void ColorUtils(ShowInvestmentHomeAccountDisclaimer showInvestmentHomeAccountDisclaimer, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(showInvestmentHomeAccountDisclaimer, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        try {
            SharedPreferences.Editor editorEdit = showInvestmentHomeAccountDisclaimer.IsEnabledMessageCompanion.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "");
            editorEdit.putInt("INVESTMENT_DISCLAIMER_VIEWS", 4);
            editorEdit.apply();
            completableEmitter.onComplete();
            int i4 = FlutterError + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            completableEmitter.onError(th);
        }
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    public final Single<Boolean> WakelockPlusApiCodec() {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 43;
        ColorUtils = i3 % 128;
        boolean z = true;
        if (i3 % 2 != 0) {
            try {
                i = this.IsEnabledMessageCompanion.getInt("INVESTMENT_DISCLAIMER_VIEWS", 0);
                z = i != 4;
            } catch (Throwable unused) {
            }
            Single<Boolean> singleJust = Single.just(Boolean.valueOf(z));
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            int i4 = FlutterError + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return singleJust;
        }
        try {
            i = this.IsEnabledMessageCompanion.getInt("INVESTMENT_DISCLAIMER_VIEWS", 0);
        } catch (Throwable unused2) {
        }
        if (i == 4) {
            z = z;
        }
        Single<Boolean> singleJust2 = Single.just(Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(singleJust2, "");
        int i42 = FlutterError + 27;
        ColorUtils = i42 % 128;
        int i52 = i42 % 2;
        return singleJust2;
        SharedPreferences.Editor editorEdit = this.IsEnabledMessageCompanion.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        editorEdit.putInt("INVESTMENT_DISCLAIMER_VIEWS", i + 1);
        editorEdit.apply();
        Single<Boolean> singleJust22 = Single.just(Boolean.valueOf(z));
        Intrinsics.checkNotNullExpressionValue(singleJust22, "");
        int i422 = FlutterError + 27;
        ColorUtils = i422 % 128;
        int i522 = i422 % 2;
        return singleJust22;
    }

    static {
        int i = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(ShowInvestmentHomeAccountDisclaimer showInvestmentHomeAccountDisclaimer, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(showInvestmentHomeAccountDisclaimer, completableEmitter);
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        int i5 = ColorUtils + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }
}
