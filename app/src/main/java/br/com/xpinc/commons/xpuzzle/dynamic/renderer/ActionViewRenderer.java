package br.com.xpinc.commons.xpuzzle.dynamic.renderer;

import android.content.Context;
import android.net.Uri;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use ClickViewRenderer instead.", replaceWith = @ReplaceWith(expression = "ClickViewRenderer", imports = {}))
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010RI\u0010\u0014\u001a5\u0012\u000b\u0012\t\u0018\u00010\u0004¢\u0006\u0002\b\u0012\u0012\u000b\u0012\t\u0018\u00010\u0004¢\u0006\u0002\b\u0012\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00118\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "", "p0", "<init>", "(Ljava/lang/String;)V", "Landroid/content/Context;", "p1", "p2", "", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "IsEnabledMessage", "(Landroid/content/Context;Landroid/net/Uri;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "Lkotlin/Function0;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function3;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ActionViewRenderer<VH extends RecyclerView.ViewHolder> extends ViewRenderer<VH> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public Function3<? super String, ? super String, ? super Function0<Unit>, Unit> IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionViewRenderer(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
    }

    private static final Unit IsEnabledMessageCompanion(ActionViewRenderer actionViewRenderer, Context context, Uri uri) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(actionViewRenderer, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(uri, "");
        IsEnabledMessage(context, uri);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(final Context p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null) {
            int i3 = IsEnabledMessage + 17;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } else {
            int i4 = IsEnabledMessage + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = p1;
        }
        final Uri uriIsEnabledMessageCompanion = DeeplinkExtensionsKt.IsEnabledMessageCompanion(str);
        Function3<? super String, ? super String, ? super Function0<Unit>, Unit> function3 = this.IsEnabledMessageCompanion;
        if (function3 != null) {
            Intrinsics.checkNotNull(function3);
            function3.invoke(p1, p2, new Function0() { // from class: br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 117;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    Unit unitColorUtils = ActionViewRenderer.ColorUtils(this.IsEnabledMessage, p0, uriIsEnabledMessageCompanion);
                    int i9 = ColorUtils + 113;
                    IsEnabledMessageCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    return unitColorUtils;
                }
            });
            return;
        }
        String str2 = p1;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        IsEnabledMessage(p0, uriIsEnabledMessageCompanion);
    }

    private static void IsEnabledMessage(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(p1), p0);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(ActionViewRenderer actionViewRenderer, Context context, Uri uri) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(actionViewRenderer, context, uri);
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
