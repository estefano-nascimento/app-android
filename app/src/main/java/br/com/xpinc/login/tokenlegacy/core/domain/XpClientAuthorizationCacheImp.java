package br.com.xpinc.login.tokenlegacy.core.domain;

import android.content.SharedPreferences;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCacheImp;", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpClientAuthorizationCache;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpClientAuthorizationCacheImp implements XpClientAuthorizationCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SharedPreferences IsEnabledMessageCompanion;

    @Inject
    public XpClientAuthorizationCacheImp(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessageCompanion = sharedPreferences;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = this.IsEnabledMessageCompanion.getString("xp_client_authorization", "");
        if (string == null) {
            return "";
        }
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 83;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return string;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache
    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        SharedPreferences.Editor editorEdit = this.IsEnabledMessageCompanion.edit();
        editorEdit.putString("xp_client_authorization", str);
        editorEdit.apply();
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.domain.XpClientAuthorizationCache
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedPreferences.Editor editorEdit = this.IsEnabledMessageCompanion.edit();
        editorEdit.remove("xp_client_authorization");
        editorEdit.apply();
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
    }
}
