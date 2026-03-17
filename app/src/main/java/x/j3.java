package x;

import android.content.pm.ActivityInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes6.dex */
public final class j3 {
    public static PackageInfo ColorUtilsCompanion(PackageManager packageManager, String str) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(128L)) : packageManager.getPackageInfo(str, 128));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = null;
        }
        return (PackageInfo) objM1872constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x000c, B:5:0x0014, B:7:0x0025, B:9:0x0029, B:11:0x0033, B:13:0x0041, B:14:0x004d, B:16:0x0054, B:20:0x0076, B:22:0x007a, B:25:0x0084, B:30:0x00c3, B:28:0x00a0, B:32:0x00cb, B:33:0x00ce, B:34:0x00d2, B:37:0x00dc, B:36:0x00d8, B:6:0x001f), top: B:46:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<java.lang.String> FlutterError(android.content.pm.PackageManager r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.j3.FlutterError(android.content.pm.PackageManager, java.lang.String):java.util.List");
    }

    public static List IsEnabledMessageCompanion(PackageManager packageManager) {
        List<PackageInfo> installedPackages;
        String str;
        Intrinsics.checkNotNullParameter(packageManager, "");
        if (Build.VERSION.SDK_INT >= 33) {
            installedPackages = packageManager.getInstalledPackages(PackageManager.PackageInfoFlags.of(128L));
            str = "{\n        getInstalledPa…of(flags.toLong()))\n    }";
        } else {
            installedPackages = packageManager.getInstalledPackages(128);
            str = "{\n        getInstalledPackages(flags)\n    }";
        }
        Intrinsics.checkNotNullExpressionValue(installedPackages, str);
        return installedPackages;
    }

    public static final String ToggleMessage(PackageManager packageManager, String str) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(Build.VERSION.SDK_INT >= 33 ? String.valueOf(packageManager.getInstallSourceInfo(str).getPackageSource()) : "_NC_");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    public static final List<String> IsEnabledMessage(PackageManager packageManager, String str) {
        Object objM1872constructorimpl;
        List listEmptyList;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            FeatureInfo[] featureInfoArr = (Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(PlaybackStateCompat.ACTION_PREPARE)) : packageManager.getPackageInfo(str, 16384)).reqFeatures;
            if (featureInfoArr == null || (sequenceAsSequence = ArraysKt.asSequence(featureInfoArr)) == null || (sequenceMapNotNull = SequencesKt.mapNotNull(sequenceAsSequence, c.IsEnabledMessage)) == null || (listEmptyList = SequencesKt.toList(sequenceMapNotNull)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            objM1872constructorimpl = Result.m1872constructorimpl(listEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = listEmptyList2;
        }
        return (List) objM1872constructorimpl;
    }

    public static final class a extends Lambda implements Function1<ActivityInfo, Bundle> {
        public static final a ColorUtils = new a();

        @Override // kotlin.jvm.functions.Function1
        public final Bundle invoke(ActivityInfo activityInfo) {
            return activityInfo.metaData;
        }

        public a() {
            super(1);
        }
    }

    public static final class b extends Lambda implements Function1<Bundle, Sequence<? extends String>> {
        public static final b ColorUtilsCompanion = new b();

        @Override // kotlin.jvm.functions.Function1
        public final Sequence<? extends String> invoke(Bundle bundle) {
            Bundle bundle2 = bundle;
            Intrinsics.checkNotNullParameter(bundle2, "");
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "");
            return CollectionsKt.asSequence(setKeySet);
        }

        public b() {
            super(1);
        }
    }

    public static final class c extends Lambda implements Function1<FeatureInfo, String> {
        public static final c IsEnabledMessage = new c();

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(FeatureInfo featureInfo) {
            return featureInfo.name;
        }

        public c() {
            super(1);
        }
    }

    public static final List<String> IsEnabledMessageCompanion(PackageManager packageManager, String str) {
        Object objM1872constructorimpl;
        Object objValueOf;
        PackageInfo packageInfo;
        List listEmptyList;
        Sequence sequenceAsSequence;
        Sequence sequenceMapNotNull;
        Sequence sequenceFlatMap;
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            int i = Build.VERSION.SDK_INT;
            if (i >= 33) {
                objValueOf = PackageManager.PackageInfoFlags.of(129L);
                Intrinsics.checkNotNullExpressionValue(objValueOf, "");
            } else {
                objValueOf = Integer.valueOf(TsExtractor.TS_STREAM_TYPE_AC3);
            }
            if (i >= 33) {
                Intrinsics.checkNotNull(objValueOf, "");
                packageInfo = packageManager.getPackageInfo(str, e3$$ExternalSyntheticApiModelOutline1.rI_(objValueOf));
            } else {
                Intrinsics.checkNotNull(objValueOf, "");
                packageInfo = packageManager.getPackageInfo(str, ((Integer) objValueOf).intValue());
            }
            ActivityInfo[] activityInfoArr = packageInfo.activities;
            if (activityInfoArr == null || (sequenceAsSequence = ArraysKt.asSequence(activityInfoArr)) == null || (sequenceMapNotNull = SequencesKt.mapNotNull(sequenceAsSequence, a.ColorUtils)) == null || (sequenceFlatMap = SequencesKt.flatMap(sequenceMapNotNull, b.ColorUtilsCompanion)) == null || (listEmptyList = SequencesKt.toList(sequenceFlatMap)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            objM1872constructorimpl = Result.m1872constructorimpl(listEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = listEmptyList2;
        }
        return (List) objM1872constructorimpl;
    }

    public static final ServiceInfo[] ColorUtils(PackageManager packageManager, PackageInfo packageInfo) {
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(packageInfo, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                return serviceInfoArr;
            }
            ServiceInfo[] serviceInfoArr2 = packageManager.getPackageInfo(packageInfo.packageName, 4).services;
            Intrinsics.checkNotNullExpressionValue(serviceInfoArr2, "");
            return serviceInfoArr2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = null;
            }
            return (ServiceInfo[]) objM1872constructorimpl;
        }
    }

    public static final String ColorUtils(PackageManager packageManager, String str) {
        Object objM1872constructorimpl;
        String installerPackageName;
        Intrinsics.checkNotNullParameter(packageManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (Build.VERSION.SDK_INT >= 30) {
                installerPackageName = packageManager.getInstallSourceInfo(str).getInstallingPackageName();
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                objM1872constructorimpl = Result.m1872constructorimpl(installerPackageName);
            } else {
                installerPackageName = packageManager.getInstallerPackageName(str);
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                objM1872constructorimpl = Result.m1872constructorimpl(installerPackageName);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m1878isFailureimpl(objM1872constructorimpl) ? "" : objM1872constructorimpl);
    }
}
