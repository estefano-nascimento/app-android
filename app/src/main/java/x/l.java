package x;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements p {
    public final String[] ColorUtils;
    public final Context ColorUtilsCompanion;
    public final v0 FlutterError;
    public final long IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final List<String> WakelockPlusApi;
    public final int WakelockPlusApiCompanion;

    public static final boolean ColorUtilsCompanion(PackageInfo packageInfo) {
        return (packageInfo.applicationInfo.flags & 1) != 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d0, code lost:
    
        r0 = new android.content.Intent("android.nfc.cardemulation.action.HOST_APDU_SERVICE");
        r0.setPackage(r2.packageName);
        r0 = r21.ColorUtilsCompanion.getPackageManager().queryIntentServices(r0, 128);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ed, code lost:
    
        if ((r0 instanceof java.util.Collection) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01f3, code lost:
    
        if (r0.isEmpty() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01f6, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01fe, code lost:
    
        if (r0.hasNext() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x020e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((android.content.pm.ResolveInfo) r0.next()).serviceInfo.permission, r10) == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0210, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c0 A[Catch: all -> 0x0219, TryCatch #1 {all -> 0x0219, blocks: (B:70:0x01af, B:72:0x01c0, B:74:0x01c4, B:76:0x01d0, B:78:0x01ef, B:81:0x01f6, B:82:0x01fa, B:84:0x0200), top: B:103:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0217 A[EDGE_INSN: B:107:0x0217->B:88:0x0217 BREAK  A[LOOP:1: B:73:0x01c2->B:87:0x0212]] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.Map ColorUtils(x.l r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instruction units count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.l.ColorUtils(x.l, android.content.pm.PackageInfo):java.util.Map");
    }

    @Override // x.p
    public final h2 IsEnabledMessageCompanion() {
        Object objM1872constructorimpl;
        Object objM1872constructorimpl2;
        Object objM1872constructorimpl3;
        try {
            Result.Companion companion = Result.INSTANCE;
            PackageManager packageManager = this.ColorUtilsCompanion.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "");
            objM1872constructorimpl = Result.m1872constructorimpl(SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.filter(CollectionsKt.asSequence(j3.IsEnabledMessageCompanion(packageManager)), new m(this)), new n())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = listEmptyList;
        }
        List<? extends PackageInfo> list = (List) objM1872constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(SequencesKt.toMutableList(SequencesKt.map(CollectionsKt.asSequence(list), new a())));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        List listMutableListOf = CollectionsKt.mutableListOf(MapsKt.mutableMapOf(TuplesKt.to(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "_EC_")));
        if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
            objM1872constructorimpl2 = listMutableListOf;
        }
        List list2 = (List) objM1872constructorimpl2;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            objM1872constructorimpl3 = Result.m1872constructorimpl(ColorUtilsCompanion(list));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM1872constructorimpl3 = Result.m1872constructorimpl(ResultKt.createFailure(th3));
        }
        List listMutableListOf2 = CollectionsKt.mutableListOf(MapsKt.mutableMapOf(TuplesKt.to(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "_EC_")));
        if (Result.m1878isFailureimpl(objM1872constructorimpl3)) {
            objM1872constructorimpl3 = listMutableListOf2;
        }
        List list3 = (List) objM1872constructorimpl3;
        o oVar = new o();
        Intrinsics.checkNotNullParameter(list2, "");
        o oVar2 = oVar.FlutterError;
        KProperty<Object>[] kPropertyArr = o.ColorUtilsCompanion;
        oVar2.put(kPropertyArr[0].getName(), list2);
        Intrinsics.checkNotNullParameter(list3, "");
        oVar.ColorUtils.put(kPropertyArr[1].getName(), list3);
        return oVar;
    }

    private List<Map<String, String>> ColorUtilsCompanion(List<? extends PackageInfo> list) {
        String str;
        String str2;
        String str3;
        String string;
        Object objM1872constructorimpl;
        String string2;
        Object objM1872constructorimpl2;
        String str4 = "_EC_";
        try {
            Result.Companion companion = Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(this.IsEnabledMessage);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            Iterator<? extends PackageInfo> it = list.iterator();
            int i = 0;
            while (true) {
                str2 = "libs";
                str3 = "pn";
                str = str4;
                String str5 = "";
                if (!it.hasNext()) {
                    break;
                }
                try {
                    Iterator<? extends PackageInfo> it2 = it;
                    PackageInfo next = it.next();
                    if (i >= this.WakelockPlusApiCompanion) {
                        break;
                    }
                    if (ColorUtilsCompanion(next, jCurrentTimeMillis)) {
                        String str6 = next.packageName;
                        Intrinsics.checkNotNullExpressionValue(str6, "");
                        linkedHashSet.add(str6);
                        long j = jCurrentTimeMillis;
                        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("pn", next.packageName));
                        ApplicationInfo applicationInfo = next.applicationInfo;
                        if (applicationInfo == null || (string2 = this.ColorUtilsCompanion.getPackageManager().getApplicationLabel(applicationInfo).toString()) == null) {
                            string2 = "";
                        }
                        PackageManager packageManager = this.ColorUtilsCompanion.getPackageManager();
                        Intrinsics.checkNotNullExpressionValue(packageManager, "");
                        LinkedHashSet linkedHashSet2 = linkedHashSet;
                        String str7 = next.packageName;
                        Intrinsics.checkNotNullExpressionValue(str7, "");
                        Pair pair = new Pair(string2, j3.ColorUtils(packageManager, str7));
                        String str8 = (String) pair.component1();
                        String str9 = (String) pair.component2();
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1872constructorimpl2 = Result.m1872constructorimpl(FlutterError(next.applicationInfo.nativeLibraryDir));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
                            objM1872constructorimpl2 = str;
                        }
                        String str10 = (String) objM1872constructorimpl2;
                        String str11 = next.packageName;
                        Intrinsics.checkNotNullExpressionValue(str11, "");
                        int i2 = i;
                        String strValueOf = String.valueOf(next.firstInstallTime);
                        ArrayList arrayList2 = arrayList;
                        String strValueOf2 = String.valueOf(next.lastUpdateTime);
                        mapMutableMapOf.put("nm", str8);
                        PackageManager packageManager2 = this.ColorUtilsCompanion.getPackageManager();
                        Intrinsics.checkNotNullExpressionValue(packageManager2, "");
                        mapMutableMapOf.put("ps", j3.ToggleMessage(packageManager2, str11));
                        if (str9 != null) {
                            str5 = str9;
                        }
                        mapMutableMapOf.put("it", str5);
                        if (strValueOf2 != null) {
                            mapMutableMapOf.put("lt", strValueOf2);
                        }
                        if (strValueOf != null) {
                            mapMutableMapOf.put("ft", strValueOf);
                        }
                        if (str10 != null) {
                            mapMutableMapOf.put("libs", str10);
                        }
                        arrayList2.add(mapMutableMapOf);
                        i = i2 + 1;
                        arrayList = arrayList2;
                        str4 = str;
                        it = it2;
                        jCurrentTimeMillis = j;
                        linkedHashSet = linkedHashSet2;
                    } else {
                        str4 = str;
                        it = it2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion4 = Result.INSTANCE;
                    Object objM1872constructorimpl3 = Result.m1872constructorimpl(ResultKt.createFailure(th));
                    List listMutableListOf = CollectionsKt.mutableListOf(MapsKt.mutableMapOf(TuplesKt.to(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str)));
                    if (Result.m1878isFailureimpl(objM1872constructorimpl3)) {
                        objM1872constructorimpl3 = listMutableListOf;
                    }
                    return (List) objM1872constructorimpl3;
                }
            }
            long j2 = jCurrentTimeMillis;
            LinkedHashSet linkedHashSet3 = linkedHashSet;
            ArrayList arrayList3 = arrayList;
            int size = arrayList3.size();
            int i3 = this.IsEnabledMessageCompanion;
            if (size >= i3) {
                return arrayList3;
            }
            ArrayList arrayList4 = arrayList3;
            Iterator it3 = SequencesKt.toList(SequencesKt.take(SequencesKt.sortedWith(SequencesKt.filter(CollectionsKt.asSequence(list), new b(j2, linkedHashSet3)), new c()), i3 - arrayList3.size())).iterator();
            while (it3.hasNext()) {
                PackageInfo packageInfo = (PackageInfo) it3.next();
                Map mapMutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.to(str3, packageInfo.packageName));
                ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
                if (applicationInfo2 == null || (string = this.ColorUtilsCompanion.getPackageManager().getApplicationLabel(applicationInfo2).toString()) == null) {
                    string = "";
                }
                PackageManager packageManager3 = this.ColorUtilsCompanion.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager3, "");
                String str12 = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(str12, "");
                Pair pair2 = new Pair(string, j3.ColorUtils(packageManager3, str12));
                String str13 = (String) pair2.component1();
                String str14 = (String) pair2.component2();
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM1872constructorimpl = Result.m1872constructorimpl(FlutterError(packageInfo.applicationInfo.nativeLibraryDir));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                    objM1872constructorimpl = str;
                }
                String str15 = (String) objM1872constructorimpl;
                String str16 = packageInfo.packageName;
                Intrinsics.checkNotNullExpressionValue(str16, "");
                String str17 = str2;
                String str18 = str3;
                String strValueOf3 = String.valueOf(packageInfo.firstInstallTime);
                Iterator it4 = it3;
                String strValueOf4 = String.valueOf(packageInfo.lastUpdateTime);
                mapMutableMapOf2.put("nm", str13);
                PackageManager packageManager4 = this.ColorUtilsCompanion.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager4, "");
                mapMutableMapOf2.put("ps", j3.ToggleMessage(packageManager4, str16));
                if (str14 == null) {
                    str14 = "";
                }
                mapMutableMapOf2.put("it", str14);
                if (strValueOf4 != null) {
                    mapMutableMapOf2.put("lt", strValueOf4);
                }
                if (strValueOf3 != null) {
                    mapMutableMapOf2.put("ft", strValueOf3);
                }
                if (str15 != null) {
                    str2 = str17;
                    mapMutableMapOf2.put(str2, str15);
                } else {
                    str2 = str17;
                }
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(mapMutableMapOf2);
                it3 = it4;
                arrayList4 = arrayList5;
                str3 = str18;
            }
            return arrayList4;
        } catch (Throwable th4) {
            th = th4;
            str = str4;
        }
    }

    private static String FlutterError(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    Intrinsics.checkNotNullExpressionValue(file2, "");
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    String lowerCase = name.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                    if (StringsKt.endsWith$default(lowerCase, ".so", false, 2, (Object) null) || ((StringsKt.startsWith$default(lowerCase, "lib", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) ".", false, 2, (Object) null)) || new Regex("lib.*\\.so(\\.\\d+)*").matches(lowerCase))) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "");
                        arrayList.add(name2);
                    }
                }
            }
        }
        return arrayList.isEmpty() ^ true ? CollectionsKt.joinToString$default(CollectionsKt.sorted(arrayList), ",", null, null, 0, null, null, 62, null) : "";
    }

    @Override // x.p
    public final v0 IsEnabledMessage() {
        return this.FlutterError;
    }

    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((PackageInfo) t2).lastUpdateTime), Long.valueOf(((PackageInfo) t).lastUpdateTime));
        }
    }

    public static boolean ColorUtils(PackageInfo packageInfo, long j) {
        try {
            long j2 = packageInfo.lastUpdateTime;
            if (j2 >= j) {
                if (packageInfo.firstInstallTime != j2) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final class a extends Lambda implements Function1<PackageInfo, Map<String, ? extends String>> {
        @Override // kotlin.jvm.functions.Function1
        public final Map<String, ? extends String> invoke(PackageInfo packageInfo) {
            PackageInfo packageInfo2 = packageInfo;
            Intrinsics.checkNotNullParameter(packageInfo2, "");
            return l.ColorUtils(l.this, packageInfo2);
        }

        public a() {
            super(1);
        }
    }

    public static final class b extends Lambda implements Function1<PackageInfo, Boolean> {
        public final /* synthetic */ long ColorUtilsCompanion;
        public final /* synthetic */ Set<String> IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(PackageInfo packageInfo) {
            PackageInfo packageInfo2 = packageInfo;
            Intrinsics.checkNotNullParameter(packageInfo2, "");
            return Boolean.valueOf(l.ColorUtils(packageInfo2, this.ColorUtilsCompanion) && !this.IsEnabledMessageCompanion.contains(packageInfo2.packageName));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, LinkedHashSet linkedHashSet) {
            super(1);
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessageCompanion = linkedHashSet;
        }
    }

    private static boolean ColorUtilsCompanion(PackageInfo packageInfo, long j) {
        return packageInfo.firstInstallTime >= j;
    }

    public l(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
        this.FlutterError = v0.HIGH;
        this.ColorUtils = new String[]{"xp", "rico", "clear", "azimut", "montebravo", "whg", "modal", "oriz"};
        this.IsEnabledMessage = 15L;
        this.IsEnabledMessageCompanion = 15;
        this.WakelockPlusApiCompanion = 10;
        this.WakelockPlusApi = CollectionsKt.listOf((Object[]) new String[]{"com.android.vending", "com.xiaomi.mipicks", "com.sec.android.app.samsungapps", "com.xiaomi.discover", "com.xiaomi.market", "com.huawei.appmarket", "com.heytap.market", "com.hihonor.appmarket"});
    }
}
