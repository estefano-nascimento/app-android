package br.com.xp.main.v2.main.domain;

import android.content.SharedPreferences;
import android.content.res.Resources;
import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.NotInitializedException;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xpinc.commons.privacysecurity.domain.PrivacySecurityProvider;
import br.com.xpinc.commons.privacysecurity.domain.model.PrivacyOption;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 62\u00020\u0001:\u00016BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020#H\u0016¢\u0006\u0004\b*\u0010%J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010\u0018J\u000f\u0010,\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010\u0018R\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010.R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010/R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00100R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u0014\u0010+\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00103R\u0014\u0010,\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00104R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105"}, d2 = {"Lbr/com/xp/main/v2/main/domain/MainInteractorImp;", "Lbr/com/xp/main/v2/main/domain/MainInteractor;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Landroid/content/res/Resources;", "p1", "Lbr/com/xp/notificationdata/data/NotificationCache;", "p2", "Landroid/content/SharedPreferences;", "p3", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p4", "Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;", "p5", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "p6", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p7", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "p8", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/res/Resources;Lbr/com/xp/notificationdata/data/NotificationCache;Landroid/content/SharedPreferences;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;)V", "", "IsEnabledMessageCompanion", "()Z", "WakelockPlusApiCompanioncodec2", "ColorUtilsCompanion", "Lio/reactivex/Single;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "ColorUtils", "()Lio/reactivex/Maybe;", "ArtificialStackFrames", "Lio/reactivex/Completable;", "WakelockPlusApiCompanion", "()Lio/reactivex/Completable;", "WakelockPlusApi", "", "FlutterError", "()V", "Messages_gKt", "ToggleMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Landroid/content/res/Resources;", "Lbr/com/xp/notificationdata/data/NotificationCache;", "Landroid/content/SharedPreferences;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lbr/com/xpinc/commons/privacysecurity/domain/PrivacySecurityProvider;", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainInteractorImp implements MainInteractor {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PrivacySecurityProvider WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PortfolioProvider WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NotificationCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CleanUserSession ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SelectedFlavor ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = i5 | i6 | (~i4);
        int i8 = (~((~i5) | i6)) | (~(i5 | i4));
        int i9 = (~(i4 | (~i6))) | i5;
        int i10 = i5 + i6 + i + ((-1069702238) * i2) + (1645725337 * i3);
        int i11 = i10 * i10;
        int i12 = ((i5 * 2084108943) - 1824784384) + (2084108943 * i6) + (i7 * (-929364622)) + (929364622 * i8) + ((-929364622) * i9) + (1154744320 * i) + ((-1977090048) * i2) + (448004096 * i3) + (1807155200 * i11);
        int i13 = (i5 * (-999696423)) + 1136243370 + (i6 * (-999696423)) + (i7 * 830) + (i8 * (-830)) + (i9 * 830) + (i * (-999695593)) + (i2 * 636963214) + (i3 * (-1077364033)) + (i11 * 980484096);
        int i14 = i12 + (i13 * i13 * 1287192576);
        return i14 != 1 ? i14 != 2 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public MainInteractorImp(CustomerCache customerCache, Resources resources, NotificationCache notificationCache, SharedPreferences sharedPreferences, FirebaseRemoteConfig firebaseRemoteConfig, PrivacySecurityProvider privacySecurityProvider, CleanUserSession cleanUserSession, SelectedFlavor selectedFlavor, PortfolioProvider portfolioProvider) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(notificationCache, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(privacySecurityProvider, "");
        Intrinsics.checkNotNullParameter(cleanUserSession, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(portfolioProvider, "");
        this.FlutterError = customerCache;
        this.ColorUtilsCompanion = resources;
        this.ColorUtils = notificationCache;
        this.IsEnabledMessageCompanion = sharedPreferences;
        this.IsEnabledMessage = firebaseRemoteConfig;
        this.WakelockPlusApiCompanion = privacySecurityProvider;
        this.ToggleMessageCompanion = cleanUserSession;
        this.ToggleMessage = selectedFlavor;
        this.WakelockPlusApi = portfolioProvider;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.FlutterError.WakelockPlusApiCompanion();
            obj.hashCode();
            throw null;
        }
        boolean zWakelockPlusApiCompanion = this.FlutterError.WakelockPlusApiCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return zWakelockPlusApiCompanion;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean WakelockPlusApiCompanioncodec2() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.main.v2.main.domain.MainInteractorImp.Messages_gKt
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xp.main.v2.main.domain.MainInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1d
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r5.ToggleMessage
            br.com.xpinc.mobile.commons.flavor.Flavor r1 = r1.IsEnabledMessage()
            br.com.xpinc.mobile.commons.flavor.Flavor r3 = br.com.xpinc.mobile.commons.flavor.Flavor.WakelockPlusApi
            r4 = 9
            int r4 = r4 / r2
            if (r1 != r3) goto L28
            goto L27
        L1d:
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r5.ToggleMessage
            br.com.xpinc.mobile.commons.flavor.Flavor r1 = r1.IsEnabledMessage()
            br.com.xpinc.mobile.commons.flavor.Flavor r3 = br.com.xpinc.mobile.commons.flavor.Flavor.WakelockPlusApi
            if (r1 != r3) goto L28
        L27:
            r2 = 1
        L28:
            int r1 = br.com.xp.main.v2.main.domain.MainInteractorImp.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 29
            int r3 = r1 % 128
            br.com.xp.main.v2.main.domain.MainInteractorImp.Messages_gKt = r3
            int r1 = r1 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.domain.MainInteractorImp.WakelockPlusApiCompanioncodec2():boolean");
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessage.getBoolean("is_investments_home_flutter_enabled");
        int i4 = Messages_gKt + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Boolean bool = (Boolean) function1.invoke(obj);
        int i3 = Messages_gKt + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 9 / 0;
        }
        return bool;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final Single<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        Single<PrivacyOption> singleOnErrorReturnItem = this.WakelockPlusApiCompanion.IsEnabledMessage("hide_investments").onErrorReturnItem(new PrivacyOption("hide_investments", false));
        final Function1 function1 = new Function1() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                PrivacyOption privacyOption = (PrivacyOption) obj;
                if (i3 % 2 == 0) {
                    MainInteractorImp.m205$r8$lambda$WdMdyF_BTID08JvXHI7kUoHqvc(privacyOption);
                    throw null;
                }
                Boolean boolM205$r8$lambda$WdMdyF_BTID08JvXHI7kUoHqvc = MainInteractorImp.m205$r8$lambda$WdMdyF_BTID08JvXHI7kUoHqvc(privacyOption);
                int i4 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return boolM205$r8$lambda$WdMdyF_BTID08JvXHI7kUoHqvc;
            }
        };
        Single map = singleOnErrorReturnItem.map(new Function() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolM206$r8$lambda$r9JrP2FJLCtCrWW9eQAaFk4Djk = MainInteractorImp.m206$r8$lambda$r9JrP2FJLCtCrWW9eQAaFk4Djk(function1, obj);
                int i5 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return boolM206$r8$lambda$r9JrP2FJLCtCrWW9eQAaFk4Djk;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Boolean ColorUtilsCompanion(PrivacyOption privacyOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(privacyOption, "");
        Boolean boolValueOf = Boolean.valueOf(privacyOption.isEnabled());
        int i4 = Messages_gKt + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return boolValueOf;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final Maybe<XPNotification> ColorUtils() {
        int i = 2 % 2;
        Maybe<XPNotification> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                MainInteractorImp.m204$r8$lambda$GLfB7ri11EiF4Vhibvm5V9fS98(this.ColorUtils, maybeEmitter);
                int i5 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return maybeCreate;
    }

    private static final void ColorUtils(MainInteractorImp mainInteractorImp, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mainInteractorImp, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        XPNotification xPNotificationColorUtils = mainInteractorImp.ColorUtils.ColorUtils();
        if (xPNotificationColorUtils != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 113;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                mainInteractorImp.ColorUtils.IsEnabledMessageCompanion();
                Intrinsics.areEqual(mainInteractorImp.FlutterError.ColorUtilsCompanion(), xPNotificationColorUtils.getCustomerId());
                throw null;
            }
            mainInteractorImp.ColorUtils.IsEnabledMessageCompanion();
            if (!(!Intrinsics.areEqual(mainInteractorImp.FlutterError.ColorUtilsCompanion(), xPNotificationColorUtils.getCustomerId()))) {
                int i3 = Messages_gKt + 61;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
                maybeEmitter.onSuccess(xPNotificationColorUtils);
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
            }
        }
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean ArtificialStackFrames() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        Messages_gKt = i2 % 128;
        boolean z2 = false;
        if (i2 % 2 == 0 ? (z = this.IsEnabledMessageCompanion.getBoolean("pref_welcome_pj", false)) : (z = this.IsEnabledMessageCompanion.getBoolean("pref_welcome_pj", true))) {
            SharedPreferences.Editor editorEdit = this.IsEnabledMessageCompanion.edit();
            editorEdit.putBoolean("pref_welcome_pj", false);
            editorEdit.apply();
        }
        if (WakelockPlusApiCompanioncodec2() && !(!z)) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            z2 = true;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return z2;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final Completable WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    MainInteractorImp.$r8$lambda$DJHU8zl9SsIXyBEhQ0PGo56iM7k(this.ColorUtilsCompanion, completableEmitter);
                    int i4 = 35 / 0;
                } else {
                    MainInteractorImp.$r8$lambda$DJHU8zl9SsIXyBEhQ0PGo56iM7k(this.ColorUtilsCompanion, completableEmitter);
                }
                int i5 = ColorUtils + 59;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return completableCreate;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(MainInteractorImp mainInteractorImp, CompletableEmitter completableEmitter, String str) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainInteractorImp, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        NotificationCenter notificationCenter = NotificationCenter.ColorUtils;
        Intrinsics.checkNotNull(str);
        CentralVersion.Companion companion = CentralVersion.INSTANCE;
        NotificationCenter.setFirebaseHash$default(notificationCenter, str, CentralVersion.Companion.IsEnabledMessageCompanion((int) mainInteractorImp.IsEnabledMessage.getLong("notification_center_apim_version")), null, null, 12, null);
        completableEmitter.onComplete();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ColorUtils(final MainInteractorImp mainInteractorImp, final CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainInteractorImp, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        String strColorUtilsCompanion = mainInteractorImp.FlutterError.ColorUtilsCompanion();
        if (StringsKt.isBlank(strColorUtilsCompanion)) {
            int i4 = Messages_gKt + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 98 / 0;
            }
            strColorUtilsCompanion = null;
        }
        if (strColorUtilsCompanion != null) {
            SharedPreferences sharedPreferences = mainInteractorImp.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("is_notification_enabled");
            sb.append(strColorUtilsCompanion);
            if (sharedPreferences.getBoolean(sb.toString(), true)) {
                Task<String> token = FirebaseMessaging.getInstance().getToken();
                final Function1 function1 = new Function1() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda2
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws NotInitializedException {
                        int i6 = 2 % 2;
                        int i7 = IsEnabledMessageCompanion + 15;
                        IsEnabledMessage = i7 % 128;
                        int i8 = i7 % 2;
                        MainInteractorImp mainInteractorImp2 = this.ColorUtilsCompanion;
                        if (i8 == 0) {
                            return MainInteractorImp.$r8$lambda$8FSZdhocRiQ1ctX_gVHg_PyoZvg(mainInteractorImp2, completableEmitter, (String) obj);
                        }
                        MainInteractorImp.$r8$lambda$8FSZdhocRiQ1ctX_gVHg_PyoZvg(mainInteractorImp2, completableEmitter, (String) obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                };
                token.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xp.main.v2.main.domain.MainInteractorImp$$ExternalSyntheticLambda3
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        int i6 = 2 % 2;
                        int i7 = ColorUtilsCompanion + 45;
                        IsEnabledMessage = i7 % 128;
                        int i8 = i7 % 2;
                        MainInteractorImp.$r8$lambda$KG7HwUqB143XysMCd1wgmzIPU9E(function1, obj);
                        int i9 = ColorUtilsCompanion + 51;
                        IsEnabledMessage = i9 % 128;
                        int i10 = i9 % 2;
                    }
                });
                return;
            }
        }
        completableEmitter.onComplete();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        MainInteractorImp mainInteractorImp = (MainInteractorImp) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = mainInteractorImp.IsEnabledMessage.getBoolean("is_tab_products_enabled");
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion.FlutterError();
            return;
        }
        this.ToggleMessageCompanion.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final Completable Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.WakelockPlusApi.IsEnabledMessageCompanion();
            throw null;
        }
        Completable completableIsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return completableIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean z;
        MainInteractorImp mainInteractorImp = (MainInteractorImp) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            z = mainInteractorImp.IsEnabledMessage.getBoolean("new_shelf_ui_enabled");
            int i3 = 61 / 0;
        } else {
            z = mainInteractorImp.IsEnabledMessage.getBoolean("new_shelf_ui_enabled");
        }
        return Boolean.valueOf(z);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/domain/MainInteractorImp$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean ToggleMessageCompanion() {
        return ((Boolean) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1481319157, 1481319158)).booleanValue();
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean ToggleMessage() {
        return ((Boolean) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), -1166837357, 1166837359)).booleanValue();
    }

    @Override // br.com.xp.main.v2.main.domain.MainInteractor
    public final boolean WakelockPlusApi() {
        return ((Boolean) IsEnabledMessage(UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), 606707847, -606707847)).booleanValue();
    }

    static {
        int i = WakelockPlusApiCompanioncodec2 + 95;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$r9-JrP2FJLCtCrWW9eQAaFk4Djk, reason: not valid java name */
    public static /* synthetic */ Boolean m206$r8$lambda$r9JrP2FJLCtCrWW9eQAaFk4Djk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 2 / 0;
        }
        return boolColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$WdMdyF_BTID08JvXHI7kU-oHqvc, reason: not valid java name */
    public static /* synthetic */ Boolean m205$r8$lambda$WdMdyF_BTID08JvXHI7kUoHqvc(PrivacyOption privacyOption) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion(privacyOption);
        int i4 = Messages_gKt + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return boolColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$KG7HwUqB143XysMCd1wgmzIPU9E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$GLfB7ri11EiF-4Vhibvm5V9fS98, reason: not valid java name */
    public static /* synthetic */ void m204$r8$lambda$GLfB7ri11EiF4Vhibvm5V9fS98(MainInteractorImp mainInteractorImp, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(mainInteractorImp, maybeEmitter);
        int i4 = Messages_gKt + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$DJHU8zl9SsIXyBEhQ0PGo56iM7k(MainInteractorImp mainInteractorImp, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(mainInteractorImp, completableEmitter);
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$8FSZdhocRiQ1ctX_gVHg_PyoZvg(MainInteractorImp mainInteractorImp, CompletableEmitter completableEmitter, String str) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(mainInteractorImp, completableEmitter, str);
        }
        ColorUtilsCompanion(mainInteractorImp, completableEmitter, str);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
