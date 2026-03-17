package br.com.xp.notificationcenter;

import android.content.Context;
import br.com.xp.notificationcenter.domain.AuthProvider;
import br.com.xp.notificationcenter.domain.INotificationCenterInteractor;
import br.com.xp.notificationcenter.domain.model.BadgeCount;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.HTTPNotSuccessException;
import br.com.xp.notificationcenter.domain.model.NotInitializedException;
import br.com.xp.notificationcenter.domain.model.NotificationCenterException;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationcenter.logger.Logger;
import br.com.xp.notificationcenter.logger.Logging;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.notificationcenter.providers.NotificationCenterInteractorProvider;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import com.squareup.moshi.Moshi;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\n\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0002JL\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007JL\u0010+\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007JL\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007J\u0018\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\u0005JE\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u000203\u0018\u0001022\u0006\u0010/\u001a\u00020\u00052\"\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000506j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`5¢\u0006\u0002\u00107J1\u00108\u001a\u0004\u0018\u0001032\"\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000506j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`5¢\u0006\u0002\u0010:JS\u0010;\u001a\u00020!2\u0006\u0010#\u001a\u00020$2%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110<¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007J[\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020E2\u0006\u0010#\u001a\u00020$2%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110'¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007J*\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0005020F2\u0006\u0010D\u001a\u00020E2\u0006\u0010#\u001a\u00020$H\u0007J[\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$2%\b\u0002\u0010%\u001a\u001f\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020!\u0018\u00010&2\u001a\b\u0002\u0010(\u001a\u0014\u0012\b\u0012\u00060*j\u0002`)\u0012\u0004\u0012\u00020!\u0018\u00010&H\u0007J\u000e\u0010I\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u0005J\u0016\u0010I\u001a\u00020!2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lbr/com/xp/notificationcenter/NotificationCenter;", "", "<init>", "()V", "TAG", "", "PJ_ENVIRONMENT_ID", "interactor", "Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;", "getInteractor$notificationcenter_release", "()Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;", "setInteractor$notificationcenter_release", "(Lbr/com/xp/notificationcenter/domain/INotificationCenterInteractor;)V", "environment", "Lbr/com/xp/notificationcenter/network/Environment;", "selectedFlavor", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "ioScheduler", "Lio/reactivex/Scheduler;", "mainScheduler", "logger", "Lbr/com/xp/notificationcenter/logger/Logging;", "parserMoshi", "Lcom/squareup/moshi/Moshi;", "init", "context", "Landroid/content/Context;", "authProvider", "Lbr/com/xp/notificationcenter/domain/AuthProvider;", "isUnitTests", "", "getEnvironmentId", "setFirebaseHash", "", "hash", "centralVersion", "Lbr/com/xp/notificationcenter/domain/model/CentralVersion;", "onSuccess", "Lkotlin/Function1;", "", "onFailure", "Lkotlin/Exception;", "Ljava/lang/Exception;", "enableNotifications", "disableNotifications", "accountNumber", "isNotificationValidToActualUser", "userLoggedCode", "pushCustomerId", "validateNotification", "Lkotlin/Pair;", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "data", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)Lkotlin/Pair;", "parseNotification", "hashMap", "(Ljava/util/HashMap;)Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "getPendingNotificationCount", "Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "Lkotlin/ParameterName;", "name", "t", "ERROR_404_MESSAGE", "ERROR_401_MESSAGE", "ERROR_500_MESSAGE", "answerNotification", "answerList", "Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "Lio/reactivex/Single;", "isNotificationsEnabled", "fireBaseHash", "shouldShowNotificationActivate", "boolean", "notificationcenter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationCenter {
    private static int ArtificialStackFrames = 0;
    public static INotificationCenterInteractor ColorUtilsCompanion = null;
    private static Environment Messages_gKt = null;
    private static Scheduler ToggleMessage = null;
    private static Scheduler ToggleMessageCompanion = null;
    private static Logging WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static Moshi WakelockPlusApiCompanion = null;
    private static SelectedFlavor WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public static final NotificationCenter ColorUtils = new NotificationCenter();
    private static final String FlutterError = "Desculpe, essa aprovação expirou e não foi possível realizar esta ação.";
    private static final String IsEnabledMessageCompanion = "Assinatura eletrônica incorreta. Digite novamente.";
    private static final String IsEnabledMessage = "Desculpe, não foi possível realizar esta ação devido a um problema em nosso sistema.";

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~((~i2) | i6);
        int i8 = ~((~i4) | i6);
        int i9 = i7 | i8;
        int i10 = i8 | (~((~i6) | i2)) | i7;
        int i11 = i6 + i2 + i5 + ((-1814252664) * i) + (2073254503 * i3);
        int i12 = i11 * i11;
        int i13 = ((-223937157) * i6) + 1943797760 + (1745420935 * i2) + (i9 * 1162804602) + (1162804602 * i7) + ((-1162804602) * i10) + ((-1386741760) * i5) + ((-1631584256) * i) + ((-1368915968) * i3) + ((-1053032448) * i12);
        int i14 = (i6 * (-1919122223)) + 1408767311 + (i2 * (-1919121035)) + (i9 * (-594)) + (i7 * (-594)) + (i10 * 594) + (i5 * (-1919121629)) + (i * (-390511720)) + (i3 * 1804971285) + (i12 * 255066112);
        switch (i13 + (i14 * i14 * 379846656)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    private NotificationCenter() {
    }

    public static /* synthetic */ NotificationCenter init$default(NotificationCenter notificationCenter, Context context, AuthProvider authProvider, Environment environment, SelectedFlavor selectedFlavor, Scheduler scheduler, Scheduler scheduler2, Logging logging, Moshi moshi, boolean z, int i, Object obj) {
        Scheduler schedulerColorUtilsCompanion;
        Scheduler schedulerColorUtilsCompanion2;
        Moshi moshi2;
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 16) != 0) {
            int i6 = i3 + 37;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        } else {
            schedulerColorUtilsCompanion = scheduler;
        }
        if ((i & 32) != 0) {
            int i8 = WakelockPlusApiCompanioncodec2 + 105;
            ArtificialStackFrames = i8 % 128;
            int i9 = i8 % 2;
            schedulerColorUtilsCompanion2 = AndroidSchedulers.ColorUtilsCompanion();
        } else {
            schedulerColorUtilsCompanion2 = scheduler2;
        }
        Logging logger = (i & 64) != 0 ? new Logger("NotificationCenter", environment.ColorUtils(), environment.IsEnabledMessage().name()) : logging;
        if ((i & 128) != 0) {
            Moshi moshiBuild = new Moshi.Builder().build();
            int i10 = ArtificialStackFrames + 105;
            WakelockPlusApiCompanioncodec2 = i10 % 128;
            int i11 = i10 % 2;
            moshi2 = moshiBuild;
        } else {
            moshi2 = moshi;
        }
        return notificationCenter.ColorUtilsCompanion(context, authProvider, environment, selectedFlavor, schedulerColorUtilsCompanion, schedulerColorUtilsCompanion2, logger, moshi2, (i & 256) != 0 ? false : z);
    }

    private NotificationCenter ColorUtilsCompanion(Context context, AuthProvider authProvider, Environment environment, SelectedFlavor selectedFlavor, Scheduler scheduler, Scheduler scheduler2, Logging logging, Moshi moshi, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(authProvider, "");
        Intrinsics.checkNotNullParameter(environment, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(logging, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Messages_gKt = environment;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = selectedFlavor;
        ToggleMessage = scheduler;
        ToggleMessageCompanion = scheduler2;
        WakelockPlusApi = logging;
        WakelockPlusApiCompanion = moshi;
        if (!z) {
            int i2 = WakelockPlusApiCompanioncodec2 + 63;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                NotificationCenterInteractorProvider notificationCenterInteractorProvider = NotificationCenterInteractorProvider.INSTANCE;
                ColorUtilsCompanion = NotificationCenterInteractorProvider.ColorUtils(context, environment, authProvider);
                throw null;
            }
            NotificationCenterInteractorProvider notificationCenterInteractorProvider2 = NotificationCenterInteractorProvider.INSTANCE;
            ColorUtilsCompanion = NotificationCenterInteractorProvider.ColorUtils(context, environment, authProvider);
        }
        logging.ColorUtils("Initializing new NotificationCenter");
        int i3 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return this;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SelectedFlavor selectedFlavor = WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (selectedFlavor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            selectedFlavor = null;
        }
        String str = WhenMappings.$EnumSwitchMapping$0[selectedFlavor.IsEnabledMessage().ordinal()] == 1 ? "9" : null;
        int i3 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return str;
    }

    public static /* synthetic */ void setFirebaseHash$default(NotificationCenter notificationCenter, String str, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) throws NotInitializedException {
        int i2 = 2 % 2;
        if ((i & 4) != 0) {
            int i3 = ArtificialStackFrames + 99;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            function1 = null;
        }
        if ((i & 8) != 0) {
            int i5 = ArtificialStackFrames + 23;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            function12 = null;
        }
        ColorUtilsCompanion(str, centralVersion, function1, function12);
        int i7 = WakelockPlusApiCompanioncodec2 + 29;
        ArtificialStackFrames = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    private static void ColorUtilsCompanion(String str, CentralVersion centralVersion, final Function1<? super Integer, Unit> function1, final Function1<? super Exception, Unit> function12) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        ArtificialStackFrames = i2 % 128;
        Scheduler scheduler = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(centralVersion, "");
            str.length();
            scheduler.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(centralVersion, "");
        if (str.length() == 0) {
            if (function12 != null) {
                function12.invoke(new NotificationCenterException("hash parameter can't be null or empty"));
                int i3 = ArtificialStackFrames + 5;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            return;
        }
        if (ColorUtilsCompanion == null) {
            throw new NotInitializedException();
        }
        Logging logging = WakelockPlusApi;
        if (logging == null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 125;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            logging = null;
        }
        StringBuilder sb = new StringBuilder("Setting ");
        sb.append(str);
        logging.ColorUtils(sb.toString());
        INotificationCenterInteractor iNotificationCenterInteractor = ColorUtilsCompanion;
        Intrinsics.checkNotNull(iNotificationCenterInteractor);
        Flowable<Integer> flowableColorUtils = iNotificationCenterInteractor.ColorUtils(str, (String) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -2037443375, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 2037443376, new Object[0]), centralVersion);
        Scheduler scheduler2 = ToggleMessageCompanion;
        if (scheduler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler2 = null;
        }
        Flowable<Integer> flowableObserveOn = flowableColorUtils.observeOn(scheduler2);
        Scheduler scheduler3 = ToggleMessage;
        if (scheduler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            scheduler = scheduler3;
        }
        Flowable<Integer> flowableSubscribeOn = flowableObserveOn.subscribeOn(scheduler);
        final Function1 function13 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 53;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                Unit unit$r8$lambda$mF49lneLYnRruhbmSyloP04BA2E = NotificationCenter.$r8$lambda$mF49lneLYnRruhbmSyloP04BA2E(function1, function12, (Integer) obj);
                int i10 = FlutterError + 125;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                return unit$r8$lambda$mF49lneLYnRruhbmSyloP04BA2E;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 125;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                NotificationCenter.$r8$lambda$aPb5nkDfGtYASZ30SyWG_s859eY(function13, obj);
                int i10 = IsEnabledMessageCompanion + 35;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 87;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Unit unit$r8$lambda$O9GUKto0bvJ1m5Y6BvtATXM_d78 = NotificationCenter.$r8$lambda$O9GUKto0bvJ1m5Y6BvtATXM_d78(function12, (Throwable) obj);
                int i10 = IsEnabledMessageCompanion + 33;
                ColorUtils = i10 % 128;
                if (i10 % 2 == 0) {
                    return unit$r8$lambda$O9GUKto0bvJ1m5Y6BvtATXM_d78;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i8 % 128;
                Object obj2 = null;
                if (i8 % 2 != 0) {
                    NotificationCenter.$r8$lambda$W63jk15M87tC21Fg_XxeIEbub_Q(function14, obj);
                    obj2.hashCode();
                    throw null;
                }
                NotificationCenter.$r8$lambda$W63jk15M87tC21Fg_XxeIEbub_Q(function14, obj);
                int i9 = ColorUtilsCompanion + 37;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x002e, code lost:
    
        if (r3 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0031, code lost:
    
        if (r3 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0033, code lost:
    
        r3.invoke(r5);
        r3 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames + 55;
        br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3 % 128;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, java.lang.Integer r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 9
            int r1 = r1 / 0
            if (r5 == 0) goto L40
            goto L17
        L15:
            if (r5 == 0) goto L40
        L17:
            int r1 = r5.intValue()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L40
            int r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 87
            int r1 = r4 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L31
            r4 = 46
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L33
        L31:
            if (r3 == 0) goto L55
        L33:
            r3.invoke(r5)
            int r3 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r3 = r3 + 55
            int r4 = r3 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r4
        L3e:
            int r3 = r3 % r0
            goto L55
        L40:
            if (r4 == 0) goto L55
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r3 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r5 = "Desculpe, não foi possível ativar as notificações devido a um problema em nosso sistema."
            r3.<init>(r5)
            r4.invoke(r3)
            int r3 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 47
            int r4 = r3 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r4
            goto L3e
        L55:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.FlutterError(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.Integer):kotlin.Unit");
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 85;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (function1 != null) {
            function1.invoke(new NotificationCenterException(th.getLocalizedMessage()));
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 9;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void enableNotifications$default(NotificationCenter notificationCenter, String str, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) throws NotInitializedException {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 77;
        int i4 = i3 % 128;
        ArtificialStackFrames = i4;
        Object obj2 = null;
        if (i3 % 2 == 0 ? (i & 4) != 0 : (i & 2) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            int i5 = i4 + 71;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                obj2.hashCode();
                throw null;
            }
            int i6 = i4 + 117;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 % 2;
            }
            function12 = null;
        }
        notificationCenter.FlutterError(str, centralVersion, function1, function12);
        int i8 = ArtificialStackFrames + 63;
        WakelockPlusApiCompanioncodec2 = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 98 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0021, code lost:
    
        if (r4.length() == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0031, code lost:
    
        if (r4.length() == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0033, code lost:
    
        r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 + 51;
        br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x003c, code lost:
    
        if (r7 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x003e, code lost:
    
        r7.invoke(new br.com.xp.notificationcenter.domain.model.NotificationCenterException("hash parameter can't be null or empty"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0048, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        if (br.com.xp.notificationcenter.NotificationCenter.ColorUtilsCompanion == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x004d, code lost:
    
        r1 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames + 21;
        br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r1 % 128;
        r1 = r1 % 2;
        ColorUtilsCompanion(r4, r5, r6, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0059, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x005f, code lost:
    
        throw new br.com.xp.notificationcenter.domain.model.NotInitializedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(java.lang.String r4, br.com.xp.notificationcenter.domain.model.CentralVersion r5, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r6, kotlin.jvm.functions.Function1<? super java.lang.Exception, kotlin.Unit> r7) throws br.com.xp.notificationcenter.domain.model.NotInitializedException {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            r2 = 26
            int r2 = r2 / 0
            if (r1 != 0) goto L49
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L49
        L33:
            int r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r5
            int r4 = r4 % r0
            if (r7 == 0) goto L48
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r4 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r5 = "hash parameter can't be null or empty"
            r4.<init>(r5)
            r7.invoke(r4)
        L48:
            return
        L49:
            br.com.xp.notificationcenter.domain.INotificationCenterInteractor r1 = br.com.xp.notificationcenter.NotificationCenter.ColorUtilsCompanion
            if (r1 == 0) goto L5a
            int r1 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            ColorUtilsCompanion(r4, r5, r6, r7)
            return
        L5a:
            br.com.xp.notificationcenter.domain.model.NotInitializedException r4 = new br.com.xp.notificationcenter.domain.model.NotInitializedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.FlutterError(java.lang.String, br.com.xp.notificationcenter.domain.model.CentralVersion, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public static /* synthetic */ void disableNotifications$default(NotificationCenter notificationCenter, String str, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) throws NotInitializedException {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 77;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        if ((i & 4) != 0) {
            int i6 = i4 + 75;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
            function1 = null;
        }
        if ((i & 8) != 0) {
            int i8 = ArtificialStackFrames + 63;
            int i9 = i8 % 128;
            WakelockPlusApiCompanioncodec2 = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 51;
            ArtificialStackFrames = i11 % 128;
            int i12 = i11 % 2;
            function12 = null;
        }
        IsEnabledMessage(str, centralVersion, function1, function12);
    }

    private static void IsEnabledMessage(String str, CentralVersion centralVersion, final Function1<? super Integer, Unit> function1, final Function1<? super Exception, Unit> function12) throws NotInitializedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(centralVersion, "");
        if (str.length() == 0) {
            if (function12 != null) {
                function12.invoke(new NotificationCenterException("accountNumber parameter can't be null or empty"));
            }
            int i2 = WakelockPlusApiCompanioncodec2 + 73;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 50 / 0;
                return;
            }
            return;
        }
        if (ColorUtilsCompanion == null) {
            throw new NotInitializedException();
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        Logging logging = WakelockPlusApi;
        Scheduler scheduler = null;
        if (logging == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            logging = null;
        }
        StringBuilder sb = new StringBuilder("deactivating notifications for account: ");
        sb.append(str);
        logging.ColorUtils(sb.toString());
        INotificationCenterInteractor iNotificationCenterInteractor = ColorUtilsCompanion;
        Intrinsics.checkNotNull(iNotificationCenterInteractor);
        Flowable<Integer> flowableIsEnabledMessage = iNotificationCenterInteractor.IsEnabledMessage(centralVersion);
        Scheduler scheduler2 = ToggleMessageCompanion;
        if (scheduler2 == null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 25;
            ArtificialStackFrames = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler2 = null;
        }
        Flowable<Integer> flowableObserveOn = flowableIsEnabledMessage.observeOn(scheduler2);
        Scheduler scheduler3 = ToggleMessage;
        if (scheduler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            scheduler = scheduler3;
        }
        Flowable<Integer> flowableSubscribeOn = flowableObserveOn.subscribeOn(scheduler);
        final Function1 function13 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 119;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                Unit unitM221$r8$lambda$8QeYBa3_AbV0H2_Jc6v7JNw1mU = NotificationCenter.m221$r8$lambda$8QeYBa3_AbV0H2_Jc6v7JNw1mU(function1, function12, (Integer) obj);
                int i10 = ColorUtils + 85;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return unitM221$r8$lambda$8QeYBa3_AbV0H2_Jc6v7JNw1mU;
                }
                throw null;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                NotificationCenter.$r8$lambda$aK2hEcZ7G0z7vTFp1VkuCWzeg6k(function13, obj);
                int i10 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 2 / 0;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 115;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                Unit unit$r8$lambda$13gWd7GNok316To7ATteqRhohFA = NotificationCenter.$r8$lambda$13gWd7GNok316To7ATteqRhohFA(function12, (Throwable) obj);
                int i10 = IsEnabledMessage + 63;
                FlutterError = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 42 / 0;
                }
                return unit$r8$lambda$13gWd7GNok316To7ATteqRhohFA;
            }
        };
        flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 123;
                ColorUtils = i8 % 128;
                if (i8 % 2 == 0) {
                    NotificationCenter.$r8$lambda$4Da53VbBdJaDCYeBa1PsaSv3sHk(function14, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                NotificationCenter.$r8$lambda$4Da53VbBdJaDCYeBa1PsaSv3sHk(function14, obj);
                int i9 = ColorUtils + 23;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
            }
        });
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, Function1 function12, Integer num) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (num != null && num.intValue() == 200) {
            int i4 = ArtificialStackFrames;
            int i5 = i4 + 99;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            if (function1 != null) {
                int i7 = i4 + 105;
                WakelockPlusApiCompanioncodec2 = i7 % 128;
                int i8 = i7 % 2;
                function1.invoke(200);
                int i9 = WakelockPlusApiCompanioncodec2 + 67;
                ArtificialStackFrames = i9 % 128;
                int i10 = i9 % 2;
            }
        } else if (function12 != null) {
            function12.invoke(new NotificationCenterException("Desculpe, não foi possível alterar suas preferências devido a um problema em nosso sistema."));
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 54 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (function1 != null) {
            function1.invoke(new NotificationCenterException(th.getLocalizedMessage()));
            int i4 = WakelockPlusApiCompanioncodec2 + 85;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static boolean IsEnabledMessage(String str, String str2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        if (str2 == null) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, str2);
        int i3 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 39 / 0;
        }
        return zAreEqual;
    }

    public static Pair<Boolean, XPNotification> ColorUtils(String str, HashMap<String, String> map) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(map, "");
        XPNotification xPNotificationFlutterError = FlutterError(map);
        if (xPNotificationFlutterError == null) {
            return null;
        }
        int i4 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            IsEnabledMessage(str, xPNotificationFlutterError.getCustomerId());
            throw null;
        }
        if (IsEnabledMessage(str, xPNotificationFlutterError.getCustomerId())) {
            return new Pair<>(Boolean.TRUE, xPNotificationFlutterError);
        }
        Pair<Boolean, XPNotification> pair = new Pair<>(Boolean.FALSE, xPNotificationFlutterError);
        int i5 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return pair;
        }
        int i6 = 4 / 3;
        return pair;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0032 A[Catch: Exception -> 0x008f, TRY_LEAVE, TryCatch #1 {Exception -> 0x008f, blocks: (B:80:0x0025, B:88:0x003f, B:95:0x0071, B:97:0x0075, B:98:0x0079, B:86:0x0032, B:84:0x002e, B:89:0x0057, B:91:0x005b, B:92:0x005f), top: B:108:0x0023, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [br.com.xp.notificationcenter.logger.Logging] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xp.notificationcenter.domain.model.XPNotification FlutterError(java.util.HashMap<java.lang.String, java.lang.String> r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            r2 = r8
            java.util.Map r2 = (java.util.Map) r2
            java.util.Map r2 = kotlin.collections.MapsKt.toMutableMap(r2)
            java.lang.String r3 = "content"
            java.lang.Object r4 = r2.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            r5 = 0
            if (r4 == 0) goto Lad
            int r6 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r6 = r6 + 121
            int r7 = r6 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r7
            int r6 = r6 % r0
            if (r6 != 0) goto L2e
            com.squareup.moshi.Moshi r6 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanion     // Catch: java.lang.Exception -> L8f
            r7 = 39
            int r7 = r7 / 0
            if (r6 != 0) goto L3f
            goto L32
        L2e:
            com.squareup.moshi.Moshi r6 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanion     // Catch: java.lang.Exception -> L8f
            if (r6 != 0) goto L3f
        L32:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)     // Catch: java.lang.Exception -> L8f
            int r6 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r6 = r6 + 33
            int r7 = r6 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r7
            int r6 = r6 % r0
            r6 = r5
        L3f:
            java.lang.Class<br.com.xp.notificationcenter.domain.model.XPNotificationContent> r0 = br.com.xp.notificationcenter.domain.model.XPNotificationContent.class
            com.squareup.moshi.JsonAdapter r0 = r6.adapter(r0)     // Catch: java.lang.Exception -> L8f
            java.lang.Object r0 = r0.fromJson(r4)     // Catch: java.lang.Exception -> L8f
            br.com.xp.notificationcenter.domain.model.XPNotificationContent r0 = (br.com.xp.notificationcenter.domain.model.XPNotificationContent) r0     // Catch: java.lang.Exception -> L8f
            r2.remove(r3)     // Catch: java.lang.Exception -> L8f
            com.fasterxml.jackson.databind.ObjectMapper r2 = new com.fasterxml.jackson.databind.ObjectMapper     // Catch: java.lang.Exception -> L8f
            r2.<init>()     // Catch: java.lang.Exception -> L8f
            java.lang.String r8 = r2.writeValueAsString(r8)     // Catch: java.lang.Exception -> L8f
            com.squareup.moshi.Moshi r2 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanion     // Catch: java.lang.Exception -> L70
            if (r2 != 0) goto L5f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)     // Catch: java.lang.Exception -> L70
            r2 = r5
        L5f:
            java.lang.Class<br.com.xp.notificationcenter.domain.model.XPNotificationSimple> r3 = br.com.xp.notificationcenter.domain.model.XPNotificationSimple.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L70
            java.lang.Object r8 = r2.fromJson(r8)     // Catch: java.lang.Exception -> L70
            br.com.xp.notificationcenter.domain.model.XPNotificationSimple r8 = (br.com.xp.notificationcenter.domain.model.XPNotificationSimple) r8     // Catch: java.lang.Exception -> L70
            br.com.xp.notificationcenter.domain.model.XPNotification r5 = br.com.xp.notificationcenter.domain.mapper.NotificationCenterMapperKt.IsEnabledMessage(r8, r0)     // Catch: java.lang.Exception -> L70
            goto L8e
        L70:
            r8 = move-exception
            br.com.xp.notificationcenter.logger.Logging r0 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApi     // Catch: java.lang.Exception -> L8f
            if (r0 != 0) goto L79
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)     // Catch: java.lang.Exception -> L8f
            r0 = r5
        L79:
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Exception -> L8f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8f
            java.lang.String r3 = "Fail parse notification "
            r2.<init>(r3)     // Catch: java.lang.Exception -> L8f
            r2.append(r8)     // Catch: java.lang.Exception -> L8f
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Exception -> L8f
            r0.ColorUtils(r8)     // Catch: java.lang.Exception -> L8f
        L8e:
            return r5
        L8f:
            r8 = move-exception
            br.com.xp.notificationcenter.logger.Logging r0 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApi
            if (r0 != 0) goto L98
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r5
        L98:
            java.lang.String r8 = r8.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Fail parse notification content "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.ColorUtils(r8)
        Lad:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.FlutterError(java.util.HashMap):br.com.xp.notificationcenter.domain.model.XPNotification");
    }

    public static /* synthetic */ void getPendingNotificationCount$default(NotificationCenter notificationCenter, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            int i3 = ArtificialStackFrames + 41;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            function1 = null;
        }
        if ((i & 4) != 0) {
            int i5 = ArtificialStackFrames + 97;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            function12 = null;
        }
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1637459041, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1637459041, new Object[]{centralVersion, function1, function12});
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws NotInitializedException {
        CentralVersion centralVersion = (CentralVersion) objArr[0];
        final Function1 function1 = (Function1) objArr[1];
        final Function1 function12 = (Function1) objArr[2];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(centralVersion, "");
        if (ColorUtilsCompanion == null) {
            throw new NotInitializedException();
        }
        Logging logging = WakelockPlusApi;
        Object obj = null;
        if (logging == null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 13;
            ArtificialStackFrames = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            logging = null;
        }
        logging.ColorUtils("Getting pending notification counter");
        INotificationCenterInteractor iNotificationCenterInteractor = ColorUtilsCompanion;
        Intrinsics.checkNotNull(iNotificationCenterInteractor);
        Flowable<Pair<Integer, BadgeCount>> flowableColorUtils = iNotificationCenterInteractor.ColorUtils(centralVersion);
        Scheduler scheduler = ToggleMessageCompanion;
        if (scheduler == null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 121;
            ArtificialStackFrames = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler = null;
        }
        Flowable<Pair<Integer, BadgeCount>> flowableObserveOn = flowableColorUtils.observeOn(scheduler);
        Scheduler scheduler2 = ToggleMessage;
        if (scheduler2 == null) {
            int i7 = ArtificialStackFrames + 23;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler2 = null;
        }
        Flowable<Pair<Integer, BadgeCount>> flowableSubscribeOn = flowableObserveOn.subscribeOn(scheduler2);
        final Function1 function13 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i9 = 2 % 2;
                int i10 = ColorUtilsCompanion + 107;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                Unit unit$r8$lambda$Mgg5PCmupe_rneOaSOSoBDRqzjM = NotificationCenter.$r8$lambda$Mgg5PCmupe_rneOaSOSoBDRqzjM(function1, function12, (Pair) obj2);
                int i12 = ColorUtils + 85;
                ColorUtilsCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    return unit$r8$lambda$Mgg5PCmupe_rneOaSOSoBDRqzjM;
                }
                throw null;
            }
        };
        Consumer<? super Pair<Integer, BadgeCount>> consumer = new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda20
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                NotificationCenter.$r8$lambda$_iapxWlfKL4C0uAw8Xy1gx7Pb70(function13, obj2);
                int i12 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 != 0) {
                    throw null;
                }
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i9 = 2 % 2;
                int i10 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                Unit unit$r8$lambda$4ZmGgt5uM3WA2clldx4E1GGB1uM = NotificationCenter.$r8$lambda$4ZmGgt5uM3WA2clldx4E1GGB1uM(function12, (Throwable) obj2);
                int i12 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = 59 / 0;
                }
                return unit$r8$lambda$4ZmGgt5uM3WA2clldx4E1GGB1uM;
            }
        };
        flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda22
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i9 = 2 % 2;
                int i10 = ColorUtils + 47;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                NotificationCenter.m226$r8$lambda$sijkTvaQE4DyT8vyawA0eUQDik(function14, obj2);
                int i12 = IsEnabledMessage + 87;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
            }
        });
        return null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Function1 function12 = (Function1) objArr[1];
        Pair pair = (Pair) objArr[2];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (((Number) pair.getFirst()).intValue() == 200) {
            if (function1 != null) {
                function1.invoke(pair.getSecond());
            }
        } else if (function12 != null) {
            function12.invoke(new HTTPNotSuccessException(((Number) pair.getFirst()).intValue()));
        }
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (function1 != null) {
            function1.invoke(new NotificationCenterException(th.getLocalizedMessage()));
            int i4 = ArtificialStackFrames + 49;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void answerNotification$default(NotificationCenter notificationCenter, XPAnswers xPAnswers, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) throws NotInitializedException {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i3 = WakelockPlusApiCompanioncodec2 + 73;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            function1 = null;
        }
        if ((i & 8) != 0) {
            int i5 = ArtificialStackFrames + 83;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 == 0) {
                obj2.hashCode();
                throw null;
            }
            function12 = null;
        }
        IsEnabledMessageCompanion(xPAnswers, centralVersion, (Function1<? super Integer, Unit>) function1, (Function1<? super Exception, Unit>) function12);
    }

    @Deprecated(message = "Use the new version with Rx")
    public static void IsEnabledMessageCompanion(XPAnswers xPAnswers, CentralVersion centralVersion, final Function1<? super Integer, Unit> function1, final Function1<? super Exception, Unit> function12) throws NotInitializedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPAnswers, "");
        Intrinsics.checkNotNullParameter(centralVersion, "");
        if (ColorUtilsCompanion == null) {
            throw new NotInitializedException();
        }
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i2 % 128;
        Scheduler scheduler = null;
        if (i2 % 2 != 0) {
            scheduler.hashCode();
            throw null;
        }
        Logging logging = WakelockPlusApi;
        if (logging == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            logging = null;
        }
        logging.ColorUtils("Sending answer to server");
        INotificationCenterInteractor iNotificationCenterInteractor = ColorUtilsCompanion;
        Intrinsics.checkNotNull(iNotificationCenterInteractor);
        Flowable<Integer> flowableColorUtils = iNotificationCenterInteractor.ColorUtils(xPAnswers, centralVersion);
        Scheduler scheduler2 = ToggleMessageCompanion;
        if (scheduler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler2 = null;
        }
        Flowable<Integer> flowableObserveOn = flowableColorUtils.observeOn(scheduler2);
        Scheduler scheduler3 = ToggleMessage;
        if (scheduler3 == null) {
            int i3 = ArtificialStackFrames + 77;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 23 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            scheduler = scheduler3;
        }
        Flowable<Integer> flowableSubscribeOn = flowableObserveOn.subscribeOn(scheduler);
        final Function1 function13 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda24
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 73;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Unit unitM223$r8$lambda$ZNDG18ARirno1sEpkFWnR1CCGQ = NotificationCenter.m223$r8$lambda$ZNDG18ARirno1sEpkFWnR1CCGQ(function1, function12, (Integer) obj);
                int i8 = ColorUtils + 53;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 69 / 0;
                }
                return unitM223$r8$lambda$ZNDG18ARirno1sEpkFWnR1CCGQ;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 35;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                NotificationCenter.$r8$lambda$UVzTUkqDrUaV64e3FSljm0yj8VM(function13, obj);
                int i8 = FlutterError + 95;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function14 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unit$r8$lambda$ts7PRhWBhlMvvRAfMpz31cJCIwU = NotificationCenter.$r8$lambda$ts7PRhWBhlMvvRAfMpz31cJCIwU(function12, (Throwable) obj);
                int i8 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return unit$r8$lambda$ts7PRhWBhlMvvRAfMpz31cJCIwU;
            }
        };
        flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 121;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                NotificationCenter.$r8$lambda$skBjM4c0H52yWRBFOzeYYk2fXhs(function14, obj);
                int i8 = ColorUtils + 41;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    throw null;
                }
            }
        });
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r0 = r5[r0]
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 1
            r1 = r5[r1]
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2 = 2
            r5 = r5[r2]
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r3 = r2 % r2
            if (r5 == 0) goto L34
            int r3 = r5.intValue()
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 != r4) goto L34
            if (r0 == 0) goto L92
            int r1 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r1 = r1 + 85
            int r3 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3
            int r1 = r1 % r2
            if (r1 == 0) goto L2c
            r0.invoke(r5)
            goto L92
        L2c:
            r0.invoke(r5)
            r5 = 0
            r5.hashCode()
            throw r5
        L34:
            if (r5 == 0) goto L66
            int r0 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r0 = r0 + 67
            int r3 = r0 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3
            int r0 = r0 % r2
            int r0 = r5.intValue()
            r3 = 404(0x194, float:5.66E-43)
            if (r0 != r3) goto L66
            int r5 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 77
            int r0 = r5 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r0
            int r5 = r5 % r2
            if (r1 == 0) goto L92
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r5 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r0 = br.com.xp.notificationcenter.NotificationCenter.FlutterError
            r5.<init>(r0)
            r1.invoke(r5)
            int r5 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 109
            int r0 = r5 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r0
            int r5 = r5 % r2
            goto L92
        L66:
            if (r5 == 0) goto L86
            int r0 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r0 = r0 + 95
            int r3 = r0 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3
            int r0 = r0 % r2
            int r5 = r5.intValue()
            r0 = 401(0x191, float:5.62E-43)
            if (r5 != r0) goto L86
            if (r1 == 0) goto L92
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r5 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r0 = br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessageCompanion
            r5.<init>(r0)
            r1.invoke(r5)
            goto L92
        L86:
            if (r1 == 0) goto L92
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r5 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r0 = br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessage
            r5.<init>(r0)
            r1.invoke(r5)
        L92:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(kotlin.jvm.functions.Function1 r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 63
            int r1 = r1 / 0
            if (r3 == 0) goto L23
            goto L17
        L15:
            if (r3 == 0) goto L23
        L17:
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r1 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r4 = r4.getLocalizedMessage()
            r1.<init>(r4)
            r3.invoke(r1)
        L23:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 5
            int r1 = r4 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessageCompanion(kotlin.jvm.functions.Function1, java.lang.Throwable):kotlin.Unit");
    }

    public static Single<Pair<Integer, String>> IsEnabledMessage(final XPAnswers xPAnswers, final CentralVersion centralVersion) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPAnswers, "");
        Intrinsics.checkNotNullParameter(centralVersion, "");
        Single<Pair<Integer, String>> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda23
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) throws NotInitializedException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                NotificationCenter.m222$r8$lambda$YhRFKQ5cyL1BWcorlfzRFR4Jxo(xPAnswers, centralVersion, singleEmitter);
                int i5 = IsEnabledMessage + 31;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void ColorUtils(XPAnswers xPAnswers, CentralVersion centralVersion, final SingleEmitter singleEmitter) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPAnswers, "");
        Intrinsics.checkNotNullParameter(centralVersion, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        if (ColorUtilsCompanion == null) {
            throw new NotInitializedException();
        }
        Logging logging = WakelockPlusApi;
        Scheduler scheduler = null;
        if (logging == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ArtificialStackFrames + 33;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            logging = null;
        }
        logging.ColorUtils("Sending answer to server");
        INotificationCenterInteractor iNotificationCenterInteractor = ColorUtilsCompanion;
        Intrinsics.checkNotNull(iNotificationCenterInteractor);
        Flowable<Integer> flowableColorUtils = iNotificationCenterInteractor.ColorUtils(xPAnswers, centralVersion);
        Scheduler scheduler2 = ToggleMessageCompanion;
        if (scheduler2 == null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 19;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            scheduler2 = null;
        }
        Flowable<Integer> flowableObserveOn = flowableColorUtils.observeOn(scheduler2);
        Scheduler scheduler3 = ToggleMessage;
        if (scheduler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            scheduler = scheduler3;
        }
        Flowable<Integer> flowableSubscribeOn = flowableObserveOn.subscribeOn(scheduler);
        final Function1 function1 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                Unit unitM224$r8$lambda$bIDSGIsPRUVEMBeo3O8PndZb6g = NotificationCenter.m224$r8$lambda$bIDSGIsPRUVEMBeo3O8PndZb6g(singleEmitter, (Integer) obj);
                int i11 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    return unitM224$r8$lambda$bIDSGIsPRUVEMBeo3O8PndZb6g;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Integer> consumer = new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i9 % 128;
                Object obj2 = null;
                if (i9 % 2 != 0) {
                    NotificationCenter.$r8$lambda$5xbVrzTPxvJodPu3IgQsUlzCY9M(function1, obj);
                    throw null;
                }
                NotificationCenter.$r8$lambda$5xbVrzTPxvJodPu3IgQsUlzCY9M(function1, obj);
                int i10 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i10 % 128;
                if (i10 % 2 != 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 111;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                Unit unit$r8$lambda$wxAsvwWwLywot0dqFRKWXiQMYgg = NotificationCenter.$r8$lambda$wxAsvwWwLywot0dqFRKWXiQMYgg(singleEmitter, (Throwable) obj);
                int i11 = ColorUtils + 123;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unit$r8$lambda$wxAsvwWwLywot0dqFRKWXiQMYgg;
            }
        };
        flowableSubscribeOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 1;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                NotificationCenter.$r8$lambda$d8Zx6McYTCVMiiwafxod0s0wnTc(function12, obj);
                if (i10 != 0) {
                    int i11 = 76 / 0;
                }
            }
        });
        int i8 = WakelockPlusApiCompanioncodec2 + 49;
        ArtificialStackFrames = i8 % 128;
        int i9 = i8 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r0 = r5[r0]
            io.reactivex.SingleEmitter r0 = (io.reactivex.SingleEmitter) r0
            r1 = 1
            r5 = r5[r1]
            java.lang.Integer r5 = (java.lang.Integer) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r2 = r2 + 7
            int r3 = r2 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            if (r5 == 0) goto L3b
            int r3 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r4
            int r3 = r3 % r1
            int r3 = r5.intValue()
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 != r4) goto L3b
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            r5.<init>(r1, r2)
            r0.onSuccess(r5)
            goto L9a
        L3b:
            if (r5 == 0) goto L5d
            int r2 = r5.intValue()
            r3 = 404(0x194, float:5.66E-43)
            if (r2 != r3) goto L5d
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.String r3 = br.com.xp.notificationcenter.NotificationCenter.FlutterError
            r5.<init>(r2, r3)
            r0.onSuccess(r5)
            int r5 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 33
            int r0 = r5 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r0
            int r5 = r5 % r1
            goto L9a
        L5d:
            if (r5 == 0) goto L8a
            int r2 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r2 = r2 + 9
            int r3 = r2 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r3
            int r2 = r2 % r1
            r1 = 401(0x191, float:5.62E-43)
            if (r2 != 0) goto L75
            int r5 = r5.intValue()
            r2 = 21066(0x524a, float:2.952E-41)
            if (r5 != r2) goto L8a
            goto L7b
        L75:
            int r5 = r5.intValue()
            if (r5 != r1) goto L8a
        L7b:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessageCompanion
            r5.<init>(r1, r2)
            r0.onSuccess(r5)
            goto L9a
        L8a:
            kotlin.Pair r5 = new kotlin.Pair
            r1 = 500(0x1f4, float:7.0E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessage
            r5.<init>(r1, r2)
            r0.onSuccess(r5)
        L9a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit FlutterError(SingleEmitter singleEmitter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onError(th);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onError(th);
        int i3 = 77 / 0;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void isNotificationsEnabled$default(NotificationCenter notificationCenter, String str, CentralVersion centralVersion, Function1 function1, Function1 function12, int i, Object obj) throws NotInitializedException {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 79;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0 ? (i & 4) != 0 : (i & 2) != 0) {
            int i5 = i3 + 93;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            function1 = null;
        }
        if ((i & 8) != 0) {
            function12 = null;
        }
        IsEnabledMessageCompanion(str, centralVersion, (Function1<? super Boolean, Unit>) function1, (Function1<? super Exception, Unit>) function12);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0097, code lost:
    
        r6 = r6.subscribeOn(r5);
        r0 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda0(r8);
        r7 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda11(r0);
        r8 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda17(r9);
        r6.subscribe(r7, new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda18(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00b2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00b8, code lost:
    
        throw new br.com.xp.notificationcenter.domain.model.NotInitializedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0023, code lost:
    
        if (r6.length() == 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0033, code lost:
    
        if (r6.length() == 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0035, code lost:
    
        if (r9 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0037, code lost:
    
        r9.invoke(new br.com.xp.notificationcenter.domain.model.NotificationCenterException("fireBaseHash parameter can't be null or empty"));
        r6 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 + 17;
        br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0049, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x004a, code lost:
    
        r1 = br.com.xp.notificationcenter.NotificationCenter.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x004c, code lost:
    
        if (r1 == null) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x004e, code lost:
    
        r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 + 103;
        br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r4 % 128;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0058, code lost:
    
        if ((r4 % 2) == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x005a, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r6 = r1.ColorUtilsCompanion(r6, r7);
        r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessageCompanion;
        r2 = 17 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0065, code lost:
    
        if (r7 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0068, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r6 = r1.ColorUtilsCompanion(r6, r7);
        r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0071, code lost:
    
        if (r7 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0073, code lost:
    
        r7 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames + 87;
        br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x007c, code lost:
    
        if ((r7 % 2) == 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x007e, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0083, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r5.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0089, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x008a, code lost:
    
        r6 = r6.observeOn(r7);
        r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0090, code lost:
    
        if (r7 != null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0092, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0096, code lost:
    
        r5 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessageCompanion(java.lang.String r6, br.com.xp.notificationcenter.domain.model.CentralVersion r7, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r8, final kotlin.jvm.functions.Function1<? super java.lang.Exception, kotlin.Unit> r9) throws br.com.xp.notificationcenter.domain.model.NotInitializedException {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 17
            java.lang.String r3 = ""
            if (r1 == 0) goto L26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            r4 = 39
            int r4 = r4 / 0
            if (r1 != 0) goto L4a
            goto L35
        L26:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 != 0) goto L4a
        L35:
            if (r9 == 0) goto L49
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r6 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r7 = "fireBaseHash parameter can't be null or empty"
            r6.<init>(r7)
            r9.invoke(r6)
            int r6 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r6 = r6 + r2
            int r7 = r6 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r7
            int r6 = r6 % r0
        L49:
            return
        L4a:
            br.com.xp.notificationcenter.domain.INotificationCenterInteractor r1 = br.com.xp.notificationcenter.NotificationCenter.ColorUtilsCompanion
            if (r1 == 0) goto Lb3
            int r4 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r4 = r4 + 103
            int r5 = r4 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r5
            int r4 = r4 % r0
            r5 = 0
            if (r4 == 0) goto L68
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            io.reactivex.Flowable r6 = r1.ColorUtilsCompanion(r6, r7)
            io.reactivex.Scheduler r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessageCompanion
            int r2 = r2 / 0
            if (r7 != 0) goto L8a
            goto L73
        L68:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            io.reactivex.Flowable r6 = r1.ColorUtilsCompanion(r6, r7)
            io.reactivex.Scheduler r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessageCompanion
            if (r7 != 0) goto L8a
        L73:
            int r7 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r7 = r7 + 87
            int r1 = r7 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L83
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r7 = r5
            goto L8a
        L83:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5.hashCode()
            throw r5
        L8a:
            io.reactivex.Flowable r6 = r6.observeOn(r7)
            io.reactivex.Scheduler r7 = br.com.xp.notificationcenter.NotificationCenter.ToggleMessage
            if (r7 != 0) goto L96
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L97
        L96:
            r5 = r7
        L97:
            io.reactivex.Flowable r6 = r6.subscribeOn(r5)
            br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda11 r7 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda11
            br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda0 r0 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda0
            r0.<init>()
            r7.<init>()
            br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda17 r8 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda17
            r8.<init>()
            br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda18 r9 = new br.com.xp.notificationcenter.NotificationCenter$$ExternalSyntheticLambda18
            r9.<init>()
            r6.subscribe(r7, r9)
            return
        Lb3:
            br.com.xp.notificationcenter.domain.model.NotInitializedException r6 = new br.com.xp.notificationcenter.domain.model.NotInitializedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.IsEnabledMessageCompanion(java.lang.String, br.com.xp.notificationcenter.domain.model.CentralVersion, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 54 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final Unit FlutterError(Function1 function1, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        if (function1 != null) {
            int i5 = i3 + 59;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.checkNotNull(bool);
                function1.invoke(bool);
            } else {
                Intrinsics.checkNotNull(bool);
                function1.invoke(bool);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 113;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(kotlin.jvm.functions.Function1 r3, java.lang.Throwable r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 15
            int r1 = r1 / 0
            if (r3 == 0) goto L31
            goto L17
        L15:
            if (r3 == 0) goto L31
        L17:
            br.com.xp.notificationcenter.domain.model.NotificationCenterException r1 = new br.com.xp.notificationcenter.domain.model.NotificationCenterException
            java.lang.String r4 = r4.getLocalizedMessage()
            r1.<init>(r4)
            r3.invoke(r1)
            int r3 = br.com.xp.notificationcenter.NotificationCenter.ArtificialStackFrames
            int r3 = r3 + 85
            int r4 = r3 % 128
            br.com.xp.notificationcenter.NotificationCenter.WakelockPlusApiCompanioncodec2 = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L31
            r3 = 4
            int r3 = r3 / 3
        L31:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.notificationcenter.NotificationCenter.ColorUtils(kotlin.jvm.functions.Function1, java.lang.Throwable):kotlin.Unit");
    }

    public static void IsEnabledMessageCompanion(CentralVersion centralVersion, Function1<? super BadgeCount, Unit> function1, Function1<? super Exception, Unit> function12) {
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1637459041, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1637459041, new Object[]{centralVersion, function1, function12});
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -750308715, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 750308718, new Object[]{function1, obj});
    }

    private static final Unit IsEnabledMessage(Function1 function1, Function1 function12, Pair pair) {
        return (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1786626728, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1786626732, new Object[]{function1, function12, pair});
    }

    private static String ColorUtils() {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        return (String) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -2037443375, com.xpinc.soma.progress.R.ColorUtilsCompanion(), iColorUtilsCompanion, iColorUtilsCompanion2, 2037443376, new Object[0]);
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -953777299, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 953777301, new Object[]{function1, obj});
    }

    private static final Unit FlutterError(SingleEmitter singleEmitter, Integer num) {
        return (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1606590976, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1606590970, new Object[]{singleEmitter, num});
    }

    private static final Unit IsEnabledMessageCompanion(Function1 function1, Function1 function12, Integer num) {
        return (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1170145180, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1170145185, new Object[]{function1, function12, num});
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            int i2 = 9 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$wxAsvwWwLywot0dqFRKWXiQMYgg(SingleEmitter singleEmitter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(singleEmitter, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$wazljzi4etyT8KNH2b2DnzBzfzA(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(function1, th);
        int i4 = ArtificialStackFrames + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$ts7PRhWBhlMvvRAfMpz31cJCIwU(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(function1, th);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, th);
        int i3 = WakelockPlusApiCompanioncodec2 + 71;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$skBjM4c0H52yWRBFOzeYYk2fXhs(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$sijkTvaQE4DyT-8vyawA0eUQDik */
    public static /* synthetic */ void m226$r8$lambda$sijkTvaQE4DyT8vyawA0eUQDik(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$psPo0BgxeN3BoXEYTmYrFlFVQFQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -750308715, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 750308718, new Object[]{function1, obj});
        } else {
            FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -750308715, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 750308718, new Object[]{function1, obj});
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$mF49lneLYnRruhbmSyloP04BA2E(Function1 function1, Function1 function12, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function1, function12, num);
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$lmhAx-gmTUJo-J_LV35yQzv7aJk */
    public static /* synthetic */ Unit m225$r8$lambda$lmhAxgmTUJoJ_LV35yQzv7aJk(Function1 function1, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(function1, bool);
        }
        FlutterError(function1, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$d8Zx6McYTCVMiiwafxod0s0wnTc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$bIDSGIsPRUVEMBeo3O8Pn-dZb6g */
    public static /* synthetic */ Unit m224$r8$lambda$bIDSGIsPRUVEMBeo3O8PndZb6g(SingleEmitter singleEmitter, Integer num) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        ArtificialStackFrames = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = singleEmitter;
            objArr[1] = num;
            unit = (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1606590976, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1606590970, objArr);
            int i3 = 0 / 0;
        } else {
            objArr[0] = singleEmitter;
            objArr[1] = num;
            unit = (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1606590976, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1606590970, objArr);
        }
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$aPb5nkDfGtYASZ30SyWG_s859eY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$aK2hEcZ7G0z7vTFp1VkuCWzeg6k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$_iapxWlfKL4C0uAw8Xy1gx7Pb70(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$ZNDG18ARirno1sEpkFWn-R1CCGQ */
    public static /* synthetic */ Unit m223$r8$lambda$ZNDG18ARirno1sEpkFWnR1CCGQ(Function1 function1, Function1 function12, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1170145180, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1170145185, new Object[]{function1, function12, num});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$YhRFKQ5cyL1BWcor-lfzRFR4Jxo */
    public static /* synthetic */ void m222$r8$lambda$YhRFKQ5cyL1BWcorlfzRFR4Jxo(XPAnswers xPAnswers, CentralVersion centralVersion, SingleEmitter singleEmitter) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 121;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPAnswers, centralVersion, singleEmitter);
        int i4 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$W63jk15M87tC21Fg_XxeIEbub_Q(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$UVzTUkqDrUaV64e3FSljm0yj8VM(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$O9GUKto0bvJ1m5Y6BvtATXM_d78(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(function1, th);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        int i5 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$Mgg5PCmupe_rneOaSOSoBDRqzjM(Function1 function1, Function1 function12, Pair pair) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1786626728, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1786626732, new Object[]{function1, function12, pair});
            int i3 = 46 / 0;
        } else {
            unit = (Unit) FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1786626728, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1786626732, new Object[]{function1, function12, pair});
        }
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void $r8$lambda$ITWrPmorkCLCcETlsTb6rRj2X7o(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 87;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$8QeYBa3_A-bV0H2_Jc6v7JNw1mU */
    public static /* synthetic */ Unit m221$r8$lambda$8QeYBa3_AbV0H2_Jc6v7JNw1mU(Function1 function1, Function1 function12, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function1, function12, num);
        int i4 = ArtificialStackFrames + 91;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$5xbVrzTPxvJodPu3IgQsUlzCY9M(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -953777299, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 953777301, new Object[]{function1, obj});
            throw null;
        }
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -953777299, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 953777301, new Object[]{function1, obj});
        int i3 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$4ZmGgt5uM3WA2clldx4E1GGB1uM(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function1, th);
        int i4 = WakelockPlusApiCompanioncodec2 + 95;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return unitFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[Flavor.values().length];
            try {
                iArr[Flavor.WakelockPlusApi.ordinal()] = 1;
                int i = ColorUtils + 5;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtils + 49;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ void $r8$lambda$4Da53VbBdJaDCYeBa1PsaSv3sHk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$13gWd7GNok316To7ATteqRhohFA(Function1 function1, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(function1, th);
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }
}
