package x;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements g2 {
    public final Context ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        Object objM1872constructorimpl;
        ?? EmptyList;
        Iterator it;
        Intrinsics.checkNotNullParameter(j0Var, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Context context = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "");
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(16);
            Intrinsics.checkNotNullExpressionValue(enabledAccessibilityServiceList, "");
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                PackageManager packageManager = this.ColorUtilsCompanion.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "");
                linkedHashSet.add(IsEnabledMessage(packageManager, accessibilityServiceInfo));
            }
            Context context2 = this.ColorUtilsCompanion;
            String string = Settings.Secure.getString(context2.getContentResolver(), "enabled_accessibility_services");
            if (string != null) {
                Intrinsics.checkNotNullParameter(context2, "");
                Object systemService2 = context2.getSystemService("accessibility");
                Intrinsics.checkNotNull(systemService2, "");
                List<AccessibilityServiceInfo> installedAccessibilityServiceList = ((AccessibilityManager) systemService2).getInstalledAccessibilityServiceList();
                Intrinsics.checkNotNullExpressionValue(installedAccessibilityServiceList, "");
                EmptyList = new ArrayList();
                Iterator it2 = installedAccessibilityServiceList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    AccessibilityServiceInfo accessibilityServiceInfo2 = (AccessibilityServiceInfo) next;
                    String str = accessibilityServiceInfo2.getResolveInfo().serviceInfo.packageName;
                    String str2 = accessibilityServiceInfo2.getResolveInfo().serviceInfo.name;
                    Intrinsics.checkNotNullExpressionValue(str, "");
                    Intrinsics.checkNotNullExpressionValue(str2, "");
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("/");
                    sb.append(str2);
                    if (StringsKt.contains$default((CharSequence) string, (CharSequence) sb.toString(), false, 2, (Object) null)) {
                        it = it2;
                    } else {
                        it = it2;
                        String strReplace$default = StringsKt.replace$default(str2, str, "", false, 4, (Object) null);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append("/");
                        sb2.append(strReplace$default);
                        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) sb2.toString(), false, 2, (Object) null)) {
                            it2 = it;
                        }
                    }
                    EmptyList.add(next);
                    it2 = it;
                }
            } else {
                EmptyList = CollectionsKt.emptyList();
            }
            for (AccessibilityServiceInfo accessibilityServiceInfo3 : EmptyList) {
                PackageManager packageManager2 = this.ColorUtilsCompanion.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager2, "");
                linkedHashSet.add(IsEnabledMessage(packageManager2, accessibilityServiceInfo3));
            }
            objM1872constructorimpl = Result.m1872constructorimpl(linkedHashSet);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Set setMutableSetOf = SetsKt.mutableSetOf(MapsKt.mutableMapOf(TuplesKt.to(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "_EC_")));
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = setMutableSetOf;
        }
        Set set = (Set) objM1872constructorimpl;
        e eVar = new e();
        Intrinsics.checkNotNullParameter(set, "");
        e eVar2 = eVar.IsEnabledMessageCompanion;
        KProperty<Object>[] kPropertyArr = e.ColorUtilsCompanion;
        eVar2.put(kPropertyArr[0].getName(), set);
        ContentResolver contentResolver = this.ColorUtilsCompanion.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "");
        String strIsEnabledMessage = x0.IsEnabledMessage(contentResolver, "touch_exploration_enabled", w0.SECURE, "_IV_");
        Intrinsics.checkNotNullParameter(strIsEnabledMessage, "");
        eVar.FlutterError.put(kPropertyArr[1].getName(), strIsEnabledMessage);
        return eVar;
    }

    private Map<String, String> IsEnabledMessage(PackageManager packageManager, AccessibilityServiceInfo accessibilityServiceInfo) {
        String string;
        String string2;
        String string3;
        ResolveInfo resolveInfo = accessibilityServiceInfo.getResolveInfo();
        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
        String str = serviceInfo.packageName;
        PackageManager packageManager2 = this.ColorUtilsCompanion.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager2, "");
        Intrinsics.checkNotNullExpressionValue(str, "");
        PackageInfo packageInfoColorUtilsCompanion = j3.ColorUtilsCompanion(packageManager2, str);
        String str2 = "_NC_";
        if (packageInfoColorUtilsCompanion == null || (string = Long.valueOf(packageInfoColorUtilsCompanion.firstInstallTime).toString()) == null) {
            string = "_NC_";
        }
        if (packageInfoColorUtilsCompanion != null && (string3 = Long.valueOf(packageInfoColorUtilsCompanion.lastUpdateTime).toString()) != null) {
            str2 = string3;
        }
        int i = (packageInfoColorUtilsCompanion == null || (packageInfoColorUtilsCompanion.applicationInfo.flags & 1) == 0) ? 0 : 1;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("appName", resolveInfo.serviceInfo.applicationInfo.loadLabel(packageManager).toString());
        pairArr[1] = TuplesKt.to("serviceName", resolveInfo.serviceInfo.name);
        pairArr[2] = TuplesKt.to("packageName", str);
        PackageManager packageManager3 = this.ColorUtilsCompanion.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager3, "");
        pairArr[3] = TuplesKt.to("packageInstalled", j3.ColorUtils(packageManager3, str));
        pairArr[4] = TuplesKt.to("firstInstallTime", string);
        pairArr[5] = TuplesKt.to("lastUpdateTime", str2);
        PackageManager packageManager4 = this.ColorUtilsCompanion.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager4, "");
        pairArr[6] = TuplesKt.to("permissions", j3.FlutterError(packageManager4, str).toString());
        pairArr[7] = TuplesKt.to("sysApp", String.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(serviceInfo, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            String str3 = serviceInfo.applicationInfo.nativeLibraryDir;
            ArrayList arrayList = new ArrayList();
            Iterator it = SequencesKt.filter(FilesKt.walk$default(new File(str3), null, 1, null), b.FlutterError).iterator();
            while (it.hasNext()) {
                String name = ((File) it.next()).getName();
                Intrinsics.checkNotNullExpressionValue(name, "");
                arrayList.add(name);
            }
            string2 = arrayList.toString();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = "_EC_";
            }
            string2 = (String) objM1872constructorimpl;
        }
        pairArr[8] = TuplesKt.to("libs", string2);
        return MapsKt.mutableMapOf(pairArr);
    }

    public c(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }
}
