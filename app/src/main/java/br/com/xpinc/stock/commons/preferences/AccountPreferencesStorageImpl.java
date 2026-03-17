package br.com.xpinc.stock.commons.preferences;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.squareup.moshi.Moshi;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0003\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00018\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorageImpl;", "Lbr/com/xpinc/stock/commons/preferences/AccountPreferencesStorage;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Landroid/content/SharedPreferences;", "p1", "", "p2", "Lcom/squareup/moshi/Moshi;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Landroid/content/SharedPreferences;ZLcom/squareup/moshi/Moshi;)V", "T", "Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;", "Ljava/lang/Class;", "FlutterError", "(Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;Ljava/lang/Object;Ljava/lang/Class;)V", "", "(Lbr/com/xpinc/stock/commons/preferences/StocksPreferencesKeys;)Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage", "Landroid/content/SharedPreferences;", "IsEnabledMessageCompanion", "Z", "Lcom/squareup/moshi/Moshi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AccountPreferencesStorageImpl implements AccountPreferencesStorage {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Moshi ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    public AccountPreferencesStorageImpl(CustomerCache customerCache, SharedPreferences sharedPreferences, boolean z, Moshi moshi) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.IsEnabledMessage = customerCache;
        this.IsEnabledMessageCompanion = sharedPreferences;
        this.ColorUtils = z;
        this.ColorUtilsCompanion = moshi;
    }

    @Override // br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage
    public final <T> T FlutterError(StocksPreferencesKeys p0, Class<T> p1, T p2) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        String string = this.IsEnabledMessageCompanion.getString(ColorUtilsCompanion(p0), "");
        String str = string;
        if (str != null && str.length() != 0) {
            T tFromJson = this.ColorUtilsCompanion.adapter((Class) p1).lenient().fromJson(string);
            int i4 = IsEnabledMessage + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return tFromJson;
        }
        int i6 = WakelockPlusApiCompanion + 13;
        IsEnabledMessage = i6 % 128;
        Object obj = null;
        if (i6 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String ColorUtilsCompanion(br.com.xpinc.stock.commons.preferences.StocksPreferencesKeys r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.WakelockPlusApiCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L19
            boolean r1 = r5.ColorUtils
            r3 = 87
            int r3 = r3 / 0
            r1 = r1 ^ r2
            if (r1 == r2) goto L1d
            goto L20
        L19:
            boolean r1 = r5.ColorUtils
            if (r1 == r2) goto L20
        L1d:
            java.lang.String r1 = ""
            goto L22
        L20:
            java.lang.String r1 = "flutter."
        L22:
            java.lang.String r6 = r6.ColorUtils()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L48
            int r3 = br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.WakelockPlusApiCompanion
            int r3 = r3 + 27
            int r4 = r3 % 128
            br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L40
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L4a
            goto L48
        L40:
            r2.getAccount()
            r6 = 0
            r6.hashCode()
            throw r6
        L48:
            java.lang.String r2 = "-1"
        L4a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r6)
            java.lang.String r6 = "#"
            r3.append(r6)
            r3.append(r2)
            java.lang.String r6 = r3.toString()
            int r1 = br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.IsEnabledMessage
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.preferences.AccountPreferencesStorageImpl.ColorUtilsCompanion(br.com.xpinc.stock.commons.preferences.StocksPreferencesKeys):java.lang.String");
    }

    @Override // br.com.xpinc.stock.commons.preferences.AccountPreferencesStorage
    public final <T> void ColorUtilsCompanion(StocksPreferencesKeys p0, T p1, Class<T> p2) {
        String json = "";
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        SharedPreferences.Editor editorEdit = this.IsEnabledMessageCompanion.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        if (p1 != null) {
            int i4 = IsEnabledMessage + 27;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            json = this.ColorUtilsCompanion.adapter((Class) p2).lenient().toJson(p1);
            int i6 = WakelockPlusApiCompanion + 83;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        editorEdit.putString(ColorUtilsCompanion(p0), json);
        editorEdit.commit();
    }
}
