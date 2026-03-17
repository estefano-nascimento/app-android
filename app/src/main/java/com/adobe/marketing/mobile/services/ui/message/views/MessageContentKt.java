package com.adobe.marketing.mobile.services.ui.message.views;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.message.DefaultInAppMessageEventHandler;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;", "inAppMessageSettings", "Lkotlin/Function1;", "", "", "onHeightReceived", "Landroid/webkit/WebView;", "onCreated", "MessageContent", "(Landroidx/compose/ui/Modifier;Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MessageContentKt {
    public static final void MessageContent(final Modifier modifier, final InAppMessageSettings inAppMessageSettings, final Function1<? super String, Unit> function1, final Function1<? super WebView, Unit> function12, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(modifier, "");
        Intrinsics.checkNotNullParameter(inAppMessageSettings, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        Composer composerFlutterError = composer.FlutterError(-581754426);
        AndroidView_androidKt.FlutterError(new Function1<Context, WebView>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageContentKt.MessageContent.1
            @Override // kotlin.jvm.functions.Function1
            public final WebView invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "");
                WebView webView = new WebView(context);
                Function1<String, Unit> function13 = function1;
                Function1<WebView, Unit> function14 = function12;
                InAppMessageSettings inAppMessageSettings2 = inAppMessageSettings;
                Log.debug(ServiceConstants.LOG_TAG, "MessageContent", "Creating MessageContent", new Object[0]);
                webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                webView.addJavascriptInterface(new DefaultInAppMessageEventHandler.WebViewJavascriptInterface(function13), "inAppContentHeightHandler");
                function14.invoke(webView);
                webView.loadDataWithBaseURL("file:///android_asset/", inAppMessageSettings2.getContent(), "text/html", StandardCharsets.UTF_8.name(), null);
                return webView;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, TestTagKt.IsEnabledMessageCompanion(ClipKt.IsEnabledMessage(modifier, RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(inAppMessageSettings.getCornerRadius()))), MessageTestTags.MESSAGE_CONTENT), null, composerFlutterError, 0, 4);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.message.views.MessageContentKt.MessageContent.2
                public final void invoke(Composer composer2, int i2) {
                    MessageContentKt.MessageContent(modifier, inAppMessageSettings, function1, function12, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
