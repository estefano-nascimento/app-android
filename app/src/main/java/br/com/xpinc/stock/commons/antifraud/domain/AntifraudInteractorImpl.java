package br.com.xpinc.stock.commons.antifraud.domain;

import android.content.Context;
import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractorImpl;", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "p2", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/antifraud/AntifraudSDK;)V", "", "", "Lio/reactivex/Single;", "IsEnabledMessage", "(Ljava/lang/String;I)Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "ColorUtils", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudInteractorImpl implements AntifraudInteractor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final UserSessionManager FlutterError;
    private final AntifraudSDK IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    @Inject
    public AntifraudInteractorImpl(Context context, UserSessionManager userSessionManager, AntifraudSDK antifraudSDK) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(antifraudSDK, "");
        this.ColorUtils = context;
        this.FlutterError = userSessionManager;
        this.IsEnabledMessage = antifraudSDK;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor
    public final Single<String> IsEnabledMessage(String p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AntifraudResult> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(this.ColorUtils, p1, p0, this.FlutterError.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                AntifraudResult antifraudResult = (AntifraudResult) obj;
                if (i3 % 2 != 0) {
                    AntifraudInteractorImpl.IsEnabledMessage(antifraudResult);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = AntifraudInteractorImpl.IsEnabledMessage(antifraudResult);
                int i4 = IsEnabledMessage + 43;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceIsEnabledMessage;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleColorUtilsCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractorImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = AntifraudInteractorImpl.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private static final SingleSource FlutterError(AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(antifraudResult, "");
            Single.just(antifraudResult.getAntifraudId());
            throw null;
        }
        Intrinsics.checkNotNullParameter(antifraudResult, "");
        Single singleJust = Single.just(antifraudResult.getAntifraudId());
        int i3 = ColorUtilsCompanion + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return singleJust;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(AntifraudResult antifraudResult) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(antifraudResult);
        int i4 = ColorUtils + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }
}
