package br.com.xpinc.mobile.commons.analytics.v4;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.AnalyticsDataModel;
import br.com.xpinc.mobile.commons.analytics.AnalyticsRemoteConfig;
import br.com.xpinc.mobile.commons.analytics.LogAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.LoginAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.BeginCheckoutAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.ItemAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.OperationPerformedAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.ProductCartAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.PromotionAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u0000 M2\u00020\u0001:\u0001MBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J+\u0010\u0016\u001a\u00020\u00132\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0016\u0010\u0018J(\u0010\u001e\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ(\u0010\u0016\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b\u0016\u0010\u001fJ(\u0010$\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b$\u0010\u001fJ(\u0010&\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b&\u0010\u001fJ(\u0010'\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b'\u0010\u001fJ(\u0010(\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b(\u0010\u001fJ(\u0010\u0014\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b\u0014\u0010\u001fJ(\u0010*\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b*\u0010\u001fJ(\u0010,\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b,\u0010\u001fJ(\u0010.\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b.\u0010\u001fJ(\u0010/\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b/\u0010\u001fJ(\u00101\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b1\u0010\u001fJ(\u00102\u001a\u00020\u001d2\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b2\u0010\u001fJ0\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00132\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001b0\u0019¢\u0006\u0002\b\u001cH\u0016¢\u0006\u0004\b\u0014\u00104JO\u0010.\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132.\u0010\u0007\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u000106050\u0012\"\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010605H\u0016¢\u0006\u0004\b.\u00107J)\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u00109J)\u0010\u0016\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020:2\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010;J)\u0010\u0016\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010<JW\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010=2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010=2\u001e\u0010\u0005\u001a\u001a\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010605\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0016\u0010>J%\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0014\u0010?J)\u0010\u0014\u001a\u00020\u001d\"\b\b\u0000\u0010@*\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010AJ!\u0010$\u001a\u00020C2\u0006\u0010\u0003\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\b$\u0010DJ\u001f\u0010\u0016\u001a\u00020C2\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0016\u0010ER\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010FR\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010GR\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010HR\u0014\u0010,\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010IR\u0014\u0010.\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010JR\u0014\u00102\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010KR\u0014\u0010*\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010L"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/AnalyticsImpl;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Landroid/content/Context;", "p0", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "p1", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p2", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;", "p3", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "p4", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p5", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p6", "<init>", "(Landroid/content/Context;Lcom/google/firebase/analytics/FirebaseAnalytics;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "IsEnabledMessage", "([Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics$TagPattern;", "([Ljava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics$TagPattern;)Ljava/lang/String;", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "Lkotlin/ExtensionFunctionType;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Lkotlin/jvm/functions/Function1;)Z", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/LoginAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ErrorAnalyticsEventBuilder;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ProductCartAnalyticsEventBuilder;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/BeginCheckoutAnalyticsEventBuilder;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/OperationPerformedAnalyticsEventBuilder;", "ColorUtilsCompanion", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/PromotionAnalyticsEventBuilder;", "WakelockPlusApiCodec", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/CustomAnalyticsEventBuilder;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "Lkotlin/Pair;", "", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)Z", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Z", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;)Z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "", "(Ljava/util/Map;[Lkotlin/Pair;)Ljava/util/Map;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Builder", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;)Z", "Landroid/os/Bundle;", "", "(Ljava/lang/String;Landroid/os/Bundle;)V", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "Lbr/com/xpinc/mobile/commons/analytics/AnalyticsRemoteConfig;", "Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AnalyticsImpl implements Analytics {
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FirebaseAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AnalyticsRemoteConfig FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LogAnalytics ColorUtilsCompanion;
    private static final byte[] $$a = {Ascii.FF, -121, 59, -20, 8, -7};
    private static final int $$b = 185;
    private static int WakelockPlusApiCodec = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i2) | i7);
        int i9 = ~(i5 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i2;
        int i12 = ~(i7 | i2);
        int i13 = i + i2 + i4 + (1577873432 * i3) + (977123338 * i6);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i) - 865599488) + ((-647756440) * i2) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i4) + ((-767557632) * i3) + (1290797056 * i6) + ((-539361280) * i14);
        int i16 = (i * (-1177406726)) + 1326046462 + (i2 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i4 * (-1177406223)) + (i3 * 1546282648) + (i6 * (-1884272278)) + (i14 * 70909952);
        switch (i15 + (i16 * i16 * 451280896)) {
            case 1:
                return ColorUtils(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessageCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, byte r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 3
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.$$a
            int r9 = r9 * 4
            int r9 = 97 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r9
            r4 = r2
            r9 = r7
            goto L2d
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r8) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2d:
            int r3 = r3 + r7
            int r7 = r3 + 7
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.a(int, byte, short, java.lang.Object[]):void");
    }

    @Inject
    public AnalyticsImpl(Context context, FirebaseAnalytics firebaseAnalytics, SelectedEnvironment selectedEnvironment, AnalyticsRemoteConfig analyticsRemoteConfig, LogAnalytics logAnalytics, CustomerCache customerCache, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(analyticsRemoteConfig, "");
        Intrinsics.checkNotNullParameter(logAnalytics, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessage = context;
        this.IsEnabledMessageCompanion = firebaseAnalytics;
        this.ColorUtils = selectedEnvironment;
        this.FlutterError = analyticsRemoteConfig;
        this.ColorUtilsCompanion = logAnalytics;
        this.WakelockPlusApiCompanion = customerCache;
        this.Messages_gKt = xpIncBrandsRepository;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/AnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final String IsEnabledMessage(String... p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtils = ColorUtils((String[]) Arrays.copyOf(p0, p0.length), Analytics.TagPattern.IsEnabledMessageCompanion);
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final String ColorUtils(String... p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strColorUtils = ColorUtils((String[]) Arrays.copyOf(p0, p0.length), Analytics.TagPattern.FlutterError);
        int i4 = ToggleMessage + 43;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private final String ColorUtils(String[] p0, Analytics.TagPattern p1) {
        String str;
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.Messages_gKt.ColorUtils());
        sb.append(p1.IsEnabledMessageCompanion());
        byte b = (byte) (-1);
        byte b2 = (byte) (b + 1);
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        boolean z = false;
        sb.append((String) objArr[0]);
        sb.append(p1.IsEnabledMessageCompanion());
        if (this.WakelockPlusApiCompanion.WakelockPlusApiCompanion()) {
            int i2 = ToggleMessage;
            int i3 = i2 + 53;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 57;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            str = "lg";
        } else {
            str = "nl";
        }
        sb.append(str);
        if (p0.length == 0) {
            int i7 = ToggleMessage + 21;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            z = true;
        }
        if (!z) {
            int i9 = WakelockPlusApi + 117;
            ToggleMessage = i9 % 128;
            String strJoinToString$default = i9 % 2 != 0 ? ArraysKt.joinToString$default(p0, p1.IsEnabledMessageCompanion(), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 70, (Object) null) : ArraysKt.joinToString$default(p0, p1.IsEnabledMessageCompanion(), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            sb.append(p1.IsEnabledMessageCompanion());
            sb.append(strJoinToString$default);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1<? super ScreenViewAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = new ScreenViewAnalyticsEventBuilder();
        p0.invoke(screenViewAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, screenViewAnalyticsEventBuilder);
        int i2 = ToggleMessage + 99;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = new SelectContentAnalyticsEventBuilder();
        function1.invoke(selectContentAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = analyticsImpl.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, selectContentAnalyticsEventBuilder);
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(zIsEnabledMessage);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ColorUtils(Function1<? super LoginAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        LoginAnalyticsEventBuilder loginAnalyticsEventBuilder = new LoginAnalyticsEventBuilder();
        p0.invoke(loginAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.LOGIN, loginAnalyticsEventBuilder);
        int i2 = ToggleMessage + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 46 / 0;
        }
        return zIsEnabledMessage;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder = new ErrorAnalyticsEventBuilder();
        function1.invoke(errorAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = analyticsImpl.IsEnabledMessage("erro", errorAnalyticsEventBuilder);
        int i2 = ToggleMessage + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(zIsEnabledMessage);
        }
        int i3 = 75 / 0;
        return Boolean.valueOf(zIsEnabledMessage);
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ItemAnalyticsEventBuilder itemAnalyticsEventBuilder = new ItemAnalyticsEventBuilder();
        p0.invoke(itemAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.VIEW_ITEM_LIST, itemAnalyticsEventBuilder);
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ToggleMessageCompanion(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ItemAnalyticsEventBuilder itemAnalyticsEventBuilder = new ItemAnalyticsEventBuilder();
        p0.invoke(itemAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.SELECT_ITEM, itemAnalyticsEventBuilder);
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ArtificialStackFrames(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ItemAnalyticsEventBuilder itemAnalyticsEventBuilder = new ItemAnalyticsEventBuilder();
        p0.invoke(itemAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.VIEW_ITEM, itemAnalyticsEventBuilder);
        int i2 = ToggleMessage + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean IsEnabledMessage(Function1<? super ProductCartAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder = new ProductCartAnalyticsEventBuilder();
        p0.invoke(productCartAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.ADD_TO_CART, productCartAnalyticsEventBuilder);
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean Messages_gKt(Function1<? super ProductCartAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder = new ProductCartAnalyticsEventBuilder();
        p0.invoke(productCartAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.REMOVE_FROM_CART, productCartAnalyticsEventBuilder);
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return zIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean FlutterError(Function1<? super BeginCheckoutAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder = new BeginCheckoutAnalyticsEventBuilder();
        p0.invoke(beginCheckoutAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.BEGIN_CHECKOUT, beginCheckoutAnalyticsEventBuilder);
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ColorUtilsCompanion(Function1<? super OperationPerformedAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder = new OperationPerformedAnalyticsEventBuilder();
        p0.invoke(operationPerformedAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage("purchase", operationPerformedAnalyticsEventBuilder);
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return zIsEnabledMessage;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        Function1 function1 = (Function1) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder = new OperationPerformedAnalyticsEventBuilder();
        function1.invoke(operationPerformedAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = analyticsImpl.IsEnabledMessage("refund", operationPerformedAnalyticsEventBuilder);
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return Boolean.valueOf(zIsEnabledMessage);
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean WakelockPlusApiCodec(Function1<? super PromotionAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder = new PromotionAnalyticsEventBuilder();
        p0.invoke(promotionAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.VIEW_PROMOTION, promotionAnalyticsEventBuilder);
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 44 / 0;
        }
        return zIsEnabledMessage;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean WakelockPlusApiCompanion(Function1<? super PromotionAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder = new PromotionAnalyticsEventBuilder();
        p0.invoke(promotionAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(FirebaseAnalytics.Event.SELECT_PROMOTION, promotionAnalyticsEventBuilder);
        int i2 = ToggleMessage + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return zIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean IsEnabledMessage(String p0, Function1<? super CustomAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = new CustomAnalyticsEventBuilder();
        p1.invoke(customAnalyticsEventBuilder);
        Unit unit = Unit.INSTANCE;
        boolean zIsEnabledMessage = IsEnabledMessage(p0, customAnalyticsEventBuilder);
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return zIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d A[PHI: r11
      0x003d: PHI (r11v8 br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel) = 
      (r11v7 br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel)
      (r11v15 br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel)
     binds: [B:12:0x003b, B:9:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(java.lang.String r11, java.lang.String r12, kotlin.Pair<java.lang.String, ? extends java.lang.Object>... r13) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            br.com.xpinc.mobile.commons.analytics.AnalyticsRemoteConfig r1 = r10.FlutterError
            br.com.xpinc.mobile.commons.analytics.AnalyticsDataModel r11 = r1.ColorUtilsCompanion(r11)
            r1 = 0
            if (r11 == 0) goto L8f
            java.util.Map r11 = r11.getItems()
            r2 = 0
            if (r11 == 0) goto L80
            int r3 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage
            int r3 = r3 + 57
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L35
            java.lang.Object r11 = r11.get(r12)
            br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel r11 = (br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel) r11
            r12 = 41
            int r12 = r12 / r1
            if (r11 == 0) goto L80
            goto L3d
        L35:
            java.lang.Object r11 = r11.get(r12)
            br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel r11 = (br.com.xpinc.mobile.commons.analytics.AnalyticsItemModel) r11
            if (r11 == 0) goto L80
        L3d:
            java.util.Map r12 = r11.getParameters()
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r6[r1] = r12
            r12 = 1
            r6[r12] = r13
            int r8 = kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1.ColorUtils()
            int r7 = kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1.ColorUtils()
            int r5 = kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1.ColorUtils()
            int r9 = kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1.ColorUtils()
            r3 = -1836790957(0xffffffff9284cb53, float:-8.380494E-28)
            r4 = 1836790957(0x6d7b34ad, float:4.8590262E27)
            java.lang.Object r12 = IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.util.Map r12 = (java.util.Map) r12
            if (r12 == 0) goto L80
            java.lang.String r11 = r11.getEventName()
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl$$ExternalSyntheticLambda3 r13 = new br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl$$ExternalSyntheticLambda3
            r13.<init>()
            boolean r11 = r10.IsEnabledMessage(r11, r13)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            int r11 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi
            int r11 = r11 + 109
            int r12 = r11 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage = r12
            int r11 = r11 % r0
        L80:
            if (r2 == 0) goto L8f
            int r11 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage
            int r11 = r11 + 101
            int r12 = r11 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi = r12
            int r11 = r11 % r0
            boolean r1 = r2.booleanValue()
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ColorUtilsCompanion(java.lang.String, java.lang.String, kotlin.Pair[]):boolean");
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Map map = (Map) objArr[0];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
            MapsKt.toMutableMap(map).get("tagging_version");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        Map<String, ? extends Object> mutableMap = MapsKt.toMutableMap(map);
        Object obj2 = mutableMap.get("tagging_version");
        if (obj2 != null) {
            if (obj2 instanceof String) {
                obj = obj2;
            } else {
                int i3 = WakelockPlusApi + 61;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            if (obj != null) {
                customAnalyticsEventBuilder.WakelockPlusApi((String) obj);
                mutableMap.remove("tagging_version");
                int i5 = WakelockPlusApi + 39;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        return customAnalyticsEventBuilder.ColorUtilsCompanion(mutableMap);
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean IsEnabledMessage(final Activity p0, String p1, final String p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.ColorUtilsCompanion(p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        final AnalyticsDataModel analyticsDataModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p1);
        if (analyticsDataModelColorUtilsCompanion == null) {
            return false;
        }
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl$$ExternalSyntheticLambda1
            private static int IsEnabledMessageCompanion = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = WakelockPlusApiCompanion + 1;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = AnalyticsImpl.IsEnabledMessageCompanion(this.ColorUtils, analyticsDataModelColorUtilsCompanion, p2, p0, (ScreenViewAnalyticsEventBuilder) obj2);
                int i6 = IsEnabledMessageCompanion + 83;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i3 = WakelockPlusApi + 65;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return zWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    private static final AnalyticsEventBuilder FlutterError(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Activity activity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsImpl, "");
        Intrinsics.checkNotNullParameter(analyticsDataModel, "");
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strIsEnabledMessage = IsEnabledMessage(analyticsDataModel.getScreenView(), str);
        Object obj = null;
        if (strIsEnabledMessage != null) {
            int i2 = ToggleMessage + 103;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                screenViewAnalyticsEventBuilder.IsEnabledMessage(strIsEnabledMessage);
                throw null;
            }
            screenViewAnalyticsEventBuilder.IsEnabledMessage(strIsEnabledMessage);
        }
        String taggingVersion = analyticsDataModel.getTaggingVersion();
        if (taggingVersion != null) {
            int i3 = ToggleMessage + 89;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                screenViewAnalyticsEventBuilder.WakelockPlusApi(taggingVersion);
                obj.hashCode();
                throw null;
            }
            screenViewAnalyticsEventBuilder.WakelockPlusApi(taggingVersion);
        }
        return screenViewAnalyticsEventBuilder.FlutterError(activity);
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ColorUtils(final Fragment p0, String p1, final String p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        final AnalyticsDataModel analyticsDataModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p1);
        if (analyticsDataModelColorUtilsCompanion == null) {
            return false;
        }
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 73;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = AnalyticsImpl.ColorUtils(this.IsEnabledMessageCompanion, analyticsDataModelColorUtilsCompanion, p2, p0, (ScreenViewAnalyticsEventBuilder) obj);
                int i7 = WakelockPlusApiCompanion + 43;
                FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    return analyticsEventBuilderColorUtils;
                }
                throw null;
            }
        });
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0058 A[PHI: r1
      0x0058: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v7 java.lang.String) binds: [B:8:0x0056, B:5:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl r1 = (br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl) r1
            r2 = 1
            r2 = r8[r2]
            br.com.xpinc.mobile.commons.analytics.AnalyticsDataModel r2 = (br.com.xpinc.mobile.commons.analytics.AnalyticsDataModel) r2
            r3 = 2
            r4 = r8[r3]
            java.lang.String r4 = (java.lang.String) r4
            r5 = 3
            r5 = r8[r5]
            androidx.fragment.app.Fragment r5 = (androidx.fragment.app.Fragment) r5
            r6 = 4
            r8 = r8[r6]
            br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder r8 = (br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder) r8
            int r6 = r3 % r3
            int r6 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage
            int r6 = r6 + 113
            int r7 = r6 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi = r7
            int r6 = r6 % r3
            java.lang.String r7 = ""
            if (r6 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.String r1 = r2.getScreenView()
            java.lang.String r1 = IsEnabledMessage(r1, r4)
            r4 = 74
            int r4 = r4 / r0
            if (r1 == 0) goto L64
            goto L58
        L42:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.String r0 = r2.getScreenView()
            java.lang.String r1 = IsEnabledMessage(r0, r4)
            if (r1 == 0) goto L64
        L58:
            r8.IsEnabledMessage(r1)
            int r0 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage
            int r0 = r0 + 49
            int r1 = r0 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi = r1
            int r0 = r0 % r3
        L64:
            java.lang.String r0 = r2.getTaggingVersion()
            if (r0 == 0) goto L6d
            r8.WakelockPlusApi(r0)
        L6d:
            br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder r8 = r8.FlutterError(r5)
            br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder r8 = (br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder) r8
            int r0 = br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.WakelockPlusApi
            int r0 = r0 + 123
            int r1 = r0 % 128
            br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.ToggleMessage = r1
            int r0 = r0 % r3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ColorUtils(final String p0, String p1, final String p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.FlutterError.ColorUtilsCompanion(p1);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        final AnalyticsDataModel analyticsDataModelColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p1);
        if (analyticsDataModelColorUtilsCompanion != null) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.AnalyticsImpl$$ExternalSyntheticLambda2
                private static int IsEnabledMessage = 0;
                private static int ToggleMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 1;
                    ToggleMessageCompanion = i4 % 128;
                    Object obj2 = null;
                    if (i4 % 2 == 0) {
                        AnalyticsImpl.IsEnabledMessageCompanion(this.FlutterError, analyticsDataModelColorUtilsCompanion, p2, p0, (ScreenViewAnalyticsEventBuilder) obj);
                        obj2.hashCode();
                        throw null;
                    }
                    AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = AnalyticsImpl.IsEnabledMessageCompanion(this.FlutterError, analyticsDataModelColorUtilsCompanion, p2, p0, (ScreenViewAnalyticsEventBuilder) obj);
                    int i5 = ToggleMessageCompanion + 13;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return analyticsEventBuilderIsEnabledMessageCompanion;
                    }
                    obj2.hashCode();
                    throw null;
                }
            });
        }
        int i3 = WakelockPlusApi + 107;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsImpl, "");
        Intrinsics.checkNotNullParameter(analyticsDataModel, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String strIsEnabledMessage = IsEnabledMessage(analyticsDataModel.getScreenView(), str);
        if (strIsEnabledMessage != null) {
            int i4 = WakelockPlusApi + 87;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                screenViewAnalyticsEventBuilder.IsEnabledMessage(strIsEnabledMessage);
                int i5 = 28 / 0;
            } else {
                screenViewAnalyticsEventBuilder.IsEnabledMessage(strIsEnabledMessage);
            }
        }
        String taggingVersion = analyticsDataModel.getTaggingVersion();
        if (taggingVersion != null) {
            int i6 = ToggleMessage + 39;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                screenViewAnalyticsEventBuilder.WakelockPlusApi(taggingVersion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            screenViewAnalyticsEventBuilder.WakelockPlusApi(taggingVersion);
        }
        return screenViewAnalyticsEventBuilder.FlutterError(str2);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Map.Entry entry;
        int length;
        int i;
        Pair pair;
        Map map = (Map) objArr[0];
        Pair[] pairArr = (Pair[]) objArr[1];
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 21;
        WakelockPlusApi = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (map == null || map.isEmpty()) {
            return null;
        }
        if (pairArr == null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            int i4 = ToggleMessage + 17;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                entry = (Map.Entry) it.next();
                length = pairArr.length;
                i = 1;
            } else {
                entry = (Map.Entry) it.next();
                length = pairArr.length;
                i = 0;
            }
            while (true) {
                if (i >= length) {
                    pair = null;
                    break;
                }
                int i5 = WakelockPlusApi + 19;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    Intrinsics.areEqual(pairArr[i].getFirst(), entry.getKey());
                    throw null;
                }
                pair = pairArr[i];
                if (Intrinsics.areEqual(pair.getFirst(), entry.getKey())) {
                    break;
                }
                i++;
            }
            if (pair != null) {
                int i6 = WakelockPlusApi + 15;
                ToggleMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    linkedHashMap.put(String.valueOf(entry.getValue()), pair.getSecond());
                    obj.hashCode();
                    throw null;
                }
                linkedHashMap.put(String.valueOf(entry.getValue()), pair.getSecond());
            } else {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    private static String IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String str = p1;
        if (str == null) {
            return p0;
        }
        Object obj = null;
        if (StringsKt.isBlank(str)) {
            int i4 = ToggleMessage + 105;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                return p0;
            }
            throw null;
        }
        if (p0 == null) {
            int i5 = ToggleMessage;
            int i6 = i5 + 47;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i7 = i5 + 31;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 2;
            }
            p0 = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append(" ");
        sb.append(p1);
        return sb.toString();
    }

    private final <Builder extends AnalyticsEventBuilder> boolean IsEnabledMessage(String p0, Builder p1) {
        boolean z;
        Set<String> setKeySet;
        int i = 2 % 2;
        Bundle bundleFlutterError = p1.FlutterError();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("Event: ");
        sb2.append(p0);
        sb.append(sb2.toString());
        Intrinsics.checkNotNullExpressionValue(sb, "");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "");
        if (bundleFlutterError != null && (setKeySet = bundleFlutterError.keySet()) != null) {
            int i2 = ToggleMessage + 29;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            if (!setKeySet.isEmpty()) {
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append("Params:");
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
            }
            for (String str : setKeySet) {
                Object obj = bundleFlutterError.get(str);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(": ");
                sb3.append(obj);
                sb.append(sb3.toString());
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = StringsKt.trim((CharSequence) string).toString();
        if (bundleFlutterError == null) {
            int i4 = WakelockPlusApi + 41;
            int i5 = i4 % 128;
            ToggleMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 1;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            z = false;
        } else {
            z = true;
        }
        Pair pair = new Pair(string2, Boolean.valueOf(z));
        String str2 = (String) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        IsEnabledMessageCompanion(751054353, -751054352, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, str2, Boolean.valueOf(!zBooleanValue)}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
        if (zBooleanValue) {
            IsEnabledMessageCompanion(p0, bundleFlutterError);
            int i9 = WakelockPlusApi + 65;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return zBooleanValue;
    }

    private final void IsEnabledMessageCompanion(String p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.logEvent(p0, p1);
        int i4 = ToggleMessage + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        LogAnalytics logAnalytics = analyticsImpl.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\nisError: ");
        sb.append(zBooleanValue);
        logAnalytics.IsEnabledMessage("*** Analytics v4 ***", sb.toString());
        analyticsImpl.ColorUtils.IsEnabledMessageCompanion().WakelockPlusApiCompanion();
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static Map<String, Object> ColorUtils(Map<String, ? extends Object> p0, Pair<String, ? extends Object>[] p1) {
        return (Map) IsEnabledMessageCompanion(-1836790957, 1836790957, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{p0, p1}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean ToggleMessage(Function1<? super SelectContentAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        return ((Boolean) IsEnabledMessageCompanion(170811946, -170811944, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean WakelockPlusApi(Function1<? super OperationPerformedAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        return ((Boolean) IsEnabledMessageCompanion(-1144454614, 1144454619, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.mobile.commons.analytics.v4.Analytics
    public final boolean IsEnabledMessageCompanion(Function1<? super ErrorAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0) {
        return ((Boolean) IsEnabledMessageCompanion(-2028883822, 2028883825, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Fragment fragment, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(-1390996140, 1390996144, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{analyticsImpl, analyticsDataModel, str, fragment, screenViewAnalyticsEventBuilder}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(Map map, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(1781311294, -1781311288, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{map, customAnalyticsEventBuilder}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    private final void ColorUtils(String p0, boolean p1) {
        IsEnabledMessageCompanion(751054353, -751054352, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{this, p0, Boolean.valueOf(p1)}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    static {
        WakelockPlusApiCompanion = 0;
        int i = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Fragment fragment, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) IsEnabledMessageCompanion(-1390996140, 1390996144, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{analyticsImpl, analyticsDataModel, str, fragment, screenViewAnalyticsEventBuilder}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
        int i4 = WakelockPlusApi + 25;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, Activity activity, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(analyticsImpl, analyticsDataModel, str, activity, screenViewAnalyticsEventBuilder);
        int i4 = WakelockPlusApi + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(Map map, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) IsEnabledMessageCompanion(1781311294, -1781311288, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), new Object[]{map, customAnalyticsEventBuilder}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
        int i3 = ToggleMessage + 49;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(AnalyticsImpl analyticsImpl, AnalyticsDataModel analyticsDataModel, String str, String str2, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(analyticsImpl, analyticsDataModel, str, str2, screenViewAnalyticsEventBuilder);
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(analyticsImpl, analyticsDataModel, str, str2, screenViewAnalyticsEventBuilder);
        int i3 = WakelockPlusApi + 41;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }
}
