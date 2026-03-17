package br.com.xp.shared.repositories.auth.data.source;

import android.content.SharedPreferences;
import br.com.xp.shared.repositories.auth.model.SharedCustomer;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR3\u0010\u0013\u001a\u001a\u0012\b\u0012\u0006*\u00020\b0\b*\f\u0012\b\u0012\u0006*\u00020\b0\b0\u000f0\u000f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSourceImpl;", "Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSource;", "Landroid/content/SharedPreferences;", "p0", "Lcom/squareup/moshi/Moshi;", "p1", "<init>", "(Landroid/content/SharedPreferences;Lcom/squareup/moshi/Moshi;)V", "Lbr/com/xp/shared/repositories/auth/model/SharedCustomer;", "IsEnabledMessage", "()Lbr/com/xp/shared/repositories/auth/model/SharedCustomer;", "IsEnabledMessageCompanion", "Landroid/content/SharedPreferences;", "ColorUtilsCompanion", "Lcom/squareup/moshi/Moshi;", "Lcom/squareup/moshi/JsonAdapter;", "FlutterError", "Lkotlin/Lazy;", "()Lcom/squareup/moshi/JsonAdapter;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpAccountDataSourceImpl implements XpAccountDataSource {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private final Moshi IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SharedPreferences ColorUtilsCompanion;

    @Inject
    public XpAccountDataSourceImpl(SharedPreferences sharedPreferences, Moshi moshi) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.ColorUtilsCompanion = sharedPreferences;
        this.IsEnabledMessage = moshi;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 83;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    XpAccountDataSourceImpl.m424$r8$lambda$KZzgXjQNSxhyERJTcmC1lKT7Us(this.ColorUtilsCompanion);
                    throw null;
                }
                JsonAdapter jsonAdapterM424$r8$lambda$KZzgXjQNSxhyERJTcmC1lKT7Us = XpAccountDataSourceImpl.m424$r8$lambda$KZzgXjQNSxhyERJTcmC1lKT7Us(this.ColorUtilsCompanion);
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return jsonAdapterM424$r8$lambda$KZzgXjQNSxhyERJTcmC1lKT7Us;
                }
                obj.hashCode();
                throw null;
            }
        });
    }

    private final JsonAdapter<SharedCustomer> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        JsonAdapter<SharedCustomer> jsonAdapter = (JsonAdapter) this.ColorUtils.getValue();
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapter;
    }

    private static final JsonAdapter ColorUtilsCompanion(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
        JsonAdapter jsonAdapterAdapter = xpAccountDataSourceImpl.IsEnabledMessage.adapter(SharedCustomer.class);
        int i4 = ColorUtils + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return jsonAdapterAdapter;
    }

    private static final void IsEnabledMessageCompanion(Customer customer, String str, String str2, XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str3 = "";
        Intrinsics.checkNotNullParameter(customer, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
        String cpf = customer.getCpf();
        if (cpf == null) {
            int i4 = ColorUtilsCompanion + 91;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } else {
            str3 = cpf;
        }
        SharedCustomer sharedCustomer = new SharedCustomer(str3, customer.getAccount(), str, str2, "", customer.getName(), 0);
        xpAccountDataSourceImpl.ColorUtilsCompanion.edit().remove("LoginCustomer").apply();
        xpAccountDataSourceImpl.ColorUtilsCompanion.edit().putString("LoginCustomer", xpAccountDataSourceImpl.FlutterError().toJson(sharedCustomer)).apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r3
      0x0026: PHI (r3v2 br.com.xp.shared.repositories.auth.model.SharedCustomer) = 
      (r3v1 br.com.xp.shared.repositories.auth.model.SharedCustomer)
      (r3v6 br.com.xp.shared.repositories.auth.model.SharedCustomer)
     binds: [B:8:0x0024, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List ColorUtils(br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl.ColorUtilsCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xp.shared.repositories.auth.model.SharedCustomer r3 = r3.IsEnabledMessage()
            r1 = 4
            int r1 = r1 / 0
            if (r3 == 0) goto L2c
            goto L26
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xp.shared.repositories.auth.model.SharedCustomer r3 = r3.IsEnabledMessage()
            if (r3 == 0) goto L2c
        L26:
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
            if (r3 != 0) goto L30
        L2c:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L30:
            int r1 = br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl.ColorUtils
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl.ColorUtils(br.com.xp.shared.repositories.auth.data.source.XpAccountDataSourceImpl):java.util.List");
    }

    private static final SharedCustomer FlutterError(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
            return xpAccountDataSourceImpl.IsEnabledMessage();
        }
        Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
        xpAccountDataSourceImpl.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
            xpAccountDataSourceImpl.ColorUtilsCompanion.edit().remove("LoginCustomer").apply();
        } else {
            Intrinsics.checkNotNullParameter(xpAccountDataSourceImpl, "");
            xpAccountDataSourceImpl.ColorUtilsCompanion.edit().remove("LoginCustomer").apply();
            int i3 = 27 / 0;
        }
    }

    private final SharedCustomer IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.getString("LoginCustomer", null);
            throw null;
        }
        String string = this.ColorUtilsCompanion.getString("LoginCustomer", null);
        SharedCustomer sharedCustomerFromJson = string != null ? FlutterError().fromJson(string) : null;
        int i3 = ColorUtilsCompanion + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 71 / 0;
        }
        return sharedCustomerFromJson;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/repositories/auth/data/source/XpAccountDataSourceImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 85;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$dSNUROweNH2P-0t0Q7nKQxey0c8, reason: not valid java name */
    public static /* synthetic */ List m426$r8$lambda$dSNUROweNH2P0t0Q7nKQxey0c8(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(xpAccountDataSourceImpl);
            throw null;
        }
        List listColorUtils = ColorUtils(xpAccountDataSourceImpl);
        int i3 = ColorUtilsCompanion + 67;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 26 / 0;
        }
        return listColorUtils;
    }

    public static /* synthetic */ SharedCustomer $r8$lambda$_y6TYmt8OuabLck28QNgPPoTVSM(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SharedCustomer sharedCustomerFlutterError = FlutterError(xpAccountDataSourceImpl);
        int i4 = ColorUtils + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return sharedCustomerFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Wtotcmzi8yG2UIkimjZEZqI-vgM, reason: not valid java name */
    public static /* synthetic */ void m425$r8$lambda$Wtotcmzi8yG2UIkimjZEZqIvgM(Customer customer, String str, String str2, XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(customer, str, str2, xpAccountDataSourceImpl);
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$KZzgXjQNSxhyERJTc-mC1lKT7Us, reason: not valid java name */
    public static /* synthetic */ JsonAdapter m424$r8$lambda$KZzgXjQNSxhyERJTcmC1lKT7Us(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(xpAccountDataSourceImpl);
            throw null;
        }
        JsonAdapter jsonAdapterColorUtilsCompanion = ColorUtilsCompanion(xpAccountDataSourceImpl);
        int i3 = ColorUtilsCompanion + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return jsonAdapterColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$B6bLtIHVzBEihfJm6qci-GLvyX8, reason: not valid java name */
    public static /* synthetic */ void m423$r8$lambda$B6bLtIHVzBEihfJm6qciGLvyX8(XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xpAccountDataSourceImpl);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
