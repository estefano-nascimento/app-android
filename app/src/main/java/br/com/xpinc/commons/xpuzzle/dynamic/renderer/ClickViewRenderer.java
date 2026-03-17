package br.com.xpinc.commons.xpuzzle.dynamic.renderer;

import android.content.Context;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014RM\u0010\u0019\u001a9\u0012\u0004\u0012\u00028\u0001\u0012\u000b\u0012\t\u0018\u00010\u0005¢\u0006\u0002\b\u0016\u0012\t\u0012\u00070\f¢\u0006\u0002\b\u0016\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000f0\u0017¢\u0006\u0002\b\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00158\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "VO", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Landroid/content/Context;", "p1", "p2", "", "p3", "p4", "", "ColorUtilsCompanion", "(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;ILjava/lang/String;)V", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)V", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function4;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ClickViewRenderer<VH extends RecyclerView.ViewHolder, VO> extends ViewRenderer<VH> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Function4<? super VO, ? super String, ? super Integer, ? super Function0<Unit>, Unit> ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickViewRenderer(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
    }

    private static final Unit ColorUtilsCompanion(ClickViewRenderer clickViewRenderer, Context context, Uri uri) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(clickViewRenderer, "");
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(uri, "");
            IsEnabledMessageCompanion(context, uri);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(clickViewRenderer, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(uri, "");
        IsEnabledMessageCompanion(context, uri);
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    public final void ColorUtilsCompanion(final Context p0, VO p1, String p2, int p3, String p4) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        if (p4 == null) {
            int i2 = ColorUtils + 57;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str = p4;
        }
        final Uri uriIsEnabledMessageCompanion = DeeplinkExtensionsKt.IsEnabledMessageCompanion(str);
        Function4<? super VO, ? super String, ? super Integer, ? super Function0<Unit>, Unit> function4 = this.ColorUtils;
        if (function4 != null) {
            Intrinsics.checkNotNull(function4);
            function4.invoke(p1, p2, Integer.valueOf(p3), new Function0() { // from class: br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessageCompanion + 49;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    Unit unitFlutterError = ClickViewRenderer.FlutterError(this.ColorUtilsCompanion, p0, uriIsEnabledMessageCompanion);
                    int i10 = IsEnabledMessage + 89;
                    IsEnabledMessageCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    return unitFlutterError;
                }
            });
            return;
        }
        String str2 = p4;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        int i7 = ColorUtils + 7;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        IsEnabledMessageCompanion(p0, uriIsEnabledMessageCompanion);
    }

    private static void IsEnabledMessageCompanion(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(p1), p0);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(ClickViewRenderer clickViewRenderer, Context context, Uri uri) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(clickViewRenderer, context, uri);
        if (i3 != 0) {
            int i4 = 78 / 0;
        }
        int i5 = ColorUtilsCompanion + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }
}
