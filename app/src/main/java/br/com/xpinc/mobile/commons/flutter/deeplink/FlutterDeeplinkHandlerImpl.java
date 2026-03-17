package br.com.xpinc.mobile.commons.flutter.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 52\u00020\u0001:\u00015B4\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0011\u0010\u0017J/\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010#J \u0010&\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u001f\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandlerImpl;", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "deeplinkCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;", "Lkotlin/jvm/JvmSuppressWildcards;", "flutterDeeplinks", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "secureStorage", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Set;Lbr/com/xpinc/mobile/commons/preference/SecureStorage;)V", "Landroid/app/Activity;", "activity", "", "navigate", "(Landroid/app/Activity;)V", "Landroid/net/Uri;", "uri", "", FlutterDeeplinkHandlerImpl.ARG_IS_INTERNAL_DEEPLINK, "(Landroid/app/Activity;Landroid/net/Uri;Z)V", "flutterDeeplink", "navigateByFlutterDeeplink", "(Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;Landroid/app/Activity;Landroid/net/Uri;Z)V", "navigateByDefaultIntent", "", "deepLinkEncoded", "requestLogin", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "openLinkWithMainActivity", "(Landroid/app/Activity;Landroid/content/Intent;)V", "openLinkDirectly", "path", "findFlutterDeeplink", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;", "isLogged", "()Z", "deeplink", "saveDeeplink", "(Ljava/lang/String;)V", "getFilteredQuery", "(Landroid/net/Uri;)Ljava/lang/String;", "mainActivityIntent", "(Landroid/app/Activity;)Landroid/content/Intent;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Ljava/util/Set;", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterDeeplinkHandlerImpl implements FlutterDeeplinkHandler {
    public static final String ARG_IS_INTERNAL_DEEPLINK = "isInternalDeeplink";
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static final String MAIN_DEEP_LINK = "appxpinvestimentos://bottom-bar?sectionId=0";
    public static final String SPLASH_DEEP_LINK = "appxpinvestimentos://splash";
    private final CustomerCache customerCache;
    private final IDeeplinkCache deeplinkCache;
    private final Set<FlutterDeeplink> flutterDeeplinks;
    private final SecureStorage secureStorage;

    @Inject
    public FlutterDeeplinkHandlerImpl(IDeeplinkCache iDeeplinkCache, CustomerCache customerCache, Set<FlutterDeeplink> set, SecureStorage secureStorage) {
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(secureStorage, "");
        this.deeplinkCache = iDeeplinkCache;
        this.customerCache = customerCache;
        this.flutterDeeplinks = set;
        this.secureStorage = secureStorage;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandler
    public final void navigate(Activity activity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intent intent = activity.getIntent();
        if (intent != null) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Uri data = intent.getData();
            if (data != null) {
                int i4 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                navigate(activity, data, Boolean.parseBoolean(data.getQueryParameter(ARG_IS_INTERNAL_DEEPLINK)));
            }
        }
        int i6 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        navigateByDefaultIntent(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        navigateByFlutterDeeplink(r1, r4, r5, r6);
        r4 = br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.IsEnabledMessageCompanion + 51;
        br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.ColorUtilsCompanion = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void navigate(android.app.Activity r4, android.net.Uri r5, boolean r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            java.lang.String r1 = r5.getPath()
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink r1 = r3.findFlutterDeeplink(r1)
            r2 = 60
            int r2 = r2 / 0
            if (r1 == 0) goto L38
            goto L27
        L1d:
            java.lang.String r1 = r5.getPath()
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink r1 = r3.findFlutterDeeplink(r1)
            if (r1 == 0) goto L38
        L27:
            r3.navigateByFlutterDeeplink(r1, r4, r5, r6)
            int r4 = br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.IsEnabledMessageCompanion
            int r4 = r4 + 51
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.ColorUtilsCompanion = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L36
            return
        L36:
            r4 = 0
            throw r4
        L38:
            r3.navigateByDefaultIntent(r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.navigate(android.app.Activity, android.net.Uri, boolean):void");
    }

    private final void navigateByFlutterDeeplink(FlutterDeeplink flutterDeeplink, Activity activity, Uri uri, boolean isInternalDeeplink) {
        int i = 2 % 2;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        String filteredQuery = getFilteredQuery(uri);
        if (flutterDeeplink.getRequireLogin()) {
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!isLogged()) {
                requestLogin(activity, string);
                return;
            }
        }
        if (flutterDeeplink.getRequireMainActivity()) {
            int i4 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!isInternalDeeplink) {
                openLinkWithMainActivity(activity, flutterDeeplink.resolveIntent(activity, filteredQuery));
                return;
            }
        }
        openLinkDirectly(activity, flutterDeeplink.resolveIntent(activity, filteredQuery));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void navigateByDefaultIntent(android.app.Activity r8, android.net.Uri r9, boolean r10) {
        /*
            r7 = this;
            r10 = 2
            int r0 = r10 % r10
            int r0 = br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.ColorUtilsCompanion
            int r0 = r0 + 81
            int r1 = r0 % 128
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r10
            java.lang.String r0 = r9.toString()
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = r7.getFilteredQuery(r9)
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L46
            int r3 = br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.IsEnabledMessageCompanion
            int r3 = r3 + 73
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.ColorUtilsCompanion = r4
            int r3 = r3 % r10
            boolean r10 = kotlin.text.StringsKt.isBlank(r2)
            if (r10 != 0) goto L46
            java.lang.String r9 = r9.getPath()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            java.lang.String r9 = "?"
            r10.append(r9)
            r10.append(r1)
            java.lang.String r9 = r10.toString()
            goto L4a
        L46:
            java.lang.String r9 = r9.getPath()
        L4a:
            r3 = r9
            if (r3 == 0) goto L5a
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity$Companion r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.INSTANCE
            r2 = r8
            android.content.Context r2 = (android.content.Context) r2
            r4 = 0
            r5 = 4
            r6 = 0
            android.content.Intent r9 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.Companion.newInstance$default(r1, r2, r3, r4, r5, r6)
            goto L5b
        L5a:
            r9 = 0
        L5b:
            boolean r10 = r7.isLogged()
            r1 = 1
            r10 = r10 ^ r1
            if (r10 == r1) goto L6a
            if (r9 != 0) goto L66
            return
        L66:
            r7.openLinkDirectly(r8, r9)
            return
        L6a:
            r7.requestLogin(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl.navigateByDefaultIntent(android.app.Activity, android.net.Uri, boolean):void");
    }

    private final void requestLogin(Activity activity, String deepLinkEncoded) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        saveDeeplink(deepLinkEncoded);
        Activity activity2 = activity;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(activity2, SPLASH_DEEP_LINK)), activity2);
        activity.finish();
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void openLinkWithMainActivity(Activity activity, Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intent intentMainActivityIntent = mainActivityIntent(activity);
        Activity activity2 = activity;
        DeeplinkExtensionsKt.IsEnabledMessage(intentMainActivityIntent, activity2);
        DeeplinkExtensionsKt.IsEnabledMessage(intent, activity2);
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void openLinkDirectly(Activity activity, Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(intent, activity);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
    }

    private final boolean isLogged() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerCache.WakelockPlusApiCompanion();
        }
        this.customerCache.WakelockPlusApiCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void saveDeeplink(String deeplink) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.deeplinkCache.ColorUtils(deeplink);
        int i4 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final String getFilteredQuery(Uri uri) {
        List listSplit$default;
        int i = 2 % 2;
        String query = uri.getQuery();
        if (query == null || (listSplit$default = StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.contains$default((CharSequence) obj, (CharSequence) ARG_IS_INTERNAL_DEEPLINK, false, 2, (Object) null)) {
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(obj);
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null);
    }

    private final Intent mainActivityIntent(Activity activity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(activity, MAIN_DEEP_LINK));
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return intentColorUtils;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandlerImpl$Companion;", "", "<init>", "()V", "", "ARG_IS_INTERNAL_DEEPLINK", "Ljava/lang/String;", "SPLASH_DEEP_LINK", "MAIN_DEEP_LINK"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FlutterDeeplink findFlutterDeeplink(String path) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.flutterDeeplinks.iterator();
            throw null;
        }
        Iterator<T> it = this.flutterDeeplinks.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i3 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object next = it.next();
            if (Intrinsics.areEqual(((FlutterDeeplink) next).getPath(), path)) {
                obj = next;
                break;
            }
        }
        return (FlutterDeeplink) obj;
    }

    static {
        int i = IsEnabledMessage + 125;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
