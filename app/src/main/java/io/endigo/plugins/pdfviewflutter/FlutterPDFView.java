package io.endigo.plugins.pdfviewflutter;

import android.view.View;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.link.LinkHandler;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnPageChangeListener;
import com.github.barteksc.pdfviewer.listener.OnPageErrorListener;
import com.github.barteksc.pdfviewer.listener.OnRenderListener;
import com.google.firebase.messaging.Constants;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterPDFView implements PlatformView, MethodChannel.MethodCallHandler {
    private final PDFView ColorUtilsCompanion;
    private final MethodChannel FlutterError;
    private final LinkHandler IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:155:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    FlutterPDFView(android.content.Context r7, io.flutter.plugin.common.BinaryMessenger r8, int r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.endigo.plugins.pdfviewflutter.FlutterPDFView.<init>(android.content.Context, io.flutter.plugin.common.BinaryMessenger, int, java.util.Map):void");
    }

    /* JADX INFO: renamed from: io.endigo.plugins.pdfviewflutter.FlutterPDFView$4 */
    class AnonymousClass4 implements OnPageChangeListener {
        AnonymousClass4() {
        }

        @Override // com.github.barteksc.pdfviewer.listener.OnPageChangeListener
        public final void FlutterError(int i, int i2) {
            HashMap map = new HashMap();
            map.put(PageLog.TYPE, Integer.valueOf(i));
            map.put("total", Integer.valueOf(i2));
            FlutterPDFView.this.FlutterError.invokeMethod("onPageChanged", map);
        }
    }

    /* JADX INFO: renamed from: io.endigo.plugins.pdfviewflutter.FlutterPDFView$3 */
    class AnonymousClass3 implements OnErrorListener {
        AnonymousClass3() {
        }

        @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
        public final void ColorUtilsCompanion(Throwable th) {
            HashMap map = new HashMap();
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.toString());
            FlutterPDFView.this.FlutterError.invokeMethod("onError", map);
        }
    }

    /* JADX INFO: renamed from: io.endigo.plugins.pdfviewflutter.FlutterPDFView$2 */
    class AnonymousClass2 implements OnPageErrorListener {
        AnonymousClass2() {
        }

        @Override // com.github.barteksc.pdfviewer.listener.OnPageErrorListener
        public final void ColorUtils(int i, Throwable th) {
            HashMap map = new HashMap();
            map.put(PageLog.TYPE, Integer.valueOf(i));
            map.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.toString());
            FlutterPDFView.this.FlutterError.invokeMethod("onPageError", map);
        }
    }

    /* JADX INFO: renamed from: io.endigo.plugins.pdfviewflutter.FlutterPDFView$1 */
    class AnonymousClass1 implements OnRenderListener {
        AnonymousClass1() {
        }

        @Override // com.github.barteksc.pdfviewer.listener.OnRenderListener
        public final void IsEnabledMessage(int i) {
            HashMap map = new HashMap();
            map.put("pages", Integer.valueOf(i));
            FlutterPDFView.this.FlutterError.invokeMethod("onRender", map);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        byte b;
        byte b2;
        String str = methodCall.method;
        str.hashCode();
        switch (str.hashCode()) {
            case -1990164468:
                b = str.equals("updateSettings") ? (byte) 0 : (byte) -1;
                break;
            case 601108392:
                b = str.equals("currentPage") ? (byte) 1 : (byte) -1;
                break;
            case 857882560:
                b = str.equals("pageCount") ? (byte) 2 : (byte) -1;
                break;
            case 1984860689:
                b = str.equals("setPage") ? (byte) 3 : (byte) -1;
                break;
            default:
                b = -1;
                break;
        }
        if (b != 0) {
            if (b == 1) {
                result.success(Integer.valueOf(this.ColorUtilsCompanion.getCurrentPage()));
                return;
            }
            if (b != 2) {
                if (b != 3) {
                    result.notImplemented();
                    return;
                }
                if (methodCall.argument(PageLog.TYPE) != null) {
                    this.ColorUtilsCompanion.jumpTo(((Integer) methodCall.argument(PageLog.TYPE)).intValue());
                }
                result.success(Boolean.TRUE);
                return;
            }
            result.success(Integer.valueOf(this.ColorUtilsCompanion.getPageCount()));
            return;
        }
        Map map = (Map) methodCall.arguments;
        for (String str2 : map.keySet()) {
            str2.hashCode();
            switch (str2.hashCode()) {
                case -1439816841:
                    b2 = str2.equals("enableSwipe") ? (byte) 0 : (byte) -1;
                    break;
                case 820702630:
                    b2 = str2.equals("preventLinkNavigation") ? (byte) 1 : (byte) -1;
                    break;
                case 859432697:
                    b2 = str2.equals("pageSnap") ? (byte) 2 : (byte) -1;
                    break;
                case 860552205:
                    b2 = str2.equals("pageFling") ? (byte) 3 : (byte) -1;
                    break;
                case 1365525979:
                    b2 = str2.equals("nightMode") ? (byte) 4 : (byte) -1;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0) {
                this.ColorUtilsCompanion.setSwipeEnabled(map.containsKey(str2) ? ((Boolean) map.get(str2)).booleanValue() : false);
            } else if (b2 == 1) {
                ((PDFLinkHandler) this.IsEnabledMessageCompanion).ColorUtils = map.containsKey(str2) ? ((Boolean) map.get(str2)).booleanValue() : false;
            } else if (b2 == 2) {
                this.ColorUtilsCompanion.setPageSnap(map.containsKey(str2) ? ((Boolean) map.get(str2)).booleanValue() : false);
            } else if (b2 == 3) {
                this.ColorUtilsCompanion.setPageFling(map.containsKey(str2) ? ((Boolean) map.get(str2)).booleanValue() : false);
            } else if (b2 == 4) {
                this.ColorUtilsCompanion.setNightMode(map.containsKey(str2) ? ((Boolean) map.get(str2)).booleanValue() : false);
            } else {
                StringBuilder sb = new StringBuilder("Unknown PDFView setting: ");
                sb.append(str2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        result.success(null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        this.FlutterError.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionUnlocked() {
        PlatformView.CC.$default$onInputConnectionUnlocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onInputConnectionLocked() {
        PlatformView.CC.$default$onInputConnectionLocked(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewDetached() {
        PlatformView.CC.$default$onFlutterViewDetached(this);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public /* synthetic */ void onFlutterViewAttached(View view) {
        PlatformView.CC.$default$onFlutterViewAttached(this, view);
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.ColorUtilsCompanion;
    }
}
