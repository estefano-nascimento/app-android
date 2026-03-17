package br.com.xpinc.antifraud;

import android.content.Context;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.AntifraudLogger;
import br.com.xpinc.antifraud.common.log.EventType;
import br.com.xpinc.antifraud.common.log.LOGGER;
import br.com.xpinc.antifraud.common.log.model.IAntifraudLoggerEvent;
import br.com.xpinc.antifraud.controller.AntifraudController;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudCanEnrollMfaInputData;
import br.com.xpinc.antifraud.provider.AntifraudProvider;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 '2\u00020\u0001:\u0002'(B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014JV\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\u001fJ\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudSDK;", "", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lbr/com/xpinc/antifraud/AntifraudConfig;", "<init>", "(Lbr/com/xpinc/antifraud/AntifraudConfig;)V", "getConfig", "()Lbr/com/xpinc/antifraud/AntifraudConfig;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "analyze", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/AntifraudResult;", "context", "Landroid/content/Context;", "productTypeId", "", "flow", "Lbr/com/xpinc/antifraud/AntifraudFlow;", "productAggregateId", "", "fingerprintSessionId", "analyzeNotLoggedIn", "productId", "preTransaction", "Lbr/com/xpinc/antifraud/PreTransactionAntifraudResult;", "mfaEnrollment", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "behavior", "Lbr/com/xpinc/antifraud/MFABehavior;", "showMFAStatusScreen", "", "showMFALoadingScreen", "mfaProductId", "isLoggedIn", "shouldChangeMfaProductId", "prospectMfaEnrollment", "canEnrollMfa", "Lbr/com/xpinc/antifraud/CanEnrollMfaResult;", "Companion", "Builder", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudSDK {
    private static IAntifraudLoggerEvent ColorUtilsCompanion = null;
    private static AntifraudLogger FlutterError = null;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final AntifraudConfig ColorUtils;
    private final CompositeDisposable IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = ~i4;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i4 | i5);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i5)) | (~(i7 | i9)) | (~(i9 | i5));
        int i14 = i5 + i + i2 + (669352129 * i3) + (266941808 * i6);
        int i15 = i14 * i14;
        int i16 = (720661947 * i5) + 1572077568 + ((-1243901369) * i) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i2) + ((-1100480512) * i3) + ((-1249902592) * i6) + ((-491520000) * i15);
        int i17 = (i5 * 1617402437) + 56426783 + (i * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i2 * 1617401855) + (i3 * 1244927807) + (i6 * (-404665712)) + (i15 * (-45350912));
        return i16 + ((i17 * i17) * 1565261824) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private AntifraudSDK(AntifraudConfig antifraudConfig) {
        this.ColorUtils = antifraudConfig;
        this.IsEnabledMessage = new CompositeDisposable();
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\f\u0010\r\"\u0004\b\b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudSDK$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "FlutterError", "Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "()Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "ColorUtils", "(Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "(Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;)V", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static void ColorUtils(AntifraudLogger antifraudLogger) {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AntifraudSDK.IsEnabledMessage(antifraudLogger);
            int i4 = ColorUtils + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public static AntifraudLogger FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                AntifraudSDK.ColorUtilsCompanion();
                throw null;
            }
            AntifraudLogger antifraudLoggerColorUtilsCompanion = AntifraudSDK.ColorUtilsCompanion();
            int i3 = ColorUtils + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return antifraudLoggerColorUtilsCompanion;
        }

        public static void ColorUtils(IAntifraudLoggerEvent iAntifraudLoggerEvent) {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            AntifraudSDK.IsEnabledMessage(iAntifraudLoggerEvent);
            if (i3 == 0) {
                throw null;
            }
            int i4 = IsEnabledMessageCompanion + 31;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\n\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001d"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudSDK$Builder;", "", "Lbr/com/xpinc/antifraud/AntifraudConfig;", "p0", "Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "p1", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "p2", "<init>", "(Lbr/com/xpinc/antifraud/AntifraudConfig;Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/AntifraudConfig;)Lbr/com/xpinc/antifraud/AntifraudSDK$Builder;", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;)Lbr/com/xpinc/antifraud/AntifraudSDK$Builder;", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "()Lbr/com/xpinc/antifraud/AntifraudSDK;", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/antifraud/AntifraudConfig;", "FlutterError", "Lbr/com/xpinc/antifraud/common/log/AntifraudLogger;", "Lbr/com/xpinc/antifraud/common/log/model/IAntifraudLoggerEvent;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public AntifraudConfig FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public IAntifraudLoggerEvent ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public AntifraudLogger IsEnabledMessage;

        private Builder(AntifraudConfig antifraudConfig, AntifraudLogger antifraudLogger, IAntifraudLoggerEvent iAntifraudLoggerEvent) {
            this.FlutterError = antifraudConfig;
            this.IsEnabledMessage = antifraudLogger;
            this.ColorUtilsCompanion = iAntifraudLoggerEvent;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Builder(AntifraudConfig antifraudConfig, AntifraudLogger antifraudLogger, IAntifraudLoggerEvent iAntifraudLoggerEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = 2 % 2;
                antifraudConfig = null;
            }
            if ((i & 2) != 0) {
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                antifraudLogger = null;
            }
            if ((i & 4) != 0) {
                int i5 = ColorUtilsCompanion;
                int i6 = i5 + 37;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i5 + 53;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                int i10 = 2 % 2;
                iAntifraudLoggerEvent = null;
            }
            this(antifraudConfig, antifraudLogger, iAntifraudLoggerEvent);
        }

        public final Builder IsEnabledMessageCompanion(AntifraudConfig p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            int i4 = IsEnabledMessage + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder IsEnabledMessage(AntifraudLogger p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage = p0;
            int i4 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final AntifraudSDK IsEnabledMessageCompanion() {
            int i = 2 % 2;
            Companion companion = AntifraudSDK.IsEnabledMessageCompanion;
            Companion.ColorUtils(this.IsEnabledMessage);
            Companion companion2 = AntifraudSDK.IsEnabledMessageCompanion;
            Companion.ColorUtils(this.ColorUtilsCompanion);
            AntifraudSDK antifraudSDK = new AntifraudSDK(this.FlutterError, null);
            int i2 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 82 / 0;
            }
            return antifraudSDK;
        }

        public final String toString() {
            int i = 2 % 2;
            AntifraudConfig antifraudConfig = this.FlutterError;
            AntifraudLogger antifraudLogger = this.IsEnabledMessage;
            IAntifraudLoggerEvent iAntifraudLoggerEvent = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Builder(FlutterError=");
            sb.append(antifraudConfig);
            sb.append(", IsEnabledMessage=");
            sb.append(antifraudLogger);
            sb.append(", ColorUtilsCompanion=");
            sb.append(iAntifraudLoggerEvent);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AntifraudConfig antifraudConfig = this.FlutterError;
            int iHashCode2 = 0;
            if (antifraudConfig == null) {
                iHashCode = 0;
            } else {
                iHashCode = antifraudConfig.hashCode();
                int i4 = IsEnabledMessage + 11;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            AntifraudLogger antifraudLogger = this.IsEnabledMessage;
            int iHashCode3 = antifraudLogger == null ? 0 : antifraudLogger.hashCode();
            IAntifraudLoggerEvent iAntifraudLoggerEvent = this.ColorUtilsCompanion;
            if (iAntifraudLoggerEvent != null) {
                int i6 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                iHashCode2 = iAntifraudLoggerEvent.hashCode();
            }
            int i8 = (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
            int i9 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return i8;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 32 / 0;
                }
                return true;
            }
            if (!(p0 instanceof Builder)) {
                int i7 = i3 + 59;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            Builder builder = (Builder) p0;
            if (!Intrinsics.areEqual(this.FlutterError, builder.FlutterError) || !Intrinsics.areEqual(this.IsEnabledMessage, builder.IsEnabledMessage) || !Intrinsics.areEqual(this.ColorUtilsCompanion, builder.ColorUtilsCompanion)) {
                return false;
            }
            int i9 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public Builder() {
            this(null, null, null, 7, null);
        }
    }

    public final Single<AntifraudResult> ColorUtilsCompanion(Context context, int i, String str, String str2) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 75;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (this.ColorUtils == null) {
            throw new IllegalArgumentException("AntifraudConfig must not be null.".toString());
        }
        LOGGER logger = LOGGER.INSTANCE;
        EventType eventType = EventType.ColorUtilsCompanion;
        String strToggleMessageCompanion = this.ColorUtils.IsEnabledMessage().ToggleMessageCompanion();
        StringBuilder sb = new StringBuilder("Iniciando o fluxo de análise / ProductType: ");
        sb.append(i);
        sb.append(" / ProductAggregateid: ");
        sb.append(str);
        sb.append(" / FingerPrintSessionId: ");
        sb.append(strToggleMessageCompanion);
        logger.logEvent(new AntifraudEvent(eventType, sb.toString()));
        AntifraudAnalysisInputData antifraudAnalysisInputData = new AntifraudAnalysisInputData(i, str, this.ColorUtils.IsEnabledMessage().ToggleMessageCompanion(), false, this.ColorUtils.ColorUtils().Messages_gKt(), 8, null);
        Object[] objArr = {new AntifraudProvider(this.ColorUtils, this.IsEnabledMessage, ColorUtilsCompanion, "analyze"), context};
        Single<AntifraudResult> singleDoFinally = ((AntifraudController) AntifraudProvider.ColorUtils(228817422, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -228817419, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr)).IsEnabledMessageCompanion(antifraudAnalysisInputData).doFinally(new AntifraudSDK$$ExternalSyntheticLambda0(this.IsEnabledMessage));
        Intrinsics.checkNotNullExpressionValue(singleDoFinally, "");
        int i5 = Messages_gKt + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return singleDoFinally;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Single<AntifraudResult> IsEnabledMessageCompanion(Context context, int i, String str, String str2) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (this.ColorUtils == null) {
            throw new IllegalArgumentException("AntifraudConfig must not be null.".toString());
        }
        LOGGER logger = LOGGER.INSTANCE;
        EventType eventType = EventType.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Iniciando o fluxo de análise / ProductType: ");
        sb.append(i);
        sb.append(" / ProductAggregateid: ");
        sb.append(str);
        logger.logEvent(new AntifraudEvent(eventType, sb.toString()));
        AntifraudAnalysisInputData antifraudAnalysisInputData = new AntifraudAnalysisInputData(i, str, this.ColorUtils.IsEnabledMessage().ToggleMessageCompanion(), false, this.ColorUtils.ColorUtils().Messages_gKt());
        Object[] objArr = {new AntifraudProvider(this.ColorUtils, this.IsEnabledMessage, ColorUtilsCompanion, "analyzeNotLoggedIn"), context};
        Single<AntifraudResult> singleDoFinally = ((AntifraudController) AntifraudProvider.ColorUtils(228817422, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -228817419, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr)).IsEnabledMessageCompanion(antifraudAnalysisInputData).doFinally(new AntifraudSDK$$ExternalSyntheticLambda0(this.IsEnabledMessage));
        Intrinsics.checkNotNullExpressionValue(singleDoFinally, "");
        int i5 = ToggleMessage + 33;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return singleDoFinally;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AntifraudSDK antifraudSDK = (AntifraudSDK) objArr[0];
        AntifraudEvent antifraudEvent = (AntifraudEvent) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudSDK, "");
        Intrinsics.checkNotNullParameter(antifraudEvent, "");
        String strToggleMessageCompanion = antifraudSDK.ColorUtils.IsEnabledMessage().ToggleMessageCompanion();
        StringBuilder sb = new StringBuilder("[Pre-Analysis] Iniciando o fluxo de pré-análise FingerPrintSessionId: ");
        sb.append(strToggleMessageCompanion);
        antifraudEvent.ColorUtilsCompanion(sb.toString());
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Single IsEnabledMessage(AntifraudSDK antifraudSDK, Context context, String str, MFABehavior mFABehavior, boolean z, boolean z2, int i, boolean z3, boolean z4, int i2) {
        boolean z5;
        boolean z6;
        int i3 = 2 % 2;
        if ((i2 & 8) != 0) {
            int i4 = ToggleMessage + 23;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            z5 = false;
        } else {
            z5 = z;
        }
        if ((i2 & 16) != 0) {
            int i6 = Messages_gKt + 43;
            int i7 = i6 % 128;
            ToggleMessage = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 49;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            z6 = false;
        } else {
            z6 = z2;
        }
        return (Single) ColorUtils(141341949, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), new Object[]{antifraudSDK, context, str, mFABehavior, Boolean.valueOf(z5), Boolean.valueOf(z6), Integer.valueOf((i2 & 32) != 0 ? 22 : i), Boolean.valueOf((i2 & 64) != 0 ? true : z3), Boolean.valueOf((i2 & 128) != 0 ? true : z4)}, -141341948, BuildersKt.IsEnabledMessage());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r5 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r5 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        r5 = new br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData(r5.IsEnabledMessage().ToggleMessageCompanion(), r9, r10, r11, r12, r13, java.lang.Boolean.valueOf(r6));
        r7 = new java.lang.Object[]{new br.com.xpinc.antifraud.provider.AntifraudProvider(r1.ColorUtils, r1.IsEnabledMessage, br.com.xpinc.antifraud.AntifraudSDK.ColorUtilsCompanion, "mfaEnrollment"), r3};
        r0 = ((br.com.xpinc.antifraud.controller.AntifraudController) br.com.xpinc.antifraud.provider.AntifraudProvider.ColorUtils(228817422, br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -228817419, br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), r7)).FlutterError(r5).doFinally(new br.com.xpinc.antifraud.AntifraudSDK$$ExternalSyntheticLambda0(r1.IsEnabledMessage));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r1 = br.com.xpinc.antifraud.AntifraudSDK.Messages_gKt + 41;
        br.com.xpinc.antifraud.AntifraudSDK.ToggleMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ce, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00da, code lost:
    
        throw new java.lang.IllegalArgumentException("AntifraudConfig must not be null.".toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r23) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.AntifraudSDK.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    public final Single<CanEnrollMfaResult> FlutterError(Context context, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        AntifraudConfig antifraudConfig = this.ColorUtils;
        if (antifraudConfig == null) {
            throw new IllegalArgumentException("AntifraudConfig must not be null.".toString());
        }
        AntifraudCanEnrollMfaInputData antifraudCanEnrollMfaInputData = new AntifraudCanEnrollMfaInputData(antifraudConfig.IsEnabledMessage().ToggleMessageCompanion(), 22);
        Object[] objArr = {new AntifraudProvider(this.ColorUtils, this.IsEnabledMessage, ColorUtilsCompanion, "canEnrollMfa"), context};
        Single<CanEnrollMfaResult> singleDoFinally = ((AntifraudController) AntifraudProvider.ColorUtils(228817422, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -228817419, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), objArr)).FlutterError(antifraudCanEnrollMfaInputData).doFinally(new AntifraudSDK$$ExternalSyntheticLambda0(this.IsEnabledMessage));
        Intrinsics.checkNotNullExpressionValue(singleDoFinally, "");
        int i3 = Messages_gKt + 57;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleDoFinally;
    }

    private Single<MFAEnrollmentResult> IsEnabledMessage(Context context, String str, MFABehavior mFABehavior, boolean z, boolean z2, int i, boolean z3, boolean z4) {
        return (Single) ColorUtils(141341949, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), new Object[]{this, context, str, mFABehavior, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i), Boolean.valueOf(z3), Boolean.valueOf(z4)}, -141341948, BuildersKt.IsEnabledMessage());
    }

    private static final Unit ColorUtils(AntifraudSDK antifraudSDK, AntifraudEvent antifraudEvent) {
        return (Unit) ColorUtils(168290514, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), new Object[]{antifraudSDK, antifraudEvent}, -168290514, BuildersKt.IsEnabledMessage());
    }

    public static final /* synthetic */ void IsEnabledMessage(IAntifraudLoggerEvent iAntifraudLoggerEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 113;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion = iAntifraudLoggerEvent;
        int i5 = i2 + 107;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(AntifraudLogger antifraudLogger) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        FlutterError = antifraudLogger;
        int i5 = i3 + 117;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
    }

    public static final /* synthetic */ AntifraudLogger ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AntifraudLogger antifraudLogger = FlutterError;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return antifraudLogger;
    }

    public /* synthetic */ AntifraudSDK(AntifraudConfig antifraudConfig, DefaultConstructorMarker defaultConstructorMarker) {
        this(antifraudConfig);
    }

    static {
        int i = WakelockPlusApiCompanion + 19;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(CompositeDisposable compositeDisposable) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        compositeDisposable.ColorUtilsCompanion();
        int i4 = Messages_gKt + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AntifraudSDK antifraudSDK, AntifraudEvent antifraudEvent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtils(168290514, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), new Object[]{antifraudSDK, antifraudEvent}, -168290514, BuildersKt.IsEnabledMessage());
        int i4 = ToggleMessage + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
