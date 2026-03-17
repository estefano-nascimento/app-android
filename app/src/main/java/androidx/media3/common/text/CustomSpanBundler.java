package androidx.media3.common.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class CustomSpanBundler {
    private static final String IsEnabledMessageCompanion = Util.WakelockPlusApi(0);
    private static final String IsEnabledMessage = Util.WakelockPlusApi(1);
    private static final String FlutterError = Util.WakelockPlusApi(2);
    private static final String ColorUtils = Util.WakelockPlusApi(3);
    private static final String ColorUtilsCompanion = Util.WakelockPlusApi(4);

    public static ArrayList<Bundle> ColorUtilsCompanion(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (RubySpan rubySpan : (RubySpan[]) spanned.getSpans(0, spanned.length(), RubySpan.class)) {
            Bundle bundle = new Bundle();
            bundle.putString(RubySpan.FlutterError, rubySpan.ColorUtilsCompanion);
            bundle.putInt(RubySpan.ColorUtils, rubySpan.IsEnabledMessage);
            arrayList.add(ColorUtilsCompanion(spanned, rubySpan, 1, bundle));
        }
        for (TextEmphasisSpan textEmphasisSpan : (TextEmphasisSpan[]) spanned.getSpans(0, spanned.length(), TextEmphasisSpan.class)) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(TextEmphasisSpan.IsEnabledMessageCompanion, textEmphasisSpan.ColorUtils);
            bundle2.putInt(TextEmphasisSpan.IsEnabledMessage, textEmphasisSpan.FlutterError);
            bundle2.putInt(TextEmphasisSpan.ColorUtilsCompanion, textEmphasisSpan.WakelockPlusApiCompanion);
            arrayList.add(ColorUtilsCompanion(spanned, textEmphasisSpan, 2, bundle2));
        }
        for (HorizontalTextInVerticalContextSpan horizontalTextInVerticalContextSpan : (HorizontalTextInVerticalContextSpan[]) spanned.getSpans(0, spanned.length(), HorizontalTextInVerticalContextSpan.class)) {
            arrayList.add(ColorUtilsCompanion(spanned, horizontalTextInVerticalContextSpan, 3, null));
        }
        return arrayList;
    }

    public static void ColorUtils(Bundle bundle, Spannable spannable) {
        int i = bundle.getInt(IsEnabledMessageCompanion);
        int i2 = bundle.getInt(IsEnabledMessage);
        int i3 = bundle.getInt(FlutterError);
        int i4 = bundle.getInt(ColorUtils, -1);
        Bundle bundle2 = bundle.getBundle(ColorUtilsCompanion);
        if (i4 == 1) {
            spannable.setSpan(RubySpan.IsEnabledMessage((Bundle) Assertions.FlutterError(bundle2)), i, i2, i3);
        } else if (i4 == 2) {
            spannable.setSpan(TextEmphasisSpan.IsEnabledMessage((Bundle) Assertions.FlutterError(bundle2)), i, i2, i3);
        } else if (i4 == 3) {
            spannable.setSpan(new HorizontalTextInVerticalContextSpan(), i, i2, i3);
        }
    }

    private static Bundle ColorUtilsCompanion(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(IsEnabledMessageCompanion, spanned.getSpanStart(obj));
        bundle2.putInt(IsEnabledMessage, spanned.getSpanEnd(obj));
        bundle2.putInt(FlutterError, spanned.getSpanFlags(obj));
        bundle2.putInt(ColorUtils, i);
        if (bundle != null) {
            bundle2.putBundle(ColorUtilsCompanion, bundle);
        }
        return bundle2;
    }

    private CustomSpanBundler() {
    }
}
