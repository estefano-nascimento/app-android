package br.com.xpinc.brands.repository;

import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010"}, d2 = {"Lbr/com/xpinc/brands/repository/XpIncBrandsRepositoryImpl;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "", "ColorUtils", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "()Z", "IsEnabledMessage", "ColorUtilsCompanion", "Messages_gKt", "FlutterError", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpIncBrandsRepositoryImpl implements XpIncBrandsRepository {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    @Inject
    public XpIncBrandsRepositoryImpl(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
    }

    @Override // br.com.xpinc.brands.repository.XpIncBrandsRepository
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String string = this.IsEnabledMessageCompanion.getString("app_name");
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.brands.repository.XpIncBrandsRepository
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zEquals = StringsKt.equals(ColorUtils(), "rico", true);
        int i4 = IsEnabledMessage + 35;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zEquals;
    }

    @Override // br.com.xpinc.brands.repository.XpIncBrandsRepository
    public final boolean IsEnabledMessage() {
        String strColorUtils;
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            strColorUtils = ColorUtils();
            z = false;
        } else {
            strColorUtils = ColorUtils();
            z = true;
        }
        return StringsKt.equals(strColorUtils, "xp", z);
    }

    @Override // br.com.xpinc.brands.repository.XpIncBrandsRepository
    public final boolean ColorUtilsCompanion() {
        String strColorUtils;
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            strColorUtils = ColorUtils();
            z = false;
        } else {
            strColorUtils = ColorUtils();
            z = true;
        }
        boolean zEquals = StringsKt.equals(strColorUtils, "clear", z);
        int i3 = IsEnabledMessage + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return zEquals;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private boolean Messages_gKt() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        boolean zEquals = i2 % 2 == 0 ? StringsKt.equals(ColorUtils(), "whg", false) : StringsKt.equals(ColorUtils(), "whg", true);
        int i3 = FlutterError + 35;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
        return zEquals;
    }

    @Override // br.com.xpinc.brands.repository.XpIncBrandsRepository
    public final String FlutterError() {
        String upperCase;
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (IsEnabledMessage() || !(!Messages_gKt())) {
            upperCase = ColorUtils().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            i = IsEnabledMessage + 89;
            FlutterError = i % 128;
        } else {
            int i5 = FlutterError + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            upperCase = StringExtKt.FlutterError(ColorUtils());
            i = FlutterError + 101;
            IsEnabledMessage = i % 128;
        }
        int i7 = i % 2;
        return upperCase;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/brands/repository/XpIncBrandsRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 89;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
