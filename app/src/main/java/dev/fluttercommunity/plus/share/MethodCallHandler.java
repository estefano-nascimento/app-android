package dev.fluttercommunity.plus.share;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Ldev/fluttercommunity/plus/share/MethodCallHandler;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Ldev/fluttercommunity/plus/share/Share;", "p0", "Ldev/fluttercommunity/plus/share/ShareSuccessManager;", "p1", "<init>", "(Ldev/fluttercommunity/plus/share/Share;Ldev/fluttercommunity/plus/share/ShareSuccessManager;)V", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "ColorUtilsCompanion", "Ldev/fluttercommunity/plus/share/ShareSuccessManager;", "ColorUtils", "Ldev/fluttercommunity/plus/share/Share;", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MethodCallHandler implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Share IsEnabledMessage;
    private final ShareSuccessManager ColorUtilsCompanion;

    public MethodCallHandler(Share share, ShareSuccessManager shareSuccessManager) {
        Intrinsics.checkNotNullParameter(share, "");
        Intrinsics.checkNotNullParameter(shareSuccessManager, "");
        this.IsEnabledMessage = share;
        this.ColorUtilsCompanion = shareSuccessManager;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall p0, MethodChannel.Result p1) {
        MethodChannel.Result result;
        Activity activity;
        String str;
        Activity activity2;
        Activity activity3;
        String str2;
        Activity activity4;
        Activity activity5;
        Activity activity6;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0.arguments instanceof Map) {
            ShareSuccessManager shareSuccessManager = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(p1, "");
            if (!shareSuccessManager.FlutterError.compareAndSet(true, false) && (result = shareSuccessManager.IsEnabledMessageCompanion) != null) {
                result.success("dev.fluttercommunity.plus/share/unavailable");
            }
            SharePlusPendingIntent.Companion companion = SharePlusPendingIntent.INSTANCE;
            SharePlusPendingIntent.Companion.FlutterError("");
            shareSuccessManager.FlutterError.set(false);
            shareSuccessManager.IsEnabledMessageCompanion = p1;
            try {
                String str3 = p0.method;
                if (str3 != null) {
                    int iHashCode = str3.hashCode();
                    if (iHashCode == -1811378728) {
                        if (str3.equals("shareFiles")) {
                            Share share = this.IsEnabledMessage;
                            Object objArgument = p0.argument("paths");
                            Intrinsics.checkNotNull(objArgument);
                            List list = (List) objArgument;
                            List list2 = (List) p0.argument("mimeTypes");
                            String str4 = (String) p0.argument("text");
                            String str5 = (String) p0.argument("subject");
                            Intrinsics.checkNotNullParameter(list, "");
                            Activity activity7 = share.ColorUtils;
                            if (activity7 != null) {
                                Intrinsics.checkNotNull(activity7);
                                activity = activity7;
                            } else {
                                activity = share.FlutterError;
                            }
                            File file = new File(activity.getCacheDir(), "share_plus");
                            File[] fileArrListFiles = file.listFiles();
                            if (file.exists() && fileArrListFiles != null && fileArrListFiles.length != 0) {
                                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "");
                                for (File file2 : fileArrListFiles) {
                                    file2.delete();
                                }
                                file.delete();
                            }
                            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                File file3 = new File((String) it.next());
                                if (share.FlutterError(file3)) {
                                    Activity activity8 = share.ColorUtils;
                                    if (activity8 != null) {
                                        Intrinsics.checkNotNull(activity8);
                                        activity4 = activity8;
                                    } else {
                                        activity4 = share.FlutterError;
                                    }
                                    String canonicalPath = new File(activity4.getCacheDir(), "share_plus").getCanonicalPath();
                                    StringBuilder sb = new StringBuilder("Shared file can not be located in '");
                                    sb.append(canonicalPath);
                                    sb.append("'");
                                    throw new IOException(sb.toString());
                                }
                                Activity activity9 = share.ColorUtils;
                                if (activity9 != null) {
                                    Intrinsics.checkNotNull(activity9);
                                    activity5 = activity9;
                                } else {
                                    activity5 = share.FlutterError;
                                }
                                File file4 = new File(activity5.getCacheDir(), "share_plus");
                                if (!file4.exists()) {
                                    file4.mkdirs();
                                }
                                File file5 = new File(file4, file3.getName());
                                FilesKt.copyTo$default(file3, file5, true, 0, 4, null);
                                Activity activity10 = share.ColorUtils;
                                if (activity10 != null) {
                                    Intrinsics.checkNotNull(activity10);
                                    activity6 = activity10;
                                } else {
                                    activity6 = share.FlutterError;
                                }
                                arrayList.add(FileProvider.getUriForFile(activity6, (String) share.IsEnabledMessageCompanion.getValue(), file5));
                            }
                            Intent intent = new Intent();
                            if (arrayList.isEmpty() && (str2 = str4) != null && !StringsKt.isBlank(str2)) {
                                share.IsEnabledMessage(str4, str5, true);
                                return;
                            }
                            String str6 = "*/*";
                            if (arrayList.size() == 1) {
                                List list3 = list2;
                                if (list3 != null && !list3.isEmpty()) {
                                    str6 = (String) CollectionsKt.first(list2);
                                }
                                intent.setAction("android.intent.action.SEND");
                                intent.setType(str6);
                                intent.putExtra("android.intent.extra.STREAM", (Parcelable) CollectionsKt.first((List) arrayList));
                            } else {
                                intent.setAction("android.intent.action.SEND_MULTIPLE");
                                if (list2 == null || list2.isEmpty()) {
                                    str = str6;
                                    intent.setType(str);
                                    intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                                } else if (list2.size() == 1) {
                                    str = (String) CollectionsKt.first(list2);
                                    intent.setType(str);
                                    intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                                } else {
                                    String string = (String) CollectionsKt.first(list2);
                                    int lastIndex = CollectionsKt.getLastIndex(list2);
                                    if (lastIndex > 0) {
                                        int i = 1;
                                        while (true) {
                                            if (!Intrinsics.areEqual(string, list2.get(i))) {
                                                if (!Intrinsics.areEqual(Share.IsEnabledMessageCompanion(string), Share.IsEnabledMessageCompanion((String) list2.get(i)))) {
                                                    break;
                                                }
                                                String strIsEnabledMessageCompanion = Share.IsEnabledMessageCompanion((String) list2.get(i));
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(strIsEnabledMessageCompanion);
                                                sb2.append("/*");
                                                string = sb2.toString();
                                            }
                                            if (i == lastIndex) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        }
                                        str6 = string;
                                        str = str6;
                                        intent.setType(str);
                                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                                    } else {
                                        str6 = string;
                                        str = str6;
                                        intent.setType(str);
                                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                                    }
                                }
                            }
                            if (str4 != null) {
                                intent.putExtra("android.intent.extra.TEXT", str4);
                            }
                            if (str5 != null) {
                                intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, str5);
                            }
                            intent.addFlags(1);
                            Intent intentCreateChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(share.FlutterError, 0, new Intent(share.FlutterError, (Class<?>) SharePlusPendingIntent.class), ((Number) share.IsEnabledMessage.getValue()).intValue() | C.BUFFER_FLAG_FIRST_SAMPLE).getIntentSender());
                            Activity activity11 = share.ColorUtils;
                            if (activity11 != null) {
                                Intrinsics.checkNotNull(activity11);
                                activity2 = activity11;
                            } else {
                                activity2 = share.FlutterError;
                            }
                            List<ResolveInfo> listQueryIntentActivities = activity2.getPackageManager().queryIntentActivities(intentCreateChooser, C.DEFAULT_BUFFER_SEGMENT_SIZE);
                            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "");
                            Iterator<T> it2 = listQueryIntentActivities.iterator();
                            while (it2.hasNext()) {
                                String str7 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                                Iterator<T> it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Uri uri = (Uri) it3.next();
                                    Activity activity12 = share.ColorUtils;
                                    if (activity12 != null) {
                                        Intrinsics.checkNotNull(activity12);
                                        activity3 = activity12;
                                    } else {
                                        activity3 = share.FlutterError;
                                    }
                                    activity3.grantUriPermission(str7, uri, 3);
                                }
                            }
                            Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "");
                            share.IsEnabledMessageCompanion(intentCreateChooser, true);
                            return;
                        }
                    } else if (iHashCode == -743768819) {
                        if (str3.equals("shareUri")) {
                            Share share2 = this.IsEnabledMessage;
                            Object objArgument2 = p0.argument("uri");
                            Intrinsics.checkNotNull(objArgument2, "");
                            share2.IsEnabledMessage((String) objArgument2, null, true);
                            return;
                        }
                    } else if (iHashCode == 109400031 && str3.equals(FirebaseAnalytics.Event.SHARE)) {
                        Share share3 = this.IsEnabledMessage;
                        Object objArgument3 = p0.argument("text");
                        Intrinsics.checkNotNull(objArgument3, "");
                        share3.IsEnabledMessage((String) objArgument3, (String) p0.argument("subject"), true);
                        return;
                    }
                }
                p1.notImplemented();
                return;
            } catch (Throwable th) {
                ShareSuccessManager shareSuccessManager2 = this.ColorUtilsCompanion;
                shareSuccessManager2.FlutterError.set(true);
                shareSuccessManager2.IsEnabledMessageCompanion = null;
                p1.error("Share failed", th.getMessage(), th);
                return;
            }
        }
        throw new IllegalArgumentException("Map arguments expected".toString());
    }
}
