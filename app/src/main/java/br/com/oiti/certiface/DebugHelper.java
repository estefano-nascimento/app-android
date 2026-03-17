package br.com.oiti.certiface;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/oiti/certiface/DebugHelper;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Landroid/content/Context;", "Landroid/content/Context;", "ColorUtilsCompanion", "Landroid/os/Handler;", "IsEnabledMessageCompanion", "Landroid/os/Handler;", "", "FlutterError", "Ljava/util/List;", "Companion"}, k = 1, mv = {1, 4, 2})
public final class DebugHelper {
    private final List<String> FlutterError = new ArrayList();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Context ColorUtilsCompanion;
    Handler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DebugHelper ColorUtilsCompanion = new DebugHelper();
    private static final String ColorUtils = "DebugHelper";

    public final void IsEnabledMessage(String p0) {
        this.FlutterError.add(p0);
        final Context context = this.ColorUtilsCompanion;
        if (context != null) {
            Handler handler = this.IsEnabledMessageCompanion;
            if (handler != null) {
                handler.post(new Runnable() { // from class: br.com.oiti.certiface.DebugHelper$showMessages$$inlined$let$lambda$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Toast.makeText(context, CollectionsKt.joinToString$default(this.FlutterError, "\n\n", null, null, 0, null, null, 62, null), 0).show();
                    }
                });
            }
            Handler handler2 = this.IsEnabledMessageCompanion;
            if (handler2 != null) {
                handler2.postDelayed(new Runnable() { // from class: br.com.oiti.certiface.DebugHelper$showMessages$$inlined$let$lambda$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        CollectionsKt.removeFirstOrNull(this.ColorUtilsCompanion.FlutterError);
                    }
                }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0006*\u00020\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/oiti/certiface/DebugHelper$Companion;", "", "<init>", "()V", "", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/oiti/certiface/DebugHelper;", "Lbr/com/oiti/certiface/DebugHelper;", "FlutterError", "()Lbr/com/oiti/certiface/DebugHelper;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static DebugHelper FlutterError() {
            return DebugHelper.ColorUtilsCompanion;
        }
    }
}
