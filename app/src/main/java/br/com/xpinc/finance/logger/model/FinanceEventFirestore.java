package br.com.xpinc.finance.logger.model;

import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0002:;B\u0095\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0012j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0017J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0017J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017J\u009e\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b2\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b\t\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b4\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b5\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b6\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b7\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b8\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b9\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "Lbr/com/xpinc/finance/logger/model/IFinanceEvent;", "", "action", RemoteConfigConstants.RequestFieldKey.APP_VERSION, "brand", "deviceInfo", "detail", "", "isError", "osVersion", "product", "screen", "tradingAccount", "transactionId", Constants.TIMESTAMP, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "toField", "()Ljava/util/HashMap;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getAppVersion", "getBrand", "getDetail", "Ljava/lang/Boolean;", "getOsVersion", "getProduct", "getScreen", "getTradingAccount", "getTransactionId", "getTimestamp", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceEventFirestore implements IFinanceEvent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final String appVersion;
    private final String brand;
    private final String detail;
    private final String deviceInfo;
    private final Boolean isError;
    private final String osVersion;
    private final String product;
    private final String screen;
    private final String timestamp;
    private final String tradingAccount;
    private final String transactionId;

    public FinanceEventFirestore(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11) {
        Intrinsics.checkNotNullParameter(str4, "");
        this.action = str;
        this.appVersion = str2;
        this.brand = str3;
        this.deviceInfo = str4;
        this.detail = str5;
        this.isError = bool;
        this.osVersion = str6;
        this.product = str7;
        this.screen = str8;
        this.tradingAccount = str9;
        this.transactionId = str10;
        this.timestamp = str11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceEventFirestore(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str12;
        String str13;
        String str14;
        String str15;
        Boolean bool2;
        String str16;
        String str17;
        String str18 = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 35 / 0;
            }
            int i4 = 2 % 2;
            str12 = null;
        } else {
            str12 = str;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 77;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            str13 = null;
        } else {
            str13 = str2;
        }
        if ((i & 4) != 0) {
            int i7 = 2 % 2;
            str14 = null;
        } else {
            str14 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 97;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str15 = EventMetricsAggregator.OS_NAME;
        } else {
            str15 = str4;
        }
        String str19 = (i & 16) != 0 ? null : str5;
        if ((i & 32) != 0) {
            int i10 = FlutterError + 71;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 92 / 0;
            }
            bool2 = null;
        } else {
            bool2 = bool;
        }
        String str20 = (i & 64) != 0 ? null : str6;
        String str21 = (i & 128) != 0 ? null : str7;
        String str22 = (i & 256) != 0 ? null : str8;
        if ((i & 512) != 0) {
            int i12 = FlutterError + 87;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                str18.hashCode();
                throw null;
            }
            str16 = null;
        } else {
            str16 = str9;
        }
        if ((i & 1024) != 0) {
            int i13 = IsEnabledMessageCompanion + 9;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            str17 = null;
        } else {
            str17 = str10;
        }
        if ((i & 2048) != 0) {
            int i15 = IsEnabledMessageCompanion + 35;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
        } else {
            str18 = str11;
        }
        this(str12, str13, str14, str15, str19, bool2, str20, str21, str22, str16, str17, str18);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\f\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000e\u0010\tJ\u001b\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000f\u0010\tJ\u001b\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0010\u0010\tJ\u001b\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0011\u0010\tJ\u001b\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0012\u0010\tJ\u001b\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0013\u0010\tJ\u001b\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010#\u001a\u0004\b\u000e\u0010$\"\u0004\b%\u0010&R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore$Builder;", "", "<init>", "()V", "Lkotlin/Function0;", "", "lambda", "", "action", "(Lkotlin/jvm/functions/Function0;)V", RemoteConfigConstants.RequestFieldKey.APP_VERSION, "brand", "detail", "", "isError", "osVersion", "product", "screen", "tradingAccount", "transactionId", Constants.TIMESTAMP, "Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "setAction", "(Ljava/lang/String;)V", "getAppVersion", "setAppVersion", "getBrand", "setBrand", "getDetail", "setDetail", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setError", "(Ljava/lang/Boolean;)V", "getOsVersion", "setOsVersion", "getProduct", "setProduct", "getScreen", "setScreen", "getTradingAccount", "setTradingAccount", "getTransactionId", "setTransactionId", "getTimestamp", "setTimestamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private String action;
        private String appVersion;
        private String brand;
        private String detail;
        private Boolean isError;
        private String osVersion;
        private String product;
        private String screen;
        private String timestamp;
        private String tradingAccount;
        private String transactionId;

        public final void action(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.action = lambda.invoke();
            int i4 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void appVersion(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.appVersion = lambda.invoke();
            int i4 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void brand(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.brand = lambda.invoke();
            } else {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.brand = lambda.invoke();
                int i3 = 20 / 0;
            }
        }

        public final void detail(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.detail = lambda.invoke();
                throw null;
            }
            Intrinsics.checkNotNullParameter(lambda, "");
            this.detail = lambda.invoke();
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }

        public final void isError(Function0<Boolean> lambda) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.isError = lambda.invoke();
            int i4 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void osVersion(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.osVersion = lambda.invoke();
            int i4 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 14 / 0;
            }
        }

        public final void product(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.product = lambda.invoke();
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void screen(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.screen = lambda.invoke();
            } else {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.screen = lambda.invoke();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public final void tradingAccount(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(lambda, "");
                this.tradingAccount = lambda.invoke();
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(lambda, "");
            this.tradingAccount = lambda.invoke();
            int i3 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public final void transactionId(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.transactionId = lambda.invoke();
            int i4 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 52 / 0;
            }
        }

        public final void timestamp(Function0<String> lambda) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(lambda, "");
            this.timestamp = lambda.invoke();
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public final FinanceEventFirestore build() {
            int i = 2 % 2;
            FinanceEventFirestore financeEventFirestore = new FinanceEventFirestore(this.action, this.appVersion, this.brand, null, this.detail, this.isError, this.osVersion, this.product, this.screen, this.tradingAccount, this.transactionId, this.timestamp, 8, null);
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return financeEventFirestore;
            }
            throw null;
        }

        public final void setTransactionId(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            this.transactionId = str;
            int i5 = i3 + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setTradingAccount(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.tradingAccount = str;
            int i5 = i2 + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        public final void setTimestamp(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 13;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.timestamp = str;
            int i5 = i2 + 121;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void setScreen(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            this.screen = str;
            int i5 = i3 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setProduct(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.product = str;
            int i5 = i3 + 99;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        public final void setOsVersion(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            this.osVersion = str;
            int i5 = i2 + 21;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setError(Boolean bool) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            this.isError = bool;
            if (i3 != 0) {
                int i4 = 69 / 0;
            }
        }

        public final void setDetail(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.detail = str;
            if (i3 == 0) {
                int i4 = 69 / 0;
            }
        }

        public final void setBrand(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            this.brand = str;
            if (i4 == 0) {
                throw null;
            }
            int i5 = i2 + 99;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setAppVersion(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.appVersion = str;
            int i5 = i3 + 107;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setAction(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Object obj = null;
            this.action = str;
            if (i4 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 111;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }

        public final Boolean isError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Boolean bool = this.isError;
            int i5 = i2 + 27;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return bool;
            }
            throw null;
        }

        public final String getTransactionId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.transactionId;
            int i5 = i2 + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 85 / 0;
            }
            return str;
        }

        public final String getTradingAccount() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.tradingAccount;
            if (i3 != 0) {
                int i4 = 98 / 0;
            }
            return str;
        }

        public final String getTimestamp() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.timestamp;
            int i4 = i3 + 115;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 73 / 0;
            }
            return str;
        }

        public final String getScreen() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.screen;
            int i5 = i2 + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 95 / 0;
            }
            return str;
        }

        public final String getProduct() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.product;
            }
            throw null;
        }

        public final String getOsVersion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.osVersion;
            if (i3 != 0) {
                int i4 = 13 / 0;
            }
            return str;
        }

        public final String getDetail() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.detail;
            }
            throw null;
        }

        public final String getBrand() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 73;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.brand;
            int i5 = i2 + 11;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAppVersion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.appVersion;
            int i5 = i3 + 73;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final HashMap<String, String> toField() {
        int i = 2 % 2;
        HashMap<String, String> map = new HashMap<>();
        String str = this.action;
        if (str != null) {
            int i2 = FlutterError + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                map.put("action", str);
                throw null;
            }
            map.put("action", str);
        }
        String str2 = this.appVersion;
        if (str2 != null) {
            map.put(RemoteConfigConstants.RequestFieldKey.APP_VERSION, str2);
        }
        String str3 = this.brand;
        if (str3 != null) {
            int i3 = IsEnabledMessageCompanion + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            map.put("brand", str3);
            int i5 = FlutterError + 49;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        map.put("deviceInfo", this.deviceInfo);
        Boolean bool = this.isError;
        if (bool != null) {
            int i7 = IsEnabledMessageCompanion + 13;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                map.put("isError", String.valueOf(bool.booleanValue()));
                int i8 = 15 / 0;
            } else {
                map.put("isError", String.valueOf(bool.booleanValue()));
            }
        }
        String str4 = this.osVersion;
        if (str4 != null) {
            map.put("osVersion", str4);
        }
        String str5 = this.product;
        if (str5 != null) {
            map.put("product", str5);
        }
        String str6 = this.screen;
        if (str6 != null) {
            map.put("screen", str6);
        }
        String str7 = this.detail;
        if (str7 != null) {
            int i9 = IsEnabledMessageCompanion + 65;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            map.put("detail", str7);
        }
        String str8 = this.tradingAccount;
        if (str8 != null) {
            map.put("tradingAccount", str8);
        }
        String str9 = this.transactionId;
        if (str9 != null) {
            map.put("transactionId", str9);
        }
        String str10 = this.timestamp;
        if (str10 != null) {
            map.put(Constants.TIMESTAMP, str10);
        }
        return map;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.appVersion;
        String str3 = this.brand;
        String str4 = this.deviceInfo;
        String str5 = this.detail;
        Boolean bool = this.isError;
        String str6 = this.osVersion;
        String str7 = this.product;
        String str8 = this.screen;
        String str9 = this.tradingAccount;
        String str10 = this.transactionId;
        String str11 = this.timestamp;
        StringBuilder sb = new StringBuilder("FinanceEventFirestore(action=");
        sb.append(str);
        sb.append(", appVersion=");
        sb.append(str2);
        sb.append(", brand=");
        sb.append(str3);
        sb.append(", deviceInfo=");
        sb.append(str4);
        sb.append(", detail=");
        sb.append(str5);
        sb.append(", isError=");
        sb.append(bool);
        sb.append(", osVersion=");
        sb.append(str6);
        sb.append(", product=");
        sb.append(str7);
        sb.append(", screen=");
        sb.append(str8);
        sb.append(", tradingAccount=");
        sb.append(str9);
        sb.append(", transactionId=");
        sb.append(str10);
        sb.append(", timestamp=");
        sb.append(str11);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isError;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.action;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.appVersion;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.brand;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        int iHashCode6 = this.deviceInfo.hashCode();
        String str4 = this.detail;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        Boolean bool = this.isError;
        int iHashCode8 = bool == null ? 0 : bool.hashCode();
        String str5 = this.osVersion;
        int iHashCode9 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.product;
        int iHashCode10 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.screen;
        if (str7 == null) {
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str7.hashCode();
        }
        String str8 = this.tradingAccount;
        if (str8 == null) {
            int i4 = IsEnabledMessageCompanion + 81;
            FlutterError = i4 % 128;
            iHashCode2 = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str8.hashCode();
        }
        String str9 = this.transactionId;
        int iHashCode11 = str9 == null ? 0 : str9.hashCode();
        String str10 = this.timestamp;
        return (((((((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode11) * 31) + (str10 != null ? str10.hashCode() : 0);
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.transactionId;
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        return str;
    }

    public final String getTradingAccount() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tradingAccount;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTimestamp() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.timestamp;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getScreen() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.screen;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getProduct() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.product;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOsVersion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.osVersion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDetail() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.detail;
            int i4 = 50 / 0;
        } else {
            str = this.detail;
        }
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.brand;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final String getAppVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.appVersion;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FinanceEventFirestore)) {
            return false;
        }
        FinanceEventFirestore financeEventFirestore = (FinanceEventFirestore) other;
        if (!Intrinsics.areEqual(this.action, financeEventFirestore.action)) {
            int i4 = IsEnabledMessageCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.appVersion, financeEventFirestore.appVersion)) {
            int i6 = IsEnabledMessageCompanion + 99;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.brand, financeEventFirestore.brand) || !Intrinsics.areEqual(this.deviceInfo, financeEventFirestore.deviceInfo) || !Intrinsics.areEqual(this.detail, financeEventFirestore.detail) || !Intrinsics.areEqual(this.isError, financeEventFirestore.isError) || !Intrinsics.areEqual(this.osVersion, financeEventFirestore.osVersion) || !Intrinsics.areEqual(this.product, financeEventFirestore.product) || (!Intrinsics.areEqual(this.screen, financeEventFirestore.screen)) || !Intrinsics.areEqual(this.tradingAccount, financeEventFirestore.tradingAccount)) {
            return false;
        }
        if (Intrinsics.areEqual(this.transactionId, financeEventFirestore.transactionId)) {
            return Intrinsics.areEqual(this.timestamp, financeEventFirestore.timestamp);
        }
        int i8 = IsEnabledMessageCompanion + 15;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final FinanceEventFirestore copy(String action, String appVersion, String brand, String deviceInfo, String detail, Boolean isError, String osVersion, String product, String screen, String tradingAccount, String transactionId, String timestamp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(deviceInfo, "");
        FinanceEventFirestore financeEventFirestore = new FinanceEventFirestore(action, appVersion, brand, deviceInfo, detail, isError, osVersion, product, screen, tradingAccount, transactionId, timestamp);
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return financeEventFirestore;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.screen;
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.product;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.osVersion;
        }
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.isError;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.detail;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brand;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.appVersion;
            int i4 = 65 / 0;
        } else {
            str = this.appVersion;
        }
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 71 / 0;
        }
        return str;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.timestamp;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.transactionId;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.tradingAccount;
        int i4 = i2 + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public static /* synthetic */ FinanceEventFirestore copy$default(FinanceEventFirestore financeEventFirestore, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i2 = 2 % 2;
        String str19 = (i & 1) != 0 ? financeEventFirestore.action : str;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 47;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str12 = financeEventFirestore.appVersion;
        } else {
            str12 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str13 = financeEventFirestore.brand;
        } else {
            str13 = str3;
        }
        String str20 = (i & 8) != 0 ? financeEventFirestore.deviceInfo : str4;
        String str21 = (i & 16) != 0 ? financeEventFirestore.detail : str5;
        Boolean bool2 = (i & 32) != 0 ? financeEventFirestore.isError : bool;
        Object obj2 = null;
        if ((i & 64) != 0) {
            int i7 = FlutterError + 5;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str22 = financeEventFirestore.osVersion;
                throw null;
            }
            str14 = financeEventFirestore.osVersion;
        } else {
            str14 = str6;
        }
        if ((i & 128) != 0) {
            str15 = financeEventFirestore.product;
            int i8 = FlutterError + 33;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 5 % 2;
            }
        } else {
            str15 = str7;
        }
        String str23 = (i & 256) != 0 ? financeEventFirestore.screen : str8;
        if ((i & 512) != 0) {
            int i10 = FlutterError + 3;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                String str24 = financeEventFirestore.tradingAccount;
                obj2.hashCode();
                throw null;
            }
            str16 = financeEventFirestore.tradingAccount;
        } else {
            str16 = str9;
        }
        if ((i & 1024) != 0) {
            int i11 = IsEnabledMessageCompanion + 99;
            FlutterError = i11 % 128;
            if (i11 % 2 == 0) {
                str17 = financeEventFirestore.transactionId;
                int i12 = 9 / 0;
            } else {
                str17 = financeEventFirestore.transactionId;
            }
        } else {
            str17 = str10;
        }
        if ((i & 2048) != 0) {
            int i13 = IsEnabledMessageCompanion + 89;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            str18 = financeEventFirestore.timestamp;
        } else {
            str18 = str11;
        }
        return financeEventFirestore.copy(str19, str12, str13, str20, str21, bool2, str14, str15, str23, str16, str17, str18);
    }

    private final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deviceInfo;
        int i5 = i2 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FinanceEventFirestore() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    static {
        int i = ColorUtilsCompanion + 53;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
