package br.com.xpinc.mobile.commons.webview.component.extension;

import android.net.Uri;
import br.com.xpinc.mobile.commons.webview.component.model.WebViewContent;
import br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\u0005"}, d2 = {"Landroid/net/Uri;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "p0", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent;", "ColorUtils", "(Landroid/net/Uri;Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;)Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "(Landroid/net/Uri;)Z", "ColorUtilsCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WebviewExtKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final WebViewContent ColorUtils(Uri uri, WebViewRequest webViewRequest) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(uri, "");
        Intrinsics.checkNotNullParameter(webViewRequest, "");
        WebViewContent webViewContentIsEnabledMessage = IsEnabledMessage(uri, webViewRequest);
        int i4 = IsEnabledMessageCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return webViewContentIsEnabledMessage;
    }

    private static final WebViewContent IsEnabledMessage(Uri uri, WebViewRequest webViewRequest) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (IsEnabledMessageCompanion(uri)) {
            int i4 = ColorUtils + 71;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return ColorUtilsCompanion(uri, webViewRequest);
            }
            ColorUtilsCompanion(uri, webViewRequest);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        WebViewContent.WithoutCookie withoutCookie = new WebViewContent.WithoutCookie(string);
        int i5 = IsEnabledMessageCompanion + 85;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return withoutCookie;
    }

    private static final boolean IsEnabledMessageCompanion(Uri uri) {
        int i = 2 % 2;
        String host = uri.getHost();
        if (host == null) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            host = "";
        }
        List listFlatten = CollectionsKt.flatten(CollectionsKt.listOf((Object[]) new List[]{CollectionsKt.listOf((Object[]) new String[]{"xpi.com.br", "rico.com.vc", "w2.digital", "clear.com.br"}), CollectionsKt.listOf("ricoarealogadahml")}));
        if (!(!(listFlatten instanceof Collection)) && listFlatten.isEmpty()) {
            int i4 = ColorUtils + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Iterator it = listFlatten.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) host, (CharSequence) it.next(), false, 2, (Object) null)) {
                int i6 = IsEnabledMessageCompanion + 125;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        }
        return false;
    }

    private static final WebViewContent ColorUtilsCompanion(Uri uri, WebViewRequest webViewRequest) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pair = TuplesKt.to(webViewRequest.getScheme(), webViewRequest.getHost());
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        if (StringsKt.isBlank(str) || StringsKt.isBlank(str2)) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            WebViewContent.WithoutCookie withoutCookie = new WebViewContent.WithoutCookie(string);
            int i4 = ColorUtils + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return withoutCookie;
        }
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        return new WebViewContent.WithCookie(string2, webViewRequest.getDomain(), webViewRequest.getCookies());
    }
}
