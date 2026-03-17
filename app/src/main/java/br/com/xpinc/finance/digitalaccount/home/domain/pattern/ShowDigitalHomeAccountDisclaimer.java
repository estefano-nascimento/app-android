package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import android.content.SharedPreferences;
import br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/ShowDigitalHomeAccountDisclaimer;", "Lbr/com/xpinc/financecomponenents/patterns/IShowDisclaimerStrategy;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "", "WakelockPlusApiCodec", "()Lio/reactivex/Single;", "FlutterError", "Landroid/content/SharedPreferences;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShowDigitalHomeAccountDisclaimer implements IShowDisclaimerStrategy {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    @Inject
    public ShowDigitalHomeAccountDisclaimer(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtilsCompanion = sharedPreferences;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/ShowDigitalHomeAccountDisclaimer$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ShowDigitalHomeAccountDisclaimer.FlutterError(this.ColorUtils, completableEmitter);
                    throw null;
                }
                ShowDigitalHomeAccountDisclaimer.FlutterError(this.ColorUtils, completableEmitter);
                int i4 = IsEnabledMessageCompanion + 105;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return completableCreate;
        }
        throw null;
    }

    private static final void ColorUtils(ShowDigitalHomeAccountDisclaimer showDigitalHomeAccountDisclaimer, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(showDigitalHomeAccountDisclaimer, "");
                Intrinsics.checkNotNullParameter(completableEmitter, "");
                SharedPreferences.Editor editorEdit = showDigitalHomeAccountDisclaimer.ColorUtilsCompanion.edit();
                editorEdit.putInt("DIGITAL_DISCLAIMER_VIEWS", 5);
                editorEdit.apply();
            } else {
                Intrinsics.checkNotNullParameter(showDigitalHomeAccountDisclaimer, "");
                Intrinsics.checkNotNullParameter(completableEmitter, "");
                SharedPreferences.Editor editorEdit2 = showDigitalHomeAccountDisclaimer.ColorUtilsCompanion.edit();
                editorEdit2.putInt("DIGITAL_DISCLAIMER_VIEWS", 4);
                editorEdit2.apply();
            }
            completableEmitter.onComplete();
        } catch (Throwable th) {
            completableEmitter.onError(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r1 != 4) goto L10;
     */
    @Override // br.com.xpinc.financecomponenents.patterns.IShowDisclaimerStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<java.lang.Boolean> WakelockPlusApiCodec() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer.ColorUtilsCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = "DIGITAL_DISCLAIMER_VIEWS"
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1e
            android.content.SharedPreferences r1 = r6.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L1c
            int r1 = r1.getInt(r2, r3)     // Catch: java.lang.Throwable -> L1c
            if (r1 == r0) goto L1c
            r3 = r4
            goto L27
        L1c:
            r3 = r4
            goto L35
        L1e:
            android.content.SharedPreferences r1 = r6.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L35
            int r1 = r1.getInt(r2, r3)     // Catch: java.lang.Throwable -> L35
            r5 = 4
            if (r1 == r5) goto L35
        L27:
            android.content.SharedPreferences r5 = r6.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L35
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L35
            int r1 = r1 + r4
            r5.putInt(r2, r1)     // Catch: java.lang.Throwable -> L35
            r5.apply()     // Catch: java.lang.Throwable -> L35
            goto L1c
        L35:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            io.reactivex.Single r1 = io.reactivex.Single.just(r1)
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer.IsEnabledMessage
            int r2 = r2 + 15
            int r3 = r2 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.domain.pattern.ShowDigitalHomeAccountDisclaimer.WakelockPlusApiCodec():io.reactivex.Single");
    }

    static {
        int i = ColorUtils + 99;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 26 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(ShowDigitalHomeAccountDisclaimer showDigitalHomeAccountDisclaimer, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(showDigitalHomeAccountDisclaimer, completableEmitter);
        int i4 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
