package br.com.xpinc.mobile.commons.session.id.data.repository.model;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.extensions.CriptExtensionsKt;
import com.dynatrace.android.agent.Global;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilderImpl;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "Landroid/content/SharedPreferences;", "preferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "id", "encode", "(Ljava/lang/String;)Ljava/lang/String;", "buildSessionId", "", "isSessionIdValid", "(Ljava/lang/String;)Z", "buildInstallationId", "", "throwable", "(Ljava/lang/Throwable;)Ljava/lang/String;", "isInstallationIdValid", "Landroid/content/SharedPreferences;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppSessionIdBuilderImpl implements AppSessionIdBuilder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static final String SESSION_ID_KEY = "session_id_key";
    private final SharedPreferences preferences;

    @Inject
    public AppSessionIdBuilderImpl(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.preferences = sharedPreferences;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilderImpl$Companion;", "", "<init>", "()V", "", "SESSION_ID_KEY", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    public final String encode(String id) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(id, "");
            return CriptExtensionsKt.IsEnabledMessage(id);
        }
        Intrinsics.checkNotNullParameter(id, "");
        CriptExtensionsKt.IsEnabledMessage(id);
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    public final boolean isSessionIdValid(String id) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        if (id.length() > 0) {
            return true;
        }
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    public final String buildInstallationId(String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        StringBuilder sb = new StringBuilder("InstallationId:");
        sb.append(id);
        String string = sb.toString();
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    public final String buildInstallationId(Throwable throwable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(throwable, "");
        String simpleName = Reflection.getOrCreateKotlinClass(throwable.getClass()).getSimpleName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("InstallationIdUnknown:");
        sb.append(simpleName);
        sb.append(Global.COLON);
        sb.append(jCurrentTimeMillis);
        String string = sb.toString();
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    public final boolean isInstallationIdValid(String id) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        if (id.length() <= 0 || (!StringsKt.startsWith$default(id, "InstallationId:", false, 2, (Object) null))) {
            return false;
        }
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        r1 = java.lang.System.currentTimeMillis();
        r5 = new java.lang.StringBuilder();
        r5.append(r7);
        r5.append(".");
        r5.append(r1);
        r7 = encode(r5.toString());
        r1 = r6.preferences.edit();
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, "");
        r1.putString(br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.SESSION_ID_KEY, r7);
        r1.apply();
        r1 = br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.IsEnabledMessage + 99;
        br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0063, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0020, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002e, code lost:
    
        return r1;
     */
    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String buildSessionId(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.IsEnabledMessage
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = "session_id_key"
            java.lang.String r4 = ""
            if (r1 != 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            android.content.SharedPreferences r1 = r6.preferences
            java.lang.String r1 = r1.getString(r3, r2)
            r2 = 64
            int r2 = r2 / 0
            if (r1 == 0) goto L2f
            goto L2e
        L23:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r4)
            android.content.SharedPreferences r1 = r6.preferences
            java.lang.String r1 = r1.getString(r3, r2)
            if (r1 == 0) goto L2f
        L2e:
            return r1
        L2f:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            java.lang.String r7 = "."
            r5.append(r7)
            r5.append(r1)
            java.lang.String r7 = r5.toString()
            java.lang.String r7 = r6.encode(r7)
            android.content.SharedPreferences r1 = r6.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r4)
            r1.putString(r3, r7)
            r1.apply()
            int r1 = br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.ColorUtils = r2
            int r1 = r1 % r0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilderImpl.buildSessionId(java.lang.String):java.lang.String");
    }

    static {
        int i = ColorUtilsCompanion + 101;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 47 / 0;
        }
    }
}
