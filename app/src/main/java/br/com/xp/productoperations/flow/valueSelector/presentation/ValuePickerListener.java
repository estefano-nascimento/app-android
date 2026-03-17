package br.com.xp.productoperations.flow.valueSelector.presentation;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "", "", "p0", "", "p1", "", "FlutterError", "(Ljava/lang/String;Z)V", "ColorUtils", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ValuePickerListener {
    void ColorUtils();

    void FlutterError(String p0, boolean p1);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        public static /* synthetic */ void FlutterError$default(ValuePickerListener valuePickerListener, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 29;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyInvalidValue");
            }
            int i5 = i3 + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if ((i & 2) != 0) {
                int i7 = i3 + 77;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            }
            valuePickerListener.FlutterError(str, z);
        }
    }
}
