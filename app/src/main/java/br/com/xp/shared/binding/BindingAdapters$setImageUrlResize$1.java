package br.com.xp.shared.binding;

import com.squareup.picasso.Callback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/shared/binding/BindingAdapters$setImageUrlResize$1;", "Lcom/squareup/picasso/Callback;", "", "ColorUtilsCompanion", "()V", "Ljava/lang/Exception;", "p0", "IsEnabledMessage", "(Ljava/lang/Exception;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setImageUrlResize$1 implements Callback {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    BindingAdapters$setImageUrlResize$1() {
    }

    @Override // com.squareup.picasso.Callback
    public final void IsEnabledMessage(Exception p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
    }

    @Override // com.squareup.picasso.Callback
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }
}
