package br.com.xpinc.mobile.commons.session.auth.data;

import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.session.auth.data.model.AccessToken;
import com.google.gson.Gson;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001e\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\u00060\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSessionImpl;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/preference/SecureStorage;)V", "", "FlutterError", "()Ljava/lang/String;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "ColorUtils", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/subjects/BehaviorSubject;", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BearerProviderSessionImpl implements BearerProviderSession {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SecureStorage FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final BehaviorSubject<String> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Gson IsEnabledMessage;

    @Inject
    public BearerProviderSessionImpl(SecureStorage secureStorage) {
        Intrinsics.checkNotNullParameter(secureStorage, "");
        this.FlutterError = secureStorage;
        BehaviorSubject<String> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.ColorUtils = behaviorSubjectFlutterError;
        this.IsEnabledMessage = new Gson();
    }

    @Override // br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion != null) {
            return strIsEnabledMessageCompanion;
        }
        int i4 = ToggleMessage + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return "";
    }

    @Override // br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession
    public final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Intrinsics.areEqual(p0, FlutterError())) {
            int i2 = WakelockPlusApi + 9;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(p0);
                int i3 = 4 / 0;
            } else {
                IsEnabledMessage(p0);
            }
        }
        this.FlutterError.FlutterError("AUTH_BEARER", p0);
        int i4 = WakelockPlusApi + 65;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.onNext(p0);
        int i4 = WakelockPlusApi + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessage("AUTH_BEARER");
            throw null;
        }
        this.FlutterError.IsEnabledMessage("AUTH_BEARER");
        int i3 = WakelockPlusApi + 17;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private String IsEnabledMessageCompanion() {
        String accessToken;
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        try {
            AccessToken accessToken2 = (AccessToken) this.IsEnabledMessage.fromJson(this.FlutterError.IsEnabledMessageCompanion("last_credentials"), AccessToken.class);
            if (accessToken2 != null && (accessToken = accessToken2.getAccessToken()) != null) {
                return accessToken;
            }
            String strIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion("AUTH_BEARER");
            int i4 = WakelockPlusApi + 97;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return strIsEnabledMessageCompanion;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError.IsEnabledMessageCompanion("user_code");
        }
        int i3 = 59 / 0;
        return this.FlutterError.IsEnabledMessageCompanion("user_code");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSessionImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 51;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
