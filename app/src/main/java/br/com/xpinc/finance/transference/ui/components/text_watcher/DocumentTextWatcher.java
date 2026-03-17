package br.com.xpinc.finance.transference.ui.components.text_watcher;

import android.text.Editable;
import android.text.TextWatcher;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB \u0012\u0017\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0010\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R%\u0010\u0019\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/text_watcher/DocumentTextWatcher;", "Landroid/text/TextWatcher;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "", "p1", "p2", "p3", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "", "Z", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DocumentTextWatcher implements TextWatcher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<String, Unit> IsEnabledMessage;
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public DocumentTextWatcher(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = function1;
        this.ColorUtilsCompanion = "";
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/text_watcher/DocumentTextWatcher$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        if (ColorUtils(p0.toString()).length() > 11) {
            int i2 = ToggleMessageCompanion + 17;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            str = "##.###.###/####-##";
        } else {
            str = "###.###.###-##";
        }
        String strFlutterError = FlutterError(ColorUtils(p0.toString()), str);
        if (!StringsKt.endsWith$default(strFlutterError, ".", false, 2, (Object) null)) {
            int i4 = ToggleMessageCompanion + 39;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0 ? !StringsKt.endsWith$default(strFlutterError, Global.HYPHEN, false, 2, (Object) null) : !StringsKt.endsWith$default(strFlutterError, Global.HYPHEN, true, 5, (Object) null)) {
                if (!StringsKt.endsWith$default(strFlutterError, "/", false, 2, (Object) null)) {
                    this.ColorUtilsCompanion = strFlutterError;
                    p0.clear();
                    p0.insert(0, this.ColorUtilsCompanion);
                }
            }
        }
        this.IsEnabledMessage.invoke(p0.toString());
        this.IsEnabledMessageCompanion = false;
    }

    private static String ColorUtils(String p0) {
        int i = 2 % 2;
        String strReplace = new Regex("[^A-Za-z0-9]").replace(p0, "");
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    private static String FlutterError(String p0, String p1) {
        char c;
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        char[] charArray = p1.toCharArray();
        String string = "";
        Intrinsics.checkNotNullExpressionValue(charArray, "");
        int length = charArray.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = ToggleMessage + 31;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0 ? (c = charArray[i5]) == 'X' : (c = charArray[i5]) == '7') {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(c);
                string = sb.toString();
            } else if (c != '#') {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(c);
                string = sb2.toString();
            } else {
                try {
                    char cCharAt = p0.charAt(i4);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string);
                    sb3.append(cCharAt);
                    string = sb3.toString();
                    int i7 = ToggleMessageCompanion + 17;
                    ToggleMessage = i7 % 128;
                    int i8 = i7 % 2;
                } catch (Exception unused) {
                }
            }
            i4++;
            int i9 = ToggleMessage + 85;
            ToggleMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return string;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 61;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p2 > p3) {
            int i5 = i2 + 61;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i2 + 51;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            z = true;
        } else {
            z = false;
        }
        this.ColorUtils = z;
        int i9 = i2 + 5;
        ToggleMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    static {
        int i = IsEnabledMessage + 37;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }
}
