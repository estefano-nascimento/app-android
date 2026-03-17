package br.com.xp.push.shoppingCart.presentation.fragment.html.presentation;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState;", "", "<init>", "()V", "Error", "LoadWebView", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState$Error;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState$LoadWebView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PushHtmlViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState$Error;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends PushHtmlViewModelState {
        private static int FlutterError = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 119;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private PushHtmlViewModelState() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR/\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState$LoadWebView;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState;", "url", "", "headers", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/HashMap;", "Ljava/util/HashMap;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/util/HashMap;)Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModelState$LoadWebView;", "equals", "", "other", "", "hashCode", "", "toString", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LoadWebView extends PushHtmlViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final HashMap<String, String> IsEnabledMessage;
        private final String IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadWebView(String str, HashMap<String, String> map) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(map, "");
            this.IsEnabledMessageCompanion = str;
            this.IsEnabledMessage = map;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessageCompanion;
            HashMap<String, String> map = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("LoadWebView(url=");
            sb.append(str);
            sb.append(", headers=");
            sb.append(map);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            return i3 == 0 ? (iHashCode + 125) << this.IsEnabledMessage.hashCode() : (iHashCode * 31) + this.IsEnabledMessage.hashCode();
        }

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i3 + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final HashMap<String, String> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            HashMap<String, String> map = this.IsEnabledMessage;
            int i5 = i3 + 71;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return map;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            int i3 = i2 % 128;
            ColorUtils = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this != other) {
                if (!(other instanceof LoadWebView)) {
                    return false;
                }
                LoadWebView loadWebView = (LoadWebView) other;
                return Intrinsics.areEqual(this.IsEnabledMessageCompanion, loadWebView.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, loadWebView.IsEnabledMessage);
            }
            int i4 = i3 + 113;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }

        private static LoadWebView FlutterError(String str, HashMap<String, String> map) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(map, "");
            LoadWebView loadWebView = new LoadWebView(str, map);
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 71 / 0;
            }
            return loadWebView;
        }

        public static /* synthetic */ LoadWebView copy$default(LoadWebView loadWebView, String str, HashMap map, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 109;
                int i4 = i3 % 128;
                ColorUtils = i4;
                if (i3 % 2 == 0) {
                    String str2 = loadWebView.IsEnabledMessageCompanion;
                    throw null;
                }
                str = loadWebView.IsEnabledMessageCompanion;
                int i5 = i4 + 81;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            if ((i & 2) != 0) {
                map = loadWebView.IsEnabledMessage;
            }
            return FlutterError(str, map);
        }
    }

    public /* synthetic */ PushHtmlViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
