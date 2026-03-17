package br.com.xpinc.stock.commons.remoteConfig;

import br.com.xpinc.stock.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010 \u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\nJ\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\nJ\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\nJ\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010\u000eJ\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010/J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u00100R\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00101R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00102"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepositoryImpl;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/squareup/moshi/Moshi;)V", "", "ICustomTabsServiceStubProxy", "()Z", "_BOUNDARY", "", "WakelockPlusApiCodec", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType;", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "Messages_gKt", "_CREATION", "ICustomTabsCallback", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()I", "WakelockPlusApiCompanioncodec2", "ICustomTabsServiceDefault", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "IEngagementSignalsCallbackDefault", "ICustomTabsCallbackStub", "IsEnabledMessage", "ICustomTabsCallbackStubProxy", "ColorUtils", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "FlutterError", "ICustomTabsCallback_Parcel", "ICustomTabsService", "WakelockPlusApiCompanion", "", "IsEnabledMessageCompanion", "()Ljava/util/List;", "(Ljava/lang/String;)Z", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lcom/squareup/moshi/Moshi;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigRepositoryImpl implements RemoteConfigRepository {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Moshi ColorUtilsCompanion;
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i2);
        int i11 = (~i2) | i7;
        int i12 = i10 | (~(i11 | i));
        int i13 = (~(i2 | i7)) | (~i9);
        int i14 = (~i11) | (~(i8 | i3));
        int i15 = i3 + i + i6 + (783392123 * i4) + ((-786872706) * i5);
        int i16 = i15 * i15;
        int i17 = ((-1525980173) * i3) + 1729888256 + (218870266 * i) + (i12 * 1744850439) + ((-805266418) * i13) + (1744850439 * i14) + (1963720704 * i6) + ((-1731985408) * i4) + ((-471334912) * i5) + ((-600899584) * i16);
        int i18 = (i3 * 375823119) + 1642083618 + (i * 375823682) + (i12 * 563) + (i13 * 1126) + (i14 * 563) + (i6 * 375824245) + (i4 * (-117547465)) + (i5 * 763984278) + (i16 * (-763691008));
        int i19 = i17 + (i18 * i18 * 1830354944);
        if (i19 != 1) {
            return i19 != 2 ? i19 != 3 ? i19 != 4 ? i19 != 5 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        String str = (String) objArr[1];
        int i20 = 2 % 2;
        int i21 = IsEnabledMessage + 87;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        boolean z = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean(str);
        int i23 = IsEnabledMessage + 51;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return Boolean.valueOf(z);
    }

    @Inject
    public RemoteConfigRepositoryImpl(FirebaseRemoteConfig firebaseRemoteConfig, Moshi moshi) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
        this.ColorUtilsCompanion = moshi;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion.getBoolean("show_add_stock_button_on_list");
        }
        this.IsEnabledMessageCompanion.getBoolean("show_add_stock_button_on_list");
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean _BOUNDARY() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion.getBoolean("show_bdr_news");
        }
        this.IsEnabledMessageCompanion.getBoolean("show_bdr_news");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            String string = this.IsEnabledMessageCompanion.getString("stock_suitability_term");
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString("stock_suitability_term"), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final RemoteConfigEnvironmentType ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfigEnvironmentType remoteConfigEnvironmentType = RemoteConfigEnvironmentType.FlutterError;
        int i4 = ToggleMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return remoteConfigEnvironmentType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String string = this.IsEnabledMessageCompanion.getString("stock_ws_quote_url");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = ToggleMessageCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            String string = this.IsEnabledMessageCompanion.getString("stock_ws_trade_url");
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString("stock_ws_trade_url"), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strCoroutineDebuggingKt = remoteConfigRepositoryImpl.CoroutineDebuggingKt();
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        int i5 = ToggleMessageCompanion + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return strCoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean _CREATION() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_debug_mode");
        int i4 = ToggleMessageCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.getBoolean("stock_watchlist_reorder_enabled");
            obj.hashCode();
            throw null;
        }
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_watchlist_reorder_enabled");
        int i3 = ToggleMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (int) this.IsEnabledMessageCompanion.getLong("stock_watchlist_itens_limit_quantity");
        }
        this.IsEnabledMessageCompanion.getLong("stock_watchlist_itens_limit_quantity");
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            String string = this.IsEnabledMessageCompanion.getString("stock_watchlist_itens_limit_message");
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        String string2 = this.IsEnabledMessageCompanion.getString("stock_watchlist_itens_limit_message");
        Intrinsics.checkNotNullExpressionValue(string2, "");
        int i3 = 74 / 0;
        return string2;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_show_switch_watchlist");
        int i4 = IsEnabledMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final int ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = (int) this.IsEnabledMessageCompanion.getLong("stock_home_error_retry_limit");
        int i5 = ToggleMessageCompanion + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String string;
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            string = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getString("stock_connection_error_screen_title");
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i3 = 70 / 0;
        } else {
            string = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getString("stock_connection_error_screen_title");
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        int i4 = IsEnabledMessage + 87;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString("stock_connection_error_screen_subtitle"), "");
            throw null;
        }
        String string = this.IsEnabledMessageCompanion.getString("stock_connection_error_screen_subtitle");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = ToggleMessageCompanion + 21;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
        return string;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            string = this.IsEnabledMessageCompanion.getString("stock_unavailable_service_error_screen_title");
            Intrinsics.checkNotNullExpressionValue(string, "");
            int i3 = 37 / 0;
        } else {
            string = this.IsEnabledMessageCompanion.getString("stock_unavailable_service_error_screen_title");
            Intrinsics.checkNotNullExpressionValue(string, "");
        }
        int i4 = IsEnabledMessage + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString("stock_unavailable_service_error_screen_subtitle"), "");
            throw null;
        }
        String string = this.IsEnabledMessageCompanion.getString("stock_unavailable_service_error_screen_subtitle");
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean IEngagementSignalsCallbackDefault() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_profit_loss_calculation_v2");
        int i4 = IsEnabledMessage + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("show_confirmation_stock_orders"));
        }
        remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("show_confirmation_stock_orders");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("can_approve_non_regular_orders");
        int i4 = ToggleMessageCompanion + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean z;
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            z = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("stock_position_yield_bff");
            int i3 = 89 / 0;
        } else {
            z = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("stock_position_yield_bff");
        }
        return Boolean.valueOf(z);
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_position_list_all_views");
        int i4 = ToggleMessageCompanion + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.getBoolean("stock_watchlist_show_reports_news");
        }
        this.IsEnabledMessageCompanion.getBoolean("stock_watchlist_show_reports_news");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessageCompanion.getBoolean("stock_profit_loss_calculation_v2_boleta");
        int i4 = IsEnabledMessage + 3;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean FlutterError() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            z = this.IsEnabledMessageCompanion.getBoolean("stock_show_external_orders");
            int i3 = 64 / 0;
        } else {
            z = this.IsEnabledMessageCompanion.getBoolean("stock_show_external_orders");
        }
        int i4 = ToggleMessageCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.getBoolean("stock_quotes_snapshot");
        }
        this.IsEnabledMessageCompanion.getBoolean("stock_quotes_snapshot");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RemoteConfigRepositoryImpl remoteConfigRepositoryImpl = (RemoteConfigRepositoryImpl) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("stocks_show_services_banner");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = remoteConfigRepositoryImpl.IsEnabledMessageCompanion.getBoolean("stocks_show_services_banner");
        int i3 = IsEnabledMessage + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        int i4 = 86 / 0;
        return Boolean.valueOf(z);
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString("stock_feedback_error_screen_message"), "");
            obj.hashCode();
            throw null;
        }
        String string = this.IsEnabledMessageCompanion.getString("stock_feedback_error_screen_message");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i3 = IsEnabledMessage + 103;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final List<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter jsonAdapterAdapter = this.ColorUtilsCompanion.adapter(Types.newParameterizedType(List.class, Integer.class));
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "");
        List<Integer> list = (List) jsonAdapterAdapter.fromJson(this.IsEnabledMessageCompanion.getString("stocks_orders_status_hidden"));
        if (list != null) {
            return list;
        }
        int i4 = IsEnabledMessage + 79;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return CollectionsKt.emptyList();
        }
        int i5 = 46 / 0;
        return CollectionsKt.emptyList();
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String string = this.IsEnabledMessageCompanion.getString(p0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = ToggleMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsCallbackStubProxy() {
        return ((Boolean) IsEnabledMessage(new Object[]{this}, -1228293704, R.drawable.ColorUtils(), 1228293708, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsService() {
        return ((Boolean) IsEnabledMessage(new Object[]{this}, -2062766772, R.drawable.ColorUtils(), 2062766775, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean ICustomTabsCallbackStub() {
        return ((Boolean) IsEnabledMessage(new Object[]{this}, -217780243, R.drawable.ColorUtils(), 217780243, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String ToggleMessageCompanion() {
        return (String) IsEnabledMessage(new Object[]{this}, -633665207, R.drawable.ColorUtils(), 633665212, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final String Messages_gKt() {
        return (String) IsEnabledMessage(new Object[]{this}, -2019443139, R.drawable.ColorUtils(), 2019443141, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils());
    }

    @Override // br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository
    public final boolean IsEnabledMessage(String p0) {
        return ((Boolean) IsEnabledMessage(new Object[]{this, p0}, 1501720481, R.drawable.ColorUtils(), -1501720480, R.drawable.ColorUtils(), R.drawable.ColorUtils(), R.drawable.ColorUtils())).booleanValue();
    }

    static {
        int i = ColorUtilsCompanion + 9;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
