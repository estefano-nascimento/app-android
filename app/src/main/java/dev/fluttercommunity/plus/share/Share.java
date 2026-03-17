package dev.fluttercommunity.plus.share;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ActionBroadcastReceiver;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0015\u0010\u0012\u001a\u00020\u00198CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000f\u001a\u00020\u000e8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a"}, d2 = {"Ldev/fluttercommunity/plus/share/Share;", "", "Landroid/content/Context;", "p0", "Landroid/app/Activity;", "p1", "Ldev/fluttercommunity/plus/share/ShareSuccessManager;", "p2", "<init>", "(Landroid/content/Context;Ldev/fluttercommunity/plus/share/ShareSuccessManager;)V", "Ljava/io/File;", "", "FlutterError", "(Ljava/io/File;)Z", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/content/Intent;", "(Landroid/content/Intent;Z)V", "ColorUtils", "Landroid/app/Activity;", "Landroid/content/Context;", "", "Lkotlin/Lazy;", "ColorUtilsCompanion", "Ldev/fluttercommunity/plus/share/ShareSuccessManager;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Share {
    Activity ColorUtils;
    private final ShareSuccessManager ColorUtilsCompanion;
    final Context FlutterError;
    final Lazy IsEnabledMessage;
    final Lazy IsEnabledMessageCompanion;

    public Share(Context context, ShareSuccessManager shareSuccessManager) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(shareSuccessManager, "");
        this.FlutterError = context;
        this.ColorUtils = null;
        this.ColorUtilsCompanion = shareSuccessManager;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0<String>() { // from class: dev.fluttercommunity.plus.share.Share$providerAuthority$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String packageName = Share.FlutterError(this.IsEnabledMessageCompanion).getPackageName();
                StringBuilder sb = new StringBuilder();
                sb.append(packageName);
                sb.append(".flutter.share_provider");
                return sb.toString();
            }

            {
                super(0);
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0<Integer>() { // from class: dev.fluttercommunity.plus.share.Share$immutabilityIntentFlags$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return 33554432;
            }
        });
    }

    public static final /* synthetic */ Context FlutterError(Share share) {
        Activity activity = share.ColorUtils;
        if (activity == null) {
            return share.FlutterError;
        }
        Intrinsics.checkNotNull(activity);
        return activity;
    }

    public final void IsEnabledMessage(String p0, String p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", p0);
        if (p1 != null) {
            intent.putExtra(ActionBroadcastReceiver.KEY_URL_TITLE, p1);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(this.FlutterError, 0, new Intent(this.FlutterError, (Class<?>) SharePlusPendingIntent.class), ((Number) this.IsEnabledMessage.getValue()).intValue() | C.BUFFER_FLAG_FIRST_SAMPLE).getIntentSender());
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "");
        IsEnabledMessageCompanion(intentCreateChooser, true);
    }

    final void IsEnabledMessageCompanion(Intent p0, boolean p1) {
        Activity activity = this.ColorUtils;
        if (activity == null) {
            p0.addFlags(268435456);
            if (p1) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion("dev.fluttercommunity.plus/share/unavailable");
            }
            this.FlutterError.startActivity(p0);
            return;
        }
        if (p1) {
            Intrinsics.checkNotNull(activity);
            activity.startActivityForResult(p0, 22643);
        } else {
            Intrinsics.checkNotNull(activity);
            activity.startActivity(p0);
        }
    }

    static String IsEnabledMessageCompanion(String p0) {
        if (p0 != null) {
            String str = p0;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "/", false, 2, (Object) null)) {
                String strSubstring = p0.substring(0, StringsKt.indexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                return strSubstring;
            }
        }
        return "*";
    }

    final boolean FlutterError(File p0) {
        Activity activity;
        try {
            String canonicalPath = p0.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath, "");
            Activity activity2 = this.ColorUtils;
            if (activity2 != null) {
                Intrinsics.checkNotNull(activity2);
                activity = activity2;
            } else {
                activity = this.FlutterError;
            }
            String canonicalPath2 = new File(activity.getCacheDir(), "share_plus").getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath2, "");
            return StringsKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, (Object) null);
        } catch (IOException unused) {
            return false;
        }
    }
}
