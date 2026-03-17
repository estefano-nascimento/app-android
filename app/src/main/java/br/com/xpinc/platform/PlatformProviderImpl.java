package br.com.xpinc.platform;

import android.content.Context;
import android.os.Build;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.platform.data.PlatformProviderCache;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0001(BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0012J!\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010'"}, d2 = {"Lbr/com/xpinc/platform/PlatformProviderImpl;", "Lbr/com/xpinc/platform/PlatformProvider;", "", "versionName", "userAgent", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "userSessionManager", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "selectedFlavor", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "brandsRepository", "Landroid/content/Context;", "context", "Lbr/com/xpinc/platform/data/PlatformProviderCache;", "cache", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Landroid/content/Context;Lbr/com/xpinc/platform/data/PlatformProviderCache;)V", "getAppVersion", "()Ljava/lang/String;", "getBranch", "getBrand", "getDeviceName", "getOSVersion", "getPlatform", "getSessionId", "getUserAgent", "getScheme", "getPartner", "name", "", "sender", "", "notify", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Landroid/content/Context;", "Lbr/com/xpinc/platform/data/PlatformProviderCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformProviderImpl implements PlatformProvider {
    private static final String BRANCH_RICO = "Rico";
    private static final String BRAND_CLEAR = "clear";
    private static final String BRAND_RICO = "rico";
    private static final String BRAND_XP = "xp";
    private static final String BRAND_XP_EMPRESAS = "xpempresas";
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final String META_DATA_SCHEME_APP = "scheme_app";
    private static final String PLATFORM = "Android";
    private final XpIncBrandsRepository brandsRepository;
    private final PlatformProviderCache cache;
    private final Context context;
    private final SelectedFlavor selectedFlavor;
    private final String userAgent;
    private final UserSessionManager userSessionManager;
    private final String versionName;

    @Inject
    public PlatformProviderImpl(String str, String str2, UserSessionManager userSessionManager, SelectedFlavor selectedFlavor, XpIncBrandsRepository xpIncBrandsRepository, Context context, PlatformProviderCache platformProviderCache) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(platformProviderCache, "");
        this.versionName = str;
        this.userAgent = str2;
        this.userSessionManager = userSessionManager;
        this.selectedFlavor = selectedFlavor;
        this.brandsRepository = xpIncBrandsRepository;
        this.context = context;
        this.cache = platformProviderCache;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getBranch() {
        int i = 2 % 2;
        if (!(!this.brandsRepository.IsEnabledMessageCompanion())) {
            int i2 = IsEnabledMessage + 115;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return BRANCH_RICO;
            }
            int i3 = 97 / 0;
            return BRANCH_RICO;
        }
        if (!(!this.brandsRepository.ColorUtilsCompanion())) {
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return "CLEAR";
        }
        if (this.selectedFlavor.IsEnabledMessage() != Flavor.FlutterError) {
            return "XP";
        }
        int i6 = IsEnabledMessage + 19;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return "HUB";
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getBrand() {
        int i = 2 % 2;
        if (this.selectedFlavor.IsEnabledMessage() == Flavor.WakelockPlusApi) {
            return BRAND_XP_EMPRESAS;
        }
        if (this.brandsRepository.IsEnabledMessage()) {
            return BRAND_XP;
        }
        if (this.brandsRepository.IsEnabledMessageCompanion()) {
            int i2 = FlutterError + 85;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return BRAND_RICO;
        }
        if (!this.brandsRepository.ColorUtilsCompanion()) {
            String lowerCase = this.selectedFlavor.IsEnabledMessage().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            return lowerCase;
        }
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return BRAND_CLEAR;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getDeviceName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Build.MODEL, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i3 = FlutterError + 49;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 71 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getOSVersion() {
        int i = 2 % 2;
        String str = Build.VERSION.RELEASE;
        int i2 = Build.VERSION.SDK_INT;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" (");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 28 / 0;
        }
        return string;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getSessionId() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userSessionManager.ColorUtilsCompanion();
        }
        int i3 = 23 / 0;
        return this.userSessionManager.ColorUtilsCompanion();
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getScheme() {
        int i = 2 % 2;
        String strIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(this.context, META_DATA_SCHEME_APP);
        StringBuilder sb = new StringBuilder();
        sb.append(strIsEnabledMessageCompanion);
        sb.append("://");
        String string = sb.toString();
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getPartner() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.selectedFlavor.IsEnabledMessage().name();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strName = this.selectedFlavor.IsEnabledMessage().name();
        int i3 = IsEnabledMessage + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strName;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final void notify(String name, Object sender) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        this.cache.setNotifyValue(TuplesKt.to(name, sender));
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006"}, d2 = {"Lbr/com/xpinc/platform/PlatformProviderImpl$Companion;", "", "<init>", "()V", "", "PLATFORM", "Ljava/lang/String;", "BRANCH_RICO", "BRAND_RICO", "BRAND_CLEAR", "BRAND_XP", "BRAND_XP_EMPRESAS", "META_DATA_SCHEME_APP"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getUserAgent() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userAgent;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getPlatform() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return "Android";
    }

    @Override // br.com.xpinc.platform.PlatformProvider
    public final String getAppVersion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.versionName;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 1;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
